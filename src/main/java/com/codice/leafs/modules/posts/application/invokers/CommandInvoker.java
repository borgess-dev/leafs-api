package com.codice.leafs.modules.posts.application.invokers;

import com.codice.leafs.modules.posts.application.commands.PostCommand;

public class CommandInvoker {

    public Object execute(PostCommand command) {
        return command.execute();
    }

}
