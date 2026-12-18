package org.firstinspires.ftc.teamcode.Argon.Element;

import lombok.Getter;

public final class Result<T, E> {
    private final T value;
    private final E error;

    @Getter
    private final boolean success;


    private Result(T value, E error, boolean success) {
        this.value = value;
        this.error = error;
        this.success = success;
    }

    public static <T, E> Result<T, E> success(T value) {
        return new Result<>(value, null, true);
    }

    public static <T, E> Result<T, E> faliure(E error){
         return new Result<>(null, error, false);
    }

    public T getValue() {
        if (isFaliure())
            throw new IllegalStateException("Result is a failure!");
        return value;
    }

    public E getError() {
        if(isSuccess())
            throw new IllegalStateException("Result is success!");
        return error;
    }

    public boolean isFaliure() {
        return !success;
    }


}