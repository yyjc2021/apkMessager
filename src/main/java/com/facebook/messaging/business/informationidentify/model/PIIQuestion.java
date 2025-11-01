package com.facebook.messaging.business.informationidentify.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.HVy;
import p000X.JDU;
import p000X.TI3;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PIIQuestion implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(86);
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public PIIQuestion(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6) {
        String str7;
        if (str != null) {
            this.A02 = str;
            this.A01 = num2;
            if (str6 != null) {
                this.A07 = str6;
                this.A05 = str4;
                this.A06 = str5;
                this.A03 = str2;
                this.A00 = num;
                this.A04 = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return;
            }
            str7 = "piIQuestionTitle";
        } else {
            str7 = "piIQuestionId";
        }
        C24750yX.A0O(str7);
        throw C0RU.createAndThrow();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        Integer num = this.A01;
        parcel.writeString(num != null ? JDU.A00(num) : null);
        parcel.writeString(this.A07);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A03);
        Integer num2 = this.A00;
        parcel.writeString(num2 != null ? TI3.A01(num2) : null);
        parcel.writeString(this.A04);
    }
}
