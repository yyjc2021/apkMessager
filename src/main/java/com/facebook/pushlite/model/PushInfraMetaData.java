package com.facebook.pushlite.model;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.google.firebase.messaging.RemoteMessage;
import kotlinx.serialization.Serializable;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C186178pZ;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C5I3;
import p000X.C5I4;
import p000X.C5IA;
import p000X.C5ID;

@Serializable
/* loaded from: classes4.dex */
public final class PushInfraMetaData extends C0JW implements Parcelable {
    public final Long A00;
    public final Long A01;
    public final Long A02;
    public final Long A03;
    public final Long A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C186178pZ(78);
    public static final C5I4 A0G = C5IA.A00(C5I3.A00, C5I4.A03);

    public final class Companion {
        public static final PushInfraMetaData A00(String str) {
            if (str != null) {
                try {
                    return (PushInfraMetaData) PushInfraMetaData.A0G.A00(str, C5ID.A00);
                } catch (Exception e) {
                    C18960nH.A0H("PushInfraMetaData", "Error parsing PIM from json string", e);
                }
            }
            return new PushInfraMetaData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public final PushInfraMetaData A01(Intent intent) {
            String stringExtra;
            if (intent.hasExtra("pim")) {
                String stringExtra2 = intent.getStringExtra("pim");
                if (stringExtra2 != null && stringExtra2.length() != 0) {
                    return A00(stringExtra2);
                }
            } else if (intent.hasExtra("data") && (stringExtra = intent.getStringExtra("data")) != null) {
                try {
                    JSONObject jSONObjectA18 = C18N.A18(stringExtra);
                    if (jSONObjectA18.has("pim")) {
                        C5I4 c5i4 = PushInfraMetaData.A0G;
                        return A00(jSONObjectA18.getString("pim"));
                    }
                } catch (JSONException e) {
                    C18960nH.A0H("PushInfraMetaData", "Could not extract PIM, error parsing json \"data\" field on intent", e);
                }
            }
            return new PushInfraMetaData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public final PushInfraMetaData A02(RemoteMessage remoteMessage) {
            return remoteMessage.A02().containsKey("pim") ? A00((String) remoteMessage.A02().get("pim")) : new PushInfraMetaData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public final C47R serializer() {
            return C5ID.A00;
        }
    }

    public /* synthetic */ PushInfraMetaData(Long l, Long l2, Long l3, Long l4, Long l5, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i) {
        if ((i & 1) == 0) {
            this.A0B = null;
        } else {
            this.A0B = str;
        }
        if ((i & 2) == 0) {
            this.A03 = null;
        } else {
            this.A03 = l;
        }
        if ((i & 4) == 0) {
            this.A0E = null;
        } else {
            this.A0E = str2;
        }
        if ((i & 8) == 0) {
            this.A06 = null;
        } else {
            this.A06 = str3;
        }
        if ((i & 16) == 0) {
            this.A07 = null;
        } else {
            this.A07 = str4;
        }
        if ((i & 32) == 0) {
            this.A08 = null;
        } else {
            this.A08 = str5;
        }
        if ((i & 64) == 0) {
            this.A0F = null;
        } else {
            this.A0F = str6;
        }
        if ((i & 128) == 0) {
            this.A0D = null;
        } else {
            this.A0D = str7;
        }
        if ((i & 256) == 0) {
            this.A05 = null;
        } else {
            this.A05 = str8;
        }
        if ((i & 512) == 0) {
            this.A02 = null;
        } else {
            this.A02 = l2;
        }
        if ((i & 1024) == 0) {
            this.A00 = null;
        } else {
            this.A00 = l3;
        }
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) {
            this.A0A = null;
        } else {
            this.A0A = str9;
        }
        if ((i & 4096) == 0) {
            this.A01 = null;
        } else {
            this.A01 = l4;
        }
        if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) == 0) {
            this.A09 = null;
        } else {
            this.A09 = str10;
        }
        if ((i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) == 0) {
            this.A04 = null;
        } else {
            this.A04 = l5;
        }
        if ((i & Constants.LOAD_RESULT_PGO) == 0) {
            this.A0C = null;
        } else {
            this.A0C = str11;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PushInfraMetaData) {
                PushInfraMetaData pushInfraMetaData = (PushInfraMetaData) obj;
                if (!C24750yX.areEqual(this.A0B, pushInfraMetaData.A0B) || !C24750yX.areEqual(this.A03, pushInfraMetaData.A03) || !C24750yX.areEqual(this.A0E, pushInfraMetaData.A0E) || !C24750yX.areEqual(this.A06, pushInfraMetaData.A06) || !C24750yX.areEqual(this.A07, pushInfraMetaData.A07) || !C24750yX.areEqual(this.A08, pushInfraMetaData.A08) || !C24750yX.areEqual(this.A0F, pushInfraMetaData.A0F) || !C24750yX.areEqual(this.A0D, pushInfraMetaData.A0D) || !C24750yX.areEqual(this.A05, pushInfraMetaData.A05) || !C24750yX.areEqual(this.A02, pushInfraMetaData.A02) || !C24750yX.areEqual(this.A00, pushInfraMetaData.A00) || !C24750yX.areEqual(this.A0A, pushInfraMetaData.A0A) || !C24750yX.areEqual(this.A01, pushInfraMetaData.A01) || !C24750yX.areEqual(this.A09, pushInfraMetaData.A09) || !C24750yX.areEqual(this.A04, pushInfraMetaData.A04) || !C24750yX.areEqual(this.A0C, pushInfraMetaData.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((C18P.A05(this.A0B) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A0A)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A04(this.A0C);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0B);
        C18P.A0z(parcel, this.A03);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A05);
        C18P.A0z(parcel, this.A02);
        C18P.A0z(parcel, this.A00);
        parcel.writeString(this.A0A);
        C18P.A0z(parcel, this.A01);
        parcel.writeString(this.A09);
        C18P.A0z(parcel, this.A04);
        parcel.writeString(this.A0C);
    }

    public PushInfraMetaData(Long l, Long l2, Long l3, Long l4, Long l5, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.A0B = str;
        this.A03 = l;
        this.A0E = str2;
        this.A06 = str3;
        this.A07 = str4;
        this.A08 = str5;
        this.A0F = str6;
        this.A0D = str7;
        this.A05 = str8;
        this.A02 = l2;
        this.A00 = l3;
        this.A0A = str9;
        this.A01 = l4;
        this.A09 = str10;
        this.A04 = l5;
        this.A0C = str11;
    }

    public PushInfraMetaData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
