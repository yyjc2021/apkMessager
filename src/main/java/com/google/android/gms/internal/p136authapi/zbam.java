package com.google.android.gms.internal.p136authapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.LGJ;

/* loaded from: classes9.dex */
public final class zbam extends IStatusCallback.Stub {
    public final /* synthetic */ AnonymousClass415 A00;

    public zbam(AnonymousClass415 anonymousClass415) {
        this.A00 = anonymousClass415;
        C0DX.A09(846240713, C0DX.A03(-293508753));
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void CQP(Status status) {
        int iA03 = C0DX.A03(-278491405);
        LGJ.A00(status, this.A00, null);
        C0DX.A09(-689671785, iA03);
    }
}
