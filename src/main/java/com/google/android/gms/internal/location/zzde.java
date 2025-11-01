package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationSettingsResult;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.LGJ;
import p000X.M8H;

/* loaded from: classes9.dex */
public final class zzde extends zzaa {
    public final /* synthetic */ AnonymousClass415 A00;

    public zzde(AnonymousClass415 anonymousClass415) {
        this.A00 = anonymousClass415;
        C0DX.A09(-1445869585, C0DX.A03(-1001603576));
    }

    @Override // com.google.android.gms.internal.location.zzab
    public final void DNp(LocationSettingsResult locationSettingsResult) {
        int iA03 = C0DX.A03(-578372759);
        Status status = locationSettingsResult.A00;
        M8H m8h = new M8H();
        m8h.A00 = locationSettingsResult;
        LGJ.A00(status, this.A00, m8h);
        C0DX.A09(-983948513, iA03);
    }
}
