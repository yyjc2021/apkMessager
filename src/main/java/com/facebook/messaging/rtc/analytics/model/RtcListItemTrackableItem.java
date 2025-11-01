package com.facebook.messaging.rtc.analytics.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import p000X.C0CV;
import p000X.C24750yX;
import p000X.C51T;
import p000X.EGL;
import p000X.FKU;
import p000X.InterfaceC88884Cl;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class RtcListItemTrackableItem implements Parcelable, InterfaceC88884Cl {
    public static final Parcelable.Creator CREATOR = EGL.A00(51);
    public int A00;
    public int A01;
    public FKU A02;
    public String A03;
    public String A04;
    public String A05 = null;

    public RtcListItemTrackableItem(FKU fku, String str, String str2, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = fku;
        this.A03 = str2;
        this.A04 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC88884Cl
    public long Auf() {
        return C0CV.A01(Integer.valueOf(this.A04.hashCode()), Integer.valueOf(this.A00), this.A03);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper((Class) getClass());
        stringHelper.omitNullValues = true;
        stringHelper.add("id", this.A04);
        stringHelper.add("section", this.A03);
        stringHelper.add("posInSection", this.A00);
        stringHelper.add("actionType", this.A02.toString());
        stringHelper.add("requestId", this.A05);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        C51T.A0F(parcel, this.A02);
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
    }
}
