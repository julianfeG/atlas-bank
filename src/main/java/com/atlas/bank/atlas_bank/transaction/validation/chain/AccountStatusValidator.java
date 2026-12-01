package com.atlas.bank.atlas_bank.transaction.validation.chain;

import com.atlas.bank.atlas_bank.account.model.AccountStatus;
import com.atlas.bank.atlas_bank.transaction.exception.AccountNotActiveException;
import com.atlas.bank.atlas_bank.transaction.service.transfer.TransferContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class AccountStatusValidator implements TransferValidator{
    @Override
    public void validate(TransferContext context) {
        if (context.from().getStatus() != AccountStatus.ACTIVE) {
            throw new AccountNotActiveException(context.from().getId(), context.from().getStatus().name());
        }
        if (context.to().getStatus() != AccountStatus.ACTIVE) {
            throw new AccountNotActiveException(context.to().getId(), context.to().getStatus().name());
        }
    }
}
