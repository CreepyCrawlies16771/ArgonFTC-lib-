package org.firstinspires.ftc.teamcode.Argon.BorrowChecker;

import lombok.Getter;
import lombok.Setter;

public class BorrowResult<A, B> {
    @Getter
    @Setter
    protected A first;

    @Getter
    @Setter
    protected B second;

    public BorrowResult(A first, B second) {
        this.first = first;
        this.second = second;
    }
}
