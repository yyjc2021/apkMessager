package com.facebook.android.instantexperiences.autofill.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC44813L6s;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C07260Aa;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class BrowserExtensionsAutofillData implements Parcelable {
    public Map A00;

    public BrowserExtensionsAutofillData(JSONObject jSONObject) {
        this();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("autocomplete_data");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                this.A00.put(strA0h, jSONObjectOptJSONObject.optString(strA0h));
            }
        }
    }

    public static void A01(Object obj, StringBuilder sb, Map map) {
        AddressAutofillData.A00((String) map.get(obj), sb);
    }

    private final HashMap A04(Set set) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(this.A00);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            Object value = entryA13.getValue();
            if (set.contains(key)) {
                mapA0w.put(key, value);
            }
        }
        return mapA0w;
    }

    public BrowserExtensionsAutofillData A02(Set set) {
        if (this instanceof TelephoneAutofillData) {
            TelephoneAutofillData telephoneAutofillData = (TelephoneAutofillData) this;
            C24750yX.A0G(set, 0);
            HashMap mapA04 = telephoneAutofillData.A04(set);
            String str = telephoneAutofillData.A00;
            TelephoneAutofillData telephoneAutofillData2 = new TelephoneAutofillData();
            ((BrowserExtensionsAutofillData) telephoneAutofillData2).A00 = mapA04;
            telephoneAutofillData2.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return telephoneAutofillData2;
        }
        if (this instanceof NameAutofillData) {
            C24750yX.A0G(set, 0);
            HashMap mapA042 = A04(set);
            NameAutofillData nameAutofillData = new NameAutofillData();
            nameAutofillData.A00 = mapA042;
            return nameAutofillData;
        }
        boolean z = this instanceof EmailAutofillData;
        C24750yX.A0G(set, 0);
        HashMap mapA043 = A04(set);
        if (z) {
            EmailAutofillData emailAutofillData = new EmailAutofillData();
            emailAutofillData.A00 = mapA043;
            return emailAutofillData;
        }
        AddressAutofillData addressAutofillData = new AddressAutofillData();
        addressAutofillData.A00 = mapA043;
        return addressAutofillData;
    }

    public HashMap A03() {
        if ((this instanceof TelephoneAutofillData) || !(this instanceof NameAutofillData)) {
            return new HashMap(this.A00);
        }
        HashMap map = new HashMap(this.A00);
        for (Object obj : new LinkedList(map.keySet())) {
            String strA17 = AbstractC93734aB.A17(obj, map);
            if (strA17 == null || strA17.length() == 0) {
                map.remove(obj);
            }
        }
        return map;
    }

    public JSONObject A05() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA10 = AnonymousClass001.A10(A03());
        while (itA10.hasNext()) {
            AbstractC44813L6s.A1C(itA10, jSONObjectA15);
        }
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        jSONObjectA152.put("autocomplete_data", jSONObjectA15);
        return jSONObjectA152;
    }

    public boolean A06(BrowserExtensionsAutofillData browserExtensionsAutofillData) {
        C24750yX.A0G(browserExtensionsAutofillData, 0);
        if (C24750yX.A0T(this, browserExtensionsAutofillData) && this.A00.size() <= browserExtensionsAutofillData.A00.size()) {
            Iterator itA12 = AnonymousClass001.A12(this.A00);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                Object value = entryA13.getValue();
                Object obj = browserExtensionsAutofillData.A00.get(key);
                if (value == null || (obj != null && value.equals(obj))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != null && C24750yX.A0T(this, obj)) {
            BrowserExtensionsAutofillData browserExtensionsAutofillData = (BrowserExtensionsAutofillData) obj;
            if (this.A00.size() == browserExtensionsAutofillData.A00.size()) {
                Iterator itA12 = AnonymousClass001.A12(this.A00);
                while (true) {
                    if (!itA12.hasNext()) {
                        return true;
                    }
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    Object value = entryA13.getValue();
                    Object obj2 = browserExtensionsAutofillData.A00.get(key);
                    if (((obj2 != null) ^ AnonymousClass001.A1S(value)) || (value != null && obj2 != null && !value.equals(obj2))) {
                        break;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeMap(this.A00);
    }

    public BrowserExtensionsAutofillData(Parcel parcel) {
        HashMap hashMap = parcel.readHashMap(String.class.getClassLoader());
        C24750yX.A0K(hashMap, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
        this.A00 = C07260Aa.A02(hashMap);
    }

    public BrowserExtensionsAutofillData() {
        this.A00 = AnonymousClass001.A0w();
    }
}
