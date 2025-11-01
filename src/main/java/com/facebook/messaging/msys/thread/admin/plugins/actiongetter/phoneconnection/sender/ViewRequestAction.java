package com.facebook.messaging.msys.thread.admin.plugins.actiongetter.phoneconnection.sender;

import android.content.res.Resources;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.BWE;
import p000X.C6FS;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class ViewRequestAction {
    public static final BWE A00(Long l, String str) throws Resources.NotFoundException {
        Resources resourcesA0E = AbstractC93754aD.A0E();
        C6FS c6fs = C6FS.A1p;
        if (str == null) {
            str = AbstractC93744aC.A0k(resourcesA0E, 2132030405);
        }
        BWE bwe = new BWE();
        bwe.A00 = c6fs;
        bwe.A03 = str;
        bwe.A01 = l;
        bwe.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bwe;
    }
}
