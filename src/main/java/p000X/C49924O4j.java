package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.locale.Country;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.O4j */
/* loaded from: classes9.dex */
public final class C49924O4j implements C4LW {

    /* renamed from: $t */
    public final int f2996$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C49924O4j(Object obj, Object obj2, String str, int i) {
        this.f2996$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2996$t) {
            case 0:
                C48101Mti.A00((C48101Mti) this.A01, C18N.A0g(), this.A02);
                break;
            case 1:
                LT5 lt5 = (LT5) this.A00;
                AbstractC44811L6q.A0K(lt5).A08((PaymentsFlowStep) this.A01, lt5.A0A, PaymentItemType.A0W, th);
                LT5.A08(lt5);
                LT5.A0B(lt5, true);
                ServiceException serviceExceptionA00 = th instanceof ServiceException ? (ServiceException) th : ServiceException.A00(th);
                C18960nH.A0H(LT5.A0j, "Failed to create nonce", serviceExceptionA00);
                if (serviceExceptionA00.errorCode != EnumC37701k2.API_ERROR) {
                    FbUserSession fbUserSession = lt5.A06;
                    AbstractC48732NOf.A04(fbUserSession, serviceExceptionA00, AbstractC44810L6p.A04(lt5, fbUserSession));
                }
                LT5.A07(lt5);
                break;
            case 2:
                C48388N2b c48388N2b = (C48388N2b) this.A00;
                C48388N2b.A00(c48388N2b.A0C.A01, c48388N2b, this.A02);
                break;
            case 3:
                C47836Mp7 c47836Mp7 = (C47836Mp7) this.A01;
                if (c47836Mp7 != null) {
                    LT8.A0D(c47836Mp7.A00, this.A02, "NETWORK_FAILURE", th);
                    break;
                }
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        int i;
        C194719Gl c194719Gl;
        C194709Gk c194709GkA0w;
        C45902Lm8 c45902Lm8A0w;
        C194719Gl c194719Gl2;
        C194709Gk c194709GkA0w2;
        C45902Lm8 c45902Lm8A0w2;
        C9GL c9glA0x;
        HT4 ht4A0J;
        Bundle bundle;
        Object obj2;
        C47836Mp7 c47836Mp7;
        InterfaceC50565OYz interfaceC50565OYz;
        Throwable thA1I;
        String str;
        C48215Mw4 c48215Mw4;
        switch (this.f2996$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C48101Mti c48101Mti = (C48101Mti) this.A01;
                C9GJ c9gjA0w = null;
                boolean zAreEqual = C24750yX.areEqual(((FbUserSessionImpl) ((FbUserSession) this.A00)).A02, (abstractC1519679d == null || (c194719Gl2 = (C194719Gl) abstractC1519679d.A03) == null || (c194709GkA0w2 = c194719Gl2.A0w()) == null || (c45902Lm8A0w2 = c194709GkA0w2.A0w()) == null || (c9glA0x = c45902Lm8A0w2.A0x()) == null || (ht4A0J = C18N.A0J(c9glA0x, C45641Lhb.class, -906014849, -609465631)) == null) ? null : ht4A0J.A0m());
                if (abstractC1519679d != null && (c194719Gl = (C194719Gl) abstractC1519679d.A03) != null && (c194709GkA0w = c194719Gl.A0w()) != null && (c45902Lm8A0w = c194709GkA0w.A0w()) != null) {
                    c9gjA0w = c45902Lm8A0w.A0w();
                }
                boolean z = true;
                if (zAreEqual) {
                    if (c9gjA0w != null) {
                        i = 518184882;
                        if (!c9gjA0w.getBooleanValue(i)) {
                        }
                    }
                    z = false;
                } else {
                    if (c9gjA0w != null) {
                        i = -37146948;
                        if (!c9gjA0w.getBooleanValue(i)) {
                        }
                    }
                    z = false;
                }
                C48101Mti.A00(c48101Mti, Boolean.valueOf(z), this.A02);
                return;
            case 1:
                OperationResult operationResult = (OperationResult) obj;
                if (!operationResult.success) {
                    onFailure(new Exception("Registration Failed"));
                    return;
                }
                LT5 lt5 = (LT5) this.A00;
                C0M4 c0m4 = lt5.A0T;
                NNb nNb = (NNb) c0m4.get();
                PaymentsLoggingSessionData paymentsLoggingSessionData = lt5.A0A;
                PaymentItemType paymentItemType = PaymentItemType.A0W;
                nNb.A06((PaymentsFlowStep) this.A01, paymentsLoggingSessionData, paymentItemType);
                if (!AbstractC29281Ij.A0A(operationResult.resultDataString)) {
                    ((N2O) lt5.A0Z.get()).A00(operationResult.resultDataString);
                }
                String str2 = this.A02;
                NNb nNb2 = (NNb) c0m4.get();
                AnonymousClass066.A00(lt5.A06);
                nNb2.A07(PaymentsFlowStep.A0U, lt5.A0A, paymentItemType, "set_new_fingerprint_page");
                PaymentsLoggingSessionData paymentsLoggingSessionData2 = lt5.A0A;
                Boolean boolValueOf = Boolean.valueOf(lt5.A09.A02);
                if (TextUtils.isEmpty(str2)) {
                    bundle = null;
                } else {
                    Bundle bundleA0G = C18N.A0G();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    bundleA0G.putString("BUNDLE_KEY_PAYMENT_TYPE", paymentItemType.mValue);
                    bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_TYPE", str2);
                    bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "SETUP_PIN_TO_CREATE_BIO_HUB".equals(str2) ? "CREATE_BIO" : "VERIFY_BIO");
                    bundle = new Bundle(AbstractC47144Md4.A00(bundleA0G).A00);
                }
                AuthenticationParams authenticationParams = new AuthenticationParams(null, bundle, null, paymentsLoggingSessionData2, paymentItemType, boolValueOf, "", null, false, false);
                C49678Ntn c49678Ntn = new C49678Ntn(lt5, 5);
                NLQ nlq = (NLQ) lt5.A0V.get();
                FbUserSession fbUserSession = lt5.A06;
                AnonymousClass066.A00(fbUserSession);
                nlq.A03(lt5, lt5, fbUserSession, authenticationParams, c49678Ntn, false);
                LT5.A07(lt5);
                return;
            case 2:
                Country country = (Country) obj;
                C48388N2b c48388N2b = (C48388N2b) this.A00;
                if (country == null) {
                    country = c48388N2b.A0C.A01;
                }
                C48388N2b.A00(country, c48388N2b, this.A02);
                return;
            case 3:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null && (obj2 = abstractC1519679d2.A03) != null) {
                    C45896Lm2 c45896Lm2 = (C45896Lm2) obj2;
                    if (c45896Lm2.A0w() != null && c45896Lm2.A0w().A0w() != null) {
                        AbstractC44811L6q.A10(c45896Lm2.A0w().A0w(), C45781Lk0.class, -1164932365, -35878956);
                        if (AbstractC165647oU.A0K(c45896Lm2.A0w().A0w(), C45781Lk0.class, -1164932365, -35878956).A0m() != null && (c47836Mp7 = (C47836Mp7) this.A01) != null) {
                            String str3 = this.A02;
                            N2X n2xA00 = AbstractC47360Mgp.A00((C45781Lk0) AbstractC165607oQ.A0H(c45896Lm2.A0w().A0w(), C45781Lk0.class, -1164932365, -35878956));
                            LT8 lt8 = c47836Mp7.A00;
                            NH0 nh0 = lt8.A0E;
                            String str4 = nh0 != null ? nh0.A0G : null;
                            String str5 = n2xA00.A07;
                            if (C24750yX.areEqual(str4, str5)) {
                                thA1I = ECF.A1I("Cannot switch into the current context again.");
                                str = "SAME_CONTEXT";
                            } else {
                                String str6 = n2xA00.A05;
                                if (str6 == null) {
                                    thA1I = ECF.A1I("Failed to fetch context information");
                                    str = "NETWORK_FAILURE";
                                } else {
                                    NH0 nh02 = lt8.A0E;
                                    if (str6.equals((nh02 == null || (c48215Mw4 = nh02.A09) == null) ? null : c48215Mw4.A0f)) {
                                        C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(lt8.A0u);
                                        if (c41911Jra != null) {
                                            FbUserSession fbUserSession2 = lt8.A02;
                                            if (fbUserSession2 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            c41911Jra.A03(fbUserSession2);
                                        }
                                        NH0 nh03 = lt8.A0E;
                                        if (nh03 != null) {
                                            NH0.A01(nh03, n2xA00);
                                            nh03.A0B = n2xA00.A03;
                                            nh03.A08(str5);
                                        }
                                        if (str3 == null || (interfaceC50565OYz = lt8.A0L) == null) {
                                            return;
                                        }
                                        NQ6 nq6 = lt8.A0F;
                                        interfaceC50565OYz.CsM(str3, nq6 != null ? nq6.A0E() : null);
                                        return;
                                    }
                                    thA1I = ECF.A1I("The provided context is not a valid context for the current game");
                                    str = "INVALID_PARAM";
                                }
                            }
                            LT8.A0D(lt8, str3, str, thA1I);
                            return;
                        }
                    }
                }
                Throwable thA1I2 = ECF.A1I("Failed to create the context");
                C47836Mp7 c47836Mp72 = (C47836Mp7) this.A01;
                if (c47836Mp72 != null) {
                    LT8.A0D(c47836Mp72.A00, this.A02, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, thA1I2);
                    return;
                }
                return;
            default:
                OperationResult operationResult2 = (OperationResult) obj;
                if (operationResult2 != null) {
                    try {
                        AbstractC38141kx abstractC38141kxA0G = C37991kY.A00().A0F(operationResult2.resultDataString).A0G("success");
                        if (abstractC38141kxA0G != null) {
                            if (abstractC38141kxA0G.A0R()) {
                                C47991Mrg c47991Mrg = (C47991Mrg) this.A01;
                                String str7 = this.A02;
                                U8U u8u = c47991Mrg.A00;
                                SNJ snj = new SNJ();
                                snj.A00 = str7;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                u8u.AOu(snj);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (IOException unused) {
                        C18N.A0I(((C48066Mt0) this.A00).A00).DBI("StatusUpdateNotificationHandlerImpl", "error-parsing-response-json");
                        return;
                    }
                }
                return;
        }
    }
}
