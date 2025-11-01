package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnelProxy;

/* renamed from: X.8zE */
/* loaded from: classes5.dex */
public final class C191158zE {
    public int A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C4BO A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;

    public C191158zE(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A04 = C273318u.A00(67477);
        this.A03 = AbstractC165607oQ.A0O();
        this.A02 = C273518x.A00(66502);
        this.A06 = AbstractC165607oQ.A0S(fbUserSession);
        this.A05 = AbstractC165607oQ.A0T(fbUserSession);
        this.A09 = C187098rB.A01(this, 19);
        this.A0A = C187098rB.A01(this, 20);
        if (C18P.A1Z(this.A09)) {
            C31891Xb.A01((C1SS) this.A0A.getValue());
        }
        this.A08 = C187098rB.A00(C0RG.A0C, this, 18);
        this.A07 = new C188518uc(this, 18);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0022 A[PHI: r3
      0x0022: PHI (r3v4 java.lang.String) = (r3v1 java.lang.String), (r3v5 java.lang.String) binds: [B:28:0x0020, B:24:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(C191158zE c191158zE) {
        String str;
        State state = (State) AbstractC186988qx.A04(State.CONVERTER, AbstractC165637oT.A0k(c191158zE.A05));
        if (state == null || (str = state.localCallId) == null) {
            RtcCallStartParams rtcCallStartParams = AbstractC165637oT.A0m(c191158zE.A06).A08;
            if (rtcCallStartParams != null) {
                str = rtcCallStartParams.A0E;
                if (str != null) {
                    if (str.length() != 0) {
                        return str;
                    }
                }
            } else {
                str = null;
            }
        }
        C273418w.A06(c191158zE.A03).DBI("OrcaConnectFunnelLogger", "rsysLocalCallIdIsEmpty");
        return str == null ? "" : str;
    }

    public static final void A01(C191158zE c191158zE) {
        int i;
        String strA00 = A00(c191158zE);
        int i2 = c191158zE.A00;
        if (i2 <= 0) {
            C0M4 c0m4 = c191158zE.A06.A00;
            if (!AbstractC165627oS.A0u(c0m4).A0O) {
                if (AbstractC165627oS.A0u(c0m4).A0H || C24750yX.areEqual(AbstractC165627oS.A0u(c0m4).A0C, "Cancelled group call from safety warning interstitial")) {
                    c191158zE.A08(strA00, AbstractC10760Rg.A0V("EndCallReason: ", AbstractC165627oS.A0u(c0m4).A01), AbstractC165627oS.A0u(c0m4).A0C);
                    return;
                }
                return;
            }
            i = 18;
        } else if (i2 == 1) {
            i = 19;
        } else {
            if (i2 == 7) {
                c191158zE.A04(strA00, 25);
                if (C18P.A1Z(c191158zE.A09)) {
                    AbstractC165617oR.A0M(c191158zE.A05).A02(c191158zE.A07);
                    return;
                }
                return;
            }
            if (i2 == 4) {
                i = 20;
            } else if (i2 != 5) {
                return;
            } else {
                i = 23;
            }
        }
        c191158zE.A04(strA00, i);
    }

    public static final boolean A02(C191158zE c191158zE) {
        return C18P.A1Z(c191158zE.A09);
    }

    public final void A03() {
        if (C18P.A1Z(this.A09)) {
            A01(this);
            C0M4 c0m4 = this.A05.A00;
            C40561pr c40561pr = (C40561pr) c0m4.get();
            C4BO c4bo = this.A07;
            c40561pr.A03(c4bo, C18170lm.A00);
            if (C18N.A1X(C1CO.A08(), 2342166294960296063L)) {
                c4bo.CFc(AbstractC165627oS.A0s(c0m4));
            }
        }
    }

    public final void A04(String str, int i) {
        C24750yX.A0G(str, 0);
        if (C18P.A1Z(this.A09)) {
            ConnectFunnel.CProxy.markPoint(str, i, null);
        }
    }

    public final void A05(String str, int i, String str2) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 2);
        if (C18P.A1Z(this.A09)) {
            ConnectFunnel.CProxy.annotateMultipleTyped(str, C03S.A01(new C03R(Integer.valueOf(i), str2)), null, null);
        }
    }

    public final void A06(String str, int i, boolean z) {
        if (C18P.A1Z(this.A09)) {
            ConnectFunnel.CProxy.annotateMultipleTyped(str, null, C18O.A0x(Integer.valueOf(i), Boolean.valueOf(z)), null);
        }
    }

    public final void A07(String str, String str2, int i, boolean z) {
        C191208zJ c191208zJ = (C191208zJ) C273418w.A0D(this.A02);
        if (z) {
            C191208zJ.A00(c191208zJ, null, str, null);
        } else {
            C191208zJ.A00(c191208zJ, str, null, null);
        }
        if (C18P.A1Z(this.A09) && ConnectFunnel.CProxy.startWithProxy((ConnectFunnelProxy) this.A08.getValue(), str, i, null, null)) {
            A05(str, 20, str2);
            A05(str, 4, "xplat_logger");
        }
    }

    public final void A08(String str, String str2, String str3) {
        C24750yX.A0I(str, str2);
        C191208zJ.A00((C191208zJ) C273418w.A0D(this.A02), str, null, AbstractC10760Rg.A0k(str2, ": ", str3));
        C0K4 c0k4 = this.A09;
        if (C18P.A1Z(c0k4)) {
            C78333kU.A00.A04("OrcaConnectFunnelLogger", AbstractC10760Rg.A13("Failing funnel for ", str, ", ", str2, ", ", str3), null);
            if (C18P.A1Z(c0k4)) {
                AbstractC165617oR.A0M(this.A05).A02(this.A07);
            }
            ConnectFunnel.CProxy.fail(str, str2, str3);
        }
    }
}
