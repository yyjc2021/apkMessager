package com.facebook.messaging.growth.plugins.adminmessages.rowsupplier;

import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import p000X.AbstractC93734aB;
import p000X.C197439Rr;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class GrowthGenericAdminMessageSupplier {
    public static final C197439Rr A00(Message message) {
        C24750yX.A0G(message, 0);
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        String strA13 = AbstractC93734aB.A13(message);
        String str = message.A1f;
        if (str == null) {
            str = "";
        }
        if (strA13 == null) {
            strA13 = "";
        }
        C197439Rr c197439Rr = new C197439Rr();
        c197439Rr.A01 = str;
        c197439Rr.A00 = genericAdminMessageInfo;
        c197439Rr.A02 = strA13;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197439Rr;
    }
}
