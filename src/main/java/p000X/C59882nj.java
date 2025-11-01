package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.interstitial.api.FQLFetchInterstitialResult;
import com.facebook.interstitial.api.GraphQLInterstitialsResult;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.2nj */
/* loaded from: classes2.dex */
public final class C59882nj {
    public static final C0K4 A07 = AnonymousClass016.A01(C59892nk.A00);
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public C59882nj(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = C273318u.A01(contextA00, 16989);
        this.A03 = C273518x.A00(65663);
        this.A04 = C273518x.A00(98421);
        this.A02 = C273518x.A00(65727);
        this.A05 = C273518x.A00(131128);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 131100);
    }

    private final FQLFetchInterstitialResult A00(String str, String str2) throws JSONException {
        Parcelable parcelable;
        Class clsAnk;
        JSONObject jSONObjectA18 = C18N.A18(str2);
        int i = jSONObjectA18.getInt("rank");
        String strOptString = jSONObjectA18.optString("nux_id");
        long j = jSONObjectA18.getLong("fetchTimeMs");
        String strOptString2 = jSONObjectA18.optString("nux_data");
        if (strOptString2 == null || strOptString2.length() == 0) {
            parcelable = null;
        } else {
            String string = jSONObjectA18.getString("nux_data");
            parcelable = null;
            if (string != null && str != null) {
                InterfaceC58382jU interfaceC58382jUA00 = ((MZ8) C273418w.A0D(this.A01)).A00(this.A00, str);
                if (interfaceC58382jUA00 == null) {
                    C273418w.A06(this.A02).DBI("UserInterstitialRepository", AbstractC10760Rg.A0x("No controller available for nux_id ", str, " and nux_type ", ""));
                } else if ((interfaceC58382jUA00 instanceof InterfaceC50833Of3) && (clsAnk = ((InterfaceC50833Of3) interfaceC58382jUA00).Ank()) != null) {
                    try {
                        parcelable = (Parcelable) ((C47P) C273418w.A0D(this.A04)).A0S(string, clsAnk);
                    } catch (Exception e) {
                        C273418w.A06(this.A02).softReport("UserInterstitialRepository", AbstractC10760Rg.A0Z("Failed to parse data for interstitial ", str), e);
                    }
                }
            }
        }
        FQLFetchInterstitialResult fQLFetchInterstitialResult = new FQLFetchInterstitialResult();
        fQLFetchInterstitialResult.rank = i;
        if (strOptString == null) {
            strOptString = "";
        }
        fQLFetchInterstitialResult.nuxID = strOptString;
        fQLFetchInterstitialResult.data = parcelable;
        fQLFetchInterstitialResult.fetchTimeMs = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fQLFetchInterstitialResult;
    }

    public static final C58452jb A01(C59882nj c59882nj) {
        return (C58452jb) c59882nj.A06.A00.get();
    }

    public final InterfaceC76453fL A02(String str, String str2, int i) {
        try {
            if (i == 0) {
                return A00(str, str2);
            }
            if (i != 1) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str2);
            long jOptLong = jSONObject.optLong("fetchTimeMs", 0L);
            boolean zOptBoolean = jSONObject.optBoolean("valid", false);
            return new GraphQLInterstitialsResult(null, jSONObject.optString("nuxId", null), jSONObject.optString("tree_model", null), jSONObject.optInt("rank", 0), jSONObject.optInt("maxViews", 0), jOptLong, zOptBoolean);
        } catch (Exception e) {
            C273418w.A06(this.A02).softReport("UserInterstitialRepository", "Failed to de-serialize interstitial data", e);
            return null;
        }
    }

    public final synchronized void A03(C48c c48c) {
        C24750yX.A0G(c48c, 0);
        c48c.Cph((C28051Cd) A01(this).A03.getValue());
        c48c.Cph((C28051Cd) A01(this).A05.getValue());
        c48c.Cph((C28051Cd) A01(this).A09.getValue());
        c48c.Co4((C28051Cd) A01(this).A02.getValue());
    }
}
