package com.facebook.messaging.business.customerfeedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;
import p000X.EnumC25964CLk;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CustomerFeedbackPageData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(81);
    public CustomerFeedbackFollowUpData A00;
    public CustomerFeedbackIndicatorData A01;
    public EnumC25964CLk A02;
    public String A03;
    public String A04;

    @NeverInline
    public CustomerFeedbackPageData(CustomerFeedbackFollowUpData customerFeedbackFollowUpData, CustomerFeedbackIndicatorData customerFeedbackIndicatorData, EnumC25964CLk enumC25964CLk, String str, String str2) {
        this.A03 = str;
        this.A02 = enumC25964CLk;
        this.A04 = str2;
        this.A01 = customerFeedbackIndicatorData;
        this.A00 = customerFeedbackFollowUpData;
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
        parcel.writeSerializable(this.A02);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
    }
}
