package com.facebook.messaging.phoneconfirmation.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.protocol.InstagramUserInfo;
import p000X.AbstractC44809L6o;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class RequestConfirmationCodeParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(2);
    public int A00;
    public InstagramUserInfo A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public static RequestConfirmationCodeParams A00(String str, String str2, String str3, String str4) {
        RequestConfirmationCodeParams requestConfirmationCodeParams = new RequestConfirmationCodeParams();
        requestConfirmationCodeParams.A04 = str;
        requestConfirmationCodeParams.A05 = str2;
        requestConfirmationCodeParams.A03 = str3;
        requestConfirmationCodeParams.A02 = str4;
        requestConfirmationCodeParams.A07 = "";
        requestConfirmationCodeParams.A06 = null;
        requestConfirmationCodeParams.A01 = null;
        requestConfirmationCodeParams.A00 = 1;
        requestConfirmationCodeParams.A0B = true;
        requestConfirmationCodeParams.A08 = false;
        requestConfirmationCodeParams.A0A = false;
        requestConfirmationCodeParams.A09 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return requestConfirmationCodeParams;
    }

    public static RequestConfirmationCodeParams A01(String str, String str2, String str3, String str4, String str5, int i) {
        String str6 = (AbstractC44809L6o.A00(465).equals(str4) || AbstractC44809L6o.A00(134).equals(str4) || AbstractC44809L6o.A00(135).equals(str4)) ? "messenger_android_promotion" : "messenger_android_nux";
        RequestConfirmationCodeParams requestConfirmationCodeParams = new RequestConfirmationCodeParams();
        requestConfirmationCodeParams.A04 = str;
        requestConfirmationCodeParams.A05 = "";
        requestConfirmationCodeParams.A03 = str2;
        requestConfirmationCodeParams.A02 = str3;
        requestConfirmationCodeParams.A07 = str6;
        requestConfirmationCodeParams.A06 = str5;
        requestConfirmationCodeParams.A01 = null;
        requestConfirmationCodeParams.A00 = i;
        requestConfirmationCodeParams.A0B = false;
        requestConfirmationCodeParams.A08 = true;
        requestConfirmationCodeParams.A0A = false;
        requestConfirmationCodeParams.A09 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return requestConfirmationCodeParams;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
    }
}
