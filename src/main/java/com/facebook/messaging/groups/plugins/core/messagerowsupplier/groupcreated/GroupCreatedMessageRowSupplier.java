package com.facebook.messaging.groups.plugins.core.messagerowsupplier.groupcreated;

import com.facebook.messaging.model.messages.Message;
import p000X.AED;
import p000X.C0CV;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class GroupCreatedMessageRowSupplier {
    public static final AED A00(Message message) {
        C24750yX.A0G(message, 0);
        AED aed = new AED();
        aed.A01 = message;
        aed.A00 = C0CV.A00(AED.class, message.A1q);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aed;
    }
}
