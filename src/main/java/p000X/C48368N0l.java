package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.hub.form.api.FBCreditCardFormApi;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import redex.C$StoreFenceHelper;

/* renamed from: X.N0l */
/* loaded from: classes9.dex */
public final class C48368N0l {
    public final C273418w A05 = C273318u.A00(65552);
    public final C273418w A00 = C273318u.A00(131527);
    public final C273418w A04 = C273318u.A00(131528);
    public final C273418w A02 = C273318u.A00(131534);
    public final C273418w A01 = C273518x.A00(65736);
    public final C273418w A03 = C273518x.A00(16407);
    public final C273418w A06 = C273518x.A00(131978);

    public FBCreditCardFormApi A00() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A05);
        LaZ laZ = (LaZ) C273418w.A0D(this.A00);
        C45245Lab c45245Lab = (C45245Lab) C273418w.A0D(this.A04);
        C45244Laa c45244Laa = (C45244Laa) C273418w.A0D(this.A02);
        C5RA c5ra = (C5RA) C273418w.A0D(this.A01);
        AnonymousClass469 anonymousClass469A0p = ECH.A0p(this.A03);
        FbW3CGraphApi fbW3CGraphApi = (FbW3CGraphApi) C273418w.A0D(this.A06);
        C24750yX.A0G(fbUserSessionA04, 1);
        C24750yX.A0G(laZ, 2);
        AbstractC22363AkO.A0u(3, c45245Lab, c45244Laa, c5ra, anonymousClass469A0p);
        C24750yX.A0G(fbW3CGraphApi, 7);
        FBCreditCardFormApi fBCreditCardFormApi = new FBCreditCardFormApi();
        fBCreditCardFormApi.A01 = fbUserSessionA04;
        fBCreditCardFormApi.A04 = laZ;
        fBCreditCardFormApi.A06 = c45245Lab;
        fBCreditCardFormApi.A05 = c45244Laa;
        fBCreditCardFormApi.A03 = c5ra;
        fBCreditCardFormApi.A07 = anonymousClass469A0p;
        fBCreditCardFormApi.A02 = fbW3CGraphApi;
        fBCreditCardFormApi.A08 = "IAB_AUTOFILL";
        fBCreditCardFormApi.A00 = C18N.A0D();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fBCreditCardFormApi;
    }
}
