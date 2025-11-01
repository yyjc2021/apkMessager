package com.spotify.sdk.android.auth;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC47456MiQ;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18N;
import p000X.C42123Jvq;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AuthorizationRequest implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C42123Jvq(83);
    public PKCEInformation A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public Map A06;
    public boolean A07 = false;
    public String[] A08;

    public AuthorizationRequest(PKCEInformation pKCEInformation, Integer num, String str, String str2, String str3, String str4, Map map, String[] strArr) {
        this.A02 = str;
        this.A04 = AbstractC47456MiQ.A00(num);
        this.A03 = str2;
        this.A05 = str3;
        this.A08 = strArr;
        this.A06 = map;
        this.A01 = str4;
        this.A00 = pKCEInformation;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Uri A00() {
        int length;
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme("https").authority("accounts.spotify.com").appendPath("authorize").appendQueryParameter("client_id", this.A02).appendQueryParameter(C18M.A00(238), this.A04).appendQueryParameter("redirect_uri", this.A03).appendQueryParameter("show_dialog", String.valueOf(this.A07)).appendQueryParameter("utm_source", "spotify-sdk").appendQueryParameter("utm_medium", "android-sdk");
        String str = this.A01;
        builderAppendQueryParameter.appendQueryParameter("utm_campaign", TextUtils.isEmpty(str) ? "android-sdk" : str);
        String[] strArr = this.A08;
        if (strArr != null && (length = strArr.length) > 0) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int i = 0;
            do {
                sbA0k.append(strArr[i]);
                sbA0k.append(" ");
                i++;
            } while (i < length);
            builder.appendQueryParameter("scope", sbA0k.toString().trim());
        }
        String str2 = this.A05;
        if (str2 != null) {
            builder.appendQueryParameter("state", str2);
        }
        Map map = this.A06;
        if (map.size() > 0) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                builder.appendQueryParameter(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
        }
        PKCEInformation pKCEInformation = this.A00;
        if (pKCEInformation != null) {
            builder.appendQueryParameter("code_challenge", pKCEInformation.A00);
            builder.appendQueryParameter("code_challenge_method", pKCEInformation.A01);
        }
        return builder.build();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeStringArray(this.A08);
        parcel.writeByte(this.A07 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
        Bundle bundleA0G = C18N.A0G();
        Iterator itA12 = AnonymousClass001.A12(this.A06);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            bundleA0G.putString(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        parcel.writeBundle(bundleA0G);
    }
}
