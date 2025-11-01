package com.facebook.messaging.model.messages;

import android.os.Parcel;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import p000X.C34471GUa;
import p000X.C4GG;
import p000X.ECH;
import p000X.InterfaceC36415HRq;

/* loaded from: classes7.dex */
public final class GrowthGenericAdminMessageProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C34471GUa(1);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    public static ImmutableList A00(String str) {
        ImmutableList immutableListA01 = null;
        if (Platform.stringIsNullOrEmpty(str)) {
            return null;
        }
        try {
            immutableListA01 = A01(new JSONArray(str));
            return immutableListA01;
        } catch (JSONException unused) {
            return immutableListA01;
        }
    }

    public static ImmutableList A01(JSONArray jSONArray) throws JSONException {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String string = jSONArray.getString(i);
                if (string != null) {
                    builder.add((Object) string);
                }
            } catch (JSONException unused) {
            }
        }
        return builder.build();
    }

    public static JSONArray A02(ImmutableList immutableList) {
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

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A08, this.A05, this.A06, this.A07, this.A01, this.A03, this.A04, Boolean.valueOf(this.A09), this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A08);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(ECH.A10(null, A02(this.A01)));
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A09 ? 1 : 0);
        JSONArray jSONArrayA02 = A02(this.A00);
        parcel.writeString(jSONArrayA02 != null ? jSONArrayA02.toString() : null);
    }
}
