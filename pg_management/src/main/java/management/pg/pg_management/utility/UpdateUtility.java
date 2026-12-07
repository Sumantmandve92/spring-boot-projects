package management.pg.pg_management.utility;

import java.util.function.Consumer;

public final class UpdateUtility {

    private UpdateUtility() {
        // Prevent object creation
    }

    public static <T> void updateIfNotNull(
            T value, Consumer<T> setter) {

        if (value != null) {
            setter.accept(value);
        }
    }
}
