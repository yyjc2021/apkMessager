package com.facebook.messaging.model.messages;

import android.os.Parcel;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.A7A;
import p000X.AbstractC165607oQ;
import p000X.AbstractC19000nL;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0FA;
import p000X.C18N;
import p000X.C200559f1;
import p000X.C24750yX;
import p000X.C4GG;
import p000X.InterfaceC36415HRq;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class GroupPollingInfoProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new A7A(0);
    public int A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public static GroupPollingInfoProperties A00(String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3) {
        int i2 = i;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        if (str3 != null) {
            try {
                JSONArray jSONArray = new JSONArray(str3);
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i3);
                        try {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("voters");
                            String string = jSONObject.has("associatedUserId") ? jSONObject.getString("associatedUserId") : jSONObject.has("option_user_id") ? jSONObject.getString("option_user_id") : null;
                            String string2 = jSONObject.has("associatedUserShortName") ? jSONObject.getString("associatedUserShortName") : null;
                            String string3 = jSONObject.getString("id");
                            String string4 = jSONObject.getString("text");
                            int i4 = jSONObject.getInt("total_count");
                            C24750yX.A0G(jSONArray2, 0);
                            ImmutableList immutableListA0d = C18N.A0d(C0FA.A0K(jSONArray2));
                            if (!Platform.stringIsNullOrEmpty(string4)) {
                                C200559f1 c200559f1 = new C200559f1();
                                c200559f1.A04 = string3;
                                c200559f1.A05 = string4;
                                c200559f1.A03 = string2;
                                c200559f1.A02 = string;
                                c200559f1.A00 = i4;
                                c200559f1.A01 = immutableListA0d;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder.add((Object) c200559f1);
                            }
                        } catch (JSONException e) {
                            AbstractC19000nL.A04("GroupPollingInfoProperties", "Failed to create PollingOption from JSON", e);
                        }
                    } catch (JSONException e2) {
                        AbstractC19000nL.A04("GroupPollingInfoProperties", "Failed to deserialize polling option from JSON", e2);
                    }
                }
                immutableListM410of = builder.build();
            } catch (JSONException e3) {
                AbstractC19000nL.A04("GroupPollingInfoProperties", "Failed to parse option list string as JSON", e3);
            }
        } else {
            i2 = 0;
        }
        if (Platform.stringIsNullOrEmpty(str)) {
            return null;
        }
        GroupPollingInfoProperties groupPollingInfoProperties = new GroupPollingInfoProperties();
        groupPollingInfoProperties.A02 = str;
        groupPollingInfoProperties.A03 = str2;
        groupPollingInfoProperties.A00 = i2;
        groupPollingInfoProperties.A06 = z;
        groupPollingInfoProperties.A05 = z2;
        groupPollingInfoProperties.A04 = z3;
        groupPollingInfoProperties.A01 = immutableListM410of;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return groupPollingInfoProperties;
    }

    private JSONArray A01() throws JSONException {
        JSONObject jSONObjectA15;
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C200559f1 c200559f1 = (C200559f1) it.next();
            try {
                jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("id", c200559f1.A04);
                jSONObjectA15.put("text", c200559f1.A05);
                String str = c200559f1.A03;
                if (str != null) {
                    jSONObjectA15.put("associatedUserShortName", str);
                }
                String str2 = c200559f1.A02;
                if (str2 != null) {
                    jSONObjectA15.put("associatedUserId", str2);
                }
                jSONObjectA15.put("total_count", c200559f1.A00);
                JSONArray jSONArray2 = new JSONArray();
                C4GG it2 = c200559f1.A01.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObjectA15.put("voters", jSONArray2);
            } catch (Exception e) {
                AbstractC19000nL.A04("GroupPollingInfoProperties", "Failed to serialize PollingOption to JSON", e);
                jSONObjectA15 = null;
            }
            jSONArray.put(jSONObjectA15);
        }
        return jSONArray;
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public String A09() {
        return "GROUP_POLL";
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public JSONObject A0A() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("id", this.A02);
            jSONObjectA15.put("text", this.A03);
            jSONObjectA15.put("total_count", this.A00);
            jSONObjectA15.put("viewer_has_voted", this.A06);
            jSONObjectA15.put("question_type", this.A05 ? "MOST_LIKELY_TO" : "");
            jSONObjectA15.put("is_closed", this.A04);
            jSONObjectA15.put("options", A01());
            return jSONObjectA15;
        } catch (JSONException e) {
            AbstractC19000nL.A04("GroupPollingInfoProperties", "Failed to serialize GroupPollingInfoProperties to JSON", e);
            return jSONObjectA15;
        }
    }

    public LinkedHashMap A0B() {
        if (!this.A05 || !this.A04) {
            return C18N.A10();
        }
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        C4GG it = this.A01.iterator();
        while (it.hasNext()) {
            linkedHashSetA1B.addAll(((C200559f1) it.next()).A01);
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (linkedHashSetA1B.isEmpty()) {
            return linkedHashMapA10;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        C4GG it2 = this.A01.iterator();
        while (it2.hasNext()) {
            C200559f1 c200559f1 = (C200559f1) it2.next();
            String str = c200559f1.A02;
            AnonymousClass001.A1E(str, mapA0w, c200559f1.A01.size());
            String str2 = c200559f1.A03;
            if (str2 == null) {
                str2 = c200559f1.A05;
            }
            mapA0w2.put(str, str2);
        }
        int iA01 = AnonymousClass001.A01(Collections.max(mapA0w.values()));
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (AnonymousClass001.A01(entryA13.getValue()) == iA01) {
                linkedHashMapA10.put(C18N.A0a(AnonymousClass001.A0j(entryA13)), mapA0w2.get(entryA13.getKey()));
            }
        }
        return linkedHashMapA10;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof GroupPollingInfoProperties)) {
            return false;
        }
        GroupPollingInfoProperties groupPollingInfoProperties = (GroupPollingInfoProperties) obj;
        return Objects.equal(this.A02, groupPollingInfoProperties.A02) && Objects.equal(this.A03, groupPollingInfoProperties.A03) && this.A00 == groupPollingInfoProperties.A00 && this.A06 == groupPollingInfoProperties.A06 && this.A05 == groupPollingInfoProperties.A05 && this.A04 == groupPollingInfoProperties.A04 && Objects.equal(this.A01, groupPollingInfoProperties.A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A03, Integer.valueOf(this.A00), Boolean.valueOf(this.A06), Boolean.valueOf(this.A05), Boolean.valueOf(this.A04), this.A01});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeByte(this.A06 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A05 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A04 ? (byte) 1 : (byte) 0);
        parcel.writeString(AbstractC93754aD.A0s(A01()));
    }
}
