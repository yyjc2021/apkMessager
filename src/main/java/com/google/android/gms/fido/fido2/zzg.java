package com.google.android.gms.fido.fido2;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.fido.zzq;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.LGJ;

/* loaded from: classes9.dex */
public final class zzg extends zzq {
    public final /* synthetic */ AnonymousClass415 A00;

    public zzg(AnonymousClass415 anonymousClass415) {
        this.A00 = anonymousClass415;
        C0DX.A09(1210502956, C0DX.A03(-1992138113));
    }

    @Override // com.google.android.gms.internal.fido.zzr
    public final void DNr(PendingIntent pendingIntent, Status status) {
        int iA03 = C0DX.A03(1595407424);
        LGJ.A00(status, this.A00, pendingIntent);
        C0DX.A09(1072884253, iA03);
    }
}
