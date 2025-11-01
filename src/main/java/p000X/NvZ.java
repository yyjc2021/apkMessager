package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.payments.p2p.service.model.request.CancelPaymentRequestParams;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.facebook.payments.receipt.PaymentsReceiptActivity;
import com.facebook.payments.receipt.model.ReceiptCommonParams;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NvZ implements OWi {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C46949MXq A04;
    public C48663NFh A05;
    public C6UO A06;
    public NjN A07;
    public C48388N2b A08;

    public ListenableFuture A00(FbUserSession fbUserSession, N2Z n2z, String str) {
        FbFragmentActivity fbFragmentActivityA0K = AbstractC44812L6r.A0K(this.A00);
        if (fbFragmentActivityA0K == null) {
            return AbstractC76803hP.A0E(false);
        }
        this.A05.A01(null, MFC.A00, "p2p_receive", str);
        C6UO c6uo = this.A06;
        MZp mZpA00 = NEc.A00(n2z, "init");
        mZpA00.A01(MLA.A01);
        c6uo.A06(mZpA00);
        SettableFuture settableFutureA0f = C18N.A0f();
        Nvu nvu = new Nvu(fbUserSession, n2z, this, settableFutureA0f);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        this.A08.A02(fbUserSession, nvu, new C48184MvV(null, null, LBG.A0K, null, MH2.NEW, immutableListM410of, str, true));
        fbFragmentActivityA0K.A5G(new LWL(fbUserSession, this, 5));
        return settableFutureA0f;
    }

    @Override // p000X.OWi
    @Deprecated
    public ListenableFuture BPp(N2Z n2z, ML3 ml3, InterfaceC50609ObP interfaceC50609ObP) {
        return BPq(null, null, n2z, ml3, interfaceC50609ObP, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x035a  */
    @Override // p000X.OWi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture BPq(Context context, OWi oWi, N2Z n2z, ML3 ml3, InterfaceC50609ObP interfaceC50609ObP, String str) {
        boolean z;
        String strA0t;
        Boolean boolA0K;
        Context context2 = context;
        OWi oWi2 = oWi;
        ML3 ml32 = ml3;
        String strAXD = interfaceC50609ObP.AXD();
        if (strAXD != null) {
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context2);
            C6UO c6uo = this.A06;
            MZp mZpA00 = NEc.A00(n2z, "action_click");
            if (ml3 == null) {
                ml32 = null;
                switch (strAXD.hashCode()) {
                    case -1997266183:
                        if (strAXD.equals("MFS_DECLINE_TRANSFER")) {
                            ml32 = ML3.MFS_DECLINE_TRANSFER;
                            break;
                        }
                        break;
                    case -1548584797:
                        if (strAXD.equals("P2P_VERIFY_INFO")) {
                            ml32 = ML3.VERIFY_INFO;
                            break;
                        }
                        break;
                    case -1470935641:
                        if (strAXD.equals("P2P_PAY_REQUEST")) {
                            ml32 = ML3.PAY;
                            break;
                        }
                        break;
                    case -707266725:
                        if (strAXD.equals("P2P_CANCEL_REQUEST")) {
                            ml32 = ML3.CANCEL_REQUEST;
                            break;
                        }
                        break;
                    case -625063307:
                        if (strAXD.equals("P2P_DECLINE_REQUEST")) {
                            ml32 = ML3.DECLINE_REQUEST;
                            break;
                        }
                        break;
                    case -522953563:
                        if (strAXD.equals("P2P_DECLINE_TRANSFER")) {
                            ml32 = ML3.DECLINE_PAYMENT;
                            break;
                        }
                        break;
                    case -173961035:
                        if (strAXD.equals("P2P_UPDATE_CARD")) {
                            ml32 = ML3.UPDATE_CARD;
                            break;
                        }
                        break;
                    case 103504660:
                        if (strAXD.equals("P2P_OPEN_RECEIPT")) {
                            ml32 = ML3.VIEW_RECEIPT;
                            break;
                        }
                        break;
                    case 312954763:
                        if (strAXD.equals("MFS_MANAGE_MONEY")) {
                            ml32 = ML3.MFS_MANAGE_MONEY;
                            break;
                        }
                        break;
                    case 760507307:
                        if (strAXD.equals("MFS_CANCEL_TRANSFER")) {
                            ml32 = ML3.MFS_CANCEL_TRANSFER;
                            break;
                        }
                        break;
                    case 1355924673:
                        if (strAXD.equals("MFS_OPEN_NUX")) {
                            ml32 = ML3.MFS_OPEN_NUX;
                            break;
                        }
                        break;
                    case 1818677402:
                        if (strAXD.equals("P2P_ACCEPT_MONEY")) {
                            ml32 = ML3.ACCEPT_MONEY;
                            break;
                        }
                        break;
                }
            }
            mZpA00.A02(ml32);
            c6uo.A06(mZpA00);
            HT4 ht4 = (HT4) interfaceC50609ObP;
            String strA0t2 = ht4.A0t(-1422950858);
            if (strA0t2 == null || !strA0t2.startsWith("fb-messenger://m.me/")) {
                switch (strAXD.hashCode()) {
                    case -1779301172:
                        if (strAXD.equals("P2P_OPEN_DIALOG")) {
                            if (oWi == null) {
                                oWi2 = this;
                            }
                            AnonymousClass066.A04(interfaceC50609ObP instanceof I8B);
                            C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(this.A00);
                            ImmutableList immutableListA0c = ht4.A0c(-1545853690, C45919LmR.class, 1218940802);
                            if (immutableListA0c.size() >= 1) {
                                InterfaceC50609ObP interfaceC50609ObP2 = (InterfaceC50609ObP) immutableListA0c.get(0);
                                c37893HzjA0T.A08(new DialogInterfaceOnClickListenerC48739NQc(oWi2, n2z, this, interfaceC50609ObP2), ((HT4) interfaceC50609ObP2).A0q());
                            }
                            if (immutableListA0c.size() >= 2) {
                                InterfaceC50609ObP interfaceC50609ObP3 = (InterfaceC50609ObP) immutableListA0c.get(1);
                                c37893HzjA0T.A07(new DialogInterfaceOnClickListenerC48739NQc(oWi2, n2z, this, interfaceC50609ObP3), ((HT4) interfaceC50609ObP3).A0q());
                            }
                            if (immutableListA0c.size() >= 3) {
                                InterfaceC50609ObP interfaceC50609ObP4 = (InterfaceC50609ObP) immutableListA0c.get(2);
                                c37893HzjA0T.A06(new DialogInterfaceOnClickListenerC48739NQc(oWi2, n2z, this, interfaceC50609ObP4), ((HT4) interfaceC50609ObP4).A0q());
                            }
                            c37893HzjA0T.A0B(ht4.A0t(735669409));
                            c37893HzjA0T.A0A(ht4.A0t(23200313));
                            AbstractC44810L6p.A1E(c37893HzjA0T);
                            return AbstractC76803hP.A0E(true);
                        }
                        strA0t = ht4.A0t(-1422950858);
                        boolA0K = AnonymousClass001.A0K();
                        if (strA0t != null) {
                            String strA0o = ht4.A0o();
                            if (strA0o == null) {
                                boolA0K = false;
                                break;
                            } else {
                                Intent intentA0C = AbstractC93734aB.A0C();
                                AbstractC44814L6t.A11(intentA0C, strA0o);
                                AbstractC10200Or.A0B(this.A00, intentA0C);
                                break;
                            }
                        } else {
                            ((GSD) this.A01.get()).A05(this.A00, strA0t);
                            break;
                        }
                    case -1548584797:
                        if (strAXD.equals("P2P_VERIFY_INFO")) {
                            HT4 ht4A0J = C18N.A0J(ht4, C58462jc.class, 1638153202, 769160620);
                            AnonymousClass066.A00(ht4A0J);
                            String strA0m = ht4A0J.A0m();
                            AnonymousClass066.A00(strA0m);
                            HT4 ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, -808719889, 243639935);
                            AnonymousClass066.A00(ht4A0J2);
                            String strA0m2 = ht4A0J2.A0m();
                            AnonymousClass066.A00(strA0m2);
                            Context context3 = this.A00;
                            FbFragmentActivity fbFragmentActivityA0K = AbstractC44812L6r.A0K(context3);
                            if (fbFragmentActivityA0K != null) {
                                AbstractC10200Or.A06(fbFragmentActivityA0K, PaymentRiskVerificationActivity.A1A(fbFragmentActivityA0K, strA0m, strA0m2), 10003);
                                SettableFuture settableFutureA0f = C18N.A0f();
                                fbFragmentActivityA0K.A5G(new LWL(settableFutureA0f, this, 6));
                                return settableFutureA0f;
                            }
                            Intent intentA1A = PaymentRiskVerificationActivity.A1A(context3, strA0m, strA0m2);
                            Context contextA00 = AnonymousClass039.A00(context3, Activity.class);
                            if (contextA00 != null) {
                                AbstractC10200Or.A09(contextA00, intentA1A);
                            } else {
                                AbstractC44814L6t.A10(intentA1A, context3);
                            }
                            return AbstractC76803hP.A0E(true);
                        }
                        strA0t = ht4.A0t(-1422950858);
                        boolA0K = AnonymousClass001.A0K();
                        if (strA0t != null) {
                        }
                        break;
                    case -707266725:
                        if (strAXD.equals("P2P_CANCEL_REQUEST")) {
                            HT4 ht4A0J3 = C18N.A0J(ht4, C58462jc.class, 1095692943, 2043063447);
                            AnonymousClass066.A00(ht4A0J3);
                            C48663NFh c48663NFh = this.A05;
                            MFC mfc = MFC.A01;
                            String strA0m3 = ht4A0J3.A0m();
                            C48663NFh.A00(null, mfc, c48663NFh, "p2p_request", null, strA0m3);
                            C6UO c6uo2 = this.A06;
                            MZp mZpA002 = NEc.A00(n2z, "init");
                            mZpA002.A01(MLA.A05);
                            c6uo2.A06(mZpA002);
                            NjN njN = this.A07;
                            Context context4 = this.A00;
                            String string = context4.getString(2132019763);
                            Bundle bundleA0G = C18N.A0G();
                            CancelPaymentRequestParams cancelPaymentRequestParams = new CancelPaymentRequestParams();
                            cancelPaymentRequestParams.A00 = strA0m3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            bundleA0G.putParcelable("CancelPaymentRequestParams", cancelPaymentRequestParams);
                            C1EZ c1ezA0E = AbstractC44810L6p.A0E(C1EO.A01(bundleA0G, fbUserSessionA0N, AbstractC93744aC.A0C(njN), njN.A09, C18M.A00(340), 0, 1322901335).A05(new C34820Gfu(context4, string)));
                            C1E6.A0C(this.A03, new LGU(13, fbUserSessionA0N, n2z, this), c1ezA0E);
                            return L7T.A00(c1ezA0E, this, 25);
                        }
                        strA0t = ht4.A0t(-1422950858);
                        boolA0K = AnonymousClass001.A0K();
                        if (strA0t != null) {
                        }
                        break;
                    case -522953563:
                        if (strAXD.equals("P2P_DECLINE_TRANSFER")) {
                            C48663NFh.A00(null, MFC.A04, this.A05, "p2p_receive", null, null);
                            C6UO c6uo3 = this.A06;
                            MZp mZpA003 = NEc.A00(n2z, "init");
                            mZpA003.A01(MLA.A0A);
                            c6uo3.A06(mZpA003);
                            HT4 ht4A0J4 = C18N.A0J(ht4, C58462jc.class, 1638153202, 769160620);
                            if (ht4A0J4 != null) {
                                NjN njN2 = this.A07;
                                Context context5 = this.A00;
                                C1EZ c1ezA05 = njN2.A05(context5, fbUserSessionA0N, ((User) AbstractC272018e.A07(context5, 69404)).A17, ht4A0J4.A0m(), context5.getString(2132029442));
                                C1E6.A0C(this.A03, new LGU(12, fbUserSessionA0N, n2z, this), c1ezA05);
                                return L7T.A00(c1ezA05, this, 24);
                            }
                            AbstractC48732NOf.A03(fbUserSessionA0N, this.A00);
                            return new C1FJ(false);
                        }
                        strA0t = ht4.A0t(-1422950858);
                        boolA0K = AnonymousClass001.A0K();
                        if (strA0t != null) {
                        }
                        break;
                    case -173961035:
                        if (strAXD.equals("P2P_UPDATE_CARD")) {
                            Context context6 = this.A00;
                            FbFragmentActivity fbFragmentActivityA0K2 = AbstractC44812L6r.A0K(context6);
                            if (fbFragmentActivityA0K2 != null) {
                                C6UO c6uo4 = this.A06;
                                MZp mZpA004 = NEc.A00(n2z, "init");
                                mZpA004.A01(MLA.A0i);
                                c6uo4.A06(mZpA004);
                                AbstractC10200Or.A06(fbFragmentActivityA0K2, C18N.A0E(context6, PaymentsPreferenceActivity.class), 10001);
                                SettableFuture settableFutureA0f2 = C18N.A0f();
                                fbFragmentActivityA0K2.A5G(new LWL(settableFutureA0f2, this, 4));
                                return settableFutureA0f2;
                            }
                        }
                        strA0t = ht4.A0t(-1422950858);
                        boolA0K = AnonymousClass001.A0K();
                        if (strA0t != null) {
                        }
                        break;
                    case 103504660:
                        if (strAXD.equals("P2P_OPEN_RECEIPT")) {
                            if (context == null) {
                                context2 = this.A00;
                            }
                            AnonymousClass066.A04(str != null);
                            if ((interfaceC50609ObP instanceof I8B) && ht4.mTypeTag == 1156700751 && ht4.A0L(-1372183476, C58462jc.class, 329547056) != null) {
                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                SY0 sy0 = SY0.A0K;
                                MG5 mg5 = MG5.P2P;
                                HashSet hashSetA0e = AbstractC93764aE.A0e("receiptStyle", hashSetA0x, hashSetA0x);
                                C2N6.A07(str, "productId");
                                ReceiptCommonParams receiptCommonParams = new ReceiptCommonParams(PaymentsDecoratorParams.A01(), new ReceiptComponentControllerParams(sy0, mg5, str, hashSetA0e), null);
                                this.A02.get();
                                NjC.A01(fbUserSessionA0N, str);
                                C46949MXq c46949MXq = this.A04;
                                EnumC46592MHa enumC46592MHa = EnumC46592MHa.ORION_SEND;
                                Context context7 = this.A00;
                                Intent intentA00 = c46949MXq.A00(context2, PaymentsReceiptActivity.A1A(context7, (ViewerContext) AbstractC272018e.A07(context7, 66264), receiptCommonParams), fbUserSessionA0N, enumC46592MHa);
                                if (intentA00 != null) {
                                    if (!(context2 instanceof Activity)) {
                                        intentA00.addFlags(268435456);
                                    }
                                    AbstractC10200Or.A09(context2, intentA00);
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                            return C1E6.A09(Boolean.valueOf(z));
                        }
                        strA0t = ht4.A0t(-1422950858);
                        boolA0K = AnonymousClass001.A0K();
                        if (strA0t != null) {
                        }
                        break;
                    case 1818677402:
                        if (strAXD.equals("P2P_ACCEPT_MONEY")) {
                            HT4 ht4A0J5 = C18N.A0J(ht4, C58462jc.class, 1638153202, 769160620);
                            if (ht4A0J5 != null) {
                                return A00(fbUserSessionA0N, n2z, ht4A0J5.A0m());
                            }
                            AbstractC48732NOf.A03(fbUserSessionA0N, this.A00);
                            return new C1FJ(false);
                        }
                        strA0t = ht4.A0t(-1422950858);
                        boolA0K = AnonymousClass001.A0K();
                        if (strA0t != null) {
                        }
                        break;
                    default:
                        strA0t = ht4.A0t(-1422950858);
                        boolA0K = AnonymousClass001.A0K();
                        if (strA0t != null) {
                        }
                        break;
                }
            } else {
                String strA0t3 = ht4.A0t(-1422950858);
                boolA0K = AnonymousClass001.A0K();
                if (strA0t3 != null) {
                    Intent intentA03 = AbstractC76803hP.A03();
                    AbstractC44814L6t.A11(intentA03, strA0t3);
                    AbstractC10200Or.A09(this.A00, intentA03);
                } else {
                    String strA0o2 = ht4.A0o();
                    if (strA0o2 != null) {
                        Intent intentA0C2 = AbstractC93734aB.A0C();
                        AbstractC44814L6t.A11(intentA0C2, strA0o2);
                        AbstractC10200Or.A0B(this.A00, intentA0C2);
                    }
                }
            }
            return new C1FJ(boolA0K);
        }
        return new C1FJ(false);
    }
}
