package com.facebook.messaging.business.commerce.model.retail;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import p000X.AnonymousClass001;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C24750yX;
import p000X.HVy;
import p000X.JDR;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ShipmentTrackingEvent implements CommerceBubbleModel {
    public static final Parcelable.Creator CREATOR = HVy.A00(73);
    public long A00;
    public RetailAddress A01;
    public Shipment A02;
    public Integer A03;
    public String A04;
    public String A05;
    public String A06;

    public ShipmentTrackingEvent(RetailAddress retailAddress, Shipment shipment, Integer num, String str, String str2, String str3, long j) {
        this.A03 = num;
        if (str3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A06 = str3;
        this.A04 = str;
        this.A00 = j;
        this.A05 = str2;
        this.A01 = retailAddress;
        this.A02 = shipment;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public ImmutableList Aum() {
        Collection collection;
        Shipment shipment = this.A02;
        if (shipment == null || (collection = shipment.A08) == null) {
            collection = C17700kr.A00;
        }
        return C18N.A0d(collection);
    }

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public Integer BLW() {
        return this.A03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public String getId() {
        return this.A06;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(JDR.A00(this.A03));
        parcel.writeString(this.A06);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A02, i);
    }
}
