package com.facebook.messaging.montage.model.art;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC19000nL;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C51T;
import p000X.C8I3;
import p000X.EnumC32505FMz;

/* loaded from: classes9.dex */
public abstract class BaseItem implements Comparable, Parcelable {
    public Uri A00;
    public Uri A01;
    public Uri A02;
    public EnumC32505FMz A03;
    public C8I3 A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public BaseItem(Parcel parcel) {
        this.A04 = C8I3.UNKNOWN;
        this.A09 = parcel.readString();
        this.A03 = (EnumC32505FMz) parcel.readSerializable();
        this.A02 = (Uri) AbstractC93744aC.A0d(parcel, Uri.class);
        this.A01 = (Uri) AbstractC93744aC.A0d(parcel, Uri.class);
        this.A05 = parcel.readString();
        this.A06 = parcel.readString();
        this.A04 = (C8I3) C51T.A06(parcel, C8I3.class);
        this.A08 = parcel.readString();
        this.A07 = parcel.readString();
    }

    public long A01() {
        try {
            return Long.parseLong(this.A09);
        } catch (NumberFormatException e) {
            AbstractC19000nL.A04("EffectItem", "Failed to parse effect unique ID as long", e);
            return -1L;
        }
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        String str;
        BaseItem baseItem = (BaseItem) obj;
        if (baseItem == null || (str = this.A09) == null) {
            throw AnonymousClass001.A0R("Effect item cannot be null");
        }
        return str.compareTo(baseItem.A09);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A09);
        parcel.writeSerializable(this.A03);
        parcel.writeValue(this.A02);
        parcel.writeValue(this.A01);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        C51T.A0F(parcel, this.A04);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
    }

    public BaseItem() {
        this.A04 = C8I3.UNKNOWN;
    }
}
