package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Nmm */
/* loaded from: classes9.dex */
public final class C49362Nmm implements HMR {
    public C273618z A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public C48256My8 A03;
    public C48624NCx A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0036  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2, types: [X.N2N] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [X.N2N] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // p000X.HMR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CjL(ImmutableMap immutableMap) throws JSONException {
        ?? A00;
        N2N n2n;
        this.A00.A02();
        String strA1A = AbstractC165607oQ.A1A(immutableMap, "utm_source");
        String strA1A2 = AbstractC165607oQ.A1A(immutableMap, "utm_campaign");
        String strA1A3 = AbstractC165607oQ.A1A(immutableMap, "utm_content");
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A02);
        C48624NCx c48624NCx = this.A04;
        C47780Mo8 c47780Mo8 = c48624NCx.A00;
        boolean zA1P = C18P.A1P(66284);
        if (c47780Mo8.A00 != null) {
            A00 = zA1P ? 0 : 1;
        }
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        if (C45058LNb.A00 == null) {
            synchronized (C45058LNb.class) {
                if (C45058LNb.A00 == null) {
                    C45058LNb.A00 = new C45058LNb(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C45058LNb.A00, "messenger_playstore_install_broadcast_received");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("user_state", A00 != 0 ? "nux_finished" : c48624NCx.A00.A00 == null ? C18M.A00(540) : "in_nux");
            abstractC62122riA0G.A03();
        }
        if (A00 == 0) {
            try {
                if ("email".equals(strA1A) && "messenger_unread_emails".equals(strA1A2)) {
                    String strA00 = AbstractC56223RyW.A00(39);
                    A00 = 0;
                    A00 = 0;
                    if (strA1A3 != null) {
                        JSONObject jSONObjectA18 = C18N.A18(strA1A3);
                        if (jSONObjectA18.has(strA00)) {
                            String string = jSONObjectA18.getString(strA00);
                            if (AbstractC29281Ij.A0A(string)) {
                                n2n = null;
                            } else {
                                C2N6.A07(string, "linkHash");
                                n2n = new N2N(string, null, strA00, null, null);
                            }
                            A00 = n2n;
                        } else if (jSONObjectA18.has("thread_fbid")) {
                            String string2 = jSONObjectA18.getString("thread_fbid");
                            if (!AbstractC29281Ij.A0A(string2)) {
                                C2N6.A07(string2, "linkHash");
                                n2n = new N2N(string2, null, "thread_fbid", null, null);
                            }
                            A00 = n2n;
                        }
                    }
                } else if ("mme".equals(strA1A)) {
                    A00 = 0;
                    A00 = 0;
                    if (strA1A3 != null) {
                        JSONObject jSONObjectA182 = C18N.A18(strA1A3);
                        if (jSONObjectA182.has("link_hash")) {
                            A00 = AbstractC47235Mei.A00(jSONObjectA182.getString("link_hash"), jSONObjectA182.optString("prefix"), jSONObjectA182.optString("session_cookie_id"), jSONObjectA182.optString("vc_user_id"));
                        }
                    }
                } else {
                    A00 = 0;
                }
            } catch (JSONException unused) {
            }
            C48624NCx.A00(A00, c48624NCx);
        }
        if ("SMS_INVITE".equals(strA1A)) {
            this.A03.A00(fbUserSessionA0F, true, AbstractC165607oQ.A1A(immutableMap, "invite_tracking_id"));
        }
        C35291fi c35291fiA09 = AbstractC44810L6p.A09(this.A01);
        if (LNS.A00 == null) {
            synchronized (LNS.class) {
                if (LNS.A00 == null) {
                    LNS.A00 = new LNS(c35291fiA09);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G2 = ECF.A0G(LNS.A00, "messenger_install_referral");
        if (abstractC62122riA0G2.A0C()) {
            abstractC62122riA0G2.A09("utm_source", strA1A);
            abstractC62122riA0G2.A09("utm_campaign", strA1A2);
            abstractC62122riA0G2.A09("utm_medium", AbstractC165607oQ.A1A(immutableMap, "utm_medium"));
            abstractC62122riA0G2.A09("utm_content", strA1A3);
            abstractC62122riA0G2.A03();
        }
        C18960nH.A0F("MessengerReferrerDataProcessor", "referralDataReceived");
    }
}
