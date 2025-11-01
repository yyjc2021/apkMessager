package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.payments.p2p.service.model.verification.VerifyPaymentResult;

/* renamed from: X.La8 */
/* loaded from: classes9.dex */
public final class C45224La8 extends AbstractC30612EWe {

    /* renamed from: $t */
    public final int f2754$t;
    public final Object A00;

    public C45224La8(Object obj, int i) {
        this.f2754$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        EnumC46601MHj enumC46601MHj;
        switch (this.f2754$t) {
            case 0:
                VerifyPaymentResult verifyPaymentResult = (VerifyPaymentResult) obj;
                LT3 lt3 = (LT3) this.A00;
                if (!lt3.mFragmentManager.A1S()) {
                    lt3.A05.A0z();
                    if (!verifyPaymentResult.mFallbackMSite) {
                        EnumC46601MHj enumC46601MHj2 = lt3.A01;
                        String str = verifyPaymentResult.mScreen;
                        EnumC46601MHj[] enumC46601MHjArrValues = EnumC46601MHj.values();
                        int length = enumC46601MHjArrValues.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                enumC46601MHj = enumC46601MHjArrValues[i];
                                if (!enumC46601MHj.name().equalsIgnoreCase(str)) {
                                    i++;
                                }
                            } else {
                                enumC46601MHj = EnumC46601MHj.UNKNOWN_SCREEN;
                            }
                        }
                        lt3.A01 = enumC46601MHj;
                        lt3.A02 = verifyPaymentResult.mScreenData;
                        LT3.A02(enumC46601MHj2, lt3);
                        break;
                    } else {
                        lt3.A06 = verifyPaymentResult.mFallbackUri;
                        LT3.A03(lt3);
                        break;
                    }
                }
                break;
            case 1:
                ((LTH) this.A00).A1X();
                break;
            case 2:
                ((NxR) this.A00).A06.A05(new C47959MrA(null, C0RG.A0Y));
                break;
            default:
                LTG ltg = (LTG) this.A00;
                ltg.A01.setVisibility(8);
                ltg.A00.setAlpha(1.0f);
                ltg.A0A.A1Y(true);
                break;
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        C37893Hzj c37893HzjA0T;
        switch (this.f2754$t) {
            case 0:
                LT3 lt3 = (LT3) this.A00;
                if (!lt3.mFragmentManager.A1S()) {
                    lt3.A05.A0z();
                    EnumC37701k2 enumC37701k2 = serviceException.errorCode;
                    if (enumC37701k2 != EnumC37701k2.CONNECTION_FAILURE) {
                        if (enumC37701k2 != EnumC37701k2.API_ERROR) {
                            FbUserSession fbUserSession = lt3.A00;
                            Context contextA04 = AbstractC44810L6p.A04(lt3, fbUserSession);
                            C24750yX.A0I(fbUserSession, contextA04);
                            c37893HzjA0T = N6D.A00(contextA04, AbstractC48732NOf.A00, 2132031873);
                        } else {
                            ApiErrorResult apiErrorResult = (ApiErrorResult) serviceException.result.A09();
                            c37893HzjA0T = AbstractC44810L6p.A0T(lt3.getContext());
                            c37893HzjA0T.A0B(lt3.getString(2132031873));
                            c37893HzjA0T.A0A(apiErrorResult.A03().replaceFirst("^\\(\\#\\d+\\)\\s", ""));
                            c37893HzjA0T.A0D(DialogInterfaceOnClickListenerC48749NQv.A01(this, 55), 2132021612);
                        }
                        AbstractC44810L6p.A1E(c37893HzjA0T);
                        break;
                    } else {
                        FbUserSession fbUserSession2 = lt3.A00;
                        Context contextA042 = AbstractC44810L6p.A04(lt3, fbUserSession2);
                        C24750yX.A0G(fbUserSession2, 0);
                        AbstractC48732NOf.A02(contextA042, AbstractC48732NOf.A00);
                        break;
                    }
                }
                break;
            case 1:
                ((LTH) this.A00).A1X();
                break;
            case 2:
                NxR nxR = (NxR) this.A00;
                Context context = nxR.A00;
                OKQ okq = new OKQ(context.getResources(), null, context.getString(2132023187), serviceException);
                C37893Hzj c37893HzjA0T2 = AbstractC44810L6p.A0T(context);
                c37893HzjA0T2.A0A(okq.A00());
                DialogInterfaceOnClickListenerC48749NQv.A03(c37893HzjA0T2, nxR, 58, 2132021612);
                c37893HzjA0T2.A01();
                break;
            default:
                LTG ltg = (LTG) this.A00;
                ltg.A01.setVisibility(8);
                ltg.A00.setAlpha(1.0f);
                ltg.A0A.A1Y(true);
                break;
        }
    }
}
