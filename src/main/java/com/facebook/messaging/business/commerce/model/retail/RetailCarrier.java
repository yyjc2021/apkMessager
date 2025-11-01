package com.facebook.messaging.business.commerce.model.retail;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class RetailCarrier implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(71);
    public Uri A00;
    public LogoImage A01;
    public String A02;
    public String A03;

    public RetailCarrier(Uri uri, LogoImage logoImage, String str, String str2) {
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A03 = str2;
        this.A01 = logoImage;
        this.A00 = uri;
        this.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
    }
}
