package com.facebook.quicksilver.common.sharing;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C44839L7x;

/* loaded from: classes9.dex */
public final class GameScreenshotShareExtras extends GameShareExtras {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(32);
    public Integer A00;
    public String A01;

    @Override // com.facebook.quicksilver.common.sharing.GameShareExtras
    public Integer A00() {
        return this.A00;
    }

    @Override // com.facebook.quicksilver.common.sharing.GameShareExtras
    public void A01(Parcel parcel) {
        this.A01 = parcel.readString();
    }

    @Override // com.facebook.quicksilver.common.sharing.GameShareExtras
    public void A02(Parcel parcel) {
        parcel.writeString(this.A01);
    }
}
