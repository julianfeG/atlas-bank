package com.atlas.bank.atlas_bank.transaction.model.state;

import com.atlas.bank.atlas_bank.transaction.model.TransactionStatus;

public sealed interface TransactionState permits PendingState, ValidatedState,
        ExecutedState, RejectedState, ReversedState {

    TransactionStatus status();

    default TransactionState execute() {
        throw new IllegalStateException("Cannot execute transaction in state: " + status());
    }

    default TransactionState validate() {
        throw new IllegalStateException("Cannot validate transaction in state: " + status());
    }

    default TransactionState reject() {
        throw new IllegalStateException("Cannot reject transaction in state: " + status());
    }

    default TransactionState reverse() {
        throw new IllegalStateException("Cannot reverse transaction in state: " + status());
    }
}
