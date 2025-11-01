package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import com.facebook.common.dextricks.DexStore;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameVideoShareMedia;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NzA implements OZB {
    public final Context A00;
    public final C62082rd A01;
    public final NP2 A02;
    public final NH0 A03;
    public final OZA A04;
    public final C47845MpG A05;
    public final /* synthetic */ OZA A06;
    public final /* synthetic */ M17 A07;

    public NzA(LT8 lt8, NP2 np2, NH0 nh0, OZA oza, C47845MpG c47845MpG, M17 m17) {
        this.A06 = oza;
        this.A07 = m17;
        C24750yX.A0J(np2, nh0);
        this.A04 = oza;
        this.A02 = np2;
        this.A03 = nh0;
        this.A05 = c47845MpG;
        this.A01 = lt8;
        this.A00 = C18N.A0D();
    }

    public static final String A00(String str, JSONObject jSONObject) throws JSONException {
        String string = null;
        if (!jSONObject.isNull(str)) {
            try {
                string = jSONObject.getString(str);
                return string;
            } catch (JSONException unused) {
            }
        }
        return string;
    }

    public static final String A01(JSONObject jSONObject) {
        return AbstractC44810L6p.A0r("promiseID", jSONObject.getJSONObject("content"));
    }

    public static void A02(NP2 np2, Object obj, String str, StringBuilder sb, Throwable th) {
        sb.append(str);
        sb.append(obj);
        np2.A0L("javascript_interface_error", sb.toString(), th);
    }

    public static final void A03(NzA nzA, String str) throws JSONException {
        nzA.A05.A00.Cmi(str, "Missing or malformed object data", "INVALID_PARAM");
    }

    @Override // p000X.OZB
    public void BqX(JSONObject jSONObject) {
        try {
            String strA01 = A01(jSONObject);
            this.A04.BqW(AbstractC93754aD.A0M(this.A00), strA01);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onAuthorizeAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void Brh(JSONObject jSONObject) {
        M17 m17 = this.A07;
        C273418w.A07(m17.A04).A06(new RunnableC50022O8q(m17));
        try {
            this.A04.Brg(jSONObject.getInt("content"));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onBeginLoad: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void Bsz(JSONObject jSONObject) {
        try {
            this.A04.Bsy(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onCanCreateShortcutAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void Bty(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            try {
                String string = AbstractC44814L6t.A0y(jSONObject).getString("contextTokenID");
                if (string != null && string.equals(StrictModeDI.empty)) {
                    string = null;
                }
                this.A04.Btx(strA01, string);
            } catch (JSONException unused) {
                A03(this, strA01);
            }
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onChangeContextAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void Bxi(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
            String string = jSONObjectA0y.getString("type");
            String string2 = jSONObjectA0y.getString("print");
            if ("error".equals(string)) {
                C18960nH.A0N("QuicksilverAndroid", "Received javascript errors: %s", string2);
            }
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onConsole: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void Bxm(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            String string = AbstractC44814L6t.A0y(jSONObject).getString("token");
            OZA oza = this.A04;
            C24750yX.A0F(string);
            oza.Bxl(strA01, string);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onConsumePurchaseAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void By7(JSONObject jSONObject) {
        try {
            String strA01 = A01(jSONObject);
            this.A04.By8(this.A03.A02(jSONObject), strA01);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onContextChooseAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void By9(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            try {
                JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
                JSONArray jSONArray = jSONObjectA0y.has("playerIDs") ? jSONObjectA0y.getJSONArray("playerIDs") : AbstractC44810L6p.A12();
                if (jSONObjectA0y.has("shouldCreateGroup")) {
                    jSONObjectA0y.getBoolean("shouldCreateGroup");
                }
                OZA oza = this.A04;
                C24750yX.A0F(jSONArray);
                oza.ByA(strA01, jSONArray);
            } catch (JSONException unused) {
            }
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onContextCreateAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void ByD(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            try {
                String string = AbstractC44814L6t.A0y(jSONObject).getString("id");
                OZA oza = this.A04;
                C24750yX.A0F(string);
                oza.ByC(strA01, string);
            } catch (JSONException unused) {
                A03(this, strA01);
            }
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onContextSwitchAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void Byk(JSONObject jSONObject) {
        try {
            this.A04.Byj(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onCreateShortcutAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C2v(JSONObject jSONObject) {
        if (jSONObject.has("content")) {
            try {
                this.A04.CcO(AbstractC44810L6p.A13("content", jSONObject));
            } catch (JSONException e) {
                A02(this.A02, jSONObject, "Invalid JSON content received by onEndGame: ", AnonymousClass001.A0k(), e);
            }
        }
    }

    @Override // p000X.OZB
    public void C58(JSONObject jSONObject) {
        try {
            this.A04.C57(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onFetchCatalogAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C5A(JSONObject jSONObject) {
        try {
            this.A04.C59(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onFetchContextPlayersAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C5I(JSONObject jSONObject) {
        try {
            this.A04.C5H(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onFetchPurchasesAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C6P(JSONObject jSONObject) {
        try {
            this.A04.C6O(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onContextSwitchAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C7O() {
        M17 m17 = this.A07;
        m17.A01 = C273418w.A01(m17.A0A);
        this.A06.C7N();
    }

    @Override // p000X.OZB
    public void C7f(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
            String string = jSONObjectA0y.getString("request");
            String string2 = jSONObjectA0y.getString("sdkVersion");
            String string3 = jSONObjectA0y.getString("data");
            OZA oza = this.A04;
            C24750yX.A0F(string);
            C24750yX.A0F(string2);
            C24750yX.A0F(string3);
            oza.C7e(strA01, string, string2, string3);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onGenericDialogAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C7h(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
            String string = jSONObjectA0y.getString("request");
            String string2 = jSONObjectA0y.getString("sdkVersion");
            String string3 = jSONObjectA0y.getString("data");
            OZA oza = this.A04;
            C24750yX.A0F(string);
            C24750yX.A0F(string2);
            C24750yX.A0F(string3);
            oza.C7g(strA01, string, string2, string3);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onGenericDialogAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C7p(JSONObject jSONObject) {
        try {
            this.A04.C7o(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onGetClipboardTextAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C7r(JSONObject jSONObject) {
        try {
            this.A04.C7q(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onGetConnectedPlayersAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C7u(JSONObject jSONObject) {
        try {
            String strA01 = A01(jSONObject);
            String strA0r = AbstractC44810L6p.A0r("placementID", AbstractC44814L6t.A0y(jSONObject));
            AbstractC93754aD.A14(this.A00);
            this.A04.C7v(strA01, strA0r);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onGetInterstitialAdAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C7y(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            try {
                JSONArray jSONArray = jSONObject.getJSONObject("content").getJSONArray(PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE);
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(jSONArray);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string = jSONArray.getString(i);
                    C24750yX.A0C(string);
                    arrayListA0y.add(string);
                }
                this.A04.C7x(strA01, arrayListA0y);
            } catch (JSONException unused) {
                A03(this, strA01);
            }
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onGetPlayerDataAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C80(JSONObject jSONObject) {
        try {
            this.A04.C7z(A01(jSONObject), AbstractC44810L6p.A0r("placementID", AbstractC44814L6t.A0y(jSONObject)));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onGetRewardedInterstitialAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C82(JSONObject jSONObject) {
        try {
            this.A04.C81(A01(jSONObject), AbstractC44810L6p.A0r("placementID", AbstractC44814L6t.A0y(jSONObject)));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onGetRewardedVideoAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C84(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            String string = AbstractC44814L6t.A0y(jSONObject).getString("requestPayload");
            OZA oza = this.A04;
            C24750yX.A0F(string);
            oza.C83(strA01, string);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onGetSignedPlayerInfoAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C8O(JSONObject jSONObject) {
        try {
            this.A04.C8N(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onHideBannerAdAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void C9M(JSONObject jSONObject) throws JSONException {
        String string;
        try {
            OZA oza = this.A04;
            String strA01 = A01(jSONObject);
            try {
                string = AbstractC44814L6t.A0y(jSONObject).getString("sdkVersion");
            } catch (JSONException unused) {
                string = "";
            }
            oza.C9L(strA01, string);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onInitializeAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CBx(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            String strA0r = AbstractC44810L6p.A0r("adInstanceID", AbstractC44810L6p.A13("content", jSONObject));
            try {
                this.A04.CBw(strA01, strA0r, AbstractC44810L6p.A13("content", jSONObject).getString("userIntentLevel"));
            } catch (Exception e) {
                this.A02.A0L("javascript_interface_error", AnonymousClass001.A0Z(jSONObject, "Invalid intent level JSON content received by onLoadAdAsync: ", AnonymousClass001.A0k()), e);
                this.A04.CBw(strA01, strA0r, null);
            }
        } catch (JSONException e2) {
            this.A02.A0L("javascript_interface_error", AnonymousClass001.A0Z(jSONObject, "Invalid JSON content received by onLoadAdAsync: ", AnonymousClass001.A0k()), e2);
        }
    }

    @Override // p000X.OZB
    public void CBz(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            String strA0r = AbstractC44810L6p.A0r("placementID", AbstractC44810L6p.A13("content", jSONObject));
            String string = C0RG.A01.intValue() != 0 ? "BOTTOM" : "TOP";
            try {
                string = AbstractC44810L6p.A13("content", jSONObject).getString("bannerPosition");
            } catch (JSONException unused) {
            }
            this.A04.CBy(strA01, strA0r, string);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onLoadBannerAdAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CDo(JSONObject jSONObject) throws JSONException {
        boolean z;
        boolean z2;
        try {
            JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
            OZA oza = this.A04;
            String strA01 = A01(jSONObject);
            String strA00 = A00("matchTag", jSONObjectA0y);
            String strA002 = A00("dialogTitle", jSONObjectA0y);
            String strA003 = A00("dialogTextLineOne", jSONObjectA0y);
            String strA004 = A00("dialogTextLineTwo", jSONObjectA0y);
            String strA005 = A00("dialogButtonText", jSONObjectA0y);
            String strA006 = A00("bannerSearchText", jSONObjectA0y);
            String strA007 = A00("bannerRetryText", jSONObjectA0y);
            String strA008 = A00("bannerMatchFoundText", jSONObjectA0y);
            String strA009 = A00("bannerUserAlreadyInThreadText", jSONObjectA0y);
            try {
                z = jSONObjectA0y.getBoolean("switchContextWhenMatched");
            } catch (JSONException unused) {
                z = false;
            }
            try {
                z2 = jSONObjectA0y.getBoolean("offlineMatch");
            } catch (JSONException unused2) {
                z2 = false;
            }
            oza.CDn(strA01, strA00, strA002, strA003, strA004, strA005, strA006, strA007, strA008, strA009, z, z2);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onMatchPlayerAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CGk(JSONObject jSONObject) throws JSONException {
        String strA00;
        try {
            Context context = this.A00;
            A01(jSONObject);
            JSONObject jSONObjectA13 = AbstractC44810L6p.A13("content", jSONObject);
            String string = jSONObjectA13.getString("effectID");
            String string2 = jSONObjectA13.getString("payload");
            String string3 = jSONObjectA13.getString("app_id");
            String strA002 = AbstractC50862Ofx.A00(191);
            try {
                strA00 = jSONObject.getJSONObject("content").getString("cameraType");
            } catch (JSONException unused) {
                strA00 = AbstractC50862Ofx.A00(160);
            }
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setClassName(context, "com.facebook.inspiration.urilauncher.InspirationUriLauncherActivity");
            intentA03.putExtra("effect_id", string);
            intentA03.putExtra("reason", "feed_cta");
            intentA03.putExtra("ar_game_id", string3);
            intentA03.putExtra("ar_game_payload", string2);
            intentA03.putExtra("device_position", "front");
            intentA03.putExtra(strA002, strA00);
            AbstractC10200Or.A04(intentA03, this.A01, MI7.A02.code);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onOpenCameraWithEffectAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CJd(JSONObject jSONObject) {
        try {
            this.A04.CJc(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onPerformHapticFeedbackAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CMx(JSONObject jSONObject) {
        try {
            AbstractC93754aD.A14(this.A00);
            this.A04.CMy(jSONObject.getInt("content"));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onProgressLoad: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CNO(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObjectA13 = AbstractC44810L6p.A13(DexStore.CONFIG_FILENAME, jSONObject.getJSONObject("content"));
            String strA01 = A01(jSONObject);
            String string = jSONObjectA13.getString("productID");
            String strA00 = A00("developerPayload", jSONObjectA13);
            OZA oza = this.A04;
            C24750yX.A0F(string);
            oza.CNN(strA01, string, strA00);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onPurchaseAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CNj() {
        this.A04.CNk();
    }

    @Override // p000X.OZB
    public void COh() {
        this.A04.COg();
    }

    @Override // p000X.OZB
    public void CRc(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.getInt("content");
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onScore: ", AnonymousClass001.A0k(), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    @Override // p000X.OZB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CTU(JSONObject jSONObject) throws JSONException {
        String str;
        try {
            String strA01 = A01(jSONObject);
            JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
            String string = jSONObjectA0y.getString("request");
            String string2 = jSONObjectA0y.getString("sdkVersion");
            String string3 = jSONObjectA0y.getString("data");
            boolean z = false;
            boolean zOptBoolean = jSONObjectA0y.optBoolean("isSecureShieldRequest", false);
            if (zOptBoolean) {
                C48215Mw4 c48215Mw4 = this.A03.A09;
                if (c48215Mw4 != null && (str = c48215Mw4.A0h) != null) {
                    String host = new URL(str).getHost();
                    C03L c03lA0y = AbstractC22352AkD.A0y("shield-apps-.*\\.fbsbx\\.com");
                    C24750yX.A0F(host);
                    if (c03lA0y.A08(host)) {
                    }
                }
            } else {
                z = zOptBoolean;
            }
            OZA oza = this.A04;
            C24750yX.A0F(string);
            C24750yX.A0F(string2);
            C24750yX.A0F(string3);
            oza.CTT(strA01, string, string2, string3, z);
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onSendPassThroughAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CTp(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            try {
                String string = AbstractC44814L6t.A0y(jSONObject).getString("text");
                OZA oza = this.A04;
                C24750yX.A0F(string);
                oza.CTo(strA01, string);
            } catch (JSONException unused) {
                A03(this, strA01);
            }
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onSetClipboardTextAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CTu(JSONObject jSONObject) {
        try {
            String strA01 = A01(jSONObject);
            try {
                JSONObject jSONObjectA13 = AbstractC44810L6p.A13("data", jSONObject.getJSONObject("content"));
                AbstractC93754aD.A14(this.A00);
                this.A04.CTv(strA01, jSONObjectA13);
            } catch (JSONException unused) {
                A03(this, strA01);
            }
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onSetPlayerDataAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CTy(JSONObject jSONObject) {
        try {
            this.A04.CTx(AbstractC44810L6p.A0r("content", jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onSetSessionData: ", AnonymousClass001.A0k(), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:4:0x0018, B:6:0x0031, B:7:0x0035, B:9:0x003b, B:10:0x003f, B:12:0x0045, B:13:0x0049, B:15:0x004f, B:16:0x0053, B:18:0x0059, B:20:0x0063, B:22:0x006d, B:27:0x007d, B:29:0x0083, B:31:0x008f, B:33:0x00a9, B:32:0x009b), top: B:40:0x0018, outer: #1 }] */
    @Override // p000X.OZB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CU5(JSONObject jSONObject) throws JSONException {
        InstantGameImageShareMedia instantGameImageShareMedia;
        String string;
        try {
            String strA01 = A01(jSONObject);
            try {
                JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
                String string2 = jSONObjectA0y.getString("image");
                String string3 = jSONObjectA0y.getString("text");
                String string4 = jSONObjectA0y.has("data") ? jSONObjectA0y.getString("data") : null;
                String string5 = jSONObjectA0y.has("pollID") ? jSONObjectA0y.getString("pollID") : null;
                String string6 = jSONObjectA0y.has("shareDestination") ? jSONObjectA0y.getString("shareDestination") : null;
                boolean z = jSONObjectA0y.has("switchContext") ? jSONObjectA0y.getBoolean("switchContext") : false;
                if (jSONObjectA0y.has("media")) {
                    JSONObject jSONObject2 = jSONObjectA0y.getJSONObject("media");
                    if (jSONObject2.has("video")) {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("video");
                        if (jSONObject3.has("url") && (string = jSONObject3.getString("url")) != null && URLUtil.isHttpsUrl(string) && C24750yX.areEqual(MimeTypeMap.getFileExtensionFromUrl(string), "mp4")) {
                            Uri uriA0F = AbstractC93734aB.A0F(string);
                            InstantGameVideoShareMedia instantGameVideoShareMedia = new InstantGameVideoShareMedia();
                            instantGameVideoShareMedia.A00 = uriA0F;
                            instantGameImageShareMedia = instantGameVideoShareMedia;
                        } else {
                            C24750yX.A0F(string2);
                            C24750yX.A0G(string2, 1);
                            InstantGameImageShareMedia instantGameImageShareMedia2 = new InstantGameImageShareMedia();
                            instantGameImageShareMedia2.A00 = string2;
                            instantGameImageShareMedia = instantGameImageShareMedia2;
                        }
                    }
                }
                OZA oza = this.A04;
                C24750yX.A0F(string3);
                oza.CU6(instantGameImageShareMedia, strA01, string3, string4, string5, string6, jSONObjectA0y, z);
            } catch (JSONException unused) {
                A03(this, strA01);
            }
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onShareAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CUK(JSONObject jSONObject) {
        try {
            this.A04.CUJ(A01(jSONObject), AbstractC44810L6p.A0r("adInstanceID", AbstractC44814L6t.A0y(jSONObject)));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onShowAdAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CXa(JSONObject jSONObject) {
        try {
            this.A04.CXZ(A01(jSONObject));
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onSubscribeBotAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void CZ2(JSONObject jSONObject) throws JSONException {
        try {
            String strA01 = A01(jSONObject);
            try {
                JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
                String string = jSONObjectA0y.getString("app_id");
                String string2 = jSONObjectA0y.getString("payload");
                OZA oza = this.A04;
                C24750yX.A0F(string);
                C24750yX.A0F(string2);
                oza.CZ1(strA01, string, string2);
            } catch (JSONException unused) {
                A03(this, strA01);
            }
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Invalid JSON content received by onChangeContextAsync: ", AnonymousClass001.A0k(), e);
        }
    }

    @Override // p000X.OZB
    public void Cmh(String str, String str2, JSONObject jSONObject) {
        try {
            String strA01 = A01(jSONObject);
            if (strA01.length() != 0) {
                this.A05.A00.Cmi(strA01, str, str2);
            }
        } catch (JSONException e) {
            A02(this.A02, jSONObject, "Trying to reject a message with invalid JSON: ", AnonymousClass001.A0k(), e);
        }
    }
}
