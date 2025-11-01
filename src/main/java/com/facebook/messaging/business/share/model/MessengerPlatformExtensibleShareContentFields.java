package com.facebook.messaging.business.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Preconditions;
import p000X.GEX;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MessengerPlatformExtensibleShareContentFields implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(96);
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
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

    public MessengerPlatformExtensibleShareContentFields(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
        Preconditions.checkNotNull(num2);
        Preconditions.checkNotNull(num);
        this.A0F = str14;
        this.A0I = str17;
        this.A01 = num2;
        this.A0G = str15;
        this.A08 = str7;
        this.A09 = str8;
        this.A04 = str3;
        this.A05 = str4;
        this.A0H = str16;
        this.A0D = str12;
        this.A00 = num;
        this.A07 = str5;
        this.A0E = str13;
        this.A02 = str;
        this.A0C = str11;
        this.A06 = str6;
        this.A03 = str2;
        this.A0B = str10;
        this.A0A = str9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String str;
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0I);
        switch (this.A01.intValue()) {
            case 1:
                str = "SOURCE_JS_SDK_SHARE";
                break;
            case 2:
                str = "SOURCE_MENU_SHARE";
                break;
            case 3:
                str = "SOURCE_CTA_EXTENSIBLE_SHARE";
                break;
            case 4:
                str = "SOURCE_M_SUGGESTION_SHARE";
                break;
            case 5:
                str = "SOURCE_ANDROID_NATIVE_SHARE";
                break;
            default:
                str = "SOURCE_ANDROID_SDK_SHARE";
                break;
        }
        parcel.writeString(str);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0D);
        parcel.writeString(GEX.A01(this.A00));
        parcel.writeString(this.A07);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A02);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A06);
        parcel.writeString(this.A03);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0A);
    }
}
