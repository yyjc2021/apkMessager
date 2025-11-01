package com.facebook.android.instantexperiences.autofill.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.C24750yX;
import p000X.C48760NRu;
import p000X.ECE;
import p000X.OL2;

/* loaded from: classes9.dex */
public final class TelephoneAutofillData extends BrowserExtensionsAutofillData {
    public static final Set A01 = new OL2(3);
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(92);
    public String A00;

    @Override // com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData
    public JSONObject A05() throws JSONException {
        JSONObject jSONObjectA05 = super.A05();
        jSONObjectA05.put(ECE.A00(64), this.A00);
        return jSONObjectA05;
    }

    @Override // com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
    }
}
