package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldBase;
import com.facebook.messaging.rtc.logging.appdeaths.RtcAppDeathObserver$RtcCallProxy;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8Qn */
/* loaded from: classes5.dex */
public final class C176998Qn {
    public int A00;
    public boolean A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C4BO A04;
    public final RtcAppDeathObserver$RtcCallProxy A05;
    public final AbstractC191298zS A06;
    public final FbUserSession A07;

    public C176998Qn(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A07 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A05 = new RtcAppDeathObserver$RtcCallProxy();
        this.A04 = new C188478uY(this, 19);
        this.A06 = new C191408zd(this, 16);
    }

    @NeverInline
    public static final void A00(ReportFieldBase reportFieldBase) {
        C78343kV.A03.A05("RtcAppDeathObserver", "Removing App Death Data %s", reportFieldBase);
        if (C19510oB.A04 != null) {
            C20800qY.A00.A01(reportFieldBase, EnumC20320pd.CRITICAL_REPORT);
        }
    }

    public static final void A01(ReportFieldBase reportFieldBase, String str) {
        C78343kV.A03.A05("RtcAppDeathObserver", "Adding App Death Data %s:%s", reportFieldBase, str);
        if (C19510oB.A04 != null) {
            C20800qY.A00.A02(reportFieldBase, EnumC20320pd.CRITICAL_REPORT, str);
        }
    }

    public final void A02() {
        C78343kV.A03.A05("RtcAppDeathObserver", "Clearing callId and localCallId", new Object[0]);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324715970713418L)) {
            AbstractC12450a4.A01(this.A05);
        }
        A00(C0R9.A00);
        A00(C0R9.A01);
    }
}
