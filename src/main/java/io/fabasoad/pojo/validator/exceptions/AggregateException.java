package io.fabasoad.pojo.validator.exceptions;

/** Holds several exceptions that occurred together. */
public class AggregateException extends RuntimeException {

  private final Throwable[] causes;

  /**
   * Creates the exception.
   *
   * @param causes the aggregated exceptions
   */
  public AggregateException(Throwable... causes) {
    this.causes = causes;
  }

  public Throwable[] getCauses() {
    return causes;
  }
}
