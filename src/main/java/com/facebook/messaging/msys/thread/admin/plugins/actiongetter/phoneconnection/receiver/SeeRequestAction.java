package com.facebook.messaging.msys.thread.admin.plugins.actiongetter.phoneconnection.receiver;

import android.content.res.Resources;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.BWE;
import p000X.C22581Ao0;
import p000X.C6FS;
import p000X.InterfaceC1519178w;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class SeeRequestAction {
    public static final InterfaceC1519178w A00(String str, String str2) throws Resources.NotFoundException {
        if (str == null && str2 == null) {
            return new C22581Ao0(C6FS.A1W);
        }
        Resources resourcesA0E = AbstractC93754aD.A0E();
        C6FS c6fs = C6FS.A1c;
        if (str == null) {
            str = AbstractC93744aC.A0k(resourcesA0E, 2132030404);
        }
        BWE bwe = new BWE();
        bwe.A00 = c6fs;
        bwe.A03 = str;
        bwe.A01 = null;
        bwe.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bwe;
    }
}
