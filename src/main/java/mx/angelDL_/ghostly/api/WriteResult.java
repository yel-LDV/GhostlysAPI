package mx.angelDL_.ghostly.api;

import java.util.concurrent.CompletableFuture;

@Stable
public interface WriteResult<T> {
    T value();                                      // ya aplicado en memoria
    CompletableFuture<Void> persisted();            // se completa al quedar guardado

    static <T> WriteResult<T> immediate(final T value) {
        final CompletableFuture<Void> done = CompletableFuture.completedFuture(null);
        return new WriteResult<T>() {
            @Override
            public T value() {
                return value;
            }

            @Override
            public CompletableFuture<Void> persisted() {
                return done;
            }
        };
    }

    static <T> WriteResult<T> of(final T value, final CompletableFuture<Void> persisted) {
        return new WriteResult<T>() {
            @Override
            public T value() {
                return value;
            }

            @Override
            public CompletableFuture<Void> persisted() {
                return persisted;
            }
        };
    }
}
