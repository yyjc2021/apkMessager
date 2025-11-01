package com.facebook.messaging.tray.plugins.loader.montage;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C36171hI;
import p000X.C36251hR;
import p000X.C36301hX;
import p000X.C4KW;

/* loaded from: classes2.dex */
public final class TrayMontageLoaderImpl {
    public C36171hI A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C36251hR A06;
    public final C36301hX A07;
    public final Context A08;

    public TrayMontageLoaderImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A08 = context;
        this.A01 = fbUserSession;
        this.A03 = C273318u.A01(context, 65661);
        new C271918d(68271).get();
        this.A07 = new C36301hX(context, fbUserSession, (C4KW) this.A03.A00.get());
        this.A05 = C273518x.A00(68038);
        this.A06 = (C36251hR) C272118f.A01(98436);
        this.A02 = C273518x.A00(68262);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 68268);
        C36171hI c36171hI = C36171hI.A03;
        C24750yX.A0C(c36171hI);
        this.A00 = c36171hI;
    }
}
