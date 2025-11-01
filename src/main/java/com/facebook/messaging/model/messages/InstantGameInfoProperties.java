package com.facebook.messaging.model.messages;

import android.os.Parcel;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18N;
import p000X.C40212J5a;
import p000X.C42124Jvr;
import p000X.C4GG;
import p000X.C8ZK;
import p000X.InterfaceC36415HRq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class InstantGameInfoProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C42124Jvr(1);
    public C8ZK A00;
    public ImmutableList A01;
    public ImmutableList A02;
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

    public static InstantGameInfoProperties A00(C8ZK c8zk, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        if (Platform.stringIsNullOrEmpty(str) || Platform.stringIsNullOrEmpty(str2)) {
            return null;
        }
        InstantGameInfoProperties instantGameInfoProperties = new InstantGameInfoProperties();
        instantGameInfoProperties.A0A = str;
        instantGameInfoProperties.A0B = str2;
        instantGameInfoProperties.A09 = str3;
        instantGameInfoProperties.A08 = str4;
        instantGameInfoProperties.A0C = str5;
        instantGameInfoProperties.A01 = immutableList;
        instantGameInfoProperties.A02 = immutableList2;
        instantGameInfoProperties.A03 = str6;
        instantGameInfoProperties.A07 = str7;
        instantGameInfoProperties.A06 = str8;
        instantGameInfoProperties.A04 = str9;
        instantGameInfoProperties.A05 = str10;
        instantGameInfoProperties.A00 = c8zk;
        instantGameInfoProperties.A0D = str11;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return instantGameInfoProperties;
    }

    public static ImmutableList A01(String str) {
        ImmutableList immutableListA02 = null;
        if (Platform.stringIsNullOrEmpty(str)) {
            return null;
        }
        try {
            immutableListA02 = A02(C18N.A18(str).getJSONArray("scores"));
            return immutableListA02;
        } catch (JSONException unused) {
            return immutableListA02;
        }
    }

    public static ImmutableList A02(JSONArray jSONArray) throws JSONException {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("score_str");
                if (Platform.stringIsNullOrEmpty(string)) {
                    string = jSONObject.getString("score");
                }
                String string2 = jSONObject.getString("id");
                String string3 = jSONObject.getString("name");
                String strOptString = jSONObject.optString("rank");
                String strOptString2 = jSONObject.optString("country_flag_emoji");
                if (!Platform.stringIsNullOrEmpty(string2) && !Platform.stringIsNullOrEmpty(string)) {
                    C40212J5a c40212J5a = new C40212J5a();
                    c40212J5a.A01 = string2;
                    c40212J5a.A02 = string3;
                    c40212J5a.A04 = string;
                    c40212J5a.A03 = strOptString;
                    c40212J5a.A00 = strOptString2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) c40212J5a);
                }
            } catch (JSONException unused) {
            }
        }
        return builder.build();
    }

    public static JSONArray A03(ImmutableList immutableList) throws JSONException {
        JSONObject jSONObjectA15;
        if (immutableList == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C40212J5a c40212J5a = (C40212J5a) it.next();
            try {
                jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("id", c40212J5a.A01);
                jSONObjectA15.put("name", c40212J5a.A02);
                jSONObjectA15.put("score_str", c40212J5a.A04);
                jSONObjectA15.put("rank", c40212J5a.A03);
                jSONObjectA15.put("country_flag_emoji", c40212J5a.A00);
            } catch (Exception unused) {
                jSONObjectA15 = null;
            }
            jSONArray.put(jSONObjectA15);
        }
        return jSONArray;
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public String A09() {
        return C18M.A00(754);
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public JSONObject A0A() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("game_id", this.A0A);
            jSONObjectA15.put("update_type", this.A0B);
            jSONObjectA15.put("game_name", this.A09);
            jSONObjectA15.put("game_icon", this.A08);
            jSONObjectA15.put("score", this.A0C);
            jSONObjectA15.put("leaderboard", A03(this.A01));
            jSONObjectA15.put("leaderboard_json", A03(this.A02));
            jSONObjectA15.put("collapsed_text", this.A03);
            jSONObjectA15.put("expanded_text", this.A07);
            jSONObjectA15.put("custom_image_url", this.A06);
            jSONObjectA15.put("cta_title", this.A04);
            jSONObjectA15.put("cta_url", this.A05);
            jSONObjectA15.put("leaderboard_moment", this.A00.name());
            jSONObjectA15.put("template_id", this.A0D);
        } catch (JSONException unused) {
        }
        return jSONObjectA15;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof InstantGameInfoProperties)) {
            return false;
        }
        InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) obj;
        return Objects.equal(this.A0A, instantGameInfoProperties.A0A) && Objects.equal(this.A0B, instantGameInfoProperties.A0B) && Objects.equal(this.A09, instantGameInfoProperties.A09) && Objects.equal(this.A08, instantGameInfoProperties.A08) && Objects.equal(this.A0C, instantGameInfoProperties.A0C) && Objects.equal(this.A01, instantGameInfoProperties.A01) && Objects.equal(this.A02, instantGameInfoProperties.A02) && Objects.equal(this.A03, instantGameInfoProperties.A03) && Objects.equal(this.A07, instantGameInfoProperties.A07) && Objects.equal(this.A06, instantGameInfoProperties.A06) && Objects.equal(this.A04, instantGameInfoProperties.A04) && Objects.equal(this.A05, instantGameInfoProperties.A05) && Objects.equal(this.A00, instantGameInfoProperties.A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A0A, this.A0B, this.A09, this.A08, this.A0C, this.A01, this.A02, this.A03, this.A07, this.A06, this.A04, this.A05, this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) throws JSONException {
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0C);
        JSONArray jSONArrayA03 = A03(this.A01);
        parcel.writeString(jSONArrayA03 != null ? jSONArrayA03.toString() : null);
        JSONArray jSONArrayA032 = A03(this.A02);
        parcel.writeString(jSONArrayA032 != null ? jSONArrayA032.toString() : null);
        parcel.writeString(this.A03);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        C18N.A1D(parcel, this.A00);
        parcel.writeString(this.A0D);
    }
}
