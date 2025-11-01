package com.facebook.browser.lite.extensions.autofill.base.jsbridge;

import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.facebook.browser.lite.bridge.BrowserLiteJSBridgeProxy;
import com.facebook.browser.lite.extensions.autofill.base.jsbridge.AutofillSharedJSBridgeProxy;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback;
import com.facebook.businessextension.jscalls.RequestAutofillJSBridgeCall;
import com.facebook.businessextension.jscalls.RequestAutofillJSBridgeCallData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC100254m8;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11850Vz;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC18140lj;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47035MbF;
import p000X.AbstractC47036MbG;
import p000X.AbstractC47037MbH;
import p000X.AbstractC47038MbI;
import p000X.AbstractC47057Mbb;
import p000X.AbstractC47061Mbf;
import p000X.AbstractC47557MkN;
import p000X.AbstractC48421N4j;
import p000X.AbstractC48422N4k;
import p000X.AbstractC48723NNk;
import p000X.AbstractC48725NNn;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC99644l3;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.BRZ;
import p000X.BTN;
import p000X.BTP;
import p000X.C07990De;
import p000X.C09O;
import p000X.C0DX;
import p000X.C0K9;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0VB;
import p000X.C100314mH;
import p000X.C18160ll;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19650oS;
import p000X.C20840qc;
import p000X.C24750yX;
import p000X.C46094Lq3;
import p000X.C46100LqB;
import p000X.C46101LqC;
import p000X.C46103LqF;
import p000X.C48213Mw2;
import p000X.C48243Mxl;
import p000X.C48389N2c;
import p000X.C48400N2s;
import p000X.C99424kh;
import p000X.C99544kt;
import p000X.ECH;
import p000X.EnumC46581MGk;
import p000X.EnumC99524kr;
import p000X.L9C;
import p000X.LUL;
import p000X.LVK;
import p000X.LWT;
import p000X.MXV;
import p000X.MbA;
import p000X.N4Q;
import p000X.N4T;
import p000X.N4W;
import p000X.N4Z;
import p000X.NBY;
import p000X.NG9;
import p000X.NHE;
import p000X.NMT;
import p000X.NMV;
import p000X.NNj;
import p000X.NOT;
import p000X.NQJ;
import p000X.OAH;
import p000X.OFJ;
import p000X.OTH;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AutofillSharedJSBridgeProxy extends BrowserLiteJSBridgeProxy {
    public int A00;
    public Intent A01;
    public C48243Mxl A02;
    public NG9 A03;
    public BrowserLiteJSBridgeCallback A04;
    public String A05;
    public String A06;

    public static final String A00(JSONObject jSONObject) {
        C24750yX.A0G(jSONObject, 0);
        try {
            JSONArray jSONArrayA0x = AbstractC44814L6t.A0x("autofillFields", jSONObject);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int length = jSONArrayA0x.length();
            for (int i = 0; i < length; i++) {
                AbstractC44813L6s.A1B(arrayListA0t, jSONArrayA0x, i);
            }
            C0VB.A01(arrayListA0t);
            return TextUtils.join(", ", arrayListA0t);
        } catch (JSONException e) {
            NBY.A01.A02("AutofillSharedUtil", "Failed to parseRequestedFields", e, e);
            return null;
        }
    }

    public static final LinkedHashSet A01(JSONObject jSONObject) throws JSONException {
        try {
            JSONArray jSONArrayA0x = AbstractC44814L6t.A0x("autofillFields", jSONObject);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int length = jSONArrayA0x.length();
            for (int i = 0; i < length; i++) {
                String string = jSONArrayA0x.getString(i);
                C24750yX.A0C(string);
                arrayListA0t.add(string);
            }
            C0VB.A01(arrayListA0t);
            return new LinkedHashSet(arrayListA0t);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0022 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private JSONObject A02(String str) {
        JSONObject jSONObjectA18;
        boolean zEquals;
        try {
            jSONObjectA18 = C18N.A18(str);
            try {
            } catch (JSONException unused) {
                zEquals = false;
                if (zEquals) {
                    return jSONObjectA18;
                }
            }
        } catch (JSONException unused2) {
            jSONObjectA18 = null;
        }
        if (!AbstractC44810L6p.A1T(this.A03.A0D, AbstractC99644l3.A0Q)) {
            zEquals = jSONObjectA18.optString("nonce").equals(this.A06);
            if (zEquals) {
                return null;
            }
        }
        return jSONObjectA18;
    }

    public static void A03(AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy) {
        if (A0C(autofillSharedJSBridgeProxy)) {
            EnumC46581MGk enumC46581MGk = EnumC46581MGk.A05;
            Integer num = C0RG.A01;
            BTP btp = new BTP(enumC46581MGk, num);
            NG9 ng9 = autofillSharedJSBridgeProxy.A03;
            N4Z.A00(ng9, btp);
            A0A(ng9, btp);
            NNj.A03(ng9, btp);
            BTN btnA00 = N4T.A00(AbstractC48421N4j.A00(ng9), ng9, btp);
            if (btnA00.A01) {
                return;
            }
            Integer num2 = C0RG.A00;
            if (btnA00.A01(num2).equals(num)) {
                return;
            }
            NNj.A04(ng9, btp, btnA00.A01(num2));
        }
    }

    public static void A04(AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy, BTP btp, JSONObject jSONObject) throws JSONException {
        String string;
        if (A0C(autofillSharedJSBridgeProxy)) {
            if (btp == null) {
                btp = new BTP(EnumC46581MGk.A05, C0RG.A00);
            }
            NG9 ng9 = autofillSharedJSBridgeProxy.A03;
            N4Z.A00(ng9, btp);
            A0A(ng9, btp);
            NNj.A03(ng9, btp);
            C24750yX.A0G(ng9, 0);
            C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, C0RG.A15, C0RG.A0u, C0RG.A01, C0RG.A0N);
            AbstractC47038MbI.A00(c99544ktA00, btp);
            AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
            NMT.A01(ng9, c99544ktA00);
            NG9.A01(ng9, c99544ktA00);
            AbstractC48422N4k.A01(autofillSharedJSBridgeProxy.A03, C48243Mxl.A00(autofillSharedJSBridgeProxy.A02, "JS_SAVE_AUTOFILL_DATA").A01());
            C48213Mw2 c48213Mw2 = ng9.A07;
            Long l = c48213Mw2.A02.A04;
            long jCurrentTimeMillis = l == null ? 0L : System.currentTimeMillis() - l.longValue();
            C48389N2c c48389N2cA00 = C48243Mxl.A00(autofillSharedJSBridgeProxy.A02, "FORM_COMPLETION");
            c48389N2cA00.A01 = jCurrentTimeMillis;
            int i = autofillSharedJSBridgeProxy.A00 + 1;
            autofillSharedJSBridgeProxy.A00 = i;
            c48389N2cA00.A00 = i;
            c48389N2cA00.A06 = c48213Mw2.A02.A07;
            c48389N2cA00.A05 = autofillSharedJSBridgeProxy.A0F();
            c48389N2cA00.A03 = A00(jSONObject);
            c48389N2cA00.A0B = A00(jSONObject);
            C24750yX.A0G(jSONObject, 0);
            try {
                string = jSONObject.getString("selectedAutoCompleteTag");
            } catch (JSONException e) {
                NBY.A01.A02("AutofillSharedUtil", "Failed to get autofill tag", e, e);
                string = null;
            }
            c48389N2cA00.A0C = string;
            AbstractC48422N4k.A00(ng9, c48389N2cA00);
            Intent intent = autofillSharedJSBridgeProxy.A01;
            if (intent != null && intent.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_DEBUG_KEY", false)) {
                LVK lvkA0D = BrowserLiteJSBridgeProxy.A0D(autofillSharedJSBridgeProxy);
                AbstractC165607oQ.A1G(lvkA0D != null ? lvkA0D.A03() : null, "saveAutofillData", 0);
            }
            if (!NMV.A02(ng9)) {
                NNj.A04(ng9, btp, C0RG.A0F);
                return;
            }
            C99424kh c99424kh = ng9.A0D;
            C18O.A1K(c99424kh, 0, jSONObject);
            ContactEntryModel contactEntryModelA0L = AbstractC44812L6r.A0L(AbstractC100254m8.A03(AbstractC100254m8.A07(c99424kh, C100314mH.A03(jSONObject))));
            c48213Mw2.A0K.A00 = contactEntryModelA0L.A00;
            AbstractMap abstractMapA03 = C100314mH.A03(jSONObject);
            if (AbstractC44811L6q.A1V(c99424kh)) {
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(abstractMapA03);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    if (AbstractC18140lj.A0d(AnonymousClass001.A0j(entryA13), "billing", false)) {
                        AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
                    }
                }
                abstractMapA03 = AbstractC36438HSt.A10(linkedHashMapA10);
                Iterator itA102 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA102.hasNext()) {
                    Map.Entry entryA0z = AbstractC44810L6p.A0z(itA102);
                    abstractMapA03.put(NQJ.A04(AnonymousClass001.A0j(entryA0z)), entryA0z.getValue());
                }
            }
            ContactValuesModel contactValuesModelA03 = AbstractC100254m8.A03(abstractMapA03);
            C46103LqF c46103LqF = c48213Mw2.A04;
            c46103LqF.A00 = contactValuesModelA03;
            c46103LqF.A0C = A01(jSONObject);
            N4T.A01(contactEntryModelA0L, ng9, btp);
        }
    }

    public static void A05(AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy, Integer num, String str) {
        LVK lvkA0D;
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            Bundle bundleA09 = AbstractC44814L6t.A09(null);
            AbstractC44814L6t.A13(bundleA09, jSONObjectA18, "callback_result");
            String str2 = autofillSharedJSBridgeProxy.A05;
            String string = bundleA09.getString("callback_result");
            String str3 = num.intValue() != 0 ? "setContactAutofillValueInAllFramesForIABIOS" : "setJsExperimentValues";
            C24750yX.A0G(str2, 1);
            MXV mxv = new MXV();
            mxv.A03 = str2;
            mxv.A00 = "";
            mxv.A01 = string;
            mxv.A02 = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String str4 = autofillSharedJSBridgeProxy.A05;
            C24750yX.A0G(str4, 0);
            if (!AbstractC47557MkN.A00.contains(str4) || (lvkA0D = BrowserLiteJSBridgeProxy.A0D(autofillSharedJSBridgeProxy)) == null) {
                return;
            }
            lvkA0D.A0B(new OAH(mxv, lvkA0D));
        } catch (JSONException unused) {
        }
    }

    public static void A06(final AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy, Integer num, JSONObject jSONObject) throws JSONException {
        String string;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        String string2;
        String string3;
        LinkedHashSet linkedHashSet3;
        String string4;
        String strJoin;
        String string5;
        Integer numA00 = num;
        AbstractC48422N4k.A01(autofillSharedJSBridgeProxy.A03, C48243Mxl.A00(autofillSharedJSBridgeProxy.A02, "JS_REQUEST_AUTOFILL").A01());
        if (numA00 == null) {
            numA00 = autofillSharedJSBridgeProxy.A03.A09.A00(772805755, 0);
        }
        NG9 ng9 = autofillSharedJSBridgeProxy.A03;
        C48400N2s c48400N2s = ng9.A09;
        c48400N2s.A02(numA00, AbstractC50862Ofx.A00(9), "CONTACT_AUTOFILL", 772805755);
        NG9 ng92 = autofillSharedJSBridgeProxy.A03;
        C48213Mw2 c48213Mw2 = ng92.A07;
        C46100LqB c46100LqB = c48213Mw2.A02;
        if (c46100LqB.A04 == null) {
            c46100LqB.A04 = AnonymousClass002.A06();
            C48389N2c c48389N2cA00 = C48243Mxl.A00(autofillSharedJSBridgeProxy.A02, "FIRST_FORM_INTERACTION");
            c48389N2cA00.A06 = c48213Mw2.A02.A07;
            C24750yX.A0G(jSONObject, 0);
            try {
                JSONArray jSONArrayA0x = AbstractC44814L6t.A0x("allFields", jSONObject);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int length = jSONArrayA0x.length();
                for (int i = 0; i < length; i++) {
                    AbstractC44813L6s.A1B(arrayListA0t, jSONArrayA0x, i);
                }
                C0VB.A01(arrayListA0t);
                strJoin = TextUtils.join(", ", arrayListA0t);
            } catch (JSONException e) {
                NBY.A01.A02("AutofillSharedUtil", "Failed to parseAllFields", e, e);
                strJoin = null;
            }
            c48389N2cA00.A03 = strJoin;
            c48389N2cA00.A0B = A00(jSONObject);
            try {
                string5 = jSONObject.getString("selectedAutoCompleteTag");
            } catch (JSONException e2) {
                NBY.A01.A02("AutofillSharedUtil", "Failed to get autofill tag", e2, e2);
                string5 = null;
            }
            c48389N2cA00.A0C = string5;
            c48389N2cA00.A05 = autofillSharedJSBridgeProxy.A0F();
            c48389N2cA00.A02("selected_field_type", EnumC99524kr.A03.value);
            AbstractC48422N4k.A00(ng92, c48389N2cA00);
            ng92.A0D.A00.Ac6(AbstractC99644l3.A0R);
        }
        Intent intent = autofillSharedJSBridgeProxy.A01;
        if (intent != null && intent.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_DEBUG_KEY", false)) {
            LVK lvkA0D = BrowserLiteJSBridgeProxy.A0D(autofillSharedJSBridgeProxy);
            AbstractC165607oQ.A1G(lvkA0D != null ? lvkA0D.A03() : null, "requestAutofill", 0);
        }
        NG9 ng93 = autofillSharedJSBridgeProxy.A03;
        if (!NMV.A02(ng93)) {
            MbA.A00(ng93, C0RG.A0C);
            C48400N2s c48400N2s2 = ng93.A09;
            c48400N2s2.A02(numA00, "prompt_name", "NO_PROMPTED_AUTOFILL", 772805755);
            c48400N2s2.A01(numA00, 772805755);
            BTP btp = new BTP(EnumC46581MGk.A03, C0RG.A00);
            EnumC99524kr enumC99524kr = EnumC99524kr.A03;
            N4Z.A01(ng93, btp, enumC99524kr.value);
            AbstractC48723NNk.A04(ng93, btp, enumC99524kr.value);
            AbstractC48723NNk.A03(ng93, btp, C0RG.A0P, enumC99524kr.value);
            return;
        }
        int iIntValue = numA00 != null ? numA00.intValue() : 0;
        final Integer numValueOf = Integer.valueOf(iIntValue);
        c48400N2s.A00(772811721, iIntValue);
        if (!C18N.A1X(ng9.A0D.A00, 36311728004337415L)) {
            Bundle bundleA0G = autofillSharedJSBridgeProxy.A0E() == null ? C18N.A0G() : (Bundle) autofillSharedJSBridgeProxy.A0E().clone();
            bundleA0G.putInt("instanceKey", iIntValue);
            LVK lvkA0D2 = BrowserLiteJSBridgeProxy.A0D(autofillSharedJSBridgeProxy);
            Context contextA03 = lvkA0D2 != null ? lvkA0D2.A03() : null;
            String str = ((BrowserLiteJSBridgeProxy) autofillSharedJSBridgeProxy).A03;
            if (str == null) {
                C24750yX.A0O("name");
                throw C0RU.createAndThrow();
            }
            String strA0F = autofillSharedJSBridgeProxy.A0F();
            Bundle bundleA0G2 = C18N.A0G();
            if (jSONObject.has("callbackID")) {
                AbstractC44813L6s.A0q(bundleA0G2, "callbackID", jSONObject);
            }
            try {
                string = jSONObject.getString("selectedAutoCompleteTag");
            } catch (JSONException e3) {
                NBY.A01.A02("RequestAutofillJSBridgeCall", "Failed to get autofill tag", e3, e3);
                string = null;
            }
            try {
                JSONArray jSONArrayA0x2 = AbstractC44814L6t.A0x("autofillFields", jSONObject);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (int i2 = 0; i2 < jSONArrayA0x2.length(); i2++) {
                    AbstractC44813L6s.A1B(arrayListA0t2, jSONArrayA0x2, i2);
                }
                Collections.sort(arrayListA0t2);
                linkedHashSet = new LinkedHashSet(arrayListA0t2);
            } catch (JSONException e4) {
                NBY.A01.A02("RequestAutofillJSBridgeCall", "Failed to parseRequestedFields", e4, e4);
                linkedHashSet = null;
            }
            try {
                JSONArray jSONArrayA0x3 = AbstractC44814L6t.A0x("allFields", jSONObject);
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                for (int i3 = 0; i3 < jSONArrayA0x3.length(); i3++) {
                    AbstractC44813L6s.A1B(arrayListA0t3, jSONArrayA0x3, i3);
                }
                Collections.sort(arrayListA0t3);
                linkedHashSet2 = new LinkedHashSet(arrayListA0t3);
            } catch (JSONException e5) {
                NBY.A01.A02("RequestAutofillJSBridgeCall", "Failed to parseAllFields", e5, e5);
                linkedHashSet2 = null;
            }
            try {
                string2 = jSONObject.getString("eventType");
            } catch (JSONException e6) {
                NBY.A01.A02("RequestAutofillJSBridgeCall", "Failed to get select type", e6, e6);
                string2 = null;
            }
            HashMap mapA00 = RequestAutofillJSBridgeCall.A00(jSONObject);
            HashMap mapA01 = RequestAutofillJSBridgeCall.A01(jSONObject);
            RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData = new RequestAutofillJSBridgeCallData();
            requestAutofillJSBridgeCallData.A01 = string;
            requestAutofillJSBridgeCallData.A03 = linkedHashSet;
            requestAutofillJSBridgeCallData.A02 = linkedHashSet2;
            requestAutofillJSBridgeCallData.A00 = string2;
            requestAutofillJSBridgeCallData.A04 = mapA00;
            requestAutofillJSBridgeCallData.A05 = mapA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bundleA0G2.putParcelable("requestAutofillData", requestAutofillJSBridgeCallData);
            RequestAutofillJSBridgeCall requestAutofillJSBridgeCall = new RequestAutofillJSBridgeCall(contextA03, bundleA0G, bundleA0G2, str, "requestAutoFill", strA0F);
            BrowserLiteJSBridgeCallback browserLiteJSBridgeCallback = autofillSharedJSBridgeProxy.A04;
            NOT notA00 = NOT.A00();
            NOT.A01(new LUL(notA00, requestAutofillJSBridgeCall, browserLiteJSBridgeCallback), notA00);
            return;
        }
        String strA0F2 = autofillSharedJSBridgeProxy.A0F();
        C18P.A1I(jSONObject, strA0F2);
        try {
            string3 = jSONObject.getString("selectedAutoCompleteTag");
        } catch (JSONException unused) {
            string3 = null;
        }
        LinkedHashSet linkedHashSetA01 = A01(jSONObject);
        try {
            JSONArray jSONArrayA0x4 = AbstractC44814L6t.A0x("allFields", jSONObject);
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            int length2 = jSONArrayA0x4.length();
            for (int i4 = 0; i4 < length2; i4++) {
                String string6 = jSONArrayA0x4.getString(i4);
                C24750yX.A0C(string6);
                arrayListA0t4.add(string6);
            }
            C0VB.A01(arrayListA0t4);
            linkedHashSet3 = new LinkedHashSet(arrayListA0t4);
        } catch (JSONException unused2) {
            linkedHashSet3 = null;
        }
        try {
            string4 = jSONObject.getString("eventType");
        } catch (JSONException unused3) {
            string4 = null;
        }
        HashMap mapA002 = RequestAutofillJSBridgeCall.A00(jSONObject);
        HashMap mapA012 = RequestAutofillJSBridgeCall.A01(jSONObject);
        C99424kh c99424kh = ng9.A0D;
        Set setA04 = null;
        if (C18N.A1X(c99424kh.A00, 36311728009580359L)) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(jSONObject.getString("tagToIdsAndValueMap"));
                Iterator<String> itKeys = jSONObjectA18.keys();
                C24750yX.A0C(itKeys);
                C07990De c07990DeA0C = C0K9.A0C(itKeys);
                L9C l9c = new L9C(jSONObjectA18, 40);
                C19650oS c19650oS = C19650oS.A00;
                C24750yX.A0G(c19650oS, 3);
                C20840qc c20840qc = new C20840qc();
                c20840qc.A02 = c07990DeA0C;
                c20840qc.A01 = l9c;
                c20840qc.A00 = c19650oS;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                setA04 = C09O.A04(c20840qc);
            } catch (JSONException unused4) {
                setA04 = null;
            }
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c99424kh.A00;
        LinkedHashSet linkedHashSet4 = null;
        if (mobileConfigUnsafeContext.Ac4(36311728009580359L)) {
            try {
                JSONArray jSONArrayA0x5 = AbstractC44814L6t.A0x("autofillFields", jSONObject);
                int length3 = jSONArrayA0x5.length();
                ArrayList arrayListA0u = AnonymousClass001.A0u(length3);
                for (int i5 = 0; i5 < length3; i5++) {
                    AbstractC44813L6s.A1B(arrayListA0u, jSONArrayA0x5, i5);
                }
                List listA0l = AbstractC12100Xa.A0l(arrayListA0u);
                JSONObject jSONObjectA182 = C18N.A18(jSONObject.getString("tagToIdsAndValueMap"));
                C18160ll c18160llA0H = AbstractC12100Xa.A0H(listA0l);
                L9C l9c2 = new L9C(jSONObjectA182, 41);
                C19650oS c19650oS2 = C19650oS.A00;
                C24750yX.A0G(c19650oS2, 3);
                C20840qc c20840qc2 = new C20840qc();
                c20840qc2.A02 = c18160llA0H;
                c20840qc2.A01 = l9c2;
                c20840qc2.A00 = c19650oS2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                C09O.A0B(linkedHashSetA1B, c20840qc2);
                linkedHashSet4 = linkedHashSetA1B;
            } catch (JSONException unused5) {
            }
        }
        String strOptString = null;
        if (mobileConfigUnsafeContext.Ac4(36311728009580359L)) {
            try {
                strOptString = C18N.A18(jSONObject.getString("selectedFieldIdAndValue")).optString("selectedUid", null);
            } catch (JSONException unused6) {
            }
        }
        C48213Mw2 c48213Mw22 = ng9.A07;
        C24750yX.A0G(c48213Mw22, 0);
        C46103LqF c46103LqF = c48213Mw22.A04;
        c46103LqF.A03 = string3;
        c46103LqF.A0H = linkedHashSetA01;
        c46103LqF.A0B = linkedHashSet3;
        c46103LqF.A02 = string4;
        c46103LqF.A08 = mapA002;
        c46103LqF.A09 = mapA012;
        c46103LqF.A0D = setA04;
        c46103LqF.A0I = linkedHashSet4;
        c46103LqF.A06 = strOptString;
        String string7 = jSONObject.getString("callbackID");
        C46094Lq3 c46094Lq3 = c48213Mw22.A00;
        c46094Lq3.A01 = string7;
        c46094Lq3.A00 = "requestAutoFill";
        c46094Lq3.A02 = strA0F2;
        new LWT(new OTH() { // from class: X.Ngf
            @Override // p000X.OTH
            public final void CQR(List list) {
                AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy2 = this.A00;
                Integer num2 = numValueOf;
                NG9 ng94 = autofillSharedJSBridgeProxy2.A03;
                List listA05 = C100314mH.A05(ng94, list);
                C48400N2s c48400N2s3 = ng94.A09;
                c48400N2s3.A02(num2, "IsOnMainThread SkipLoop", AbstractC10760Rg.A1D("", AbstractC165637oT.A1V()), 772811721);
                c48400N2s3.A01(num2, 772811721);
                N4Q.A01(ng94, num2, listA05);
            }
        }, ng9.A0C, 0).A01(new Void[0]);
    }

    public static void A07(AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy, JSONObject jSONObject) throws JSONException {
        if (A0C(autofillSharedJSBridgeProxy)) {
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            mapA0w2.put("DETECTION_SOURCE", "jsSdk");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("autofillAppliedStatuses");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    mapA0w2.put(jSONObject2.getString("autoCompleteTag"), jSONObject2.getString("autofillStatus"));
                }
            } catch (JSONException e) {
                C18960nH.A0H("AutofillSharedJSBridgeProxy", "Exception parsing autofillAppliedStatusesV2 call", e);
                NG9 ng9 = autofillSharedJSBridgeProxy.A03;
                BTP btp = ng9.A07.A08.A00;
                Integer num = C0RG.A0Y;
                N4W.A01(ng9, btp, num, num);
            }
            mapA0w.put("autofillAppliedStatuses", new Gson().A09(mapA0w2, mapA0w2.getClass()));
            C48243Mxl c48243Mxl = autofillSharedJSBridgeProxy.A02;
            NG9 ng92 = (NG9) c48243Mxl.A00.get();
            if (ng92 != null) {
                C48389N2c c48389N2cA00 = C48243Mxl.A00(c48243Mxl, "AUTOFILL_APPLY_COMPLETED");
                Map mapA0w3 = c48389N2cA00.A0G;
                if (mapA0w3 == null) {
                    mapA0w3 = AnonymousClass001.A0w();
                    c48389N2cA00.A0G = mapA0w3;
                }
                mapA0w3.putAll(mapA0w);
                C48213Mw2 c48213Mw2 = ng92.A07;
                C46103LqF c46103LqF = c48213Mw2.A04;
                c48389N2cA00.A03 = AbstractC47057Mbb.A00(c46103LqF.A0B);
                c48389N2cA00.A04 = AbstractC48725NNn.A00(c48213Mw2);
                c48389N2cA00.A0B = AbstractC47057Mbb.A00(c46103LqF.A0H);
                NOT.A00().A07(ng92.A01, c48389N2cA00.A01().A00());
            }
            NG9 ng93 = autofillSharedJSBridgeProxy.A03;
            N4W.A00(ng93, ng93.A07.A08.A00);
        }
    }

    public static void A08(AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy, JSONObject jSONObject) {
        if (A0C(autofillSharedJSBridgeProxy)) {
            String strOptString = jSONObject.optString("action");
            HashMap mapA0q = AbstractC44811L6q.A0q(jSONObject.optString("fieldName"), jSONObject.optString("fieldNameScenario"));
            if (!strOptString.equals("FILL_FIELD_END") && !strOptString.equals("EDIT_FIELD_END")) {
                throw AnonymousClass001.A0L("Notify focus out event action is not supported");
            }
            NG9 ng9 = autofillSharedJSBridgeProxy.A03;
            C24750yX.A0G(ng9, 0);
            NHE.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, mapA0q, false), NQJ.A00(ng9.A07, ng9.A0D), ng9, null, strOptString);
        }
    }

    public static void A09(AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy, JSONObject jSONObject) throws JSONException {
        if (A0C(autofillSharedJSBridgeProxy)) {
            NG9 ng9 = autofillSharedJSBridgeProxy.A03;
            boolean zA0V = C24750yX.A0V(ng9, jSONObject);
            String string = jSONObject.getString("nextContactFieldId");
            boolean z = jSONObject.getBoolean("isPopulated");
            if (string == null || z) {
                return;
            }
            Integer num = C0RG.A00;
            C24750yX.A0G(num, zA0V ? 1 : 0);
            BTP btp = new BTP(EnumC46581MGk.A09, num);
            C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, C0RG.A0C, C0RG.A02, num, C0RG.A0N);
            c99544ktA00.A01("proactive_prompts_scroll_type", "scroll_to_first_unfilled_contact");
            AbstractC47038MbI.A00(c99544ktA00, btp);
            AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
            AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
            NG9.A01(ng9, c99544ktA00);
        }
    }

    public static final void A0A(NG9 ng9, BTP btp) {
        C24750yX.A0G(ng9, 0);
        C46100LqB c46100LqB = ng9.A07.A02;
        if (c46100LqB.A04 == null && c46100LqB.A05 == null) {
            return;
        }
        Integer num = C0RG.A01;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num, C0RG.A0j, num, C0RG.A0N);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        NG9.A01(ng9, c99544ktA00);
    }

    private void A0B(String str) throws JSONException {
        LVK lvkA0D = BrowserLiteJSBridgeProxy.A0D(this);
        if (lvkA0D != null) {
            lvkA0D.A03();
            this.A06 = C18O.A0e();
            C46100LqB c46100LqB = this.A03.A07.A02;
            c46100LqB.A04 = null;
            this.A00 = 0;
            c46100LqB.A07 = C18O.A0e();
            String strA0F = A0F();
            String str2 = this.A05;
            String str3 = this.A06;
            C24750yX.A0G(str, 0);
            C18P.A1I(str3, str2);
            JSONObject jSONObjectA18 = C18N.A18(str);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("nonce", str3);
            String strA0r = AbstractC44810L6p.A0r("callbackID", jSONObjectA18);
            String string = jSONObjectA15.toString();
            MXV mxv = new MXV();
            mxv.A03 = str2;
            mxv.A00 = strA0r;
            mxv.A01 = string;
            mxv.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LVK lvkA0D2 = BrowserLiteJSBridgeProxy.A0D(this);
            if (lvkA0D2 != null) {
                lvkA0D2.A0B(new OFJ(this, mxv, lvkA0D2, strA0F, str2));
            }
        }
    }

    public static boolean A0C(AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy) {
        NG9 ng9 = autofillSharedJSBridgeProxy.A03;
        return AbstractC47061Mbf.A00(ng9.A07, ng9.A0D);
    }

    @JavascriptInterface
    public void autofillAppliedStatusesV2(String str) throws JSONException {
        JSONObject jSONObjectA02;
        if (!A0C(this) || (jSONObjectA02 = A02(str)) == null) {
            return;
        }
        A07(this, jSONObjectA02);
    }

    @JavascriptInterface
    public void formSubmitted(String str) {
        if (!A0C(this) || A02(str) == null) {
            return;
        }
        A03(this);
    }

    @JavascriptInterface
    public void getNonce(String str) throws JSONException {
        if (A0C(this)) {
            A0B(str);
        }
    }

    @JavascriptInterface
    public void initializeCallbackHandler(String str) {
        try {
            if (A0C(this)) {
                this.A05 = C18N.A18(str).getString("name");
                A0B(str);
                Integer num = C0RG.A00;
                HashMap mapA0w = AnonymousClass001.A0w();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                mapA0w2.put("jsExperimentName", "set_autofill_notify_focus_event_enabled");
                Boolean boolA0K = AnonymousClass001.A0K();
                mapA0w2.put("jsExperimentValue", boolA0K);
                HashMap mapA0w3 = AnonymousClass001.A0w();
                mapA0w3.put("jsExperimentName", "set_autofill_contact_dropdowns_enabled");
                mapA0w3.put("jsExperimentValue", boolA0K);
                HashMap mapA0w4 = AnonymousClass001.A0w();
                mapA0w4.put("jsExperimentName", "use_contact_js_autofill_input_setter_v2");
                mapA0w4.put("jsExperimentValue", boolA0K);
                HashMap mapA0w5 = AnonymousClass001.A0w();
                mapA0w5.put("jsExperimentName", "enable_contact_softkeyboard");
                mapA0w5.put("jsExperimentValue", boolA0K);
                HashMap mapA0w6 = AnonymousClass001.A0w();
                mapA0w6.put("jsExperimentName", "notify_android_for_form_submission");
                mapA0w6.put("jsExperimentValue", boolA0K);
                HashMap mapA0w7 = AnonymousClass001.A0w();
                mapA0w7.put("jsExperimentName", "enable_proactive_prompts_scroll");
                AbstractC93734aB.A1U("jsExperimentValue", mapA0w7, AbstractC44810L6p.A1T(this.A03.A0D, AbstractC99644l3.A0H));
                HashMap mapA0w8 = AnonymousClass001.A0w();
                mapA0w8.put("jsExperimentName", "proactive_prompts_helium_scroll_delay_ms");
                AbstractC93734aB.A1T("jsExperimentValue", mapA0w8, C18N.A0B(this.A03.A0D.A00, 36593202983666975L));
                HashMap mapA0w9 = AnonymousClass001.A0w();
                mapA0w9.put("jsExperimentName", "enable_billing_autofill");
                AbstractC93734aB.A1U("jsExperimentValue", mapA0w9, AbstractC44811L6q.A1W(this.A03.A0D, AbstractC99644l3.A06));
                HashMap mapA0w10 = AnonymousClass001.A0w();
                mapA0w10.put("jsExperimentName", "avoid_autofill_honeypot");
                AbstractC93734aB.A1U("jsExperimentValue", mapA0w10, AbstractC44810L6p.A1T(this.A03.A0D, AbstractC99644l3.A01));
                HashMap mapA0w11 = AnonymousClass001.A0w();
                mapA0w11.put("jsExperimentName", "check_in_layout_viewport");
                AbstractC93734aB.A1U("jsExperimentValue", mapA0w11, AbstractC44810L6p.A1T(this.A03.A0D, AbstractC99644l3.A02));
                HashMap mapA0w12 = AnonymousClass001.A0w();
                mapA0w12.put("jsExperimentName", "check_visibility");
                AbstractC93734aB.A1U("jsExperimentValue", mapA0w12, AbstractC44810L6p.A1T(this.A03.A0D, AbstractC99644l3.A04));
                HashMap mapA0w13 = AnonymousClass001.A0w();
                mapA0w13.put("jsExperimentName", "check_opacity");
                AbstractC93734aB.A1U("jsExperimentValue", mapA0w13, AbstractC44810L6p.A1T(this.A03.A0D, AbstractC99644l3.A03));
                HashMap mapA0w14 = AnonymousClass001.A0w();
                mapA0w14.put("jsExperimentName", "enable_prompting_after_accept_using_soft_keyboard");
                mapA0w14.put("jsExperimentValue", C18P.A0b(this.A03.A0D.A00, 36311728008335157L));
                HashMap mapA0w15 = AnonymousClass001.A0w();
                mapA0w15.put("jsExperimentName", "enable_autofill_js_form_element_detection");
                mapA0w15.put("jsExperimentValue", C18P.A0b(this.A03.A0D.A00, 36311728009187138L));
                HashMap mapA0w16 = AnonymousClass001.A0w();
                mapA0w16.put("jsExperimentName", "enable_prompt_prefilled_fields_using_soft_keyboard");
                mapA0w16.put("jsExperimentValue", C18P.A0b(this.A03.A0D.A00, 36311728010104649L));
                AbstractC44815L6u.A1K(mapA0w2, mapA0w3, mapA0w4, mapA0w5, arrayListA0t);
                arrayListA0t.add(mapA0w6);
                HashMap mapA0w17 = AnonymousClass001.A0w();
                mapA0w17.put("jsExperimentName", "contact_data_quality");
                AbstractC93734aB.A1U("jsExperimentValue", mapA0w17, false);
                AbstractC44815L6u.A1K(mapA0w17, mapA0w7, mapA0w8, mapA0w10, arrayListA0t);
                AbstractC44815L6u.A1K(mapA0w11, mapA0w12, mapA0w13, mapA0w9, arrayListA0t);
                arrayListA0t.add(mapA0w14);
                arrayListA0t.add(mapA0w15);
                arrayListA0t.add(mapA0w16);
                mapA0w.put("jsExperiments", arrayListA0t);
                A05(this, num, new Gson().A09(mapA0w, mapA0w.getClass()));
            }
        } catch (JSONException e) {
            C18960nH.A0H("AutofillSharedJSBridgeProxy", "Exception parsing initializeCallbackHandler call", e);
        }
    }

    @JavascriptInterface
    public void notifyAutofillFocusoutEventV2(String str) {
        JSONObject jSONObjectA02;
        if (!A0C(this) || (jSONObjectA02 = A02(str)) == null) {
            return;
        }
        A08(this, jSONObjectA02);
    }

    @JavascriptInterface
    public void proactivePromptsContactAutofillCallback(String str) throws JSONException {
        JSONObject jSONObjectA02;
        if (!A0C(this) || (jSONObjectA02 = A02(str)) == null) {
            return;
        }
        A09(this, jSONObjectA02);
    }

    @JavascriptInterface
    public void requestAutoFill(String str) throws JSONException {
        if (A0C(this)) {
            NG9 ng9 = this.A03;
            C48400N2s c48400N2s = ng9.A09;
            Integer numA00 = c48400N2s.A00(772805755, 0);
            c48400N2s.A00(772816852, numA00 != null ? numA00.intValue() : 0);
            JSONObject jSONObjectA02 = A02(str);
            if (jSONObjectA02 != null) {
                if (AbstractC44810L6p.A1T(c48400N2s.A00, AbstractC99644l3.A05) && numA00 != null) {
                    c48400N2s.A01.markerEnd(772816852, numA00.intValue(), (short) 2);
                }
                A06(this, numA00, jSONObjectA02);
                return;
            }
            MbA.A00(ng9, C0RG.A01);
            c48400N2s.A02(numA00, "prompt_name", "NO_PROMPTED_AUTOFILL", 772805755);
            c48400N2s.A01(numA00, 772805755);
            c48400N2s.A02(numA00, "nonce_error", str.contains("nonce") ? "mismatched_nonce" : "no_nonce", 772816852);
            if (AbstractC44810L6p.A1T(c48400N2s.A00, AbstractC99644l3.A05) && numA00 != null) {
                c48400N2s.A01.markerEnd(772816852, numA00.intValue(), (short) 3);
            }
            BTP btp = new BTP(EnumC46581MGk.A03, C0RG.A00);
            EnumC99524kr enumC99524kr = EnumC99524kr.A03;
            N4Z.A01(ng9, btp, enumC99524kr.value);
            AbstractC48723NNk.A04(ng9, btp, enumC99524kr.value);
            AbstractC48723NNk.A03(ng9, btp, C0RG.A0L, enumC99524kr.value);
        }
    }

    @JavascriptInterface
    public void saveAutofillData(String str) throws JSONException {
        if (A0C(this)) {
            BTP btp = new BTP(EnumC46581MGk.A05, C0RG.A00);
            JSONObject jSONObjectA02 = A02(str);
            if (jSONObjectA02 == null) {
                NNj.A04(this.A03, btp, C0RG.A0Y);
            } else {
                A04(this, btp, jSONObjectA02);
            }
        }
    }

    @JavascriptInterface
    public void selectedContactFieldTag(String str) {
    }

    public final class AutofillJSBridgeCallback extends Binder implements BrowserLiteJSBridgeCallback {
        public AutofillJSBridgeCallback() {
            this();
            C0DX.A09(1344741880, C0DX.A03(2070390607));
        }

        @Override // com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback
        public void BsY(Bundle bundle, BrowserLiteJSBridgeCall browserLiteJSBridgeCall, int i) {
            Set setA0x;
            Set setA0x2;
            Map map;
            Map map2;
            RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData;
            Map map3;
            ImmutableMap immutableMapCopyOf;
            RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData2;
            Map map4;
            ImmutableMap immutableMapCopyOf2;
            RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData3;
            LinkedHashSet linkedHashSet;
            RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData4;
            Map map5;
            ImmutableMap immutableMapCopyOf3;
            int iA03 = C0DX.A03(-976148486);
            if (browserLiteJSBridgeCall.A05.equals("requestAutoFill")) {
                RequestAutofillJSBridgeCall requestAutofillJSBridgeCall = new RequestAutofillJSBridgeCall(browserLiteJSBridgeCall.A00, browserLiteJSBridgeCall.A01, browserLiteJSBridgeCall.A02, browserLiteJSBridgeCall.A04, "requestAutoFill", browserLiteJSBridgeCall.A06);
                NG9 ng9 = AutofillSharedJSBridgeProxy.this.A03;
                C48213Mw2 c48213Mw2 = ng9.A07;
                C99424kh c99424kh = ng9.A0D;
                C18P.A1I(c48213Mw2, c99424kh);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c99424kh.A00;
                String strA1A = null;
                if (!mobileConfigUnsafeContext.Ac4(36311728009580359L) || (requestAutofillJSBridgeCallData4 = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData")) == null || (map5 = requestAutofillJSBridgeCallData4.A05) == null || (immutableMapCopyOf3 = ImmutableMap.copyOf(map5)) == null) {
                    setA0x = null;
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator itA15 = ECH.A15(immutableMapCopyOf3);
                    while (itA15.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA15);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        Map map6 = (Map) entryA13.getValue();
                        ArrayList arrayListA11 = ECH.A11(map6);
                        Iterator itA12 = AnonymousClass001.A12(map6);
                        while (itA12.hasNext()) {
                            Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                            arrayListA11.add(new BRZ(AnonymousClass001.A0j(entryA132), AnonymousClass001.A0i(entryA132), strA0j, 0));
                        }
                        AbstractC11850Vz.A05(arrayListA11, arrayListA0t);
                    }
                    setA0x = AbstractC12100Xa.A0x(arrayListA0t);
                }
                if (!mobileConfigUnsafeContext.Ac4(36311728009580359L) || (requestAutofillJSBridgeCallData2 = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData")) == null || (map4 = requestAutofillJSBridgeCallData2.A05) == null || (immutableMapCopyOf2 = ImmutableMap.copyOf(map4)) == null || (requestAutofillJSBridgeCallData3 = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData")) == null || (linkedHashSet = requestAutofillJSBridgeCallData3.A03) == null) {
                    setA0x2 = null;
                } else {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    Iterator itA152 = ECH.A15(immutableMapCopyOf2);
                    while (itA152.hasNext()) {
                        Map.Entry entryA133 = AnonymousClass001.A13(itA152);
                        if (linkedHashSet.contains(entryA133.getKey())) {
                            AbstractC93754aD.A1P(linkedHashMapA10, entryA133);
                        }
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                    while (itA10.hasNext()) {
                        Map.Entry entryA134 = AnonymousClass001.A13(itA10);
                        String strA0j2 = AnonymousClass001.A0j(entryA134);
                        Map map7 = (Map) entryA134.getValue();
                        ArrayList arrayListA112 = ECH.A11(map7);
                        Iterator itA122 = AnonymousClass001.A12(map7);
                        while (itA122.hasNext()) {
                            Map.Entry entryA135 = AnonymousClass001.A13(itA122);
                            arrayListA112.add(new BRZ(AnonymousClass001.A0j(entryA135), AnonymousClass001.A0i(entryA135), strA0j2, 0));
                        }
                        AbstractC11850Vz.A05(arrayListA112, arrayListA0t2);
                    }
                    setA0x2 = AbstractC12100Xa.A0x(arrayListA0t2);
                }
                if (mobileConfigUnsafeContext.Ac4(36311728009580359L) && (requestAutofillJSBridgeCallData = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData")) != null && (map3 = requestAutofillJSBridgeCallData.A04) != null && (immutableMapCopyOf = ImmutableMap.copyOf(map3)) != null) {
                    strA1A = AbstractC165607oQ.A1A(immutableMapCopyOf, "selectedUid");
                }
                RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData5 = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData");
                String str = requestAutofillJSBridgeCallData5 == null ? null : requestAutofillJSBridgeCallData5.A01;
                RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData6 = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData");
                LinkedHashSet linkedHashSet2 = requestAutofillJSBridgeCallData6 == null ? null : requestAutofillJSBridgeCallData6.A03;
                RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData7 = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData");
                LinkedHashSet linkedHashSet3 = requestAutofillJSBridgeCallData7 == null ? null : requestAutofillJSBridgeCallData7.A02;
                RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData8 = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData");
                String str2 = requestAutofillJSBridgeCallData8 == null ? null : requestAutofillJSBridgeCallData8.A00;
                RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData9 = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData");
                ImmutableMap immutableMapCopyOf4 = (requestAutofillJSBridgeCallData9 == null || (map2 = requestAutofillJSBridgeCallData9.A04) == null) ? null : ImmutableMap.copyOf(map2);
                RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData10 = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData");
                ImmutableMap immutableMapCopyOf5 = (requestAutofillJSBridgeCallData10 == null || (map = requestAutofillJSBridgeCallData10.A05) == null) ? null : ImmutableMap.copyOf(map);
                C46103LqF c46103LqF = c48213Mw2.A04;
                c46103LqF.A03 = str;
                c46103LqF.A0H = linkedHashSet2;
                c46103LqF.A0B = linkedHashSet3;
                c46103LqF.A02 = str2;
                c46103LqF.A08 = immutableMapCopyOf4;
                c46103LqF.A09 = immutableMapCopyOf5;
                c46103LqF.A0D = setA0x;
                c46103LqF.A0I = setA0x2;
                c46103LqF.A06 = strA1A;
                String strAdQ = requestAutofillJSBridgeCall.AdQ();
                String str3 = requestAutofillJSBridgeCall.A05;
                C24750yX.A0C(str3);
                String str4 = requestAutofillJSBridgeCall.A06;
                C24750yX.A0C(str4);
                C46094Lq3 c46094Lq3 = c48213Mw2.A00;
                c46094Lq3.A01 = strAdQ;
                c46094Lq3.A00 = str3;
                c46094Lq3.A02 = str4;
                Integer numValueOf = Integer.valueOf(requestAutofillJSBridgeCall.A01.getInt("instanceKey", 0));
                List listA05 = C100314mH.A05(ng9, bundle.getStringArrayList("BrowserLiteIntent.EXTRA_AUTOFILL_ENTRY_JSON_STRINGS"));
                C48400N2s c48400N2s = ng9.A09;
                c48400N2s.A02(numValueOf, "IsOnMainThread Callback", AbstractC10760Rg.A1D("", AbstractC165637oT.A1V()), 772811721);
                c48400N2s.A01(numValueOf, 772811721);
                N4Q.A01(ng9, numValueOf, listA05);
            }
            C0DX.A09(-779279474, iA03);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(1732348154, C0DX.A03(413663211));
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            int i3;
            int iA03 = C0DX.A03(-1509431087);
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback");
                    if (i == 1) {
                        BsY((Bundle) AnonymousClass002.A07(parcel, Bundle.CREATOR), (BrowserLiteJSBridgeCall) AnonymousClass002.A07(parcel, BrowserLiteJSBridgeCall.CREATOR), parcel.readInt());
                        parcel2.writeNoException();
                        i3 = 384085702;
                        C0DX.A09(i3, iA03);
                        return true;
                    }
                } else if (i == 1598968902) {
                    parcel2.writeString("com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback");
                    i3 = -71467715;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            }
            boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            C0DX.A09(1267340153, iA03);
            return zOnTransact;
        }

        public AutofillJSBridgeCallback() {
            int iA03 = C0DX.A03(599535604);
            attachInterface(this, "com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback");
            C0DX.A09(1238850474, iA03);
        }
    }
}
