package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.inject.FbInjector;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;

/* renamed from: X.LWp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45194LWp extends C45I {

    /* renamed from: $t */
    public final int f2746$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C45194LWp(FbUserSession fbUserSession, InterfaceC44579Kyz interfaceC44579Kyz, C41695Jlw c41695Jlw, String str, int i) {
        this.f2746$t = i;
        this.A02 = c41695Jlw;
        if (7 - i != 0) {
            this.A01 = interfaceC44579Kyz;
            this.A00 = fbUserSession;
            this.A03 = str;
        } else {
            this.A00 = fbUserSession;
            this.A03 = str;
            this.A01 = interfaceC44579Kyz;
        }
    }

    public static void A00(C45194LWp c45194LWp, String str) {
        c45194LWp.A03(new RuntimeException(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x033c A[PHI: r8
      0x033c: PHI (r8v4 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String) binds: [B:121:0x0383, B:116:0x033a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02b1  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C58462jc c58462jcA0K;
        int intValue;
        OYj oYj;
        C58462jc c58462jcA0K2;
        InterfaceC50567OZc interfaceC50567OZc;
        C58462jc c58462jcA0K3;
        InterfaceC50567OZc interfaceC50567OZc2;
        C58462jc c58462jcA0K4;
        String string;
        int intValue2;
        C58462jc c58462jcA0K5;
        String string2;
        C58462jc c58462jcA0K6;
        InterfaceC44579Kyz interfaceC44579Kyz;
        switch (this.f2746$t) {
            case 0:
                C58462jc c58462jc = (C58462jc) obj;
                if (c58462jc == null || (c58462jcA0K = C18N.A0K(c58462jc, -1075724407, 1889249680)) == null) {
                    A00(this, "The result for verifying PIN is null.");
                    return;
                }
                boolean zA1X = AbstractC22353AkE.A1X(c58462jcA0K);
                C46334Lwu c46334Lwu = (C46334Lwu) this.A00;
                NNb nNb = c46334Lwu.A02;
                if (zA1X) {
                    nNb.A06(PaymentsFlowStep.A2Y, c46334Lwu.A00, c46334Lwu.A01);
                    interfaceC50567OZc = (InterfaceC50567OZc) this.A02;
                    interfaceC50567OZc.DDe("STORE_OLD_PIN", this.A03);
                    interfaceC50567OZc.BlT();
                    return;
                }
                PaymentsLoggingSessionData paymentsLoggingSessionData = c46334Lwu.A00;
                PaymentItemType paymentItemType = c46334Lwu.A01;
                PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A2Y;
                intValue = c58462jcA0K.getIntValue(-1474349815);
                nNb.A08(paymentsFlowStep, paymentsLoggingSessionData, paymentItemType, AnonymousClass001.A0T(AbstractC10760Rg.A0i("The pin was entered incorrectly with ", " attempts count remaining.", intValue)));
                if (intValue <= 0) {
                    if (NOr.A02()) {
                        ((OYj) this.A01).ARu(0);
                        ((InterfaceC50567OZc) this.A02).CK9();
                        return;
                    }
                    return;
                }
                oYj = (OYj) this.A01;
                oYj.BSY();
                oYj.D7C();
                c58462jcA0K2 = C18N.A0K(c58462jcA0K, -860066186, 1155687200);
                if (c58462jcA0K2 != null) {
                    c58462jcA0K2.A0t(-817778335);
                }
                oYj.ARu(intValue);
                return;
            case 1:
                C58462jc c58462jc2 = (C58462jc) obj;
                if (c58462jc2 == null || (c58462jcA0K3 = C18N.A0K(c58462jc2, -148662098, -1614994632)) == null) {
                    A00(this, "The result for switching PIN is null.");
                    return;
                }
                boolean zA1X2 = AbstractC22353AkE.A1X(c58462jcA0K3);
                C46332Lws c46332Lws = (C46332Lws) this.A00;
                NNb nNb2 = c46332Lws.A02;
                if (zA1X2) {
                    nNb2.A06(PaymentsFlowStep.A0i, c46332Lws.A00, c46332Lws.A01);
                    ((OYj) this.A02).BSY();
                    interfaceC50567OZc2 = (InterfaceC50567OZc) this.A01;
                    interfaceC50567OZc2.AGE(-1, this.A03);
                    return;
                }
                PaymentsLoggingSessionData paymentsLoggingSessionData2 = c46332Lws.A00;
                PaymentItemType paymentItemType2 = c46332Lws.A01;
                PaymentsFlowStep paymentsFlowStep2 = PaymentsFlowStep.A0i;
                intValue = c58462jcA0K3.getIntValue(-1474349815);
                nNb2.A08(paymentsFlowStep2, paymentsLoggingSessionData2, paymentItemType2, AnonymousClass001.A0T(AbstractC10760Rg.A0i("The pin was entered incorrectly with ", " attempts count remaining.", intValue)));
                if (intValue > 0) {
                    oYj = (OYj) this.A02;
                    oYj.BSY();
                    oYj.D7C();
                    c58462jcA0K2 = C18N.A0K(c58462jcA0K3, -860066186, -1163512412);
                    if (c58462jcA0K2 != null) {
                    }
                    oYj.ARu(intValue);
                    return;
                }
                boolean zA02 = NOr.A02();
                interfaceC50567OZc = (InterfaceC50567OZc) this.A01;
                if (zA02) {
                    interfaceC50567OZc.CK9();
                    return;
                }
                interfaceC50567OZc.BlT();
                return;
            case 2:
                C58462jc c58462jc3 = (C58462jc) obj;
                if (c58462jc3 == null || (c58462jcA0K3 = C18N.A0K(c58462jc3, -148662098, -1614994632)) == null) {
                    A00(this, "The result for switching PIN is null.");
                    return;
                }
                C46329Lwp c46329Lwp = (C46329Lwp) this.A00;
                c46329Lwp.A02.A06(PaymentsFlowStep.A0i, c46329Lwp.A00, c46329Lwp.A01);
                if (AbstractC22353AkE.A1X(c58462jcA0K3)) {
                    interfaceC50567OZc2 = (InterfaceC50567OZc) this.A01;
                    interfaceC50567OZc2.BhT();
                    ((OYj) this.A02).BSY();
                    interfaceC50567OZc2.AGE(-1, this.A03);
                    return;
                }
                intValue = c58462jcA0K3.getIntValue(-1474349815);
                if (intValue > 0) {
                    ((InterfaceC50567OZc) this.A01).CK9();
                    return;
                }
                oYj = (OYj) this.A02;
                oYj.BSY();
                oYj.D7C();
                c58462jcA0K3.getIntValue(-1976492452);
                c58462jcA0K2 = C18N.A0K(c58462jcA0K3, -860066186, -1163512412);
                if (c58462jcA0K2 != null) {
                }
                oYj.ARu(intValue);
                return;
            case 3:
                C58462jc c58462jc4 = (C58462jc) obj;
                if (c58462jc4 == null || (c58462jcA0K4 = C18N.A0K(c58462jc4, -1075724407, 1889249680)) == null) {
                    A00(this, "The result for verifying password is null.");
                    return;
                }
                if (AbstractC22353AkE.A1X(c58462jcA0K4)) {
                    C46336Lww c46336Lww = (C46336Lww) this.A00;
                    c46336Lww.A09.A06(PaymentsFlowStep.A2b, c46336Lww.A00, c46336Lww.A01);
                    interfaceC50567OZc = (InterfaceC50567OZc) this.A01;
                    interfaceC50567OZc.BhT();
                    ((InterfaceC50579Oau) this.A02).BSY();
                    c46336Lww.A02 = this.A03;
                    interfaceC50567OZc.BlT();
                    return;
                }
                C58462jc c58462jcA0K7 = C18N.A0K(c58462jcA0K4, -860066186, 1155687200);
                if (c58462jcA0K7 != null) {
                    string = AbstractC44810L6p.A0k(c58462jcA0K7);
                    if (TextUtils.isEmpty(string)) {
                        string = ((C46336Lww) this.A00).A04.getString(2132035135);
                        if (c58462jcA0K7 == null) {
                            intValue2 = 0;
                        }
                    } else {
                        intValue2 = c58462jcA0K7.getIntValue(1635686852);
                    }
                }
                C46336Lww c46336Lww2 = (C46336Lww) this.A00;
                c46336Lww2.A09.A08(PaymentsFlowStep.A2b, c46336Lww2.A00, c46336Lww2.A01, new C79183m8(new ApiErrorResult(EnumC125885wC.API_EC_DOMAIN, string, null, null, null, null, null, null, intValue2, 0, true)));
                InterfaceC50579Oau interfaceC50579Oau = (InterfaceC50579Oau) this.A02;
                interfaceC50579Oau.BSY();
                interfaceC50579Oau.AFo();
                interfaceC50579Oau.AS1(string);
                return;
            case 4:
                C58462jc c58462jc5 = (C58462jc) obj;
                if (c58462jc5 == null || (c58462jcA0K5 = C18N.A0K(c58462jc5, -1075724407, 1889249680)) == null) {
                    A00(this, "The result for verifying password is null.");
                    return;
                }
                if (AbstractC22353AkE.A1X(c58462jcA0K5)) {
                    C46337Lwx c46337Lwx = (C46337Lwx) this.A00;
                    c46337Lwx.A09.A06(PaymentsFlowStep.A2b, c46337Lwx.A01, c46337Lwx.A02);
                    interfaceC50567OZc = (InterfaceC50567OZc) this.A01;
                    interfaceC50567OZc.BhT();
                    ((InterfaceC50579Oau) this.A02).BSY();
                    c46337Lwx.A03 = this.A03;
                    interfaceC50567OZc.BlT();
                    return;
                }
                C58462jc c58462jcA0K8 = C18N.A0K(c58462jcA0K5, -860066186, 1155687200);
                if (c58462jcA0K8 != null) {
                    string2 = AbstractC44810L6p.A0k(c58462jcA0K8);
                    if (TextUtils.isEmpty(string2)) {
                        string2 = FbInjector.A00().getString(2132035135);
                    }
                }
                C46337Lwx c46337Lwx2 = (C46337Lwx) this.A00;
                c46337Lwx2.A09.A08(PaymentsFlowStep.A2b, c46337Lwx2.A01, c46337Lwx2.A02, AnonymousClass001.A0T(string2));
                InterfaceC50579Oau interfaceC50579Oau2 = (InterfaceC50579Oau) this.A02;
                interfaceC50579Oau2.BSY();
                interfaceC50579Oau2.AFo();
                interfaceC50579Oau2.AS1(string2);
                return;
            case 5:
                C58462jc c58462jc6 = (C58462jc) obj;
                if (c58462jc6 == null || (c58462jcA0K3 = C18N.A0K(c58462jc6, -148662098, -1614994632)) == null) {
                    A00(this, "The result for switching PIN is null.");
                    return;
                }
                C46331Lwr c46331Lwr = (C46331Lwr) this.A00;
                c46331Lwr.A02.A06(PaymentsFlowStep.A0r, c46331Lwr.A00, c46331Lwr.A01);
                if (AbstractC22353AkE.A1X(c58462jcA0K3)) {
                    interfaceC50567OZc2 = (InterfaceC50567OZc) this.A01;
                    interfaceC50567OZc2.BhT();
                    ((OYj) this.A02).D9V();
                    interfaceC50567OZc2.AGE(-1, this.A03);
                    return;
                }
                intValue = c58462jcA0K3.getIntValue(-1474349815);
                if (intValue > 0) {
                }
                break;
            case 6:
                C58462jc c58462jc7 = (C58462jc) obj;
                if (c58462jc7 == null || (c58462jcA0K6 = C18N.A0K(c58462jc7, -1075724407, 1889249680)) == null) {
                    A00(this, "The result for verifying PIN is null.");
                    return;
                }
                boolean zA1X3 = AbstractC22353AkE.A1X(c58462jcA0K6);
                C46333Lwt c46333Lwt = (C46333Lwt) this.A00;
                NNb nNb3 = c46333Lwt.A03;
                if (zA1X3) {
                    nNb3.A06(PaymentsFlowStep.A2c, c46333Lwt.A00, c46333Lwt.A01);
                    InterfaceC50567OZc interfaceC50567OZc3 = (InterfaceC50567OZc) this.A01;
                    interfaceC50567OZc3.BhT();
                    ((OYj) this.A02).BSY();
                    interfaceC50567OZc3.AGE(-1, this.A03);
                    return;
                }
                PaymentsLoggingSessionData paymentsLoggingSessionData3 = c46333Lwt.A00;
                PaymentItemType paymentItemType3 = c46333Lwt.A01;
                PaymentsFlowStep paymentsFlowStep3 = PaymentsFlowStep.A2c;
                int intValue3 = c58462jcA0K6.getIntValue(-1474349815);
                nNb3.A08(paymentsFlowStep3, paymentsLoggingSessionData3, paymentItemType3, new C79183m8(new ApiErrorResult(EnumC125885wC.API_EC_DOMAIN, AbstractC10760Rg.A0i("The pin was entered incorrectly with ", " attempts count remaining.", intValue3), null, null, null, null, null, null, 0, 0, true)));
                if (intValue3 <= 0) {
                    if (NOr.A02()) {
                        ((OYj) this.A02).ARu(0);
                        ((InterfaceC50567OZc) this.A01).CK9();
                        return;
                    } else {
                        interfaceC50567OZc = (InterfaceC50567OZc) this.A01;
                        interfaceC50567OZc.BlT();
                        return;
                    }
                }
                OYj oYj2 = (OYj) this.A02;
                oYj2.BSY();
                oYj2.D7C();
                C58462jc c58462jcA0K9 = C18N.A0K(c58462jcA0K6, -860066186, 1155687200);
                if (c58462jcA0K9 != null) {
                    c58462jcA0K9.A0t(-817778335);
                }
                oYj2.ARu(intValue3);
                return;
            case 7:
                C30333EIp c30333EIp = (C30333EIp) obj;
                C24750yX.A0G(c30333EIp, 0);
                int iIntValue = c30333EIp.A03.intValue();
                if (iIntValue == 3) {
                    MediaUploadResult mediaUploadResult = c30333EIp.A00;
                    C41695Jlw c41695Jlw = (C41695Jlw) this.A02;
                    c41695Jlw.A05 = mediaUploadResult != null ? mediaUploadResult.A08 : null;
                    C41695Jlw.A00((FbUserSession) this.A00, (InterfaceC44579Kyz) this.A01, c41695Jlw, this.A03);
                    return;
                }
                C41695Jlw c41695Jlw2 = (C41695Jlw) this.A02;
                InterfaceC44579Kyz interfaceC44579Kyz2 = (InterfaceC44579Kyz) this.A01;
                if (iIntValue == 4) {
                    C41695Jlw.A01(interfaceC44579Kyz2, c41695Jlw2);
                    return;
                } else {
                    C41695Jlw.A01(interfaceC44579Kyz2, c41695Jlw2);
                    throw AnonymousClass001.A0L("We should not receive intermediate states");
                }
            default:
                String str = (String) obj;
                C41695Jlw c41695Jlw3 = (C41695Jlw) this.A02;
                c41695Jlw3.A06 = str;
                if (str == null || str.length() == 0) {
                    interfaceC44579Kyz = (InterfaceC44579Kyz) this.A01;
                    interfaceC44579Kyz.CNW();
                } else {
                    interfaceC44579Kyz = (InterfaceC44579Kyz) this.A01;
                    interfaceC44579Kyz.CNX();
                }
                C41695Jlw.A00((FbUserSession) this.A00, interfaceC44579Kyz, c41695Jlw3, this.A03);
                return;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        ServiceException serviceExceptionA00;
        InterfaceC50567OZc interfaceC50567OZc;
        Object obj;
        NNb nNb;
        PaymentsLoggingSessionData paymentsLoggingSessionData;
        PaymentItemType paymentItemType;
        switch (this.f2746$t) {
            case 0:
                serviceExceptionA00 = ServiceException.A00(th);
                C46334Lwu c46334Lwu = (C46334Lwu) this.A00;
                c46334Lwu.A02.A08(PaymentsFlowStep.A2Y, c46334Lwu.A00, c46334Lwu.A01, th);
                interfaceC50567OZc = (InterfaceC50567OZc) this.A02;
                obj = this.A01;
                interfaceC50567OZc.BQv(serviceExceptionA00, (OYj) obj, true);
                break;
            case 1:
                serviceExceptionA00 = ServiceException.A00(th);
                C46332Lws c46332Lws = (C46332Lws) this.A00;
                c46332Lws.A02.A08(PaymentsFlowStep.A0f, c46332Lws.A00, c46332Lws.A01, serviceExceptionA00);
                interfaceC50567OZc = (InterfaceC50567OZc) this.A01;
                obj = this.A02;
                interfaceC50567OZc.BQv(serviceExceptionA00, (OYj) obj, true);
                break;
            case 2:
                C46329Lwp c46329Lwp = (C46329Lwp) this.A00;
                c46329Lwp.A02.A08(PaymentsFlowStep.A0i, c46329Lwp.A00, c46329Lwp.A01, th);
                break;
            case 3:
                C46336Lww c46336Lww = (C46336Lww) this.A00;
                nNb = c46336Lww.A09;
                paymentsLoggingSessionData = c46336Lww.A00;
                paymentItemType = c46336Lww.A01;
                nNb.A08(PaymentsFlowStep.A2b, paymentsLoggingSessionData, paymentItemType, th);
                InterfaceC50579Oau interfaceC50579Oau = (InterfaceC50579Oau) this.A02;
                interfaceC50579Oau.BSY();
                interfaceC50579Oau.AFo();
                ((InterfaceC50567OZc) this.A01).DFH(2132030177);
                break;
            case 4:
                C46337Lwx c46337Lwx = (C46337Lwx) this.A00;
                nNb = c46337Lwx.A09;
                paymentsLoggingSessionData = c46337Lwx.A01;
                paymentItemType = c46337Lwx.A02;
                nNb.A08(PaymentsFlowStep.A2b, paymentsLoggingSessionData, paymentItemType, th);
                InterfaceC50579Oau interfaceC50579Oau2 = (InterfaceC50579Oau) this.A02;
                interfaceC50579Oau2.BSY();
                interfaceC50579Oau2.AFo();
                ((InterfaceC50567OZc) this.A01).DFH(2132030177);
                break;
            case 5:
                C46331Lwr c46331Lwr = (C46331Lwr) this.A00;
                c46331Lwr.A02.A08(PaymentsFlowStep.A0r, c46331Lwr.A00, c46331Lwr.A01, th);
                ((InterfaceC50567OZc) this.A01).BQv(ServiceException.A00(th), (OYj) this.A02, false);
                break;
            case 6:
                serviceExceptionA00 = ServiceException.A00(th);
                C46333Lwt c46333Lwt = (C46333Lwt) this.A00;
                c46333Lwt.A03.A08(PaymentsFlowStep.A2c, c46333Lwt.A00, c46333Lwt.A01, th);
                interfaceC50567OZc = (InterfaceC50567OZc) this.A01;
                obj = this.A02;
                interfaceC50567OZc.BQv(serviceExceptionA00, (OYj) obj, true);
                break;
            case 7:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("ConfirmActionController", "Could not upload the photo: ", th);
                C41695Jlw.A01((InterfaceC44579Kyz) this.A01, (C41695Jlw) this.A02);
                break;
            default:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("ConfirmActionController", "Could not scan the qr code of the image: ", th);
                InterfaceC44579Kyz interfaceC44579Kyz = (InterfaceC44579Kyz) this.A01;
                interfaceC44579Kyz.CNW();
                C41695Jlw.A00((FbUserSession) this.A00, interfaceC44579Kyz, (C41695Jlw) this.A02, this.A03);
                break;
        }
    }

    public C45194LWp(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f2746$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A03 = str;
        this.A01 = obj;
    }
}
