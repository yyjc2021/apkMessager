package com.facebook.xapp.messaging.browser.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import p000X.C36455HTq;
import p000X.EnumC93794aH;
import p000X.GJM;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessengerInAppBrowserLaunchParam implements Parcelable {
    public static final MessengerInAppBrowserLaunchParam A0H;
    public static final MessengerWebViewParams A0I;
    public static final Parcelable.Creator CREATOR;
    public Bundle A00;
    public IabCommonTrait A01;
    public ZonePolicy A02;
    public EnumC93794aH A03;
    public MessengerWebViewParams A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    static {
        MessengerWebViewParams messengerWebViewParams = new MessengerWebViewParams(null, null, 1.0d, false, false, false, false, false, false, false);
        A0I = messengerWebViewParams;
        A0H = new MessengerInAppBrowserLaunchParam(ZonePolicy.A0B, EnumC93794aH.A1V, messengerWebViewParams, null, null, null, null, null, null, false, false);
        CREATOR = new C36455HTq(33);
    }

    public MessengerInAppBrowserLaunchParam(GJM gjm) {
        MessengerWebViewParams messengerWebViewParams = gjm.A04;
        this.A04 = messengerWebViewParams == null ? A0I : messengerWebViewParams;
        this.A0E = gjm.A0E;
        EnumC93794aH enumC93794aH = gjm.A03;
        Preconditions.checkNotNull(enumC93794aH, "source type must not be null");
        this.A03 = enumC93794aH;
        this.A0B = gjm.A0B;
        this.A0D = gjm.A0D;
        this.A0C = gjm.A0C;
        this.A06 = gjm.A06;
        this.A05 = gjm.A05;
        this.A00 = gjm.A00;
        this.A07 = gjm.A07;
        this.A0A = gjm.A0A;
        this.A08 = gjm.A08;
        this.A09 = gjm.A09;
        this.A0F = gjm.A0F;
        this.A0G = gjm.A0G;
        this.A02 = gjm.A02;
        this.A01 = gjm.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MessengerInAppBrowserLaunchParam)) {
            return false;
        }
        MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam = (MessengerInAppBrowserLaunchParam) obj;
        if (!this.A04.equals(messengerInAppBrowserLaunchParam.A04)) {
            return false;
        }
        String str = this.A0B;
        if (str == null) {
            str = "";
        }
        String str2 = messengerInAppBrowserLaunchParam.A0B;
        if (str2 == null) {
            str2 = "";
        }
        if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.A0D;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = messengerInAppBrowserLaunchParam.A0D;
        if (str4 == null) {
            str4 = "";
        }
        if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.A0C;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = messengerInAppBrowserLaunchParam.A0C;
        if (str6 == null) {
            str6 = "";
        }
        if (!str5.equals(str6) || this.A0E != messengerInAppBrowserLaunchParam.A0E || !this.A03.equals(messengerInAppBrowserLaunchParam.A03)) {
            return false;
        }
        String str7 = this.A07;
        if (str7 == null) {
            str7 = "";
        }
        String str8 = messengerInAppBrowserLaunchParam.A07;
        if (str8 == null) {
            str8 = "";
        }
        if (!str7.equals(str8)) {
            return false;
        }
        String str9 = this.A0A;
        if (str9 == null) {
            str9 = "";
        }
        String str10 = messengerInAppBrowserLaunchParam.A0A;
        if (str10 == null) {
            str10 = "";
        }
        if (!str9.equals(str10)) {
            return false;
        }
        String str11 = this.A08;
        if (str11 == null) {
            str11 = "";
        }
        String str12 = messengerInAppBrowserLaunchParam.A08;
        if (str12 == null) {
            str12 = "";
        }
        if (!str11.equals(str12)) {
            return false;
        }
        String str13 = this.A09;
        if (str13 == null) {
            str13 = "";
        }
        String str14 = messengerInAppBrowserLaunchParam.A09;
        if (str14 == null) {
            str14 = "";
        }
        if (!str13.equals(str14)) {
            return false;
        }
        String str15 = this.A06;
        if (str15 == null) {
            str15 = "";
        }
        String str16 = messengerInAppBrowserLaunchParam.A06;
        if (str16 == null) {
            str16 = "";
        }
        if (!str15.equals(str16) || this.A0F != messengerInAppBrowserLaunchParam.A0F || this.A0G != messengerInAppBrowserLaunchParam.A0G) {
            return false;
        }
        ZonePolicy zonePolicy = this.A02;
        ZonePolicy zonePolicy2 = messengerInAppBrowserLaunchParam.A02;
        if (zonePolicy == null) {
            if (zonePolicy2 != null) {
                return false;
            }
        } else if (zonePolicy2 == null || !zonePolicy.purposePolicy.equals(zonePolicy2.purposePolicy)) {
            return false;
        }
        return Objects.equal(this.A01, messengerInAppBrowserLaunchParam.A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A04, Boolean.valueOf(this.A0E), this.A03, this.A0B, this.A0D, this.A0C, this.A06, this.A05, this.A07, this.A0A, this.A08, this.A09, this.A00, Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0G), this.A02, this.A01});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A04, i);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeString(this.A03.toString());
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeBundle(this.A00);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A01, i);
    }

    public MessengerInAppBrowserLaunchParam(ZonePolicy zonePolicy, EnumC93794aH enumC93794aH, MessengerWebViewParams messengerWebViewParams, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2) {
        this.A04 = messengerWebViewParams == null ? A0I : messengerWebViewParams;
        this.A0E = z;
        this.A03 = enumC93794aH;
        this.A0B = str4;
        this.A0D = str6;
        this.A0C = str5;
        this.A06 = str;
        this.A05 = null;
        this.A00 = null;
        this.A07 = str2;
        this.A0A = str3;
        this.A08 = null;
        this.A09 = null;
        this.A0F = z2;
        this.A0G = false;
        this.A02 = zonePolicy;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
