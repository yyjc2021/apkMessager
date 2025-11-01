package com.facebook.payments.form.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.model.FormFieldProperty;
import p000X.C48759NRt;
import p000X.C51T;
import p000X.ML6;
import p000X.ML7;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FormFieldAttributes implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(8);
    public int A00;
    public ML6 A01;
    public ML7 A02;
    public FormFieldProperty A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    public FormFieldAttributes(ML6 ml6, ML7 ml7, FormFieldProperty formFieldProperty, String str, String str2, String str3, String str4, String str5, int i) {
        this.A01 = ml6;
        this.A05 = str2;
        this.A03 = formFieldProperty;
        this.A02 = ml7;
        this.A00 = i;
        this.A08 = str5;
        this.A04 = str;
        this.A07 = str4;
        this.A06 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public FormFieldAttributes A00(String str) {
        ML6 ml6 = this.A01;
        String str2 = this.A05;
        FormFieldProperty formFieldProperty = this.A03;
        return new FormFieldAttributes(ml6, this.A02, formFieldProperty, this.A04, str2, str, this.A07, this.A08, this.A00);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.A01);
        parcel.writeString(this.A05);
        C51T.A0F(parcel, this.A03);
        C51T.A0F(parcel, this.A02);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A08);
        parcel.writeString(this.A04);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
    }
}
