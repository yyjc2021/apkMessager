package com.facebook.messaging.business.commerce.model.retail;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C24750yX;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class Receipt implements CommerceBubbleModel {
    public static final Parcelable.Creator CREATOR = HVy.A00(67);
    public int A00;
    public int A01;
    public Uri A02;
    public Uri A03;
    public LogoImage A04;
    public RetailAddress A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public Integer A08 = C0RG.A01;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public boolean A0M;

    public Receipt(Uri uri, Uri uri2, LogoImage logoImage, RetailAddress retailAddress, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, List list, List list2, int i, int i2, boolean z) {
        if (str6 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A0E = str6;
        this.A0H = str9;
        this.A0K = str12;
        this.A0I = str10;
        this.A03 = uri2;
        this.A02 = uri;
        this.A05 = retailAddress;
        this.A0L = str13;
        this.A0C = str4;
        this.A0D = str5;
        this.A07 = ImmutableList.copyOf((Collection) (list2 == null ? C17700kr.A00 : list2));
        this.A0A = str2;
        this.A0B = str3;
        this.A04 = logoImage;
        this.A0G = str8;
        this.A00 = i;
        this.A06 = ImmutableList.copyOf((Collection) (list == null ? C17700kr.A00 : list));
        this.A0J = str11;
        this.A09 = str;
        this.A0M = z;
        this.A0F = str7;
        this.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public ImmutableList Aum() {
        return this.A06;
    }

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public Integer BLW() {
        return this.A08;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public String getId() {
        return this.A0E;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0I);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeString(this.A0L);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        parcel.writeList(this.A07);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeParcelable(this.A04, i);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeList(this.A06);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A09);
        parcel.writeByte(this.A0M ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A0F);
    }
}
