package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.LGJ;

/* loaded from: classes9.dex */
public final class zzdj extends IStatusCallback.Stub {
    public final /* synthetic */ AnonymousClass415 A00;

    public zzdj(AnonymousClass415 anonymousClass415) {
        this.A00 = anonymousClass415;
        C0DX.A09(-2004942308, C0DX.A03(609536422));
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void CQP(Status status) {
        int iA03 = C0DX.A03(-229838678);
        LGJ.A00(status, this.A00, null);
        C0DX.A09(1900347572, iA03);
    }
}
