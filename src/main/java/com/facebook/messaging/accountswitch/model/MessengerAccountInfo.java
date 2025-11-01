package com.facebook.messaging.accountswitch.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C4M6;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class MessengerAccountInfo implements Parcelable {
    public static final MessengerAccountType A0H = MessengerAccountType.A03;
    public static final Parcelable.Creator CREATOR = new C4M6(2);
    public int A00;
    public long A01;
    public long A02;
    public MessengerAccountType A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public MessengerAccountInfo() {
        this.A0A = null;
        this.A05 = null;
        this.A07 = null;
        this.A01 = -1L;
        this.A09 = null;
        this.A02 = 0L;
        this.A03 = A0H;
        this.A0D = false;
        this.A0E = false;
        this.A0F = false;
        this.A0G = false;
        this.A0C = false;
        this.A0B = false;
        this.A06 = null;
        this.A00 = 0;
        this.A04 = null;
        this.A08 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public MessengerAccountInfo(MessengerAccountType messengerAccountType, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A0A = str7;
        this.A05 = str2;
        this.A07 = str4;
        this.A01 = j;
        this.A09 = str6;
        this.A02 = j2;
        this.A03 = messengerAccountType;
        this.A0D = z3;
        this.A0E = z4;
        this.A0F = z5;
        this.A0G = z6;
        this.A0C = z2;
        this.A0B = z;
        this.A06 = str3;
        this.A00 = i;
        this.A04 = str;
        this.A08 = str5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final String A00() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uid", this.A0A);
        jSONObject.put("name", this.A05);
        jSONObject.put("profile_username", this.A07);
        jSONObject.put("last_logout_timestamp", this.A01);
        jSONObject.put("unseen_count_access_token", this.A09);
        jSONObject.put("last_unseen_timestamp", this.A02);
        jSONObject.put("messenger_account_type", this.A03.name());
        jSONObject.put("is_page_account", this.A0D);
        jSONObject.put("is_soap_account", this.A0E);
        jSONObject.put("is_spectra_account", this.A0F);
        jSONObject.put("is_spectra_guardian", this.A0G);
        jSONObject.put("is_instagram_account", this.A0C);
        jSONObject.put("is_cloud_nonce_account", this.A0B);
        jSONObject.put("profile_picture_override", this.A06);
        jSONObject.put("page_badge_count", this.A00);
        jSONObject.put("access_token", this.A04);
        jSONObject.put("session_cookies", this.A08);
        String string = jSONObject.toString();
        C24750yX.A0C(string);
        return string;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) obj;
                if (!C24750yX.areEqual(this.A0A, messengerAccountInfo.A0A) || !C24750yX.areEqual(this.A05, messengerAccountInfo.A05) || !C24750yX.areEqual(this.A07, messengerAccountInfo.A07) || !C24750yX.areEqual(this.A09, messengerAccountInfo.A09) || this.A01 != messengerAccountInfo.A01 || this.A02 != messengerAccountInfo.A02 || this.A03 != messengerAccountInfo.A03 || this.A0D != messengerAccountInfo.A0D || this.A0E != messengerAccountInfo.A0E || this.A0F != messengerAccountInfo.A0F || this.A0G != messengerAccountInfo.A0G || this.A0C != messengerAccountInfo.A0C || this.A0B != messengerAccountInfo.A0B || !C24750yX.areEqual(this.A06, messengerAccountInfo.A06) || this.A00 != messengerAccountInfo.A00 || !C24750yX.areEqual(this.A04, messengerAccountInfo.A04) || !C24750yX.areEqual(this.A08, messengerAccountInfo.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A09);
        parcel.writeLong(this.A02);
        C18N.A1D(parcel, this.A03);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeString(this.A08);
    }
}
