package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.JmU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41724JmU {
    public Context A00;
    public Context A01;
    public C118805ie A02;
    public C118805ie A03;
    public C118805ie A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C40778JRx A0E;
    public NH0 A0F;
    public J5d A0G;
    public C40187J4b A0H;
    public C40906JXj A0I;
    public String A0J;
    public boolean A0K;

    private final C118805ie A00(I2G i2g, FbUserSession fbUserSession) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(i2g, "input");
        AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, this.A09);
        C85253y2 c85253y2 = new C85253y2(C38061I6c.class, "InstantGameArcadeToastSubscribe", "arcade_toast_subscribe", -1835837181, 2942633408L, 2942633408L);
        AbstractC36441HSw.A0b(graphQlQueryParamSetA0U, c85253y2);
        return ((LAK) C1C7.A02(null, fbUserSession, 131277)).A00(AbstractC22354AkF.A07(c85253y2), null, KJX.A01(this, 24));
    }

    public static final void A01(FbUserSession fbUserSession, C41724JmU c41724JmU, String str, boolean z) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        C24750yX.A0G(fbUserSession, 0);
        NH0 nh0 = c41724JmU.A0F;
        C48215Mw4 c48215Mw4 = nh0.A09;
        if (c48215Mw4 == null || (str2 = c48215Mw4.A0f) == null) {
            C40906JXj c40906JXj = c41724JmU.A0I;
            if (c40906JXj != null) {
                C37780HxL.A01(c40906JXj.A00, true);
                return;
            }
            return;
        }
        String str7 = nh0.A0G;
        if (((NPR) C273418w.A0D(c41724JmU.A0B)).A07()) {
            C40187J4b c40187J4b = c41724JmU.A0H;
            if (c40187J4b == null || (str6 = c40187J4b.A01) == null || str6.equals(str2)) {
                C40906JXj c40906JXj2 = c41724JmU.A0I;
                if (c40906JXj2 != null && c40187J4b != null && c40187J4b.A01 != null && ((str5 = c40187J4b.A02) != null ? str5.equals(str7) : str7 == null)) {
                    c40906JXj2.A00(c40187J4b.A00);
                    return;
                }
            } else {
                c41724JmU.A0H = null;
            }
        } else {
            J5d j5d = c41724JmU.A0G;
            C40906JXj c40906JXj3 = c41724JmU.A0I;
            if (c40906JXj3 != null && j5d != null && (str3 = j5d.A03) != null && str3.equals(str2) && ((str4 = j5d.A04) != null ? str4.equals(str7) : str7 == null)) {
                C124755u4 c124755u4 = j5d.A01;
                C37780HxL c37780HxL = c40906JXj3.A00;
                c37780HxL.A01 = c124755u4;
                C37780HxL.A01(c37780HxL, false);
                C40906JXj c40906JXj4 = c41724JmU.A0I;
                if (c40906JXj4 != null) {
                    c40906JXj4.A01(j5d.A02);
                    return;
                }
                return;
            }
        }
        if (str != null && ((C41717JmN) C273418w.A0D(c41724JmU.A05)).A00 == null) {
            ((C41717JmN) C273418w.A0D(c41724JmU.A05)).A00 = str;
        }
        C41717JmN c41717JmN = (C41717JmN) C273418w.A0D(c41724JmU.A05);
        if (c41717JmN.A01 == null) {
            c41717JmN.A01 = C18O.A0e();
        }
        ECH.A0d(c41724JmU.A0C).A08(new C37818Hy0(c41724JmU, fbUserSession, str7, str2, 5), "instant_game_arcade_fetch_query", new CallableC43216Kay(fbUserSession, c41724JmU, str2, str7, z));
    }

    public final void A02() {
        C118805ie c118805ie = this.A02;
        if (c118805ie != null) {
            c118805ie.A00();
        }
        C118805ie c118805ie2 = this.A04;
        if (c118805ie2 != null) {
            c118805ie2.A00();
        }
        C118805ie c118805ie3 = this.A03;
        if (c118805ie3 != null) {
            c118805ie3.A00();
        }
        this.A02 = null;
        this.A04 = null;
        this.A03 = null;
    }

    public final void A03(FbUserSession fbUserSession) {
        String str;
        C24750yX.A0G(fbUserSession, 0);
        NH0 nh0 = this.A0F;
        C48215Mw4 c48215Mw4 = nh0.A09;
        if (c48215Mw4 == null || (str = c48215Mw4.A0f) == null) {
            return;
        }
        String strA00 = ((C41717JmN) C273418w.A0D(this.A05)).A00();
        String str2 = nh0.A0G;
        A02();
        I2G i2g = new I2G();
        i2g.A0A("app_id", str);
        if (strA00 != null) {
            i2g.A0A("arcade_session_key", strA00);
        }
        this.A02 = A00(i2g, fbUserSession);
        I2G i2g2 = new I2G();
        if (strA00 != null) {
            i2g2.A0A("arcade_session_key", strA00);
        }
        this.A04 = A00(i2g2, fbUserSession);
        if (str2 != null) {
            I2G i2g3 = new I2G();
            i2g3.A0A("context_token_id", str2);
            if (strA00 != null) {
                i2g3.A0A("arcade_session_key", strA00);
            }
            this.A03 = A00(i2g3, fbUserSession);
        }
    }
}
