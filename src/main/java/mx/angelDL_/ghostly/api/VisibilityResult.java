package mx.angelDL_.ghostly.api;

@Stable
public enum VisibilityResult {
    VISIBLE,
    TAGGED,
    /** El cuerpo se muestra translúcido y cuenta como visible para la API. */
    GHOST,
    HIDDEN,
    VANISHED;

    public boolean isBodyVisible() {
        return this == VISIBLE || this == TAGGED || this == GHOST;
    }
}
