package com.facebook.messaging.storagemanagement.upsells.plugins.upsellbanner.impl;

import android.content.Context;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C61812rB;
import p000X.C63542uE;
import p000X.InterfaceC88964Cw;

/* loaded from: classes2.dex */
public final class StorageManagementUpsellBanner {
    public final Context A00;
    public final Observer A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final InterfaceC88964Cw A06;
    public final C0K4 A07;
    public final C0K4 A08;

    public StorageManagementUpsellBanner(Context context, FbUserSession fbUserSession, InterfaceC88964Cw interfaceC88964Cw) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC88964Cw, 2);
        this.A00 = context;
        this.A06 = interfaceC88964Cw;
        this.A02 = fbUserSession;
        this.A08 = AnonymousClass016.A01(new C61812rB(this, 29));
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68189);
        this.A04 = C273518x.A00(3);
        this.A05 = C273518x.A00(82307);
        this.A01 = new C63542uE(this, 3);
        this.A07 = AnonymousClass016.A00(C0RG.A0C, new C61812rB(this, 28));
    }
}
