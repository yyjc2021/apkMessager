package com.google.android.gms.internal.auth;

import android.os.IInterface;
import p000X.AnonymousClass415;
import p000X.C0DX;

/* loaded from: classes9.dex */
public final class zzw extends zzb implements IInterface {
    public final /* synthetic */ AnonymousClass415 A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zzw(AnonymousClass415 anonymousClass415) {
        this();
        this.A00 = anonymousClass415;
        C0DX.A09(-1444006053, C0DX.A03(-1439384874));
    }

    public zzw() {
        int iA03 = C0DX.A03(-150187155);
        attachInterface(this, "com.google.android.gms.auth.account.data.IGetTokenWithDetailsCallback");
        C0DX.A09(-354348591, iA03);
        C0DX.A09(-1567164938, C0DX.A03(-1807062317));
    }
}
