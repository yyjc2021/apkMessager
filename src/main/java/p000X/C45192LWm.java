package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* renamed from: X.LWm */
/* loaded from: classes9.dex */
public final class C45192LWm extends C45I {

    /* renamed from: $t */
    public final int f2743$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C45192LWm(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f2743$t = i;
        this.A00 = obj4;
        this.A03 = obj2;
        this.A04 = str;
        this.A01 = obj3;
        this.A02 = obj;
    }

    public static void A00(C45192LWm c45192LWm, String str) {
        c45192LWm.A03(new RuntimeException(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0296  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        HT4 ht4A0J;
        String strA0k;
        HT4 ht4A0J2;
        String strA0k2;
        C58462jc c58462jcA0K;
        HT4 ht4A0J3;
        String strA0k3;
        Object obj2;
        QuickPerformanceLogger quickPerformanceLogger;
        short s;
        switch (this.f2743$t) {
            case 0:
                GJ0 gj0 = (GJ0) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                String str = this.A04;
                C33710FuK c33710FuK = (C33710FuK) this.A01;
                GJ0.A01(fbUserSession, c33710FuK, (C183368jz) obj, gj0, str);
                GJ0.A00((Context) this.A02, fbUserSession, c33710FuK, gj0, str);
                break;
            case 1:
                BTQ btq = (BTQ) obj;
                C24750yX.A0G(btq, 0);
                CIN cin = (CIN) this.A03;
                AbstractC90454Kb abstractC90454Kb = (AbstractC90454Kb) C273418w.A0D(cin.A03);
                String str2 = this.A04;
                CallerContext callerContext = (CallerContext) this.A00;
                String strA0G = callerContext.A0G();
                Map map = (Map) btq.A02;
                abstractC90454Kb.A08(str2, strA0G, AbstractC12100Xa.A0m(map.keySet()));
                List list = (List) this.A02;
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list));
                for (Object obj3 : list) {
                    linkedHashMapA0s.put(obj3, map.get(obj3));
                }
                cin.A07(callerContext, str2, linkedHashMapA0s);
                cin.A05 = C05A.A04((Map) btq.A00);
                ((OXM) this.A01).onSuccess();
                break;
            case 2:
                HT4 ht4 = (HT4) obj;
                if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C58462jc.class, 860819769, -1590027005)) != null) {
                    if (AbstractC22353AkE.A1X(ht4A0J)) {
                        C46334Lwu c46334Lwu = (C46334Lwu) this.A00;
                        c46334Lwu.A02.A06(PaymentsFlowStep.A0H, c46334Lwu.A00, c46334Lwu.A01);
                        N2D n2d = c46334Lwu.A03;
                        FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                        boolean zA01 = n2d.A01(fbUserSession2);
                        Object obj4 = this.A02;
                        if (zA01) {
                            Object obj5 = this.A03;
                            String str3 = this.A04;
                            NG5 ng5 = c46334Lwu.A05;
                            ng5.A02 = NG5.A00(C48074MtB.A03, new C46322Lwi(fbUserSession2, obj5, obj4, c46334Lwu, str3, 1), ng5, new O4M(fbUserSession2, ng5, 1), ng5.A02);
                            break;
                        } else {
                            InterfaceC50567OZc interfaceC50567OZc = (InterfaceC50567OZc) obj4;
                            OYj oYj = (OYj) this.A03;
                            String str4 = this.A04;
                            interfaceC50567OZc.DFH(2132030202);
                            interfaceC50567OZc.BhT();
                            oYj.BSY();
                            interfaceC50567OZc.AGE(-1, str4);
                            break;
                        }
                    } else {
                        HT4 ht4A0J4 = C18N.A0J(ht4A0J, C58462jc.class, -860066186, -211943411);
                        if (ht4A0J4 != null) {
                            strA0k = AbstractC44810L6p.A0k(ht4A0J4);
                            if (TextUtils.isEmpty(strA0k)) {
                                strA0k = "Update pin with new pin api failed without error";
                            }
                        }
                        A00(this, strA0k);
                        break;
                    }
                } else {
                    A00(this, "The result for updating PIN is null.");
                    break;
                }
                break;
            case 3:
                HT4 ht42 = (HT4) obj;
                if (ht42 != null && (ht4A0J2 = C18N.A0J(ht42, C58462jc.class, 850284641, 2018238200)) != null) {
                    if (AbstractC22353AkE.A1X(ht4A0J2)) {
                        C46338Lwy.A00((FbUserSession) this.A01, (OYj) this.A03, (InterfaceC50567OZc) this.A02, (C46338Lwy) this.A00, PaymentsFlowStep.A0X, this.A04);
                        break;
                    } else {
                        HT4 ht4A0J5 = C18N.A0J(ht4A0J2, C58462jc.class, -860066186, 1434499272);
                        if (ht4A0J5 != null) {
                            strA0k2 = AbstractC44810L6p.A0k(ht4A0J5);
                            if (TextUtils.isEmpty(strA0k2)) {
                                strA0k2 = "Create pin api failed without error";
                            }
                        }
                        A00(this, strA0k2);
                        break;
                    }
                } else {
                    A00(this, "The result for creating PIN is null.");
                    break;
                }
                break;
            case 4:
                C58462jc c58462jc = (C58462jc) obj;
                if (c58462jc != null && (c58462jcA0K = C18N.A0K(c58462jc, -148662098, -1614994632)) != null) {
                    if (AbstractC22353AkE.A1X(c58462jcA0K)) {
                        C46338Lwy.A00((FbUserSession) this.A01, (OYj) this.A03, (InterfaceC50567OZc) this.A02, (C46338Lwy) this.A00, PaymentsFlowStep.A0r, this.A04);
                        break;
                    } else {
                        C58462jc c58462jcA0K2 = C18N.A0K(c58462jcA0K, -860066186, -1163512412);
                        A00(this, c58462jcA0K2 != null ? AbstractC44810L6p.A0k(c58462jcA0K2) : "Enable pin api failed without error");
                        break;
                    }
                } else {
                    A00(this, "The result for switching PIN is null.");
                    break;
                }
                break;
            case 5:
                HT4 ht43 = (HT4) obj;
                if (ht43 != null && (ht4A0J3 = C18N.A0J(ht43, C58462jc.class, 850284641, 2018238200)) != null) {
                    if (AbstractC22353AkE.A1X(ht4A0J3)) {
                        C46335Lwv c46335Lwv = (C46335Lwv) this.A00;
                        NNb nNb = c46335Lwv.A09;
                        nNb.A06(PaymentsFlowStep.A0Y, c46335Lwv.A00, c46335Lwv.A01);
                        String str5 = this.A04;
                        c46335Lwv.A03 = str5;
                        OYj oYj2 = (OYj) this.A03;
                        oYj2.D9V();
                        if (NOr.A02()) {
                            oYj2.DAP();
                        } else {
                            oYj2.D4J(c46335Lwv.A04.getString(2132022636));
                        }
                        FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                        PaymentsLoggingSessionData paymentsLoggingSessionData = c46335Lwv.A00;
                        C46974MYt c46974MYt = c46335Lwv.A0A;
                        if (c46974MYt.A01()) {
                            Integer numA00 = c46974MYt.A00(fbUserSession3, c46335Lwv.A0C);
                            nNb.A09(paymentsLoggingSessionData, AbstractC47303Mfq.A00(numA00));
                            if (numA00 == C0RG.A0N) {
                                Object obj6 = this.A02;
                                if (AbstractC85763z2.A02(c46335Lwv.A02)) {
                                    c46335Lwv.A02.cancel(true);
                                }
                                PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A0V;
                                c46335Lwv.A02 = AbstractC44812L6r.A0i().A02(fbUserSession3, str5);
                                nNb.A05(paymentsFlowStep, c46335Lwv.A00, c46335Lwv.A01);
                                C1E6.A0C(c46335Lwv.A08, new O54(5, obj6, paymentsFlowStep, oYj2, c46335Lwv), c46335Lwv.A02);
                                break;
                            }
                        } else {
                            nNb.A09(paymentsLoggingSessionData, "Not Supported");
                        }
                        ((InterfaceC50567OZc) this.A02).AGE(-1, c46335Lwv.A03);
                        break;
                    } else {
                        HT4 ht4A0J6 = C18N.A0J(ht4A0J3, C58462jc.class, -860066186, 1434499272);
                        if (ht4A0J6 != null) {
                            strA0k3 = AbstractC44810L6p.A0k(ht4A0J6);
                            if (TextUtils.isEmpty(strA0k3)) {
                                strA0k3 = "Create pin api failed without error";
                            }
                        }
                        A00(this, strA0k3);
                        break;
                    }
                } else {
                    A00(this, "The result for creating PIN is null.");
                    break;
                }
                break;
            case 6:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                    C42024Ju1 c42024Ju1 = (C42024Ju1) this.A00;
                    String str6 = this.A04;
                    HT4 ht44 = (HT4) obj2;
                    Context context = (Context) this.A01;
                    boolean zA1U = AnonymousClass001.A1U(this.A03);
                    if (ht44 != null && ht44.A0O(C45855LlK.class, -1526129721) != null && AbstractC165607oQ.A0F(ht44, C45855LlK.class, -1526129721).A0L(1129313434, C45854LlJ.class, 511498972) != null) {
                        C38393IJq c38393IJqA05 = C38677IUs.A05(AbstractC22352AkD.A0L(context));
                        TreeJNI treeJNIA0I = C18N.A0J(AbstractC165607oQ.A0F(ht44, C45855LlK.class, -1526129721), C45854LlJ.class, 1129313434, 511498972).A0I();
                        C24750yX.A0C(treeJNIA0I);
                        c38393IJqA05.A2P((C124755u4) treeJNIA0I);
                        c38393IJqA05.A2A(str6);
                        C42024Ju1.A00(context, null, c38393IJqA05.A2N(), c42024Ju1, zA1U);
                        if (C42024Ju1.A05(str6)) {
                            quickPerformanceLogger = c42024Ju1.A0R;
                            quickPerformanceLogger.markerPoint(238949909, AbstractC36434HSp.A00(326));
                            s = 2;
                        }
                    } else if (C42024Ju1.A05(str6)) {
                        quickPerformanceLogger = c42024Ju1.A0R;
                        quickPerformanceLogger.markerPoint(238949909, "empty_screen_result");
                        s = 3;
                    }
                    quickPerformanceLogger.markerEnd(238949909, s);
                    break;
                } else {
                    C42024Ju1 c42024Ju12 = (C42024Ju1) this.A00;
                    if (C42024Ju1.A05(this.A04)) {
                        QuickPerformanceLogger quickPerformanceLogger2 = c42024Ju12.A0R;
                        quickPerformanceLogger2.markerPoint(238949909, "empty_screen_result");
                        quickPerformanceLogger2.markerEnd(238949909, (short) 3);
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        InterfaceC50567OZc interfaceC50567OZc;
        ServiceException serviceExceptionA00;
        OYj oYj;
        boolean z;
        NNb nNb;
        PaymentsLoggingSessionData paymentsLoggingSessionData;
        PaymentItemType paymentItemType;
        PaymentsFlowStep paymentsFlowStep;
        switch (this.f2743$t) {
            case 0:
                GJ0 gj0 = (GJ0) this.A00;
                GJ0.A00((Context) this.A02, (FbUserSession) this.A03, (C33710FuK) this.A01, gj0, this.A04);
                break;
            case 1:
                ((AbstractC90454Kb) C273418w.A0D(((CIN) this.A03).A03)).A06(this.A04, ((CallerContext) this.A00).A0G(), th != null ? th.getMessage() : null, (List) this.A02);
                ((OXM) this.A01).C4y();
                break;
            case 2:
                C46334Lwu c46334Lwu = (C46334Lwu) this.A00;
                c46334Lwu.A02.A08(PaymentsFlowStep.A0H, c46334Lwu.A00, c46334Lwu.A01, th);
                interfaceC50567OZc = (InterfaceC50567OZc) this.A02;
                serviceExceptionA00 = ServiceException.A00(th);
                oYj = (OYj) this.A03;
                z = true;
                interfaceC50567OZc.BQv(serviceExceptionA00, oYj, z);
                break;
            case 3:
                C46338Lwy c46338Lwy = (C46338Lwy) this.A00;
                nNb = c46338Lwy.A04;
                paymentsLoggingSessionData = c46338Lwy.A01;
                paymentItemType = c46338Lwy.A02;
                paymentsFlowStep = PaymentsFlowStep.A0X;
                nNb.A08(paymentsFlowStep, paymentsLoggingSessionData, paymentItemType, th);
                interfaceC50567OZc = (InterfaceC50567OZc) this.A02;
                serviceExceptionA00 = ServiceException.A00(th);
                oYj = (OYj) this.A03;
                z = false;
                interfaceC50567OZc.BQv(serviceExceptionA00, oYj, z);
                break;
            case 4:
                C46338Lwy c46338Lwy2 = (C46338Lwy) this.A00;
                nNb = c46338Lwy2.A04;
                paymentsLoggingSessionData = c46338Lwy2.A01;
                paymentItemType = c46338Lwy2.A02;
                paymentsFlowStep = PaymentsFlowStep.A0r;
                nNb.A08(paymentsFlowStep, paymentsLoggingSessionData, paymentItemType, th);
                interfaceC50567OZc = (InterfaceC50567OZc) this.A02;
                serviceExceptionA00 = ServiceException.A00(th);
                oYj = (OYj) this.A03;
                z = false;
                interfaceC50567OZc.BQv(serviceExceptionA00, oYj, z);
                break;
            case 5:
                C46335Lwv c46335Lwv = (C46335Lwv) this.A00;
                nNb = c46335Lwv.A09;
                paymentsLoggingSessionData = c46335Lwv.A00;
                paymentItemType = c46335Lwv.A01;
                paymentsFlowStep = PaymentsFlowStep.A0Y;
                nNb.A08(paymentsFlowStep, paymentsLoggingSessionData, paymentItemType, th);
                interfaceC50567OZc = (InterfaceC50567OZc) this.A02;
                serviceExceptionA00 = ServiceException.A00(th);
                oYj = (OYj) this.A03;
                z = false;
                interfaceC50567OZc.BQv(serviceExceptionA00, oYj, z);
                break;
            case 6:
                C42024Ju1 c42024Ju1 = (C42024Ju1) this.A00;
                if (C42024Ju1.A05(this.A04)) {
                    QuickPerformanceLogger quickPerformanceLogger = c42024Ju1.A0R;
                    quickPerformanceLogger.markerPoint(238949909, "failed_to_fetch_screen");
                    quickPerformanceLogger.markerEnd(238949909, (short) 3);
                    break;
                }
                break;
        }
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
    }
}
