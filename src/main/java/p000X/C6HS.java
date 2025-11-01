package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;

/* renamed from: X.6HS */
/* loaded from: classes4.dex */
public final class C6HS {
    public PlatformRefParams A00;
    public boolean A01;
    public boolean A02;
    public final C1Ae A03;
    public final C273418w A04 = C273518x.A00(65727);
    public final C273418w A05 = C273518x.A00(65663);
    public final C273418w A06;

    public C6HS(C1Ae c1Ae) {
        this.A03 = c1Ae;
        this.A06 = C273318u.A03(c1Ae.A00.A00, 49277);
    }

    public static final EZI A00(PlatformRefParams platformRefParams, String str, String str2) {
        EZI ezi = new EZI(41);
        if (str2 != null && str2.length() != 0) {
            ezi.A0A("logging_event", str2);
        }
        String str3 = platformRefParams.A00;
        if (str3 != null && str3.length() != 0) {
            ezi.A0A(ECE.A00(650), str3);
            ezi.A0A("page_id", str);
            String str4 = platformRefParams.A01;
            if (str4 != null && str4.length() != 0) {
                ezi.A0A("postback_ref_source", str4);
            }
            String str5 = platformRefParams.A02;
            if (str5 != null && str5.length() != 0) {
                ezi.A0A(AbstractC76793hO.A00(221), str5);
            }
            String str6 = platformRefParams.A03;
            if (str6 != null && str6.length() != 0) {
                ezi.A0A("referer_uri", str6);
            }
        }
        return ezi;
    }

    private final void A01(FbUserSession fbUserSession, EZI ezi, String str) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C5LB c5lb = (C5LB) C273418w.A0D(this.A06);
        AbstractC272018e.A09(this.A03.A00.A00, 66026);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C7HP.class, "MessengerPlatformCTAPostbackRefCodeDeliveryMutation", null, "input", "fbandroid", -1997334390, 384, 2595111636L, 2595111636L, false, true));
        AbstractC93734aB.A1N(c99824lLA02, 730776738836577L);
        c5lb.A04(new C188778v3(this, 3), c1obA02.A05(c99824lLA02, C1081055s.A01), str);
    }

    public static final void A02(FbUserSession fbUserSession, C6HS c6hs, ThreadKey threadKey, User user, String str, String str2) {
        String str3 = user.A17;
        if (str3 == null || str3.length() == 0 || !user.A0D() || str == null || str.length() == 0 || !A04(c6hs, threadKey)) {
            return;
        }
        EZI ezi = new EZI(41);
        ezi.A0A("jwt_partner_token", str);
        ezi.A0A("page_id", str3);
        ezi.A0A("logging_event", str2);
        c6hs.A01(fbUserSession, ezi, "PARTNER_TOKEN_DELIVERY_TASK");
    }

    public static final void A03(C6HS c6hs, ThreadKey threadKey) {
        C0M4 c0m4 = c6hs.A05.A00;
        C48c c48cA0U = C18P.A0U(c0m4);
        C28051Cd c28051Cd = C1DM.A46;
        c48cA0U.Co4(C18O.A0K(c28051Cd.A06("m_dot_me_partner_token"), threadKey.toString()));
        c48cA0U.commit();
        C48c c48cA0U2 = C18P.A0U(c0m4);
        c48cA0U2.Co4(C18O.A0K(c28051Cd.A06("m_dot_me_partner_token_expiration_time_ms"), threadKey.toString()));
        c48cA0U2.commit();
    }

    public static final boolean A04(C6HS c6hs, ThreadKey threadKey) {
        long jAxM = C273418w.A0B(c6hs.A05).AxM(C18O.A0K(C1DM.A46.A06("m_dot_me_partner_token_expiration_time_ms"), threadKey.toString()), 0L);
        boolean z = true;
        if (jAxM != 0) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            long jAxI = mobileConfigUnsafeContext.AxI(36606070688456567L);
            long jCurrentTimeMillis = System.currentTimeMillis() - jAxM;
            long j = 60 * jAxI * 60 * 1000;
            z = false;
            if (jCurrentTimeMillis > j) {
                A03(c6hs, threadKey);
            } else if (mobileConfigUnsafeContext.Ac4(36324595711825637L) && jCurrentTimeMillis < j) {
                return true;
            }
        }
        return z;
    }

    public final void A05(FbUserSession fbUserSession, ThreadKey threadKey, User user, String str, String str2, boolean z) {
        String str3;
        PlatformRefParams platformRefParams;
        String str4;
        C24750yX.A0G(fbUserSession, 0);
        if (user == null || threadKey == null) {
            return;
        }
        C0M4 c0m4 = this.A05.A00;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C28051Cd c28051Cd = C1DM.A46;
        C4JC c4jcA06 = c28051Cd.A06("m_dot_me_ref_param").A06(threadKey.toString());
        C24750yX.A0C(c4jcA06);
        String strBGH = fbSharedPreferences.BGH((C28051Cd) c4jcA06);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324595711629027L) || !z || strBGH == null) {
            if (str == null || !A04(this, threadKey)) {
                return;
            }
            A02(fbUserSession, this, threadKey, user, str, str2);
            return;
        }
        A07(new PlatformRefParams(strBGH, null));
        if (str == null || !A04(this, threadKey)) {
            A06(fbUserSession, user, str2);
        } else if (!this.A02 && (str3 = user.A17) != null && str3.length() != 0 && user.A0D() && (platformRefParams = this.A00) != null && platformRefParams.A00()) {
            String str5 = platformRefParams.A00;
            if (str5 != null && str5.length() != 0) {
                EZI eziA00 = A00(platformRefParams, str3, str2);
                if (str.length() == 0) {
                    str4 = "CTA_REF_DELIVERY_TASK";
                } else {
                    eziA00.A0A("jwt_partner_token", str);
                    str4 = "CTA_REF_AND_PARTNER_TOKEN_DELIVERY_TASK";
                }
                A01(fbUserSession, eziA00, str4);
            }
            this.A02 = true;
        }
        if (this.A02) {
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.Co4(C18O.A0K(c28051Cd.A06("m_dot_me_partner_token"), threadKey.toString()));
            c48cA0U.commit();
        }
    }

    public final void A06(FbUserSession fbUserSession, User user, String str) {
        String str2;
        PlatformRefParams platformRefParams;
        C24750yX.A0G(fbUserSession, 0);
        if (this.A02 || user == null || (str2 = user.A17) == null || str2.length() == 0 || !user.A0D() || (platformRefParams = this.A00) == null || !platformRefParams.A00()) {
            return;
        }
        A01(fbUserSession, A00(platformRefParams, str2, str), "CTA_REF_DELIVERY_TASK");
        this.A02 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07(PlatformRefParams platformRefParams) {
        PlatformRefParams platformRefParams2 = this.A00;
        if (platformRefParams2 == null || !platformRefParams2.equals(platformRefParams)) {
            this.A02 = false;
            this.A00 = platformRefParams;
            String str = platformRefParams.A02;
            boolean z = false;
            if (str != null) {
                try {
                    String strA00 = C7U0.A00(Integer.parseInt(str));
                    if (strA00 != null) {
                        if (AbstractC50862Ofx.A00(30).equals(strA00) || AbstractC50862Ofx.A00(31).equals(strA00)) {
                            z = true;
                        } else if (AbstractC50862Ofx.A00(32).equals(strA00)) {
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
            this.A01 = z;
        }
    }
}
