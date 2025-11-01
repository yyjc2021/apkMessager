package com.google.android.gms.internal.location;

import android.os.Parcel;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import p000X.AbstractC44810L6p;
import p000X.C0DX;
import p000X.NNv;

/* loaded from: classes9.dex */
public final class zzu extends zza implements zzv {
    @Override // com.google.android.gms.internal.location.zzv
    public final void DNH(zzab zzabVar, LocationSettingsRequest locationSettingsRequest) {
        int iA03 = C0DX.A03(2054928852);
        Parcel parcelA00 = A00();
        NNv.A02(parcelA00, locationSettingsRequest);
        AbstractC44810L6p.A18(zzabVar, parcelA00);
        parcelA00.writeString(null);
        A01(parcelA00, 63);
        C0DX.A09(129993358, iA03);
    }

    @Override // com.google.android.gms.internal.location.zzv
    public final void DOu(IStatusCallback iStatusCallback, zzee zzeeVar, LocationRequest locationRequest) {
        int iA03 = C0DX.A03(-1218087991);
        Parcel parcelA00 = A00();
        NNv.A02(parcelA00, zzeeVar);
        NNv.A02(parcelA00, locationRequest);
        AbstractC44810L6p.A18(iStatusCallback, parcelA00);
        A01(parcelA00, 88);
        C0DX.A09(2122610554, iA03);
    }
}
