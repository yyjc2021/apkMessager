package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.CompoundButton;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.auth.BioPromptContent;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.quicksilver.views.loading.QuicksilverCardlessLoadingView;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nby */
/* loaded from: classes9.dex */
public final class C48846Nby implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: $t */
    public final int f2845$t;
    public final Object A00;

    public C48846Nby(Object obj, int i) {
        this.f2845$t = i;
        this.A00 = obj;
    }

    public static void A00(LT5 lt5) {
        C46932MWw c46932MWw = (C46932MWw) lt5.A0X.get();
        AnonymousClass066.A00(lt5.A06);
        Context context = c46932MWw.A00;
        c46932MWw.A00(context.getString(2132018806), context.getString(2132018805));
        LT5.A08(lt5);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x01cb  */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) throws Resources.NotFoundException {
        LinkedHashMap linkedHashMapA04;
        EnumC46655MKh enumC46655MKh;
        switch (this.f2845$t) {
            case 0:
                LT5 lt5 = (LT5) this.A00;
                LT5.A03(lt5.A0C, lt5);
                if (z) {
                    FbpayPin fbpayPin = lt5.A08;
                    if (fbpayPin != null) {
                        int i = fbpayPin.A00 == null ? 1001 : 1002;
                        LT5.A0A(lt5, i);
                    }
                } else {
                    DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA01 = DialogInterfaceOnClickListenerC48749NQv.A01(lt5, 48);
                    DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA012 = DialogInterfaceOnClickListenerC48749NQv.A01(lt5, 49);
                    Context context = lt5.getContext();
                    C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(lt5.getContext());
                    c37893HzjA0T.A03(2132022618);
                    c37893HzjA0T.A02(2132021676);
                    String string = AbstractC93744aC.A05(lt5).getString(2132022646);
                    String string2 = AbstractC93744aC.A05(lt5).getString(2132022645);
                    NvN nvN = new NvN();
                    nvN.A01 = dialogInterfaceOnClickListenerC48749NQvA01;
                    nvN.A03 = string;
                    nvN.A00 = dialogInterfaceOnClickListenerC48749NQvA012;
                    nvN.A02 = string2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    N6D.A01(context, c37893HzjA0T, nvN);
                    DialogC37024HhJ dialogC37024HhJA00 = c37893HzjA0T.A00();
                    dialogC37024HhJA00.setCanceledOnTouchOutside(false);
                    dialogC37024HhJA00.setOnCancelListener(new NQT(dialogInterfaceOnClickListenerC48749NQvA012, lt5, 1));
                    dialogC37024HhJA00.show();
                }
                PaymentsLoggingSessionData paymentsLoggingSessionData = lt5.A0A;
                if (paymentsLoggingSessionData != null) {
                    linkedHashMapA04 = AbstractC104534v3.A04(AbstractC47315Mg3.A00(paymentsLoggingSessionData));
                    linkedHashMapA04.put("auth_factor_type", MKW.PIN);
                    if (!z) {
                        enumC46655MKh = EnumC46655MKh.TURN_OFF_ALWAYS_ASK_FOR_PIN;
                        break;
                    } else {
                        enumC46655MKh = EnumC46655MKh.TURN_ON_ALWAYS_ASK_FOR_PIN;
                        break;
                    }
                } else {
                    return;
                }
            case 1:
                LT5 lt52 = (LT5) this.A00;
                LT5.A03(lt52.A0B, lt52);
                if (z) {
                    if (!lt52.A0J) {
                        A00(lt52);
                    }
                    C46974MYt c46974MYt = (C46974MYt) lt52.A0W.get();
                    FbUserSession fbUserSession = lt52.A06;
                    AnonymousClass066.A00(fbUserSession);
                    Integer numA00 = c46974MYt.A00(fbUserSession, (N2O) lt52.A0Z.get());
                    NNb nNbA0K = AbstractC44811L6q.A0K(lt52);
                    AnonymousClass066.A00(lt52.A06);
                    nNbA0K.A09(lt52.A0A, AbstractC47303Mfq.A00(numA00));
                    int iIntValue = numA00.intValue();
                    if (iIntValue == 1 || iIntValue == 0) {
                        A00(lt52);
                    } else {
                        if (iIntValue != 2 && iIntValue != 3) {
                            throw AnonymousClass001.A0J(AbstractC10760Rg.A0Z("Unknown Availability ", AbstractC47303Mfq.A00(numA00)));
                        }
                        FbpayPin fbpayPin2 = lt52.A08;
                        if (fbpayPin2 == null || fbpayPin2.A00 == null) {
                            AnonymousClass066.A00(lt52.A06);
                            Context context2 = lt52.A00;
                            Bundle bundleA0G = C18N.A0G();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            bundleA0G.putString("BUNDLE_KEY_PAYMENT_TYPE", PaymentItemType.A0W.mValue);
                            bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_TYPE", "SETUP_PIN_TO_CREATE_BIO_HUB");
                            bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "CONFIRMATION_DIALOG");
                            AbstractC47313Mg0.A00(context2, DialogInterfaceOnClickListenerC48749NQv.A01(lt52, 46), DialogInterfaceOnClickListenerC48749NQv.A01(lt52, 47), lt52, AbstractC47144Md4.A00(bundleA0G), lt52.A0A);
                        } else if (LT5.A0C(lt52)) {
                            LT5.A04(EnumC46577MGe.A07, lt52, 1005);
                        } else {
                            LT5.A05(EnumC46577MGe.A08, lt52, "VERIFY_PIN_TO_ENABLE_BIO_HUB", 1005);
                        }
                    }
                } else {
                    NNb nNb = (NNb) lt52.A0T.get();
                    AnonymousClass066.A00(lt52.A06);
                    PaymentsLoggingSessionData paymentsLoggingSessionData2 = lt52.A0A;
                    PaymentItemType paymentItemType = PaymentItemType.A0W;
                    nNb.A07(PaymentsFlowStep.A0d, paymentsLoggingSessionData2, paymentItemType, "disable_fingerprint_page");
                    PaymentsLoggingSessionData paymentsLoggingSessionData3 = lt52.A0A;
                    Boolean boolValueOf = Boolean.valueOf(lt52.A09.A02);
                    String string3 = lt52.getString(2132022616);
                    ECF.A1Y(string3);
                    String string4 = lt52.getString(2132022691);
                    C2N6.A07(string4, "description");
                    BioPromptContent bioPromptContent = new BioPromptContent("", string4, string3);
                    Bundle bundleA0G2 = C18N.A0G();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    bundleA0G2.putString("BUNDLE_KEY_PAYMENT_TYPE", paymentItemType.mValue);
                    bundleA0G2.putString("BUNDLE_KEY_PRIMARY_FLOW_TYPE", "VERIFY_BIO_TO_DISABLE_BIO_HUB");
                    bundleA0G2.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "VERIFY_BIO");
                    AuthenticationParams authenticationParams = new AuthenticationParams(null, new Bundle(AbstractC47144Md4.A00(bundleA0G2).A00), bioPromptContent, paymentsLoggingSessionData3, paymentItemType, boolValueOf, "", null, false, false);
                    C49678Ntn c49678Ntn = new C49678Ntn(lt52, 6);
                    NLQ nlq = (NLQ) lt52.A0V.get();
                    FbUserSession fbUserSession2 = lt52.A06;
                    AnonymousClass066.A00(fbUserSession2);
                    nlq.A03(lt52, lt52, fbUserSession2, authenticationParams, c49678Ntn, true);
                }
                PaymentsLoggingSessionData paymentsLoggingSessionData4 = lt52.A0A;
                if (paymentsLoggingSessionData4 != null) {
                    linkedHashMapA04 = AbstractC104534v3.A04(AbstractC47315Mg3.A00(paymentsLoggingSessionData4));
                    linkedHashMapA04.put("auth_factor_type", MKW.BIO);
                    if (!z) {
                        enumC46655MKh = EnumC46655MKh.TURN_OFF_USE_BIO_ID;
                        break;
                    } else {
                        enumC46655MKh = EnumC46655MKh.TURN_ON_USE_BIO_ID;
                        break;
                    }
                } else {
                    return;
                }
                break;
            case 2:
                Nxd nxd = (Nxd) this.A00;
                if (nxd.A06.A02.isEnabled() && z && nxd.A05.mailingAddress != null) {
                    nxd.A07.A05(new C47959MrA(null, C0RG.A15));
                    return;
                }
                return;
            case 3:
                InterfaceC50540OXo interfaceC50540OXo = ((QuicksilverCardlessLoadingView) this.A00).A09;
                if (interfaceC50540OXo != null) {
                    interfaceC50540OXo.C7H(z);
                    return;
                }
                return;
            default:
                C46456M2l c46456M2l = (C46456M2l) this.A00;
                if (c46456M2l.callChangeListener(Boolean.valueOf(z))) {
                    c46456M2l.setChecked(z);
                    return;
                } else {
                    compoundButton.setChecked(!z);
                    return;
                }
        }
        InterfaceC50570OZf.A01(enumC46655MKh, linkedHashMapA04);
    }
}
