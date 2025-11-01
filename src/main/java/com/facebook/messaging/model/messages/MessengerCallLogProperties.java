package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.util.Base64;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.A7A;
import p000X.AbstractC19000nL;
import p000X.AbstractC29281Ij;
import p000X.AbstractC33482FqL;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C4GG;
import p000X.C58952lF;
import p000X.C58962lG;
import p000X.C79233mE;
import p000X.H5C;
import p000X.InterfaceC36415HRq;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class MessengerCallLogProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new A7A(2);
    public long A00;
    public H5C A01;
    public ImmutableList A02;
    public ImmutableMap A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    public static MessengerCallLogProperties A00(H5C h5c, ImmutableList immutableList, ImmutableMap immutableMap, String str, String str2, String str3, String str4, String str5, long j, boolean z) {
        if (Platform.stringIsNullOrEmpty(str)) {
            return null;
        }
        MessengerCallLogProperties messengerCallLogProperties = new MessengerCallLogProperties();
        messengerCallLogProperties.A07 = str;
        messengerCallLogProperties.A05 = str2;
        messengerCallLogProperties.A04 = str3;
        messengerCallLogProperties.A06 = str4;
        messengerCallLogProperties.A08 = str5;
        messengerCallLogProperties.A09 = z;
        messengerCallLogProperties.A00 = j;
        messengerCallLogProperties.A01 = h5c;
        messengerCallLogProperties.A03 = immutableMap;
        messengerCallLogProperties.A02 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return messengerCallLogProperties;
    }

    public static H5C A01(String str) {
        String str2;
        H5C h5cA00 = null;
        if (!AbstractC29281Ij.A0A(str)) {
            try {
                h5cA00 = H5C.A00(AbstractC33482FqL.A00(new C58952lF(), Base64.decode(str, 0)));
                return h5cA00;
            } catch (C79233mE e) {
                e = e;
                str2 = "failed to deserialize";
                C18960nH.A08(MessengerCallLogProperties.class, str2, e, new Object[0]);
                return h5cA00;
            } catch (IllegalArgumentException e2) {
                e = e2;
                str2 = "failed to decode";
                C18960nH.A08(MessengerCallLogProperties.class, str2, e, new Object[0]);
                return h5cA00;
            }
        }
        return h5cA00;
    }

    public static ImmutableList A02(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                builder.add((Object) jSONArray.getString(i));
            }
        } catch (JSONException e) {
            AbstractC19000nL.A04("MessengerCallLogProperties", "Failed to deserialize missed call participant IDs from JSON", e);
        }
        return builder.build();
    }

    public static ImmutableMap A03(String str) {
        JSONObject jSONObjectA18;
        JSONArray jSONArrayNames;
        if (AbstractC29281Ij.A0A(str)) {
            return null;
        }
        ImmutableMap.Builder builderA0O = C18O.A0O();
        try {
            jSONObjectA18 = C18N.A18(str);
            jSONArrayNames = jSONObjectA18.names();
        } catch (JSONException e) {
            AbstractC19000nL.A04("MessengerCallLogProperties", "Failed to deserialize participant app IDs from JSON", e);
        }
        if (jSONArrayNames == null) {
            return builderA0O.build();
        }
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            String string = jSONArrayNames.getString(i);
            builderA0O.put(string, jSONObjectA18.getString(string));
        }
        return builderA0O.build();
    }

    public static String A04(H5C h5c) {
        String strEncodeToString = null;
        if (h5c == null) {
            return null;
        }
        try {
            strEncodeToString = Base64.encodeToString(new C58962lG(new C58952lF()).A00(h5c), 0);
            return strEncodeToString;
        } catch (C79233mE e) {
            C18960nH.A08(MessengerCallLogProperties.class, "failed to serialize", e, new Object[0]);
            return strEncodeToString;
        }
    }

    public static JSONArray A05(ImmutableList immutableList) {
        if (immutableList == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public static JSONObject A06(ImmutableMap immutableMap) throws JSONException {
        if (immutableMap == null || immutableMap.size() < 1) {
            return null;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            C4GG it = immutableMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                jSONObjectA15.put(AnonymousClass001.A0j(entryA13), entryA13.getValue());
            }
            return jSONObjectA15;
        } catch (JSONException e) {
            AbstractC19000nL.A04("MessengerCallLogProperties", "Failed to serialize participant app IDs to JSON", e);
            return jSONObjectA15;
        }
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public String A09() {
        return "MESSENGER_CALL_LOG";
    }

    @Override // com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData
    public JSONObject A0A() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("event", this.A07);
            String str = this.A04;
            jSONObjectA15.put("caller_id", str);
            jSONObjectA15.put("callee_id", str);
            jSONObjectA15.put("conference_name", this.A06);
            jSONObjectA15.put("server_info", this.A08);
            jSONObjectA15.put("video", this.A09);
            jSONObjectA15.put("call_duration", this.A00);
            jSONObjectA15.put("call_capture_attachments", A04(this.A01));
            jSONObjectA15.put("participant_app_ids_json", A06(this.A03));
            jSONObjectA15.put("missed_call_participant_ids", A05(this.A02));
            return jSONObjectA15;
        } catch (JSONException e) {
            AbstractC19000nL.A04("MessengerCallLogProperties", "Failed to serialize to JSON", e);
            return jSONObjectA15;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) throws JSONException {
        parcel.writeString(this.A07);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeLong(this.A00);
        parcel.writeString(A04(this.A01));
        JSONObject jSONObjectA06 = A06(this.A03);
        parcel.writeString(jSONObjectA06 != null ? jSONObjectA06.toString() : null);
        JSONArray jSONArrayA05 = A05(this.A02);
        parcel.writeString(jSONArrayA05 != null ? jSONArrayA05.toString() : null);
    }
}
