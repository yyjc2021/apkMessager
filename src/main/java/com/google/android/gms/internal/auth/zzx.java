package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.M8D;

/* loaded from: classes9.dex */
public final class zzx extends IStatusCallback.Stub {
    public final /* synthetic */ AnonymousClass415 A00;

    public zzx(AnonymousClass415 anonymousClass415) {
        this.A00 = anonymousClass415;
        C0DX.A09(620593635, C0DX.A03(-1029619808));
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void CQP(Status status) {
        int iA03 = C0DX.A03(-825792969);
        M8D.A02(status, this.A00, null);
        C0DX.A09(-1050853202, iA03);
    }
}
