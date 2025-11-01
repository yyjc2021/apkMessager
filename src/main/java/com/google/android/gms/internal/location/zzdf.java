package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationSettingsResult;
import p000X.C0DX;
import p000X.OVI;

/* loaded from: classes9.dex */
public final class zzdf extends zzaa {
    public final /* synthetic */ OVI A00;

    public zzdf(OVI ovi) {
        this.A00 = ovi;
        C0DX.A09(1345410699, C0DX.A03(-430659132));
    }

    @Override // com.google.android.gms.internal.location.zzab
    public final void DNp(LocationSettingsResult locationSettingsResult) {
        int iA03 = C0DX.A03(-1426833481);
        ((BasePendingResult) this.A00).A09(locationSettingsResult);
        C0DX.A09(-804501554, iA03);
    }
}
