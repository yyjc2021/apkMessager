package com.facebook.messaging.msys.thread.plugins.platypustoggle.platypustogglemenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165637oT;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C41201r9;
import p000X.FND;
import p000X.GCC;
import p000X.GCL;
import p000X.HPU;

/* loaded from: classes11.dex */
public final class PlatypusToggleMenuItem {
    public final Context A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final HPU A03;
    public final FbUserSession A04;

    public PlatypusToggleMenuItem(Context context, FbUserSession fbUserSession, ThreadKey threadKey, HPU hpu) {
        AbstractC165637oT.A11(1, fbUserSession, context, hpu);
        this.A04 = fbUserSession;
        this.A00 = context;
        this.A02 = threadKey;
        this.A03 = hpu;
        this.A01 = C273518x.A00(100596);
    }

    public final GCL A00() {
        return new GCL(FND.A29, ((C41201r9) C273418w.A0D(((GCC) C273418w.A0D(this.A01)).A00)).A07(this.A02) ? 2132030585 : 2132030587);
    }
}
