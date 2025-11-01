package com.facebook.messaging.business.common.calltoaction.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.informationidentify.model.PIISinglePage;
import p000X.C24750yX;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CTAInformationIdentify implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(76);
    public PIISinglePage A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public CTAInformationIdentify(PIISinglePage pIISinglePage, String str, String str2, String str3, String str4, String str5) {
        this.A05 = str5;
        this.A03 = str3;
        this.A04 = str4;
        this.A02 = str2;
        this.A01 = str;
        this.A00 = pIISinglePage;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
