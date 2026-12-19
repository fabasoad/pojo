package io.fabasoad.pojo.validator.exceptions;

/** Thrown when a class does not satisfy a validation rule. */
public class ValidationException extends RuntimeException {

  /**
   * Creates the exception.
   *
   * @param message error message
   */
  public ValidationException(String message) {
    super(message);
  }

  /**
   * Creates the exception.
   *
   * @param message error message
   * @param cause underlying cause
   */
  public ValidationException(String message, Throwable cause) {
    super(message, cause);
  }
}
