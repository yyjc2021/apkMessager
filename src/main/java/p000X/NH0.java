package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicksilver.common.sharing.GamesContextPickerFilterParams;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NH0 {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C46852MSw A06;
    public OYC A07;
    public InterfaceC50527OWy A08;
    public C48215Mw4 A09;
    public QuicksilverIntentExtras A0A;
    public N36 A0B;
    public Boolean A0C;
    public Integer A0D;
    public Integer A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public Map A0O;
    public boolean A0P;
    public boolean A0Q;
    public N2X A0R;

    public static void A00(NH0 nh0) {
        if (nh0.A0K != null) {
            FYJ fyj = (FYJ) nh0.A05.get();
            FbUserSession fbUserSession = nh0.A00;
            C48215Mw4 c48215Mw4 = nh0.A09;
            String str = c48215Mw4 == null ? null : c48215Mw4.A0f;
            String str2 = nh0.A0G;
            String str3 = nh0.A0J;
            String str4 = nh0.A0K;
            C24750yX.A0G(fbUserSession, 0);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "game_id");
            C06T.A00(c06tA0Q, str2, "context_token_id");
            C06T.A00(c06tA0Q, str3, "payload");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str4, "session_id");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45766Ljl.class, "InstantGameSessionComplete", null, "input", "fbandroid", -2138265249, 192, 2660767528L, 2660767528L, false, true));
            C1081255u c1081255u = new C1081255u();
            c1081255u.A02(c99824lLA02);
            ((AbstractC64982wv) c1081255u).A03 = AbstractC22360AkL.A08();
            ((AbstractC64982wv) c1081255u).A01 = 100;
            C1081455w c1081455wA00 = c1081255u.A00();
            C24750yX.A0K(c1081455wA00, "null cannot be cast to non-null type com.facebook.offlinemode.db.PendingGraphQlMutationRequest");
            C273418w.A0J(fyj.A02, new O4Y(8), C1OB.A01(C1O9.A02(fbUserSession), C1081055s.A02, c1081455wA00));
        }
    }

    public static void A01(NH0 nh0, N2X n2x) {
        nh0.A0D = Integer.valueOf(n2x.A00);
        nh0.A0F = n2x.A06;
    }

    public GamesContextPickerFilterParams A02(JSONObject jSONObject) throws JSONException {
        String str;
        JSONObject jSONObject2 = jSONObject.getJSONObject("content");
        ImmutableList immutableListCopyOf = null;
        Integer numValueOf = !jSONObject2.isNull("minSize") ? Integer.valueOf(jSONObject2.getInt("minSize")) : null;
        Integer numValueOf2 = !jSONObject2.isNull("maxSize") ? Integer.valueOf(jSONObject2.getInt("maxSize")) : null;
        if (!jSONObject2.isNull("filters") && jSONObject2.getJSONArray("filters").length() > 0) {
            JSONArray jSONArray = jSONObject2.getJSONArray("filters");
            LinkedList linkedListA11 = C18N.A11();
            for (int i = 0; i < jSONArray.length(); i++) {
                C18N.A1L(jSONArray.get(i), linkedListA11);
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) linkedListA11);
        }
        C48215Mw4 c48215Mw4 = this.A09;
        if (c48215Mw4 == null || (str = c48215Mw4.A0f) == null) {
            str = "";
        }
        C24750yX.A0G(str, 3);
        if (numValueOf == null && numValueOf2 == null && immutableListCopyOf == null) {
            return null;
        }
        GamesContextPickerFilterParams gamesContextPickerFilterParams = new GamesContextPickerFilterParams();
        gamesContextPickerFilterParams.A02 = numValueOf;
        gamesContextPickerFilterParams.A01 = numValueOf2;
        gamesContextPickerFilterParams.A00 = immutableListCopyOf;
        gamesContextPickerFilterParams.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gamesContextPickerFilterParams;
    }

    public MRL A03(String str, String str2) {
        boolean z;
        ImmutableSet immutableSet;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        C48215Mw4 c48215Mw4 = this.A09;
        String str3 = "Can not perform this operation before game start.";
        if (c48215Mw4 == null) {
            z = false;
        } else {
            if (c48215Mw4.A0p && !this.A0P) {
                z = false;
                if (str != null && (immutableList = c48215Mw4.A0P) != null && immutableList.contains(str)) {
                    if (str.equals(WebViewToServiceMessageEnum.A0o.toString())) {
                        if (str2 != null) {
                            immutableList2 = c48215Mw4.A0Q;
                            if (immutableList2 != null && immutableList2.contains(str2)) {
                                z = true;
                            }
                        }
                    } else if (str.equals(WebViewToServiceMessageEnum.A0w.toString())) {
                        if (str2 != null) {
                            immutableList2 = c48215Mw4.A0O;
                            if (immutableList2 != null) {
                                z = true;
                            }
                        }
                    }
                }
                str3 = !z ? "Can not perform this operation before authorization." : null;
            } else if (!this.A0E.equals(C0RG.A01) && ((immutableSet = c48215Mw4.A0V) == null || !immutableSet.contains(str))) {
                NP2 np2A0Q = AbstractC44810L6p.A0Q(this.A04);
                String str4 = c48215Mw4.A0f;
                C45071LNo c45071LNoA00 = C45071LNo.A00(ECH.A08(np2A0Q.A0B));
                String strA00 = C18M.A00(2015);
                AbstractC62122ri abstractC62122riA0G = ECF.A0G(c45071LNoA00, strA00);
                if (abstractC62122riA0G.A0C()) {
                    abstractC62122riA0G.A09("pigeon_reserved_keyword_module", "quicksilver");
                    abstractC62122riA0G.A09("game_id", str4);
                    abstractC62122riA0G.A09("event", strA00);
                    abstractC62122riA0G.A09(TraceFieldType.AdhocEventName, str);
                    abstractC62122riA0G.A09("event_type", "CLIENT");
                    abstractC62122riA0G.A03();
                }
                z = false;
            }
            z = true;
        }
        MRL mrl = new MRL();
        mrl.A01 = z;
        mrl.A00 = str3;
        return mrl;
    }

    public void A04() {
        A00(this);
        this.A0O.clear();
        this.A0B = new N36(new N00());
        this.A0H = null;
        this.A0E = C0RG.A00;
        this.A0I = null;
        this.A0G = null;
        this.A0D = null;
        this.A0K = null;
        this.A0C = C18N.A0g();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05() {
        if (this.A0A == null) {
            AbstractC44810L6p.A0Q(this.A04).A0J("intent_extras_not_set", "GameSessionContextManager.getIntentExtras() returns null.");
            return;
        }
        C49151Nhb c49151Nhb = (C49151Nhb) this.A03.get();
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 0);
        c49151Nhb.A03 = num;
        QuicksilverIntentExtras quicksilverIntentExtras = this.A0A;
        String str = quicksilverIntentExtras.A0G;
        if (str != null) {
            String str2 = quicksilverIntentExtras.A09;
            C48377N0v c48377N0v = (C48377N0v) this.A02.get();
            InterfaceC50527OWy interfaceC50527OWy = this.A08;
            MRK mrk = c48377N0v.A07;
            if (mrk != null) {
                mrk.A00 = 1;
            }
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA04 = C273418w.A04(c48377N0v.A06);
            if (C18N.A1X(C1CO.A0B(fbUserSessionA04, 0), 36320429594263885L)) {
                C1BN.A0A();
                boolean z = C18N.A1X(C1CO.A08(), 2342163438807236937L) ? false : true;
                C48377N0v.A00(fbUserSessionA04, interfaceC50527OWy, new C49791Nyu(c48377N0v, str, z), c48377N0v, null, str, false);
                OYC oyc = this.A07;
                if (oyc != null) {
                    oyc.C7R(null, str, str2);
                }
            }
        } else {
            String str3 = quicksilverIntentExtras.A0F;
            String strA0r = AbstractC44814L6t.A0r(quicksilverIntentExtras.A01);
            String str4 = quicksilverIntentExtras.A08;
            String str5 = quicksilverIntentExtras.A0B;
            String str6 = quicksilverIntentExtras.A0M;
            String str7 = quicksilverIntentExtras.A09;
            String str8 = quicksilverIntentExtras.A0L;
            this.A0M = str6;
            OYC oyc2 = this.A07;
            if (oyc2 != null) {
                oyc2.C7R(str3, null, str7);
            }
            QuicksilverIntentExtras quicksilverIntentExtras2 = this.A0A;
            this.A0L = quicksilverIntentExtras2 == null ? null : quicksilverIntentExtras2.A0I;
            C48377N0v c48377N0v2 = (C48377N0v) this.A02.get();
            QuicksilverIntentExtras quicksilverIntentExtras3 = this.A0A;
            c48377N0v2.A01(this.A08, str3, quicksilverIntentExtras3 != null ? quicksilverIntentExtras3.A06 : null, strA0r, str4, str5, str6, this.A0L, quicksilverIntentExtras3 != null ? quicksilverIntentExtras3.A04 : null, str8);
        }
        this.A0H = this.A0A.A0B;
    }

    public void A06(N2X n2x) {
        this.A0R = n2x;
        N36 n36 = n2x.A03;
        if (n36 != null) {
            N00 n00 = new N00();
            n00.A01 = n36.A00;
            n00.A00(n36.A00());
            this.A0B = new N36(n00);
            AbstractC44810L6p.A0Q(this.A04).A0I(AbstractC10760Rg.A0Z("context_token_id_", n2x.A07), ConstantsKt.CAMERA_ID_BACK);
        }
    }

    public void A07(Integer num) {
        this.A0E = num;
        this.A0I = num.intValue() != 1 ? null : C18O.A0e();
    }

    public void A08(String str) {
        A00(this);
        this.A0G = str;
        String strA0e = C18O.A0e();
        this.A0K = strA0e;
        if (strA0e != null) {
            AbstractC44810L6p.A0Q(this.A04).A0I("game_session_id", this.A0K);
        }
        if (!this.A0C.booleanValue()) {
            this.A0C = AnonymousClass001.A0K();
            if (this.A0G != null) {
                AbstractC44810L6p.A0Q(this.A04).A0I("original_context_token_id", this.A0G);
            }
        }
        if (this.A09 != null) {
            FYJ fyj = (FYJ) this.A05.get();
            FbUserSession fbUserSession = this.A00;
            String str2 = this.A09.A0f;
            String str3 = this.A0G;
            String str4 = this.A0H;
            String str5 = this.A0K;
            String str6 = this.A0M;
            C24750yX.A0G(fbUserSession, 0);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "game_id");
            C06T.A00(c06tA0Q, str3, "context_token_id");
            C06T.A00(c06tA0Q, str4, "payload");
            C06T.A00(c06tA0Q, str5, "session_id");
            if (str6 != null) {
                C06T.A00(c06tA0Q, str6, Property.SYMBOL_Z_ORDER_SOURCE);
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45767Ljm.class, "InstantGameSessionStart", null, "input", "fbandroid", 586776373, 288, 750335072L, 750335072L, false, true));
            C1081255u c1081255u = new C1081255u();
            c1081255u.A02(c99824lLA02);
            ((AbstractC64982wv) c1081255u).A03 = AbstractC22360AkL.A08();
            ((AbstractC64982wv) c1081255u).A01 = 100;
            C1081455w c1081455wA00 = c1081255u.A00();
            C24750yX.A0K(c1081455wA00, "null cannot be cast to non-null type com.facebook.offlinemode.db.PendingGraphQlMutationRequest");
            ListenableFuture listenableFutureA01 = C1OB.A01(C1O9.A02(fbUserSession), C1081055s.A02, c1081455wA00);
            C273418w.A0J(fyj.A02, new O4Y(9), listenableFutureA01);
        }
        OYC oyc = this.A07;
        if (oyc != null) {
            oyc.C7I();
        }
    }
}
