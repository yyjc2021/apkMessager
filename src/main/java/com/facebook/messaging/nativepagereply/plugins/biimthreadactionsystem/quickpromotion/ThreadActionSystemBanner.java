package com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.quickpromotion;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.InterfaceC165037nE;

/* loaded from: classes9.dex */
public final class ThreadActionSystemBanner {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ThreadKey A04;
    public final InterfaceC165037nE A05;

    public ThreadActionSystemBanner(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        C24750yX.A0G(interfaceC165037nE, 3);
        this.A00 = context;
        this.A04 = threadKey;
        this.A05 = interfaceC165037nE;
        this.A01 = fbUserSession;
        this.A03 = C273318u.A00(68085);
        this.A02 = C273318u.A00(68084);
    }
}
