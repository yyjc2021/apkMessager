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
public final class Shipment implements CommerceBubbleModel {
    public static final Parcelable.Creator CREATOR = HVy.A00(72);
    public long A00;
    public long A01;
    public long A02;
    public Uri A03;
    public LogoImage A04;
    public RetailAddress A05;
    public RetailAddress A06;
    public RetailCarrier A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public Integer A0A = C0RG.A0N;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;

    public Shipment(Uri uri, LogoImage logoImage, RetailAddress retailAddress, RetailAddress retailAddress2, RetailCarrier retailCarrier, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, long j, long j2, long j3) {
        if (str4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0E = str4;
        this.A0F = str5;
        if (str7 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0H = str7;
        if (retailCarrier == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A07 = retailCarrier;
        this.A03 = uri;
        this.A02 = j3;
        this.A0D = str3;
        this.A06 = retailAddress2;
        this.A05 = retailAddress;
        this.A01 = j2;
        this.A0C = str2;
        this.A00 = j;
        this.A0B = str;
        if (str6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0G = str6;
        this.A04 = logoImage;
        this.A08 = ImmutableList.copyOf((Collection) (list == null ? C17700kr.A00 : list));
        this.A09 = ImmutableList.copyOf((Collection) (list2 == null ? C17700kr.A00 : list2));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public ImmutableList Aum() {
        return this.A08;
    }

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public Integer BLW() {
        return this.A0A;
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
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0H);
        parcel.writeParcelable(this.A07, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A0D);
        parcel.writeParcelable(this.A06, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A0C);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0G);
        parcel.writeParcelable(this.A04, i);
        parcel.writeList(this.A08);
        parcel.writeList(this.A09);
    }
}
