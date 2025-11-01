package com.facebook.messaging.business.common.calltoaction.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPageData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPrivacy;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;
import p000X.CJK;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class CTACustomerFeedback implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(75);
    public int A00;
    public int A01;
    public CJK A02;
    public CustomerFeedbackPageData A03;
    public CustomerFeedbackPrivacy A04;
    public String A05;
    public String A06;

    @NeverInline
    public CTACustomerFeedback(CJK cjk, CustomerFeedbackPageData customerFeedbackPageData, CustomerFeedbackPrivacy customerFeedbackPrivacy, String str, String str2, int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        this.A06 = str2;
        this.A05 = str;
        this.A02 = cjk;
        this.A03 = customerFeedbackPageData;
        this.A04 = customerFeedbackPrivacy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeSerializable(this.A02);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A04, i);
    }
}
