package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.quicksilver.webviewcommon.api.QuicksilverClientControlledMessageEnum;
import com.facebook.user.model.User;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NQ6 {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public NH0 A0D;
    public InterfaceC50526OWx A0E;
    public InterfaceC50565OYz A0F;
    public C46713MMt A0G;
    public ImmutableList A0H;
    public Integer A0I;
    public Integer A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public List A0O;
    public List A0P;
    public Set A0Q;
    public ScheduledExecutorService A0R;
    public ScheduledFuture A0S;
    public JSONObject A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public String A0X;
    public boolean A0Y;

    public static NP2 A00(NQ6 nq6) {
        return (NP2) nq6.A09.get();
    }

    public static JSONObject A01(NQ6 nq6) throws JSONException {
        JSONObject jSONObjectA0E = nq6.A0E();
        try {
            String str = nq6.A0M;
            if (str != null) {
                jSONObjectA0E.put("playerName", str);
            }
            String str2 = nq6.A0N;
            if (str2 != null) {
                jSONObjectA0E.put("playerPhoto", str2);
            }
            String str3 = nq6.A0K;
            if (str3 != null) {
                jSONObjectA0E.put("locale", str3);
            }
            NH0 nh0 = nq6.A0D;
            String str4 = nh0.A0H;
            if (str4 != null) {
                jSONObjectA0E.put("entryPointData", str4);
            }
            C46852MSw c46852MSw = nh0.A06;
            if (c46852MSw != null) {
                jSONObjectA0E.put("entryPoint", c46852MSw.A02);
            }
            QuicksilverIntentExtras quicksilverIntentExtras = nh0.A0A;
            if (quicksilverIntentExtras != null) {
                String str5 = quicksilverIntentExtras.A0A;
                if (str5 != null) {
                    jSONObjectA0E.put("customUpdateID", str5);
                }
                String string = quicksilverIntentExtras.A0L;
                if (string == null) {
                    string = EnumC46632MIo.BASIC.toString();
                }
                jSONObjectA0E.put("playStyle", string);
            }
            return jSONObjectA0E;
        } catch (JSONException e) {
            A00(nq6).A0L("send_message_error", "Unexpected exception while constructing JSONObject for initialize game", e);
            return jSONObjectA0E;
        }
    }

    private void A02() {
        if (this.A0I == C0RG.A00) {
            C48215Mw4 c48215Mw4 = this.A0D.A09;
            String str = c48215Mw4 == null ? null : c48215Mw4.A0f;
            C47840MpB c47840MpB = (C47840MpB) this.A0C.get();
            FbUserSession fbUserSession = this.A00;
            C48289Myg c48289Myg = new C48289Myg(this);
            C24750yX.A0G(fbUserSession, 0);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("game", str);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45730LjB.class, null, "InstantApplicationUserScopeQuery", null, "fbandroid", null, -417334354, 0, 2012005968L, 2012005968L, false, true));
            AbstractC93754aD.A1B(c84793wtA0F, false);
            C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession);
            AbstractC36438HSt.A1N(c84793wtA0F);
            ECH.A0d(c47840MpB.A00).A04(LWn.A00(c48289Myg, 21), c1obA0f.A03(c84793wtA0F), "instant_application_user_scope_query");
            this.A0I = C0RG.A01;
        }
    }

    public static void A03(NQ6 nq6) throws JSONException {
        NH0 nh0 = nq6.A0D;
        C48215Mw4 c48215Mw4 = nh0.A09;
        if (c48215Mw4 == null || !c48215Mw4.A0p) {
            if (!nh0.A0P || nh0.A0Q || nq6.A0J != C0RG.A0C) {
                return;
            }
            Iterator it = nq6.A0Q.iterator();
            while (it.hasNext()) {
                nq6.A0A(AnonymousClass001.A0h(it), nq6.A0X);
            }
        } else {
            if (nq6.A0J != C0RG.A0C) {
                return;
            }
            if (!nq6.A0B(nq6.A0X) && !nq6.A0D.A0P) {
                return;
            }
            Iterator it2 = nq6.A0Q.iterator();
            while (it2.hasNext()) {
                nq6.A0A(AnonymousClass001.A0h(it2), nq6.A0X);
            }
        }
        nq6.A0Q.clear();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.NQ6) */
    public static synchronized void A04(NQ6 nq6) {
        synchronized (nq6) {
            if (nq6.A0Y && nq6.A0V) {
                ECF.A0M(nq6.A01).A06(new RunnableC50014O8i(nq6));
            }
        }
    }

    public static void A05(NQ6 nq6, Object obj, String str) {
        InterfaceC50565OYz interfaceC50565OYz = nq6.A0F;
        if (interfaceC50565OYz == null) {
            A00(nq6).A0J("initialization_error", "QuicksilverGameHost is null");
        } else {
            interfaceC50565OYz.CsM(str, obj);
        }
    }

    public static void A06(NQ6 nq6, String str, String str2, String str3) {
        InterfaceC50565OYz interfaceC50565OYz = nq6.A0F;
        if (interfaceC50565OYz == null) {
            A00(nq6).A0J("initialization_error", "QuicksilverGameHost is null");
        } else {
            interfaceC50565OYz.Cmi(str, str2, str3);
        }
    }

    public static void A07(NQ6 nq6, String str, Throwable th) {
        A06(nq6, str, (th == null || th.getMessage() == null) ? "Context not found" : th.getMessage(), "INVALID_PARAM");
    }

    public static void A08(NQ6 nq6, String str, List list) throws JSONException {
        if (nq6.A0T == null) {
            A06(nq6, str, "Internal error while trying to resolve the promise for getting player data.", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
            return;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (nq6.A0T.has(strA0h)) {
                    jSONObjectA15.put(strA0h, nq6.A0T.get(strA0h));
                }
            }
            A05(nq6, jSONObjectA15, str);
        } catch (JSONException e) {
            A00(nq6).A0L("send_message_error", "Unexpected exception while constructing JSONObject to be dispatched to Javascript.", e);
            A06(nq6, str, "Internal error while trying to resolve the promise for getting player data.", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        }
    }

    public static void A09(NQ6 nq6, String str, JSONObject jSONObject) throws JSONException {
        if (nq6.A0T == null) {
            A06(nq6, str, "Internal error while trying to resolve the promise for setting player data.", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                nq6.A0T.put(strA0h, jSONObject.get(strA0h));
            }
            nq6.A0W = true;
            A05(nq6, AnonymousClass001.A15(), str);
        } catch (JSONException e) {
            A00(nq6).A0L("send_message_error", "Unexpected exception while constructing JSONObject to be dispatched to Javascript.", e);
            A06(nq6, str, "Internal error while trying to resolve the promise for setting player data.", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0042 A[Catch: JSONException -> 0x008c, TryCatch #0 {JSONException -> 0x008c, blocks: (B:53:0x002b, B:54:0x0034, B:61:0x005e, B:63:0x0062, B:57:0x0042, B:58:0x0050, B:60:0x0056, B:49:0x0020, B:51:0x0024), top: B:69:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0056 A[Catch: JSONException -> 0x008c, LOOP:0: B:58:0x0050->B:60:0x0056, LOOP_END, TryCatch #0 {JSONException -> 0x008c, blocks: (B:53:0x002b, B:54:0x0034, B:61:0x005e, B:63:0x0062, B:57:0x0042, B:58:0x0050, B:60:0x0056, B:49:0x0020, B:51:0x0024), top: B:69:0x0020 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0A(String str, String str2) throws JSONException {
        boolean z;
        JSONObject jSONObjectA01;
        C48215Mw4 c48215Mw4;
        AbstractCollection abstractCollectionA0x;
        Iterator itA0z;
        NH0 nh0;
        C48215Mw4 c48215Mw42;
        try {
            if (A0B(str2) && (c48215Mw42 = (nh0 = this.A0D).A09) != null && c48215Mw42.A0p) {
                z = true;
                if (!nh0.A0P) {
                    jSONObjectA01 = A0E();
                }
                jSONObjectA01.put("isAuthorized", this.A0D.A0P);
                c48215Mw4 = this.A0D.A09;
                this.A0A.get();
                if (c48215Mw4 != null || (abstractCollectionA0x = c48215Mw4.A0R) == null) {
                    abstractCollectionA0x = AnonymousClass001.A0x();
                    itA0z = C18N.A0z(EnumSet.allOf(QuicksilverClientControlledMessageEnum.class));
                    while (itA0z.hasNext()) {
                        C18N.A1L(itA0z.next(), abstractCollectionA0x);
                    }
                }
                AbstractC44811L6q.A1Q("supportedMessages", ImmutableSet.A08(abstractCollectionA0x), jSONObjectA01);
                AbstractC44811L6q.A1Q(AbstractC165597oP.A00(224), ImmutableList.m411of((Object) "flexible"), jSONObjectA01);
                A05(this, jSONObjectA01, str);
                this.A0Y = true;
                A04(this);
                A00(this).A0A(EnumC46668MKu.A0j);
                return;
            }
            z = false;
            String str3 = this.A0L;
            if (str3 != null) {
                jSONObjectA01.put("playerID", str3);
            }
            if (z) {
                jSONObjectA01.put("isAuthorized", this.A0D.A0P);
            }
            c48215Mw4 = this.A0D.A09;
            this.A0A.get();
            if (c48215Mw4 != null) {
                abstractCollectionA0x = AnonymousClass001.A0x();
                itA0z = C18N.A0z(EnumSet.allOf(QuicksilverClientControlledMessageEnum.class));
                while (itA0z.hasNext()) {
                }
            }
            AbstractC44811L6q.A1Q("supportedMessages", ImmutableSet.A08(abstractCollectionA0x), jSONObjectA01);
            AbstractC44811L6q.A1Q(AbstractC165597oP.A00(224), ImmutableList.m411of((Object) "flexible"), jSONObjectA01);
            A05(this, jSONObjectA01, str);
            this.A0Y = true;
            A04(this);
            A00(this).A0A(EnumC46668MKu.A0j);
            return;
        } catch (JSONException e) {
            A00(this).A0L("send_message_error", "Unexpected exception while constructing JSONObject to be dispatched to Javascript.", e);
            A06(this, str, "Internal error while trying to resolve the promise for sdk initialization.", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
            return;
        }
        jSONObjectA01 = A01(this);
    }

    private boolean A0B(String str) {
        C48215Mw4 c48215Mw4;
        ImmutableList immutableList;
        return (str == null || (c48215Mw4 = this.A0D.A09) == null || (immutableList = c48215Mw4.A0K) == null || !immutableList.contains(str)) ? false : true;
    }

    public ArrayList A0C(HashSet hashSet) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it = AbstractC44815L6u.A0Z(this.A0H).iterator();
        while (it.hasNext()) {
            C45885Llp c45885Llp = (C45885Llp) it.next();
            if (c45885Llp.A0t(-1872044231) != null && hashSet.contains(c45885Llp.A0t(-1872044231)) && c45885Llp.A0w() != null && c45885Llp.A0w().A0m() != null) {
                arrayListA0t.add(c45885Llp.A0w().A0m());
            }
        }
        return arrayListA0t;
    }

    public HashSet A0D(JSONArray jSONArray) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                AbstractC44813L6s.A1B(hashSetA0x, jSONArray, i);
            } catch (JSONException e) {
                A00(this).A0L(AbstractC36434HSp.A00(296), "Context create json decoding error", e);
                return hashSetA0x;
            }
        }
        return hashSetA0x;
    }

    public JSONObject A0E() {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            NH0 nh0 = this.A0D;
            Integer num = nh0.A0D;
            String str = nh0.A0G;
            if (str == null) {
                str = null;
            }
            N36 n36 = nh0.A0B;
            String str2 = "solo";
            if (n36 != null) {
                int iOrdinal = n36.A00().ordinal();
                if (iOrdinal == 1) {
                    str2 = "generic";
                } else if (iOrdinal == 7) {
                    str2 = "thread";
                } else if (iOrdinal == 6) {
                    str2 = "post";
                } else if (iOrdinal == 2) {
                    str2 = "group";
                } else if (iOrdinal == 3) {
                    str2 = "link";
                }
            }
            jSONObjectA15.put("contextID", str);
            jSONObjectA15.put("contextSize", num);
            jSONObjectA15.put("contextType", str2);
            return jSONObjectA15;
        } catch (JSONException e) {
            A00(this).A0L("send_message_error", "Unexpected exception while constructing JSONObject with contextUpdate", e);
            return AnonymousClass001.A15();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject A0F() {
        boolean z;
        C48215Mw4 c48215Mw4 = this.A0D.A09;
        if (c48215Mw4 == null || !c48215Mw4.A0p) {
            z = false;
        } else {
            z = true;
            if (!A0B(this.A0X)) {
            }
        }
        return (this.A0D.A0P || !z) ? A01(this) : A0E();
    }

    public void A0G() {
        this.A0Q = AnonymousClass001.A0x();
        this.A0I = C0RG.A00;
        this.A0O.clear();
        this.A0P.clear();
        this.A0J = C0RG.A01;
        C47839MpA c47839MpA = new C47839MpA(this);
        C48215Mw4 c48215Mw4 = this.A0D.A09;
        String str = c48215Mw4 == null ? null : c48215Mw4.A0f;
        C46877MUb c46877MUb = (C46877MUb) this.A0B.get();
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("game", str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45815Lkd.class, null, "QuicksilverSdkPlayerInfoQuery", null, "fbandroid", null, -563801462, 0, 2971652380L, 2971652380L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC36438HSt.A1N(c84793wtA0F);
        ECH.A0d(c46877MUb.A04).A04(LWn.A00(c47839MpA, 34), c1obA02.A06(c84793wtA0F), "quicksilver_sdk_player_info_query");
    }

    public void A0H(String str) {
        if (this.A0T == null || !this.A0W) {
            if (str != null) {
                A05(this, AnonymousClass001.A15(), str);
                return;
            }
            return;
        }
        C48215Mw4 c48215Mw4 = this.A0D.A09;
        String str2 = c48215Mw4 == null ? null : c48215Mw4.A0f;
        this.A0W = false;
        this.A0U = true;
        MU1 mu1 = (MU1) this.A02.get();
        FbUserSession fbUserSession = this.A00;
        C48320MzE c48320MzE = new C48320MzE(this, str);
        String string = this.A0T.toString();
        C18O.A1L(fbUserSession, 0, string);
        C273418w.A0E(mu1.A01).execute(new RunnableC50177OFl(fbUserSession, C27791Ba.A00((Context) AbstractC93744aC.A0f(mu1.A00, 66026), 132477), c48320MzE, mu1, string, str2));
    }

    public void A0I(String str) {
        C47975MrQ c47975MrQ = (C47975MrQ) this.A04.get();
        FbUserSession fbUserSession = this.A00;
        NH0 nh0 = this.A0D;
        C48215Mw4 c48215Mw4 = nh0.A09;
        String str2 = nh0.A0G;
        C47974MrP c47974MrP = new C47974MrP(this, str);
        C24750yX.A0G(fbUserSession, 0);
        if (c48215Mw4 == null || str2 == null) {
            return;
        }
        Kb4 kb4 = new Kb4(fbUserSession, str2, c48215Mw4.A0f, 3);
        C273418w.A07(c47975MrQ.A00).A06(new RunnableC50160OEu(LWn.A00(c47974MrP, 22), c47974MrP, c47975MrQ, kb4));
    }

    public void A0J(String str) {
        C46876MUa c46876MUa = (C46876MUa) this.A03.get();
        FbUserSession fbUserSession = this.A00;
        C47972MrN c47972MrN = new C47972MrN(this, str);
        C24750yX.A0G(fbUserSession, 0);
        C48215Mw4 c48215Mw4 = c46876MUa.A04.A09;
        if (c48215Mw4 != null) {
            CallableC44966LEp callableC44966LEp = new CallableC44966LEp(fbUserSession, c46876MUa, c48215Mw4.A0f, 5);
            C273418w.A07(c46876MUa.A02).A06(new RunnableC50165OEz(LWn.A00(c47972MrN, 32), c47972MrN, c46876MUa, callableC44966LEp));
        }
    }

    public void A0K(String str, String str2) {
        C46877MUb c46877MUb = (C46877MUb) this.A0B.get();
        FbUserSession fbUserSession = this.A00;
        C48215Mw4 c48215Mw4 = this.A0D.A09;
        C47973MrO c47973MrO = new C47973MrO(this, str);
        C24750yX.A0G(fbUserSession, 0);
        if (c48215Mw4 != null) {
            OHC ohc = new OHC(fbUserSession, c46877MUb, ((User) C273418w.A0D(c46877MUb.A03)).A17, c48215Mw4.A0f, str2);
            C273418w.A07(c46877MUb.A02).A06(new OF0(LWn.A00(c47973MrO, 33), c47973MrO, c46877MUb, ohc));
        }
    }

    public void A0L(String str, String str2) throws JSONException {
        C48215Mw4 c48215Mw4;
        this.A0Y = false;
        this.A0X = str2;
        NH0 nh0 = this.A0D;
        if (nh0.A0P || ((c48215Mw4 = nh0.A09) != null && c48215Mw4.A0p && A0B(str2))) {
            Integer num = this.A0J;
            if (num == C0RG.A0C && !this.A0D.A0Q) {
                A0A(str, str2);
                return;
            } else if (num == C0RG.A0N) {
                A06(this, str, "Failed to fetch required information for sdk initialization.", "NETWORK_FAILURE");
                return;
            }
        }
        this.A0Q.add(str);
    }

    public void A0M(String str, String str2) {
        if (str2 != null) {
            ((C48382N1l) this.A05.get()).A01(this.A00, new C49784Nyn(this, str, str2), str2);
            return;
        }
        NH0 nh0 = this.A0D;
        N00 n00 = new N00();
        n00.A00(MJ1.SOLO);
        n00.A01 = null;
        nh0.A0B = new N36(n00);
        nh0.A0D = AbstractC36436HSr.A0m();
        ((C41911Jra) this.A06.get()).A03(this.A00);
        nh0.A08(null);
        A05(this, A0E(), str);
    }

    public void A0N(String str, String str2, String str3, String str4, boolean z) throws IOException {
        MUY muy = (MUY) this.A07.get();
        FbUserSession fbUserSession = this.A00;
        C48319MzD c48319MzD = new C48319MzD(this, str);
        NH0 nh0 = this.A0D;
        C48215Mw4 c48215Mw4 = nh0.A09;
        String str5 = nh0.A0K;
        Boolean boolValueOf = Boolean.valueOf(z);
        C24750yX.A0G(fbUserSession, 0);
        if (c48215Mw4 == null) {
            AbstractC44810L6p.A1P("Could not create PassThroughRequest");
            c48319MzD.A00();
            return;
        }
        String str6 = c48215Mw4.A0f;
        String str7 = ((User) C273418w.A0D(muy.A04)).A17;
        C24750yX.A0C(str7);
        if (str6 != null) {
            boolean zA1T = C18O.A1T((str4.length() > 15000L ? 1 : (str4.length() == 15000L ? 0 : -1)));
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "request");
            C06T.A00(c06tA0Q, str3, "sdk_version");
            C06T.A00(c06tA0Q, str6, "game_id");
            C06T.A00(c06tA0Q, str5, "session_id");
            C06T.A00(c06tA0Q, str7, "actor_id");
            C06T.A00(c06tA0Q, boolValueOf, "is_secure_shield_request");
            if (zA1T) {
                Object obj = muy.A00.get();
                C24750yX.A0C(obj);
                Context context = (Context) obj;
                C24750yX.A0G(context, 0);
                try {
                    try {
                        File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0k(new ContextWrapper(context).getFilesDir().getAbsolutePath(), File.separator, "pass_through_request_path"));
                        if (!fileA0G.exists()) {
                            fileA0G.mkdirs();
                        }
                        File fileA0F = AnonymousClass001.A0F(fileA0G, "PassThroughRequest");
                        fileA0F.deleteOnExit();
                        FileWriter fileWriter = new FileWriter(fileA0F);
                        try {
                            fileWriter.write(str4);
                            try {
                                fileWriter.close();
                            } catch (IOException unused) {
                            }
                            String strA0h = AbstractC10760Rg.A0h(str5, str2, AbstractC10760Rg.A0k(str7, str6, str4).hashCode());
                            C24750yX.A0C(strA0h);
                            try {
                                C06T.A00(c06tA0Q, ((C53928Qj7) ((C48321MzF) C273418w.A0D(muy.A03)).A00(fileA0F, strA0h).get()).A05, "data_file_handle");
                            } catch (InterruptedException | ExecutionException unused2) {
                            }
                        } catch (IOException unused3) {
                            fileWriter.close();
                            AbstractC44810L6p.A1P("Could not generate file for PassThroughRequest.");
                            c48319MzD.A00();
                            AbstractC44810L6p.A1P("Could not create PassThroughRequest");
                            c48319MzD.A00();
                        } catch (Throwable th) {
                            try {
                                fileWriter.close();
                                throw th;
                            } catch (IOException unused4) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (IOException unused5) {
                }
            } else {
                C06T.A00(c06tA0Q, str4, "data");
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45753LjY.class, "InstantGamePassThroughMutation", null, "input", "fbandroid", -2048511809, 384, 3327668487L, 3327668487L, false, true));
            LWn lWnA00 = LWn.A00(c48319MzD, 23);
            C1OB c1ob = (C1OB) AbstractC93754aD.A0m(muy.A01, fbUserSession, 16586);
            AbstractC36438HSt.A1N(c99824lLA02);
            C273418w.A0J(muy.A02, lWnA00, c1ob.A04(c99824lLA02));
            return;
        }
        AbstractC44810L6p.A1P("gameId is null");
        c48319MzD.A00();
        AbstractC44810L6p.A1P("Could not create PassThroughRequest");
        c48319MzD.A00();
    }

    public void A0O(String str, List list) throws JSONException {
        if (this.A0F != null) {
            Integer num = this.A0I;
            if (num == C0RG.A0C) {
                A08(this, str, list);
            } else {
                if (num == C0RG.A0N) {
                    A06(this, str, "Failed to fetch player data", "NETWORK_FAILURE");
                    return;
                }
                this.A0O.add(AbstractC36435HSq.A0e(str, list));
                A02();
            }
        }
    }

    public void A0P(String str, JSONObject jSONObject) throws JSONException {
        if (this.A0S == null) {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            this.A0R = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            this.A0S = scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new RunnableC50019O8n(this), 0L, 5L, TimeUnit.SECONDS);
        }
        Integer num = this.A0I;
        if (num == C0RG.A0C) {
            A09(this, str, jSONObject);
        } else {
            if (num == C0RG.A0N) {
                A06(this, str, "Failed to fetch player data", "NETWORK_FAILURE");
                return;
            }
            this.A0P.add(AbstractC36435HSq.A0e(str, jSONObject));
            A02();
        }
    }
}
