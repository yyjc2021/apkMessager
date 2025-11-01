package p000X;

import com.facebook.android.instantexperiences.autofill.model.AddressAutofillData;
import com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData;
import com.facebook.android.instantexperiences.autofill.model.EmailAutofillData;
import com.facebook.android.instantexperiences.autofill.model.NameAutofillData;
import com.facebook.android.instantexperiences.autofill.model.TelephoneAutofillData;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.base.Platform;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N3V {
    public final C0NH A00;
    public final C0M4 A01 = C271918d.A00(98651);
    public final FbSharedPreferences A02;

    public N3V() {
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        C0NH c0nhA0D = C18O.A0D();
        this.A02 = fbSharedPreferencesA0W;
        this.A00 = c0nhA0D;
        C1BN.A0B();
        if (C18N.A05(fbSharedPreferencesA0W, C18N.A0S(NEa.A00(this), DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY)) < 1) {
            C48c c48cEdit = fbSharedPreferencesA0W.edit();
            c48cEdit.Ck8(C18N.A0S(NEa.A00(this), DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY), 1);
            c48cEdit.commit();
        }
    }

    public ArrayList A00() throws JSONException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C1BN.A0B();
        String strA0b = AbstractC44813L6s.A0b(NEa.A00(this), this.A02, "address");
        if (!Platform.stringIsNullOrEmpty(strA0b)) {
            try {
                JSONArray jSONArray = new JSONArray(strA0b);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    C24750yX.A0G(jSONObject, 1);
                    arrayListA0t.add(new AddressAutofillData(jSONObject));
                }
            } catch (JSONException e) {
                this.A00.softReport("FbAutofillDataStore", e);
                return arrayListA0t;
            }
        }
        return arrayListA0t;
    }

    public ArrayList A01() throws JSONException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String strA0b = AbstractC44813L6s.A0b(NEa.A00(this), this.A02, "email");
        if (!Platform.stringIsNullOrEmpty(strA0b)) {
            try {
                JSONArray jSONArray = new JSONArray(strA0b);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    C24750yX.A0G(jSONObject, 1);
                    arrayListA0t.add(new EmailAutofillData(jSONObject));
                }
            } catch (JSONException e) {
                this.A00.softReport("FbAutofillDataStore", e);
                return arrayListA0t;
            }
        }
        return arrayListA0t;
    }

    public ArrayList A02() throws JSONException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String strA0b = AbstractC44813L6s.A0b(NEa.A00(this), this.A02, "name");
        if (!Platform.stringIsNullOrEmpty(strA0b)) {
            try {
                JSONArray jSONArray = new JSONArray(strA0b);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    C24750yX.A0G(jSONObject, 1);
                    arrayListA0t.add(new NameAutofillData(jSONObject));
                }
            } catch (JSONException e) {
                this.A00.softReport("FbAutofillDataStore", e);
                return arrayListA0t;
            }
        }
        return arrayListA0t;
    }

    public ArrayList A03() throws JSONException {
        String strA0c;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C1BN.A0B();
        String strA0b = AbstractC44813L6s.A0b(NEa.A00(this), this.A02, "telephone");
        if (!Platform.stringIsNullOrEmpty(strA0b)) {
            try {
                JSONArray jSONArray = new JSONArray(strA0b);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    C24750yX.A0G(jSONObject, 1);
                    TelephoneAutofillData telephoneAutofillData = new TelephoneAutofillData(jSONObject);
                    try {
                        strA0c = jSONObject.getString(ECE.A00(64));
                    } catch (JSONException unused) {
                        strA0c = AnonymousClass001.A0c("tel", ((BrowserExtensionsAutofillData) telephoneAutofillData).A00);
                    }
                    telephoneAutofillData.A00 = strA0c;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(telephoneAutofillData);
                }
            } catch (JSONException e) {
                this.A00.softReport("FbAutofillDataStore", e);
                return arrayListA0t;
            }
        }
        return arrayListA0t;
    }
}
