package dev.mattidragon.tlaapi.api.recipe;

import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Function;
import net.minecraft.component.ComponentType;

/**
 * A combined equality and hashing function for TlaStacks.
 *
 * @see PluginContext#getItemComparisons
 * @see PluginContext#getFluidComparisons
 */
public record TlaStackComparison(EqualityPredicate equalityPredicate, HashFunction hashFunction) {
    private static final TlaStackComparison COMPARE_COMPONENTS = compareData(TlaStack::getComponents);
    public static final TlaStackComparison DEFAULT_COMPARISON = of((a, b) -> true, a -> 0);

    /**
     * Provides the default item comparison.
     * <p>
     * Stacks using this comparison will only be considered different from one another if the type of item
     * held by the stack is different.
     */
    public static TlaStackComparison of() {
        return DEFAULT_COMPARISON;
    }

    /**
     * Provides a comparison that compares based on item components (same as vanilla logic in most cases).
     */
    public static TlaStackComparison compareComponents() {
        return COMPARE_COMPONENTS;
    }

    /**
     * Provides a comparison that compares based on the values of a <b>specific</b> item component.
     */
    public static TlaStackComparison compareComponents(ComponentType<?> type) {
        return of(
                (a, b) -> Objects.equals(a.getComponents().get(type), b.getComponents().get(type)),
                stack -> Objects.hashCode(stack.getComponents().get(type))
        );
    }

    /**
     * Provides a comparison that compares based on multiple specific item components and ignores any others.
     */
    public static TlaStackComparison compareComponents(ComponentType<?>...types) {
        return switch (types == null ? 0 : types.length) {
            case 0 -> compareComponents();
            case 1 -> compareComponents(types[0]);
            default -> of((a, b) -> {
                for (var type : types) {
                    if (!Objects.equals(a.getComponents().get(type), b.getComponents().get(type))) {
                        return false;
                    }
                }
                return true;
            }, stack -> {
                // hoisted from Arrays.hashCode to avoid creating the array
                int result = 1;

                for (var type : types) {
                    // Objects.hashCode checks for null, Optional.hashCode calls Objects.hashCode on its value, so this is fine
                    result = 31 * result + Objects.hashCode(stack.getComponents().get(type));
                }
                return result;
            });
        };
    }

    /**
     * Creates a comparison using a custom equality predicate and hashing function.
     * <p>
     * To avoid inconsistent behaviour it's recommended that the equality predicate and hashing function
     * both derive their return values from the same data so that they agree.
     * <p>
     * For example:
     * <br>
     * The result of {@code equalityPredicate.test(a, b) == (hashFunction.apply(a) == hashFunction.apply(b))} should always be {@code true}.
     */
    public static TlaStackComparison of(EqualityPredicate equalityPredicate, HashFunction hashFunction) {
        return new TlaStackComparison(equalityPredicate, hashFunction);
    }

    /**
     * Creates a comparison that compares stacks based on the result of a data lookup function.
     */
    public static <T> TlaStackComparison compareData(Function<TlaStack, T> function) {
        return of(
                (a, b) -> Objects.equals(function.apply(a), function.apply(b)),
                stack -> Objects.hashCode(function.apply(stack))
        );
    }

    /**
     * A comparison function to determine whether two stacks are equivalent.
     * <p>
     * Returns true if the two input stacks should be considered the same when searching
     * for recipes that take or produce the queried stack.
     */
    public interface EqualityPredicate extends BiPredicate<TlaStack, TlaStack> {

    }

    /**
     * A hashing function that returns a unique hash for any given stack.
     * <p>
     * This is used for data-aware stack comparisons on some recipe viewers that can only do comparisons based on
     * an integer hash value.
     */
    public interface HashFunction {
        int hash(TlaStack stack);
    }
}
