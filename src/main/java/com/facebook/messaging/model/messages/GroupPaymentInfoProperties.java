package com.facebook.messaging.model.messages;

import android.os.Parcel;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC19000nL;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C38019I4m;
import p000X.C38102I7r;
import p000X.C42124Jvr;
import p000X.C45909LmF;
import p000X.C4GG;
import p000X.C51T;
import p000X.C58462jc;
import p000X.C58482jf;
import p000X.C64Z;
import p000X.ECE;
import p000X.ECG;
import p000X.HTY;
import p000X.InterfaceC36415HRq;
import p000X.MJ7;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class GroupPaymentInfoProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C42124Jvr(0);
    public MJ7 A00;
    public C58462jc A01;
    public C45909LmF A02;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;

    public static C58462jc A00(JSONObject jSONObject) throws JSONException {
        try {
            String string = jSONObject.getString("user_id");
            String string2 = jSONObject.getString("user_name");
            C64Z c64zA01 = C58462jc.A01();
            c64zA01.setString("id", string);
            c64zA01.setString("name", string2);
            return (C58462jc) c64zA01.getResult(C58462jc.class, 684260477);
        } catch (Exception e) {
            AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to deserialize payment user", e);
            return null;
        }
    }

    public static C45909LmF A01(JSONObject jSONObject) {
        try {
            C64Z c64zA00 = C45909LmF.A00();
            c64zA00.setString("currency", jSONObject.getString("currency"));
            c64zA00.A07("amount_with_offset", jSONObject.getInt("amount_with_offset"));
            c64zA00.A07("offset", jSONObject.getInt("offset"));
            return (C45909LmF) c64zA00.getResult(C45909LmF.class, 57213880);
        } catch (Exception e) {
            AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to deserialize payment amount", e);
            return null;
        }
    }

    public static GroupPaymentInfoProperties A02(MJ7 mj7, C58462jc c58462jc, C45909LmF c45909LmF, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        if (Platform.stringIsNullOrEmpty(str)) {
            return null;
        }
        GroupPaymentInfoProperties groupPaymentInfoProperties = new GroupPaymentInfoProperties();
        groupPaymentInfoProperties.A06 = str;
        groupPaymentInfoProperties.A04 = str2;
        groupPaymentInfoProperties.A02 = c45909LmF;
        groupPaymentInfoProperties.A00 = mj7;
        groupPaymentInfoProperties.A07 = str3;
        groupPaymentInfoProperties.A01 = c58462jc;
        groupPaymentInfoProperties.A03 = immutableList;
        groupPaymentInfoProperties.A0A = z;
        groupPaymentInfoProperties.A08 = str4;
        groupPaymentInfoProperties.A09 = str5;
        groupPaymentInfoProperties.A05 = str6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return groupPaymentInfoProperties;
    }

    public static ImmutableList A03(JSONArray jSONArray) throws JSONException {
        try {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                C45909LmF c45909LmFA01 = A01(jSONObject.getJSONObject("amount"));
                MJ7 mj7 = (MJ7) EnumHelper.A00(jSONObject.getString("request_status"), MJ7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                C58462jc c58462jcA00 = A00(jSONObject.getJSONObject("requestee"));
                Object obj = HTY.A01;
                C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder(AbstractC44809L6o.A00(93), C64Z.class, 863248067);
                if (jSONObject.has("transfer") && jSONObject.getJSONObject("transfer").has("transfer_status")) {
                    c64z.A09(GraphQLStringDefUtil.A00().AVe(AbstractC93724aA.A00(23), jSONObject.getJSONObject("transfer").getString("transfer_status")), "receiver_status");
                }
                C64Z c64z2 = (C64Z) C58482jf.A00().newTreeBuilder(AbstractC44809L6o.A00(34), C64Z.class, -563803127);
                c64z2.setTree("amount", (Tree) C45909LmF.A01(c45909LmFA01));
                c64z2.A00(mj7, "request_status");
                c64z2.setTree("requestee", (Tree) C58462jc.A05(c58462jcA00));
                c64z2.setTree("transfer", c64z.getResult(C38019I4m.class, 863248067));
                builderA0x.add(c64z2.getResult(C38102I7r.class, -563803127));
            }
            return builderA0x.build();
        } catch (Exception e) {
            AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to deserialize individual requests", e);
            return null;
        }
    }

    private JSONArray A04(ImmutableList immutableList) throws JSONException {
        JSONObject jSONObjectA15;
        try {
            JSONArray jSONArray = new JSONArray();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                C38102I7r c38102I7r = (C38102I7r) it.next();
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                jSONObjectA152.put("amount", A06((C45909LmF) c38102I7r.A0L(-1413853096, C45909LmF.class, 57213880)));
                MJ7 mj7 = (MJ7) c38102I7r.A0h(MJ7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1704809566);
                jSONObjectA152.put("request_status", mj7 != null ? mj7.toString() : null);
                jSONObjectA152.put("requestee", A05(C18N.A0K(c38102I7r, 693933935, 684260477)));
                C38019I4m c38019I4mA0w = c38102I7r.A0w();
                try {
                    jSONObjectA15 = AnonymousClass001.A15();
                    String strA0v = c38019I4mA0w.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(23), 1059235906);
                    String str = null;
                    if (strA0v != null) {
                        str = strA0v;
                    }
                    jSONObjectA15.put("transfer_status", str);
                } catch (Exception e) {
                    AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to serialize transfer", e);
                    jSONObjectA15 = null;
                }
                jSONObjectA152.put("transfer", jSONObjectA15);
                jSONArray.put(jSONObjectA152);
            }
            return jSONArray;
        } catch (Exception e2) {
            AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to serialize individual requests", e2);
            return null;
        }
    }

    public static JSONObject A05(C58462jc c58462jc) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("user_id", c58462jc.A0m());
            jSONObjectA15.put("user_name", c58462jc.A0l());
            return jSONObjectA15;
        } catch (Exception e) {
            AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to serialize payment user", e);
            return jSONObjectA15;
        }
    }

    public static JSONObject A06(C45909LmF c45909LmF) throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("currency", c45909LmF.A0t(575402001));
            jSONObjectA15.put("amount_with_offset", c45909LmF.getIntValue(-565489467));
            jSONObjectA15.put("offset", ECG.A02(c45909LmF));
            return jSONObjectA15;
        } catch (Exception e) {
            AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to serialize payment amount", e);
            return null;
        }
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public String A09() {
        return ECE.A00(7);
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public JSONObject A0A() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("id", this.A06);
            jSONObjectA15.put("content", this.A04);
            jSONObjectA15.put("amount", A06(this.A02));
            jSONObjectA15.put("request_status", this.A00.toString());
            jSONObjectA15.put("memo_text", this.A07);
            jSONObjectA15.put("requester", A05(this.A01));
            jSONObjectA15.put("individual_requests", A04(this.A03));
            jSONObjectA15.put("theme_id", this.A08);
            jSONObjectA15.put("theme_name", this.A09);
            jSONObjectA15.put("gift_type", this.A05);
            jSONObjectA15.put("is_last_action", this.A0A);
            return jSONObjectA15;
        } catch (JSONException e) {
            AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to serialize GroupPaymentInfoProperties to JSON", e);
            return jSONObjectA15;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof GroupPaymentInfoProperties)) {
            return false;
        }
        GroupPaymentInfoProperties groupPaymentInfoProperties = (GroupPaymentInfoProperties) obj;
        return Objects.equal(this.A06, groupPaymentInfoProperties.A06) && Objects.equal(this.A04, groupPaymentInfoProperties.A04);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A06, this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A06);
        parcel.writeString(this.A04);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A05);
        NQ3.A09(parcel, this.A02);
        C51T.A0F(parcel, this.A00);
        parcel.writeString(this.A07);
        NQ3.A09(parcel, this.A01);
        parcel.writeString(A04(this.A03).toString());
        parcel.writeByte(this.A0A ? (byte) 1 : (byte) 0);
    }
}
