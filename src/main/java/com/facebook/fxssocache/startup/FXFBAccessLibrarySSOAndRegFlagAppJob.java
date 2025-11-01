package com.facebook.fxssocache.startup;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass396;
import p000X.C03G;
import p000X.C05A;
import p000X.C0RU;
import p000X.C160557fh;
import p000X.C187318rZ;
import p000X.C188778v3;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C208069uF;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2AA;
import p000X.C5LB;
import p000X.C62112rg;
import p000X.C7HE;
import p000X.C7Qz;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C9Zd;
import p000X.EnumC25950CKw;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC22155Agf;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class FXFBAccessLibrarySSOAndRegFlagAppJob {
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final C273418w A02 = AbstractC93754aD.A0Q(98732);
    public final C273418w A01 = AbstractC93734aB.A0X();

    public static final void A00(C9Zd c9Zd, FXFBAccessLibrarySSOAndRegFlagAppJob fXFBAccessLibrarySSOAndRegFlagAppJob, Map map) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(fXFBAccessLibrarySSOAndRegFlagAppJob.A01), C18M.A00(1348));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(AnonymousClass396.WAFFLE_SSO_ELIGIBILITY, "entrypoint_surface");
            c62112rgA0A.A5q(c9Zd, "event");
            c62112rgA0A.A6Z(AbstractC44809L6o.A00(112), map);
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x00e7 A[Catch: NullPointerException -> 0x01c8, TryCatch #0 {NullPointerException -> 0x01c8, blocks: (B:150:0x0031, B:152:0x003c, B:154:0x0042, B:157:0x0050, B:159:0x0056, B:161:0x0068, B:170:0x00a3, B:172:0x00b2, B:173:0x00b6, B:175:0x00ce, B:176:0x00d2, B:177:0x00d8, B:181:0x00e7, B:182:0x00ec, B:189:0x012b, B:191:0x015b, B:192:0x0165, B:193:0x0166, B:165:0x0083, B:167:0x0092, B:168:0x0096, B:160:0x005e), top: B:202:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x012b A[Catch: NullPointerException -> 0x01c8, TryCatch #0 {NullPointerException -> 0x01c8, blocks: (B:150:0x0031, B:152:0x003c, B:154:0x0042, B:157:0x0050, B:159:0x0056, B:161:0x0068, B:170:0x00a3, B:172:0x00b2, B:173:0x00b6, B:175:0x00ce, B:176:0x00d2, B:177:0x00d8, B:181:0x00e7, B:182:0x00ec, B:189:0x012b, B:191:0x015b, B:192:0x0165, B:193:0x0166, B:165:0x0083, B:167:0x0092, B:168:0x0096, B:160:0x005e), top: B:202:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0166 A[Catch: NullPointerException -> 0x01c8, TRY_LEAVE, TryCatch #0 {NullPointerException -> 0x01c8, blocks: (B:150:0x0031, B:152:0x003c, B:154:0x0042, B:157:0x0050, B:159:0x0056, B:161:0x0068, B:170:0x00a3, B:172:0x00b2, B:173:0x00b6, B:175:0x00ce, B:176:0x00d2, B:177:0x00d8, B:181:0x00e7, B:182:0x00ec, B:189:0x012b, B:191:0x015b, B:192:0x0165, B:193:0x0166, B:165:0x0083, B:167:0x0092, B:168:0x0096, B:160:0x005e), top: B:202:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01dc A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x015b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(FbUserSession fbUserSession, InterfaceC22155Agf interfaceC22155Agf, boolean z) {
        InterfaceC22155Agf interfaceC22155Agf2;
        long jNow;
        Context context;
        C24750yX.A0G(fbUserSession, 0);
        AccountManager accountManager = AccountManager.get((FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getApplicationContext());
        Account[] accountsByType = accountManager.getAccountsByType("com.facebook.auth.login");
        C24750yX.A0C(accountsByType);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        for (Account account : accountsByType) {
            try {
                interfaceC22155Agf2 = interfaceC22155Agf;
                String userData = accountManager.getUserData(account, "sso_data");
                if (userData != null && userData.length() != 0) {
                    String userData2 = accountManager.getUserData(account, "sso_settings_v2");
                    C03G c03g = new C03G();
                    if (userData2 == null || userData2.length() == 0) {
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        c03g.element = jSONObjectA15;
                        jSONObjectA15.put("timestamp", -1);
                    } else {
                        c03g.element = new JSONObject(userData2);
                    }
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    boolean zAc4 = mobileConfigUnsafeContext.Ac4(36321924242164150L);
                    boolean zAc42 = mobileConfigUnsafeContext.Ac4(36321924242098613L);
                    if (zAc4) {
                        EnumC25950CKw enumC25950CKw = EnumC25950CKw.A03;
                        JSONObject jSONObject = (JSONObject) c03g.element;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sso_eligibility");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = AnonymousClass001.A15();
                        }
                        jSONObjectOptJSONObject.put(String.valueOf(3), enumC25950CKw);
                        jSONObject.put("sso_eligibility", jSONObjectOptJSONObject);
                        if (zAc42) {
                        }
                        accountManager.setUserData(account, "sso_settings_v2", c03g.element.toString());
                        if (zAc4 && zAc42) {
                            if (interfaceC22155Agf == null) {
                                interfaceC22155Agf2.onSuccess();
                                return;
                            }
                            return;
                        }
                        long jOptLong = ((JSONObject) c03g.element).optLong("timestamp", -1L);
                        jNow = ((InterfaceC17960lN) this.A00.A00.get()).now();
                        long j = jNow - jOptLong;
                        long jAxI = mobileConfigUnsafeContext.AxI(36603399218731789L) * 1000;
                        if (((JSONObject) c03g.element).optInt("version_number", 0) < 1) {
                        }
                        if (z) {
                            A00(C9Zd.A01, this, C05A.A0E());
                            C7Qz c7Qz = (C7Qz) C273418w.A0D(this.A02);
                            C208069uF c208069uF = new C208069uF(account, accountManager, this, c03g, interfaceC22155Agf2, jNow, zAc4, zAc42);
                            context = (Context) AbstractC93744aC.A0f(c7Qz.A01, 66026);
                            c7Qz.A00 = context;
                            if (context != null) {
                            }
                        }
                    } else {
                        if (zAc42) {
                        }
                        long jOptLong2 = ((JSONObject) c03g.element).optLong("timestamp", -1L);
                        jNow = ((InterfaceC17960lN) this.A00.A00.get()).now();
                        long j2 = jNow - jOptLong2;
                        long jAxI2 = mobileConfigUnsafeContext.AxI(36603399218731789L) * 1000;
                        boolean z2 = ((JSONObject) c03g.element).optInt("version_number", 0) < 1;
                        if (z || j2 > jAxI2 || z2) {
                            A00(C9Zd.A01, this, C05A.A0E());
                            C7Qz c7Qz2 = (C7Qz) C273418w.A0D(this.A02);
                            C208069uF c208069uF2 = new C208069uF(account, accountManager, this, c03g, interfaceC22155Agf2, jNow, zAc4, zAc42);
                            context = (Context) AbstractC93744aC.A0f(c7Qz2.A01, 66026);
                            c7Qz2.A00 = context;
                            if (context != null) {
                                C24750yX.A0O("context");
                                throw C0RU.createAndThrow();
                            }
                            C1OB c1obA02 = C1O9.A02(fbUserSession);
                            C24750yX.A0C(c1obA02);
                            C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C7HE.class, null, "FBFXAccessLibrarySSOAndRegFlagQuery", null, "fbandroid", null, 1843424737, 0, 2144520851L, 2144520851L, false, true));
                            AbstractC93754aD.A1B(c84793wtA0F, false);
                            ((C5LB) C273418w.A0D(c7Qz2.A03)).A05(new C188778v3(c208069uF2, 1), C2AA.A02(new C187318rZ((Function1) C160557fh.A00, 0), c1obA02.A06(c84793wtA0F), C273418w.A0E(c7Qz2.A02)), "WAFFLE_SSO_SETTINGS_QUERY_KEY", C273418w.A0E(c7Qz2.A02));
                        }
                    }
                    EnumC25950CKw enumC25950CKw2 = EnumC25950CKw.A03;
                    JSONObject jSONObject2 = (JSONObject) c03g.element;
                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("nta_eligibility");
                    if (jSONObjectOptJSONObject2 == null) {
                        jSONObjectOptJSONObject2 = AnonymousClass001.A15();
                    }
                    String strValueOf = String.valueOf(3);
                    jSONObjectOptJSONObject2.put(strValueOf, enumC25950CKw2);
                    jSONObject2.put("nta_eligibility", jSONObjectOptJSONObject2);
                    JSONObject jSONObject3 = (JSONObject) c03g.element;
                    JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("nta_super_eligibility");
                    if (jSONObjectOptJSONObject3 == null) {
                        jSONObjectOptJSONObject3 = AnonymousClass001.A15();
                    }
                    jSONObjectOptJSONObject3.put(strValueOf, enumC25950CKw2);
                    jSONObject3.put("nta_super_eligibility", jSONObjectOptJSONObject3);
                    accountManager.setUserData(account, "sso_settings_v2", c03g.element.toString());
                    if (zAc4) {
                        if (interfaceC22155Agf == null) {
                        }
                    }
                    long jOptLong22 = ((JSONObject) c03g.element).optLong("timestamp", -1L);
                    jNow = ((InterfaceC17960lN) this.A00.A00.get()).now();
                    long j22 = jNow - jOptLong22;
                    long jAxI22 = mobileConfigUnsafeContext.AxI(36603399218731789L) * 1000;
                    if (((JSONObject) c03g.element).optInt("version_number", 0) < 1) {
                    }
                    if (z) {
                    }
                }
            } catch (NullPointerException e) {
                C18960nH.A0H("FXFBAccessLibrarySSOAndRegFlagAppJob", "LiteProvider data fetch failed", e);
                if (interfaceC22155Agf != null) {
                    interfaceC22155Agf2.C4R();
                }
            }
        }
    }
}
