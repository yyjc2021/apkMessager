package com.facebook.oxygen.preloads.integration.install.layout;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC065506r;
import p000X.AbstractC26659ChT;
import p000X.C06q;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.L8J;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class LayoutFeatures extends C0JW implements Parcelable {
    public static final LayoutFeatures A04;
    public static final Parcelable.Creator CREATOR = new L8J(25);
    public OpenAppConfig A00;
    public Integer A01;
    public String A02;
    public boolean A03;

    static {
        Integer num = AbstractC26659ChT.A00;
        C06q c06q = C06q.A08;
        long jA02 = AbstractC065506r.A02(c06q, 1);
        long jA022 = AbstractC065506r.A02(c06q, 1);
        OpenAppConfig openAppConfig = new OpenAppConfig();
        openAppConfig.A01 = jA02;
        openAppConfig.A02 = jA022;
        openAppConfig.A00 = 15;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(num, 1);
        LayoutFeatures layoutFeatures = new LayoutFeatures();
        layoutFeatures.A01 = num;
        layoutFeatures.A02 = null;
        layoutFeatures.A03 = false;
        layoutFeatures.A00 = openAppConfig;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = layoutFeatures;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(1 - this.A01.intValue() != 0 ? "SHOW_ALWAYS" : "SHOW_NO_WIFI");
        parcel.writeString(this.A02);
        parcel.writeInt(this.A03 ? 1 : 0);
        this.A00.writeToParcel(parcel, i);
    }
}
