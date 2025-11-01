package com.facebook.messaging.bugreporter.plugins.threadsettings.reportbugmenuitem;

import android.app.Activity;
import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.io.IOException;
import p000X.AbstractC33121bL;
import p000X.AnonymousClass039;
import p000X.C24750yX;
import p000X.C32151Ezu;
import p000X.FND;
import p000X.GCL;
import p000X.InterfaceC30126E9m;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ReportBugMenuItemImplementation {
    public final ThreadKey A00;

    public ReportBugMenuItemImplementation(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
    }

    public static final GCL A00() {
        return new GCL(FND.A2F, 2132031647);
    }

    public final void A01(Context context, InterfaceC30126E9m interfaceC30126E9m) throws IOException {
        C24750yX.A0I(context, interfaceC30126E9m);
        Context contextA00 = AnonymousClass039.A00(context, Activity.class);
        if (contextA00 == null) {
            interfaceC30126E9m.CZX(103);
            return;
        }
        ThreadKey threadKey = this.A00;
        C32151Ezu c32151Ezu = new C32151Ezu();
        c32151Ezu.A00 = threadKey;
        c32151Ezu.A01 = interfaceC30126E9m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC33121bL.A0H(contextA00, c32151Ezu);
    }
}
