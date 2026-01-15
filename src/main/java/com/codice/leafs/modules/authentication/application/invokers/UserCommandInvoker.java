package com.codice.leafs.modules.authentication.application.invokers;

import com.codice.leafs.modules.authentication.application.commands.UsersCommand;

public class UserCommandInvoker {

    public Object execute(UsersCommand command) {
        return command.execute();
    }

}
