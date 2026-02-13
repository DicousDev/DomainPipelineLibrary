package io.github.dicousdev;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class DomainPipeline<T> {

    private final Optional<T> target;
    private Predicate<T> validate;

    private DomainPipeline(Optional<T> target) {
        this.target = target;
    }

    public static <ID, T> DomainPipeline<T> from(ID id, Function<ID, Optional<T>> finder) {
        return new DomainPipeline<>(finder.apply(id));
    }

    public static <ID, T> DomainPipeline<T> from(Optional<T> target) {
        return new DomainPipeline<>(target);
    }

    public DomainPipeline<T> validate(Consumer<T> action) {
        target.ifPresent(action);
        return this;
    }

    public DomainPipeline<T> execute(Consumer<T> action) {
        target.ifPresent(action);
        return this;
    }

    public DomainPipeline<T> verify(Predicate<T> validate) {
        this.validate = validate;
        return this;
    }

    public DomainPipeline<T> switchCase(Object state, DomainFactory factory) {
        factory.execute(state, target);
        return this;
    }

    public DomainPipeline<T> executeIfTrue(Consumer<T> action) {

        if(validate.test(target.get())) {
            action.accept(target.get());
        }

        return this;
    }

    public DomainPipeline<T> orElse(Consumer<DomainPipeline<T>> action) {

        if(!validate.test(target.get())) {
            action.accept(this);
        }

        return this;
    }
}
