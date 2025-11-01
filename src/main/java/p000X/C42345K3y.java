package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dialtone.common.DialtoneExtraStatusData;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.K3y, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42345K3y implements OXY {
    public final C273418w A00 = C273518x.A00(98397);

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        return null;
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() throws JSONException {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("is_zero_rating", String.valueOf(C18P.A1P(114732)));
        DialtoneExtraStatusData dialtoneExtraStatusData = (DialtoneExtraStatusData) AbstractC272018e.A05(115191);
        String string = "";
        if (dialtoneExtraStatusData != null) {
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("isFlexPlusFeatureEnabled", dialtoneExtraStatusData.A03);
                jSONObjectA15.put("isVideoScreenCapFeatureEnabled", dialtoneExtraStatusData.A04);
                jSONObjectA15.put("isDialtonePhotoInterstitialEnabled", dialtoneExtraStatusData.A00);
                jSONObjectA15.put("isDialtoneVideoInterstitialEnabled", dialtoneExtraStatusData.A02);
                jSONObjectA15.put("isDialtoneToggleInterstitialEnabled", dialtoneExtraStatusData.A01);
                string = jSONObjectA15.toString();
            } catch (JSONException unused) {
            }
        }
        C24750yX.A0C(string);
        builderA0O.put("dialtone_extra_status", string);
        String strA0F = ((AbstractC90794Lp) C273418w.A0D(this.A00)).A0F();
        if (strA0F == null) {
            strA0F = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        return ECF.A16(builderA0O, AbstractC76793hO.A00(719), strA0F);
    }

    @Override // p000X.OXY
    public String getName() {
        return "ZeroRatingProvider";
    }
}
