package com.facebook.caa.shared.passkey;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.credentials.CredentialManager;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC23750vr;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44960LEj;
import p000X.AbstractC63672uT;
import p000X.AbstractC79343mQ;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass062;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22389Akp;
import p000X.C22460Am0;
import p000X.C22W;
import p000X.C22X;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C36443HSz;
import p000X.C36624HaZ;
import p000X.C44871L9k;
import p000X.C44961LEk;
import p000X.C45013LKa;
import p000X.C45015LKj;
import p000X.C46084Lpl;
import p000X.C46090Lpv;
import p000X.C463021w;
import p000X.C48302Myu;
import p000X.COT;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44543KyP;
import p000X.LEX;
import p000X.LKY;
import p000X.LKf;
import p000X.LKh;
import p000X.LKi;
import p000X.M7X;
import p000X.MGX;
import p000X.MH0;
import p000X.MH6;
import p000X.MMD;
import p000X.MME;
import p000X.MNN;
import p000X.MYW;
import p000X.MZA;
import p000X.Ma7;
import p000X.NC1;
import p000X.NE0;
import p000X.S8J;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PasskeyService {
    public static final C44961LEk A08;
    public final Context A00;
    public final CredentialManager A01;
    public final C36624HaZ A02;
    public final InterfaceC44543KyP A03;
    public final InterfaceC44543KyP A04;
    public final InterfaceC44543KyP A05;
    public final Map A06;
    public final InterfaceC44543KyP A07;

    static {
        C44961LEk c44961LEkA00 = AbstractC44960LEj.A00(AbstractC44811L6q.A0n(AbstractC44812L6r.A1Z("do_not_use_for_real_derivation"), 0));
        if (c44961LEkA00 == null) {
            throw AnonymousClass001.A0O();
        }
        A08 = c44961LEkA00;
    }

    public PasskeyService(Context context, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, InterfaceC44543KyP interfaceC44543KyP4, Map map) {
        this.A00 = context;
        this.A02 = c36624HaZ;
        this.A05 = interfaceC44543KyP;
        this.A07 = interfaceC44543KyP2;
        this.A03 = interfaceC44543KyP3;
        this.A04 = interfaceC44543KyP4;
        this.A06 = map;
        this.A01 = new LEX(context);
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 3;
        }
    }

    public static final C44871L9k A01(PasskeyService passkeyService, String str) {
        String string;
        try {
            string = C18N.A18(str).getString("rawId");
        } catch (JSONException e) {
            C18960nH.A0Q("PasskeyService", e, "extractCredentialId: Failed to parse json");
            string = null;
        }
        if (string != null) {
            C24750yX.A0G(str, 0);
            try {
                JSONObject jSONObjectA18 = C18N.A18(str);
                JSONObject jSONObjectOptJSONObject = jSONObjectA18.optJSONObject("clientExtensionResults");
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.remove("prf");
                }
                String string2 = jSONObjectA18.toString();
                if (string2 != null) {
                    Charset charset = AnonymousClass062.A05;
                    String strA0n = AbstractC44811L6q.A0n(AbstractC93744aC.A1Z(string2, charset), 11);
                    C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                    Integer num = C0RG.A00;
                    c36443HSzA0Y.A04(string, A00(num));
                    c36443HSzA0Y.A04(strA0n, A00(C0RG.A01));
                    c36443HSzA0Y.A04("noop", A00(C0RG.A0C));
                    int iA00 = A00(C0RG.A0N);
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    Iterator itA12 = AnonymousClass001.A12(passkeyService.A06);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        Object key = entryA13.getKey();
                        boolean zA1U = AnonymousClass001.A1U(entryA13.getValue());
                        if (C24750yX.areEqual(key, num.intValue() != 0 ? "prefer_immediately_available_credentials" : "device_key_signature") && zA1U) {
                            M7X m7x = new M7X("autofill_key");
                            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                            jSONObjectA152.put("pub", AbstractC44812L6r.A16(m7x.A02()));
                            jSONObjectA152.put("sig", m7x.A01(AbstractC93744aC.A1Z(string2, charset)));
                            jSONArrayA12.put(jSONObjectA152);
                            M7X m7x2 = new M7X(((FbUserSessionImpl) C18P.A0K()).A00);
                            JSONObject jSONObjectA153 = AnonymousClass001.A15();
                            jSONObjectA153.put("pub", AbstractC44812L6r.A16(m7x2.A02()));
                            jSONObjectA153.put("sig", m7x2.A01(AbstractC93744aC.A1Z(string2, charset)));
                            jSONArrayA12.put(jSONObjectA153);
                            jSONObjectA15.put("device_key_signature_ext", jSONArrayA12);
                        }
                    }
                    return AbstractC44810L6p.A0a(c36443HSzA0Y, AbstractC44811L6q.A0n(AbstractC93744aC.A1Z(C24750yX.A03(jSONObjectA15), charset), 11), iA00);
                }
            } catch (JSONException e2) {
                C18960nH.A0Q("PasskeyUtil", e2, "toJSONObject: Failed to parse json");
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0089, code lost:
    
        if (r1 != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(PasskeyService passkeyService, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C22460Am0 c22460Am0;
        InterfaceC44543KyP interfaceC44543KyP;
        if (C22460Am0.A02(14, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(passkeyService, interfaceC09350Kg, 14);
            }
        }
        Object obj = c22460Am0.A02;
        Object obj2 = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return obj;
            }
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            c22460Am0.A01 = passkeyService;
            c22460Am0.A00 = 1;
            Object objInvoke = function1.invoke(c22460Am0);
            return objInvoke == obj2 ? obj2 : objInvoke;
        } catch (Exception e) {
            C18960nH.A0Q("PasskeyService", e, "handleCredentialException");
            if (e instanceof C45015LKj) {
                interfaceC44543KyP = passkeyService.A04;
            } else {
                if (!(e instanceof LKf)) {
                    if ((e instanceof C45013LKa) || (e instanceof MME)) {
                        String str = C0RG.A01.intValue() != 0 ? "prefer_immediately_available_credentials" : "device_key_signature";
                        Map map = passkeyService.A06;
                        if (map.containsKey(str)) {
                            boolean z = C18O.A1Y(map.get(str), true);
                        }
                        return null;
                    }
                    A05(passkeyService, e);
                    return null;
                }
                interfaceC44543KyP = passkeyService.A03;
            }
            if (interfaceC44543KyP != null) {
                A04(passkeyService, AbstractC44812L6r.A0v(), interfaceC44543KyP);
            }
            return null;
        }
    }

    public static String A03(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "device_key_pubs";
            case 1:
                return "fdid";
            case 2:
                return "app_id";
            case 3:
                return "challenge";
            case 4:
                return "payments_cc_e2ee_pub";
            default:
                return C18M.A00(8);
        }
    }

    public static final void A04(PasskeyService passkeyService, C44871L9k c44871L9k, InterfaceC44543KyP interfaceC44543KyP) {
        if (interfaceC44543KyP != null) {
            AbstractC42681u7.A02(null, null, new C22389Akp(passkeyService, interfaceC44543KyP, c44871L9k, (InterfaceC09350Kg) null, 31), AbstractC43061un.A01(AbstractC43031uk.A00()), 3);
        }
    }

    public static final void A05(PasskeyService passkeyService, Exception exc) {
        long j;
        C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
        switch ((exc instanceof C45013LKa ? C0RG.A01 : exc instanceof S8J ? C0RG.A0C : exc instanceof LKY ? C0RG.A1O : exc instanceof MMD ? C0RG.A0N : exc instanceof LKh ? C0RG.A0Y : exc instanceof LKi ? C0RG.A0j : exc instanceof C45015LKj ? C0RG.A0u : exc instanceof MME ? C0RG.A15 : exc instanceof COT ? C0RG.A1G : C0RG.A00).intValue()) {
            case 0:
                j = 0;
                break;
            case 1:
                j = 1;
                break;
            case 2:
                j = 2;
                break;
            case 3:
                j = 3;
                break;
            case 4:
                j = 4;
                break;
            case 5:
                j = 5;
                break;
            case 6:
                j = 6;
                break;
            case 7:
                j = 7;
                break;
            case 8:
                j = 8;
                break;
            default:
                j = 9;
                break;
        }
        c36443HSzA0Y.A02(Long.valueOf(j));
        c36443HSzA0Y.A03(AbstractC10760Rg.A1C("Passkey Service Exception: ", exc));
        A04(passkeyService, c36443HSzA0Y.A01(), passkeyService.A07);
    }

    public static final void A06(C46090Lpv c46090Lpv, String str, boolean z) {
        C48302Myu c48302Myu;
        boolean z2;
        Object objA00;
        Object obj;
        JSONObject jSONObjectOptJSONObject;
        String string;
        byte[] bArrDecode;
        String str2 = ((FbUserSessionImpl) C18P.A0K()).A00;
        try {
            String string2 = C18N.A18(str).getString("rawId");
            if (string2 == null || (c48302Myu = (C48302Myu) C272118f.A01(82324)) == null) {
                return;
            }
            if (AbstractC44814L6t.A1W(A08, String.valueOf(c46090Lpv != null ? c46090Lpv.A00 : null))) {
                return;
            }
            SharedPreferences.Editor editorEdit = c48302Myu.A00.edit();
            C24750yX.A0F(editorEdit);
            Map mapA00 = C48302Myu.A00(c48302Myu);
            boolean zA0Q = C24750yX.A0Q(0, editorEdit, mapA00);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA12 = AnonymousClass001.A12(mapA00);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C46084Lpl c46084Lpl = (C46084Lpl) entryA13.getKey();
                if (C24750yX.areEqual(c46084Lpl.A03, str2) && C24750yX.areEqual(c46084Lpl.A02, string2)) {
                    AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
                }
            }
            Iterator itA0t = C18O.A0t(linkedHashMapA10);
            while (itA0t.hasNext()) {
                editorEdit.remove(((C46084Lpl) itA0t.next()).A00());
            }
            editorEdit.apply();
            if (z) {
                C24750yX.A0G(str, 0);
                z2 = true;
            } else {
                z2 = false;
                C24750yX.A0G(str, 0);
            }
            C463021w c463021w = new C463021w();
            try {
            } catch (AbstractC79343mQ e) {
                objA00 = AbstractC63672uT.A00(c463021w, e);
            } catch (Throwable th) {
                c463021w.A00();
                Ma7.A00(th);
                throw th;
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = C18N.A18(str).optJSONObject("clientExtensionResults");
                if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("prf")) == null) {
                    c463021w.Cka(MGX.A04);
                } else if (!z2 || jSONObjectOptJSONObject.optBoolean("enabled")) {
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("results");
                    if (jSONObjectOptJSONObject3 == null || !jSONObjectOptJSONObject3.has("first") || (string = jSONObjectOptJSONObject3.getString("first")) == null) {
                        c463021w.Cka(MGX.A02);
                    } else {
                        try {
                            bArrDecode = Base64.decode(string, 11);
                        } catch (IllegalArgumentException unused) {
                        }
                        if (bArrDecode != null) {
                            C44961LEk c44961LEk = new C44961LEk(bArrDecode);
                            if (c44961LEk.A00.length == 32) {
                                MYW myw = new MYW();
                                myw.A00 = c44961LEk;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                objA00 = AbstractC44814L6t.A0A(c463021w, myw);
                                if (objA00 instanceof C22X) {
                                    obj = ((C22X) objA00).A00;
                                } else {
                                    if (!(objA00 instanceof C22W)) {
                                        throw C18N.A16();
                                    }
                                    obj = null;
                                }
                                MYW myw2 = (MYW) obj;
                                if (c46090Lpv == null || myw2 == null) {
                                    return;
                                }
                                MH0 mh0 = MH0.A02;
                                C46084Lpl c46084Lpl2 = new C46084Lpl();
                                c46084Lpl2.A03 = str2;
                                c46084Lpl2.A00 = mh0;
                                c46084Lpl2.A02 = string2;
                                c46084Lpl2.A01 = c46090Lpv;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Set setA07 = AbstractC23750vr.A07(MH6.A03, MH6.A02);
                                String str3 = c46084Lpl2.A03;
                                MH0 mh02 = c46084Lpl2.A00;
                                C24750yX.A0G(str3, zA0Q ? 1 : 0);
                                C24750yX.A0G(mh02, 2);
                                C44961LEk c44961LEk2 = new C44961LEk(NC1.A01);
                                Charset charset = AnonymousClass062.A05;
                                C44961LEk c44961LEk3 = new C44961LEk(AbstractC93744aC.A1Z("v=1", charset));
                                C44961LEk c44961LEk4 = new C44961LEk(AbstractC93744aC.A1Z(AbstractC10760Rg.A0x("type=", mh02.typeName, ";uid=", str3), charset));
                                try {
                                    byte[] bArr = myw2.A00.A00;
                                    C24750yX.A0G(bArr, zA0Q ? 1 : 0);
                                    MZA mza = new MZA();
                                    mza.A00 = bArr;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    MZA mzaA00 = mza.A00(c44961LEk2.A00).A00(c44961LEk3.A00).A00(c44961LEk4.A00);
                                    C24750yX.A0G(mzaA00, zA0Q ? 1 : 0);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    SharedPreferences.Editor editorEdit2 = c48302Myu.A00.edit();
                                    C24750yX.A0C(editorEdit2);
                                    long jNow = c48302Myu.A01.now();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    String strA00 = c46084Lpl2.A00();
                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                    jSONObjectA15.put(AbstractC93724aA.A00(36), jNow);
                                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                    jSONObjectA152.put("root_scope", c44961LEk2.toString());
                                    jSONObjectA152.put("root_rotatable_scope", c44961LEk3.toString());
                                    JSONObject jSONObjectA0r = AbstractC44811L6q.A0r(c44961LEk4.toString(), "root_stored_scope", jSONObjectA152);
                                    jSONObjectA0r.put("secret", Base64.encodeToString(mzaA00.A00, 0));
                                    jSONObjectA152.put("derivable_secret", jSONObjectA0r);
                                    jSONObjectA15.put("secret", jSONObjectA152);
                                    Iterator it = setA07.iterator();
                                    while (it.hasNext()) {
                                        jSONObjectA15.accumulate("allowed_operations", ((MH6) it.next()).value);
                                    }
                                    SharedPreferences.Editor editorPutString = editorEdit2.putString(strA00, C24750yX.A03(jSONObjectA15));
                                    C24750yX.A0C(editorPutString);
                                    editorPutString.apply();
                                    return;
                                } catch (Exception e2) {
                                    C18960nH.A0H("PasskeyBackupKeyDeriver", "Failed to derive account-level encryption key", e2);
                                    return;
                                }
                            }
                            c463021w.Cka(MGX.A07);
                        } else {
                            c463021w.Cka(MGX.A06);
                        }
                    }
                } else {
                    c463021w.Cka(MGX.A05);
                }
            } catch (Throwable th2) {
                Ma7.A00(th2);
                c463021w.Cka(MGX.A03);
            }
            throw C0RU.createAndThrow();
        } catch (JSONException e3) {
            C18960nH.A0Q("PasskeyService", e3, "extractCredentialId: Failed to parse json");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A07(Context context, String str, String str2, boolean z) {
        boolean z2;
        boolean zA0V = C24750yX.A0V(context, str);
        Integer num = C0RG.A00;
        String str3 = num.intValue() != 0 ? "prefer_immediately_available_credentials" : "device_key_signature";
        Map map = this.A06;
        if (map.containsKey(str3)) {
            z2 = C18O.A1Y(map.get(str3), zA0V);
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        String strA03 = A03(C0RG.A0N);
        Charset charset = AnonymousClass062.A05;
        JSONObject jSONObjectA0r = AbstractC44811L6q.A0r(AbstractC44811L6q.A0n(AbstractC93744aC.A1Z(str, charset), 11), strA03, jSONObjectA15);
        if (z2) {
            jSONObjectA0r.put(A03(C0RG.A01), (Object) null);
            jSONObjectA0r.put(A03(C0RG.A0C), "256002347743983");
            String strA032 = A03(num);
            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("pub", AbstractC44812L6r.A16(new M7X("autofill_key").A02()));
            jSONObjectA152.put("type", MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME);
            jSONArrayA12.put(jSONObjectA152);
            String str4 = ((FbUserSessionImpl) C18P.A0K()).A00;
            JSONObject jSONObjectA153 = AnonymousClass001.A15();
            jSONObjectA153.put("pub", AbstractC44812L6r.A16(new M7X(str4).A02()));
            jSONObjectA153.put("type", AbstractC10760Rg.A0Z(MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME, "_legacy"));
            jSONArrayA12.put(jSONObjectA153);
            if (str2 != null) {
                JSONObject jSONObjectA154 = AnonymousClass001.A15();
                jSONObjectA154.put("pub", str2);
                new NE0(context).A02.getPackageName();
                jSONObjectA154.put("type", (Object) null);
                jSONObjectA154.put("cross_app", zA0V);
                jSONArrayA12.put(jSONObjectA154);
            }
            jSONObjectA0r.put(strA032, jSONArrayA12);
        }
        if (z) {
            jSONObjectA0r.put(A03(C0RG.A0Y), MNN.A00);
        }
        jSONObjectA15.put(A03(C0RG.A0j), jSONObjectA0r);
        return AbstractC44811L6q.A0n(AbstractC93744aC.A1Z(C24750yX.A03(jSONObjectA15), charset), 11);
    }
}
