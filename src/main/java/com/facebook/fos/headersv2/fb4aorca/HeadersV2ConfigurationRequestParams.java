package com.facebook.fos.headersv2.fb4aorca;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.AbstractC44810L6p;
import p000X.AbstractC57752iI;

/* loaded from: classes9.dex */
public final class HeadersV2ConfigurationRequestParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(88);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;

    @Override // android.os.Parcelable
    public int describeContents() {
        return hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HeadersV2ConfigurationRequestParams)) {
            return false;
        }
        HeadersV2ConfigurationRequestParams headersV2ConfigurationRequestParams = (HeadersV2ConfigurationRequestParams) obj;
        return this.A03.equals(headersV2ConfigurationRequestParams.A03) && AbstractC57752iI.A00(this.A02, headersV2ConfigurationRequestParams.A02) && this.A07.equals(headersV2ConfigurationRequestParams.A07) && this.A04.equals(headersV2ConfigurationRequestParams.A04) && this.A08.equals(headersV2ConfigurationRequestParams.A08) && this.A00 == headersV2ConfigurationRequestParams.A00 && AbstractC57752iI.A00(this.A05, headersV2ConfigurationRequestParams.A05) && this.A09 == headersV2ConfigurationRequestParams.A09 && this.A0A == headersV2ConfigurationRequestParams.A0A && AbstractC57752iI.A00(this.A01, headersV2ConfigurationRequestParams.A01) && this.A06 == headersV2ConfigurationRequestParams.A06;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, this.A02, this.A07, this.A04, this.A08, Integer.valueOf(this.A00), this.A05, Boolean.valueOf(this.A09), Boolean.valueOf(this.A0A), this.A01, this.A06});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A07);
        parcel.writeString(this.A04);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A06);
    }
}
