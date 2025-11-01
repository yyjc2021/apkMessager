package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.activities.ZeroRatingActivity;
import com.facebook.rtc.interfaces.RtcCallStartParams;

/* loaded from: classes5.dex */
public final class AB8 implements L0J {
    public static final String __redex_internal_original_name = "ZeroRatingActivity$onActivityCreate$listener$1";
    public final /* synthetic */ ZeroRatingActivity A00;
    public final /* synthetic */ RtcCallStartParams A01;

    public AB8(ZeroRatingActivity zeroRatingActivity, RtcCallStartParams rtcCallStartParams) {
        this.A00 = zeroRatingActivity;
        this.A01 = rtcCallStartParams;
    }

    @Override // p000X.L0J
    public void Bt5() {
        C78343kV.A03.A05("RtcZeroRatingActivity", "Zero Rating Cancelled", C18N.A1Z());
        RtcCallStartParams rtcCallStartParams = this.A01;
        String str = rtcCallStartParams.A0E;
        C24750yX.A0C(str);
        C8BQ.A00("ZeroRatingCancel", AbstractC79973nY.A02(str).A00);
        ZeroRatingActivity zeroRatingActivity = this.A00;
        C209379xT c209379xT = (C209379xT) C273418w.A0D(zeroRatingActivity.A04);
        FbUserSession fbUserSession = zeroRatingActivity.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        String strValueOf = String.valueOf(rtcCallStartParams.A00);
        String str2 = rtcCallStartParams.A0H;
        C24750yX.A0C(str2);
        c209379xT.A00(fbUserSession, str, strValueOf, "P2P", str2, "ZeroRatingCancel", rtcCallStartParams.A0M);
        zeroRatingActivity.finish();
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C78343kV.A03.A05("RtcZeroRatingActivity", "Zero Rating Confirmed", C18N.A1Z());
        ZeroRatingActivity zeroRatingActivity = this.A00;
        C40691qE c40691qE = (C40691qE) C273418w.A0D(zeroRatingActivity.A03);
        zeroRatingActivity.A2g();
        c40691qE.A01("free_messenger_rtc_interstitial");
        C273418w c273418w = zeroRatingActivity.A01;
        if (c273418w == null) {
            C24750yX.A0O("rtcCallHandler");
            throw C0RU.createAndThrow();
        }
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) C273418w.A0D(c273418w);
        RtcCallStartParams rtcCallStartParams = this.A01;
        FbUserSession fbUserSession = zeroRatingActivity.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        anonymousClass463.A0I(fbUserSession, rtcCallStartParams);
        zeroRatingActivity.finish();
    }
}
