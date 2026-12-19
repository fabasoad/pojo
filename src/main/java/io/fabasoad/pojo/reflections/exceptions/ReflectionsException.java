package io.fabasoad.pojo.reflections.exceptions;

/** Thrown when class path scanning fails. */
public class ReflectionsException extends RuntimeException {

  /**
   * Creates the exception.
   *
   * @param message error message
   * @param cause underlying cause
   */
  public ReflectionsException(String message, Throwable cause) {
    super(message, cause);
  }
}
