package p000X;

import com.facebook.fxssocache.startup.FXFBAccessLibrarySSOAndRegFlagAppJob;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rtc.plugins.calllifecycle.afterhours.AfterHoursCallLifecycle;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8v3 */
/* loaded from: classes5.dex */
public final class C188778v3 extends C45I {

    /* renamed from: $t */
    public final int f571$t;
    public final Object A00;

    @NeverInline
    public C188778v3(Object obj, int i) {
        this.f571$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:122|(11:155|(0)(2:158|(2:134|(1:161)(1:138))(0))|139|(3:141|(1:143)|144)|145|(5:147|(1:149)|150|(1:152)|153)|154|171|162|165|(1:167))(1:128)|129|(0)(1:133)|134|(2:136|161)(0)|139|(0)|145|(0)|154|171|162|165|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0209, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x020a, code lost:
    
        r5.put("FAILURE_EXCEPTION", r0.toString());
        com.facebook.fxssocache.startup.FXFBAccessLibrarySSOAndRegFlagAppJob.A00(p000X.C9Zd.A04, r4, r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:141:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e4 A[PHI: r3
      0x01e4: PHI (r3v1 X.CKw) = (r3v0 X.CKw), (r3v9 X.CKw), (r3v9 X.CKw) binds: [B:156:0x01e0, B:130:0x0112, B:132:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ea A[PHI: r3 r10
      0x01ea: PHI (r3v2 X.CKw) = (r3v1 X.CKw), (r3v8 X.CKw), (r3v8 X.CKw) binds: [B:159:0x01e6, B:135:0x012b, B:137:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x01ea: PHI (r10v1 X.CKw) = (r10v0 X.CKw), (r10v3 X.CKw), (r10v3 X.CKw) binds: [B:159:0x01e6, B:135:0x012b, B:137:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x021c  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Object obj) throws JSONException {
        EnumC25950CKw enumC25950CKw;
        EnumC25950CKw enumC25950CKw2;
        EnumC25950CKw enumC25950CKw3;
        C208069uF c208069uF;
        InterfaceC22155Agf interfaceC22155Agf;
        TreeJNI treeJNIA0L;
        String strA0r;
        switch (this.f571$t) {
            case 0:
                ((C4LW) this.A00).onSuccess(obj);
                break;
            case 1:
                HT4 ht4 = (HT4) obj;
                if (ht4 == null || (treeJNIA0L = ht4.A0L(957908439, C9EI.class, 1513045516)) == null || !treeJNIA0L.getBooleanValue(1692946918)) {
                    enumC25950CKw = EnumC25950CKw.A03;
                    if (ht4 == null) {
                        enumC25950CKw2 = EnumC25950CKw.A03;
                        if (ht4 != null) {
                            TreeJNI treeJNIA0L2 = ht4.A0L(957908439, C9EI.class, 1513045516);
                            enumC25950CKw3 = (treeJNIA0L2 == null && treeJNIA0L2.getBooleanValue(866100473)) ? EnumC25950CKw.A02 : EnumC25950CKw.A03;
                        }
                    }
                    c208069uF = (C208069uF) this.A00;
                    String strA00 = AbstractC93724aA.A00(1609);
                    C03R c03rA0z = AbstractC165617oR.A0z(enumC25950CKw, strA00);
                    String strA002 = AbstractC93724aA.A00(1441);
                    C03R c03rA0z2 = AbstractC165617oR.A0z(enumC25950CKw2, strA002);
                    String strA003 = AbstractC93724aA.A00(1442);
                    LinkedHashMap linkedHashMapA07 = C05A.A07(c03rA0z, c03rA0z2, AbstractC165617oR.A0z(enumC25950CKw3, strA003));
                    FXFBAccessLibrarySSOAndRegFlagAppJob fXFBAccessLibrarySSOAndRegFlagAppJob = c208069uF.A03;
                    FXFBAccessLibrarySSOAndRegFlagAppJob.A00(C9Zd.A02, fXFBAccessLibrarySSOAndRegFlagAppJob, linkedHashMapA07);
                    if (!c208069uF.A07) {
                        JSONObject jSONObject = (JSONObject) c208069uF.A04.element;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strA00);
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = AnonymousClass001.A15();
                        }
                        jSONObjectOptJSONObject.put(String.valueOf(3), enumC25950CKw);
                        jSONObject.put(strA00, jSONObjectOptJSONObject);
                    }
                    if (!c208069uF.A06) {
                        C03G c03g = c208069uF.A04;
                        JSONObject jSONObject2 = (JSONObject) c03g.element;
                        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(strA002);
                        if (jSONObjectOptJSONObject2 == null) {
                            jSONObjectOptJSONObject2 = AnonymousClass001.A15();
                        }
                        String strValueOf = String.valueOf(3);
                        jSONObjectOptJSONObject2.put(strValueOf, enumC25950CKw2);
                        jSONObject2.put(strA002, jSONObjectOptJSONObject2);
                        JSONObject jSONObject3 = (JSONObject) c03g.element;
                        JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject(strA003);
                        if (jSONObjectOptJSONObject3 == null) {
                            jSONObjectOptJSONObject3 = AnonymousClass001.A15();
                        }
                        jSONObjectOptJSONObject3.put(strValueOf, enumC25950CKw3);
                        jSONObject3.put(strA003, jSONObjectOptJSONObject3);
                    }
                    C03G c03g2 = c208069uF.A04;
                    ((JSONObject) c03g2.element).put("timestamp", c208069uF.A00);
                    ((JSONObject) c03g2.element).put(AbstractC93724aA.A00(492), 1);
                    FXFBAccessLibrarySSOAndRegFlagAppJob.A00(C9Zd.A03, fXFBAccessLibrarySSOAndRegFlagAppJob, C05A.A0E());
                    c208069uF.A02.setUserData(c208069uF.A01, AnonymousClass000.A00(263), ((JSONObject) c03g2.element).toString());
                    FXFBAccessLibrarySSOAndRegFlagAppJob.A00(C9Zd.A05, fXFBAccessLibrarySSOAndRegFlagAppJob, linkedHashMapA07);
                    interfaceC22155Agf = c208069uF.A05;
                    if (interfaceC22155Agf == null) {
                        interfaceC22155Agf.onSuccess();
                        break;
                    }
                } else {
                    enumC25950CKw = EnumC25950CKw.A02;
                }
                TreeJNI treeJNIA0L3 = ht4.A0L(957908439, C9EI.class, 1513045516);
                if (treeJNIA0L3 != null && treeJNIA0L3.getBooleanValue(1692938685)) {
                    enumC25950CKw2 = EnumC25950CKw.A02;
                }
                TreeJNI treeJNIA0L22 = ht4.A0L(957908439, C9EI.class, 1513045516);
                if (treeJNIA0L22 == null) {
                }
                c208069uF = (C208069uF) this.A00;
                String strA004 = AbstractC93724aA.A00(1609);
                C03R c03rA0z3 = AbstractC165617oR.A0z(enumC25950CKw, strA004);
                String strA0022 = AbstractC93724aA.A00(1441);
                C03R c03rA0z22 = AbstractC165617oR.A0z(enumC25950CKw2, strA0022);
                String strA0032 = AbstractC93724aA.A00(1442);
                LinkedHashMap linkedHashMapA072 = C05A.A07(c03rA0z3, c03rA0z22, AbstractC165617oR.A0z(enumC25950CKw3, strA0032));
                FXFBAccessLibrarySSOAndRegFlagAppJob fXFBAccessLibrarySSOAndRegFlagAppJob2 = c208069uF.A03;
                FXFBAccessLibrarySSOAndRegFlagAppJob.A00(C9Zd.A02, fXFBAccessLibrarySSOAndRegFlagAppJob2, linkedHashMapA072);
                if (!c208069uF.A07) {
                }
                if (!c208069uF.A06) {
                }
                C03G c03g22 = c208069uF.A04;
                ((JSONObject) c03g22.element).put("timestamp", c208069uF.A00);
                ((JSONObject) c03g22.element).put(AbstractC93724aA.A00(492), 1);
                FXFBAccessLibrarySSOAndRegFlagAppJob.A00(C9Zd.A03, fXFBAccessLibrarySSOAndRegFlagAppJob2, C05A.A0E());
                c208069uF.A02.setUserData(c208069uF.A01, AnonymousClass000.A00(263), ((JSONObject) c03g22.element).toString());
                FXFBAccessLibrarySSOAndRegFlagAppJob.A00(C9Zd.A05, fXFBAccessLibrarySSOAndRegFlagAppJob2, linkedHashMapA072);
                interfaceC22155Agf = c208069uF.A05;
                if (interfaceC22155Agf == null) {
                }
                break;
            case 2:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null) {
                    Object obj2 = abstractC1519679d.A03;
                    C194659Gf c194659Gf = (C194659Gf) obj2;
                    if (c194659Gf != null && c194659Gf.A0w() != null) {
                        C207749tV c207749tV = (C207749tV) this.A00;
                        C24750yX.A0F(obj2);
                        C9EY c9eyA0w = c194659Gf.A0w();
                        C24750yX.A0F(c9eyA0w);
                        boolean booleanValue = c9eyA0w.getBooleanValue(-3408541);
                        C24750yX.A0F(obj2);
                        C9EY c9eyA0w2 = c194659Gf.A0w();
                        C24750yX.A0F(c9eyA0w2);
                        String strA0t = c9eyA0w2.A0t(-43636807);
                        if (strA0t == null) {
                            strA0t = "";
                        }
                        C24750yX.A0F(obj2);
                        C9EY c9eyA0w3 = c194659Gf.A0w();
                        C24750yX.A0F(c9eyA0w3);
                        String strA0t2 = c9eyA0w3.A0t(1546339234);
                        String str = strA0t2 != null ? strA0t2 : "";
                        AfterHoursCallLifecycle afterHoursCallLifecycle = c207749tV.A01;
                        ((C8N9) C273418w.A0D(afterHoursCallLifecycle.A04)).A00(booleanValue, strA0t, str);
                        A2P a2p = (A2P) C273418w.A0D(afterHoursCallLifecycle.A06);
                        String str2 = c207749tV.A03;
                        String str3 = c207749tV.A02;
                        ThreadKey threadKey = c207749tV.A00;
                        if (threadKey == null || (strA0r = AbstractC165617oR.A0r(threadKey.A05)) == null) {
                            strA0r = "";
                        }
                        boolean z = !booleanValue;
                        if (A2P.A00(a2p)) {
                            HashMap mapA0w = AnonymousClass001.A0w();
                            mapA0w.put("is_page_available", String.valueOf(z));
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(a2p.A00), "page_rtc_after_hours_next_available_hour_fetched");
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f("page_id", str2);
                                c62112rgA0A.A7f("call_id", str3);
                                c62112rgA0A.A7f("caller_id", strA0r);
                                c62112rgA0A.A6Z("extra_info", mapA0w);
                                c62112rgA0A.Beo();
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                C201389gz c201389gz = (C201389gz) obj;
                C24750yX.A0G(c201389gz, 0);
                C142516la c142516la = (C142516la) this.A00;
                C142516la.A01(c142516la, c201389gz.A01, null);
                if (c201389gz.A00 != null) {
                    ListenableFuture listenableFutureSubmit = c142516la.A05.submit(new CallableC142526lb(c142516la, c201389gz));
                    C24750yX.A0C(listenableFutureSubmit);
                    C1E6.A0D(new C99F(c142516la, 2), listenableFutureSubmit);
                    break;
                }
                break;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f571$t) {
            case 0:
                ((C4LW) this.A00).onFailure(th);
                return;
            case 1:
                C18960nH.A0E("FXFBAccessLibrarySSOAndRegFlagNetworkManager", AnonymousClass001.A0Z(th, "Fetch failed: ", AnonymousClass001.A0k()));
                C208069uF c208069uF = (C208069uF) this.A00;
                C18960nH.A0E(AbstractC93724aA.A00(247), "Graphql Fetch failed");
                InterfaceC22155Agf interfaceC22155Agf = c208069uF.A05;
                if (interfaceC22155Agf != null) {
                    interfaceC22155Agf.C4R();
                    return;
                }
                return;
            case 2:
                return;
            case 3:
                C273418w.A06(((C6HS) this.A00).A04).DBI("CTARefCodeDeliveryHelper", "Messenger platform cta postback ref mutation fails.");
                return;
            case 4:
                C124105sr c124105sr = (C124105sr) this.A00;
                synchronized (c124105sr) {
                    c124105sr.A03 = null;
                }
                return;
            default:
                C24750yX.A0G(th, 0);
                C142516la.A01((C142516la) this.A00, null, th);
                return;
        }
    }
}
