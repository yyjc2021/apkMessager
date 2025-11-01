package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.AuthenticationActivity;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.model.PaymentItemType;

/* renamed from: X.Ntn */
/* loaded from: classes9.dex */
public final class C49678Ntn implements OY7 {

    /* renamed from: $t */
    public final int f2935$t;
    public final Object A00;

    public C49678Ntn(Object obj, int i) {
        this.f2935$t = i;
        this.A00 = obj;
    }

    @Override // p000X.OY7
    public void CHk() {
        switch (this.f2935$t) {
            case 0:
                AuthenticationActivity authenticationActivity = (AuthenticationActivity) this.A00;
                if (authenticationActivity.A06.A04 == null) {
                    C18960nH.A0E("AuthenticationActivity", "PaymentItemType should not be null!!");
                }
                if (!NOr.A01()) {
                    AuthenticationActivity.A1E(authenticationActivity, authenticationActivity.getResources().getString(2132030201), 5002);
                    break;
                } else {
                    AuthenticationActivity.A1C(authenticationActivity, "PIN");
                    break;
                }
            case 1:
                NOm nOm = (NOm) this.A00;
                NOm.A04(nOm, nOm.A07.A00.getString(2132030201), 5002);
                break;
            case 5:
                LT5 lt5 = (LT5) this.A00;
                LT5.A0B(lt5, true);
                LT5.A08(lt5);
                LT5.A06(lt5);
                break;
            case 6:
                LT5.A08((LT5) this.A00);
                break;
        }
    }

    @Override // p000X.OY7
    public void CHl(String str) {
        C46932MWw c46932MWw;
        String string;
        String strA0f;
        InterfaceC50567OZc interfaceC50567OZc;
        switch (this.f2935$t) {
            case 0:
                AuthenticationActivity.A1B((AuthenticationActivity) this.A00, str);
                return;
            case 1:
                NOm.A02((NOm) this.A00, str);
                return;
            case 2:
                C46326Lwm c46326Lwm = (C46326Lwm) this.A00;
                C46335Lwv c46335Lwv = (C46335Lwv) c46326Lwm.A00;
                c46335Lwv.A0B.A00((FbUserSession) c46326Lwm.A01, true);
                interfaceC50567OZc = (InterfaceC50567OZc) c46326Lwm.A02;
                interfaceC50567OZc.D2V(c46335Lwv.A04().size() - 1);
                interfaceC50567OZc.AGi(str);
                return;
            case 3:
            case 4:
            default:
                interfaceC50567OZc = (InterfaceC50567OZc) ((C46326Lwm) this.A00).A02;
                interfaceC50567OZc.AGi(str);
                return;
            case 5:
                LT5 lt5 = (LT5) this.A00;
                NNb nNb = (NNb) lt5.A0T.get();
                AnonymousClass066.A00(lt5.A06);
                nNb.A07(PaymentsFlowStep.A0U, lt5.A0A, PaymentItemType.A0W, "confirm_fingerprint_creation_page");
                N2D n2d = (N2D) lt5.A0Y.get();
                FbUserSession fbUserSession = lt5.A06;
                AnonymousClass066.A00(fbUserSession);
                n2d.A00(fbUserSession, true);
                LT5.A08(lt5);
                LT5.A0B(lt5, true);
                c46932MWw = (C46932MWw) lt5.A0X.get();
                C0M4 c0m4 = lt5.A0U;
                string = AbstractC44810L6p.A05(((NDI) c0m4.get()).A01).getString(2132022688);
                NDI ndi = (NDI) c0m4.get();
                Context contextA05 = AbstractC44810L6p.A05(ndi.A01);
                C46966MYl c46966MYl = (C46966MYl) ndi.A00.get();
                strA0f = C18O.A0f(contextA05, c46966MYl.A01(c46966MYl.A00()), 2132022687);
                break;
            case 6:
                LT5 lt52 = (LT5) this.A00;
                NNb nNb2 = (NNb) lt52.A0T.get();
                AnonymousClass066.A00(lt52.A06);
                nNb2.A07(PaymentsFlowStep.A0d, lt52.A0A, PaymentItemType.A0W, "confirm_fingerprint_disable_page");
                NOr nOr = (NOr) lt52.A0c.get();
                AnonymousClass066.A00(lt52.A06);
                nOr.A06(str);
                LT5.A06(lt52);
                N2D n2d2 = (N2D) lt52.A0Y.get();
                FbUserSession fbUserSession2 = lt52.A06;
                AnonymousClass066.A00(fbUserSession2);
                n2d2.A00(fbUserSession2, false);
                LT5.A08(lt52);
                lt52.A1X();
                c46932MWw = (C46932MWw) lt52.A0X.get();
                string = lt52.getString(2132022690);
                strA0f = lt52.getString(2132022689);
                break;
        }
        c46932MWw.A00(string, strA0f);
    }

    @Override // p000X.OY7
    public void CjU() {
        switch (this.f2935$t) {
            case 0:
                AuthenticationActivity authenticationActivity = (AuthenticationActivity) this.A00;
                if (authenticationActivity.A06.A04 == null) {
                    C18960nH.A0E("AuthenticationActivity", "PaymentItemType should not be null!!");
                }
                if (!NOr.A01()) {
                    AuthenticationActivity.A1D(authenticationActivity, "VERIFY_BIO_TO_PAY");
                    break;
                } else {
                    AuthenticationActivity.A1C(authenticationActivity, "PIN");
                    break;
                }
            case 1:
                NOm.A03((NOm) this.A00, "VERIFY_BIO_TO_PAY");
                break;
            case 6:
                LT5 lt5 = (LT5) this.A00;
                if (!LT5.A0C(lt5)) {
                    LT5.A05(EnumC46577MGe.A08, lt5, "VERIFY_PIN_TO_DISABLE_BIO_HUB", 1006);
                    break;
                } else {
                    LT5.A04(EnumC46577MGe.A07, lt5, 1006);
                    break;
                }
        }
    }

    @Override // p000X.OY7
    public void onCancel() {
        switch (this.f2935$t) {
            case 0:
                AuthenticationActivity authenticationActivity = (AuthenticationActivity) this.A00;
                C48315Mz9 c48315Mz9 = authenticationActivity.A0F;
                AnonymousClass066.A00(authenticationActivity.A01);
                c48315Mz9.A00();
                AuthenticationActivity.A1A(authenticationActivity);
                break;
            case 1:
                NOm nOm = (NOm) this.A00;
                NOm.A01(nOm);
                nOm.A07.A04.A00();
                break;
            case 2:
                C46326Lwm c46326Lwm = (C46326Lwm) this.A00;
                ((InterfaceC50567OZc) c46326Lwm.A02).AGE(-1, ((C46335Lwv) c46326Lwm.A00).A03);
                break;
            case 5:
                LT5 lt5 = (LT5) this.A00;
                LT5.A0B(lt5, true);
                LT5.A08(lt5);
                LT5.A06(lt5);
                break;
            case 6:
                LT5.A08((LT5) this.A00);
                break;
        }
    }
}
