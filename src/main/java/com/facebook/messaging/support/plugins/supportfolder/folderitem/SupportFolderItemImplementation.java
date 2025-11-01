package com.facebook.messaging.support.plugins.supportfolder.folderitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C18O;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C31389Elo;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.CKX;
import p000X.ED8;
import p000X.EDM;
import p000X.FY8;
import p000X.HNK;

/* loaded from: classes7.dex */
public final class SupportFolderItemImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final CKX A03;
    public final HNK A04;
    public final AtomicBoolean A05;
    public final AtomicReference A06;

    public SupportFolderItemImplementation(Context context, FbUserSession fbUserSession, CKX ckx, HNK hnk) {
        AbstractC22363AkO.A1U(context, fbUserSession, hnk, ckx);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = hnk;
        this.A03 = ckx;
        this.A02 = C273318u.A01(context, 98794);
        this.A05 = AbstractC93744aC.A10();
        this.A06 = new AtomicReference();
    }

    public final void A00() {
        FY8 fy8 = (FY8) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A01;
        EDM edmA00 = EDM.A00(this, 77);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31389Elo.class, null, "SupportFolderVisibilityQuery", null, "fbandroid", null, 1071000519, 0, 1410623790L, 1410623790L, false, true));
        C273418w.A0G(fy8.A01);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
        C24750yX.A0F(settableFutureA0T);
        C1E6.A0E(new ED8(edmA00, edmA00, 63), settableFutureA0T, C273418w.A0E(fy8.A02));
        this.A06.set(settableFutureA0T);
    }
}
