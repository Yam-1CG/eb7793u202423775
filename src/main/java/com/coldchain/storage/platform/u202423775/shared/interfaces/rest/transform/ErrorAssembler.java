package com.coldchain.storage.platform.u202423775.shared.interfaces.rest.transform;

import com.coldchain.storage.platform.u202423775.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u202423775.shared.interfaces.rest.MessageResource;

public class ErrorAssembler {

    public static MessageResource toResource(ApplicationError error) {
        return new MessageResource(error.message());
    }
}