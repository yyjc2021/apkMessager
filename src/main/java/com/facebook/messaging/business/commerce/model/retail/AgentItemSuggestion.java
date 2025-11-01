package com.facebook.messaging.business.commerce.model.retail;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes8.dex */
public final class AgentItemSuggestion implements CommerceBubbleModel {
    public static final Parcelable.Creator CREATOR = HVy.A00(65);
    public Uri A00;
    public PlatformGenericAttachmentItem A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public ImmutableList Aum() {
        return AbstractC93734aB.A0y(this.A01);
    }

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public Integer BLW() {
        return this.A02;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel
    public String getId() {
        return this.A01.A0A;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
        parcel.writeString(this.A03);
    }
}
