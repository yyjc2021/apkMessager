package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.common.calltoaction.model.CTACustomerFeedback;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPageData;
import com.facebook.messaging.business.customerfeedback.view.CustomerFeedbackActivity;
import com.facebook.payments.p2p.model.Address;
import com.facebook.payments.p2p.model.PartialPaymentCard;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.LWh */
/* loaded from: classes9.dex */
public final class C45187LWh extends C45I {

    /* renamed from: $t */
    public final int f2740$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C45187LWh(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f2740$t = i;
        this.A00 = obj2;
        this.A04 = obj;
        this.A03 = obj6;
        this.A02 = obj5;
        this.A05 = obj3;
        this.A01 = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0117  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        short s;
        EnumC25964CLk enumC25964CLk;
        TreeJNI treeJNIA0L;
        TreeJNI treeJNIA0L2;
        HT4 ht4;
        if (this.f2740$t != 0) {
            C48200Mvp c48200Mvp = (C48200Mvp) this.A02;
            boolean z = c48200Mvp.A0B;
            NwA nwA = (NwA) this.A00;
            if (z) {
                FbUserSession fbUserSession = (FbUserSession) this.A04;
                String strValueOf = String.valueOf(((PaymentCard) this.A05).A07);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("extra_mutation", "action_set_primary");
                bundleA0G.putString("payment_card_id", strValueOf);
                NwA.A00(fbUserSession, nwA, new C47959MrA(bundleA0G, C0RG.A0C));
            } else {
                CardFormParams cardFormParams = (CardFormParams) this.A03;
                if (nwA.A05 != null) {
                    PaymentCard paymentCard = (PaymentCard) cardFormParams.AeC().fbPaymentCard;
                    String str = paymentCard.A07;
                    String str2 = paymentCard.A08;
                    int i = c48200Mvp.A00;
                    int i2 = c48200Mvp.A01 + 2000;
                    String str3 = c48200Mvp.A07;
                    Address address = new Address();
                    address.mPostalCode = str3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    PartialPaymentCard partialPaymentCard = new PartialPaymentCard(address, null, null, paymentCard.A05, "CARTE_BANACAIRE", str, str2, i, i2, false, false, true);
                    Intent intentA03 = AbstractC76803hP.A03();
                    intentA03.putExtra("partial_payment_card", partialPaymentCard);
                    nwA.A05.A05(new C47959MrA(AbstractC44812L6r.A0F(intentA03), C0RG.A00));
                }
            }
            ((C47815Moi) this.A01).A00.put(String.valueOf(((PaymentCard) this.A05).A07), c48200Mvp.A0A);
            return;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        TreeJNI treeJNIA0L3 = null;
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null) {
            treeJNIA0L3 = ht4.A0L(1246365476, C45615Lgw.class, 911235172);
        }
        if (treeJNIA0L3 != null) {
            CustomerFeedbackActivity customerFeedbackActivity = (CustomerFeedbackActivity) this.A05;
            CTACustomerFeedback cTACustomerFeedback = (CTACustomerFeedback) this.A00;
            EnumC25964CLk enumC25964CLk2 = EnumC25964CLk.A07;
            CustomerFeedbackPageData customerFeedbackPageData = cTACustomerFeedback.A03;
            if (customerFeedbackPageData == null || (enumC25964CLk = customerFeedbackPageData.A02) == null || enumC25964CLk == enumC25964CLk2 || enumC25964CLk == EnumC25964CLk.A08) {
                quickPerformanceLoggerA0C = C273418w.A0C(((CustomerFeedbackActivity) this.A05).A04);
                s = 433;
            } else {
                C41681s6 c41681s6 = (C41681s6) this.A02;
                C25475BxD c25475BxD = new C25475BxD();
                C46121Lrb c46121Lrb = new C46121Lrb(c25475BxD, c41681s6, 0, 0);
                c46121Lrb.A03 = new String[]{"data", "fbUserSession", "isFormActive", "migColorScheme", "onCloseListener", "softKeyboardStateHelper"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(6);
                c46121Lrb.A02 = bitSetA1D;
                c46121Lrb.A01 = c25475BxD;
                c46121Lrb.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession2 = customerFeedbackActivity.A00;
                if (fbUserSession2 == null) {
                    C24750yX.A0O("fbUserSession");
                    throw C0RU.createAndThrow();
                }
                c25475BxD.A01 = fbUserSession2;
                bitSetA1D.set(1);
                DialogC39082Ift dialogC39082Ift = (DialogC39082Ift) this.A01;
                c25475BxD.A00 = new DFI(dialogC39082Ift, customerFeedbackActivity, 11);
                bitSetA1D.set(4);
                c25475BxD.A03 = cTACustomerFeedback;
                bitSetA1D.set(0);
                c25475BxD.A02 = dialogC39082Ift;
                HT4 ht42 = (HT4) abstractC1519679d.A03;
                boolean booleanValue = false;
                boolean booleanValue2 = (ht42 == null || (treeJNIA0L2 = ht42.A0L(1246365476, C45615Lgw.class, 911235172)) == null) ? false : treeJNIA0L2.getBooleanValue(-958911557);
                C25475BxD c25475BxD2 = c46121Lrb.A01;
                c25475BxD2.A06 = booleanValue2;
                BitSet bitSet = c46121Lrb.A02;
                bitSet.set(2);
                c25475BxD2.A05 = (HU6) this.A04;
                bitSet.set(5);
                c46121Lrb.A01.A04 = AbstractC165627oS.A0o(customerFeedbackActivity.A03);
                BitSet bitSet2 = c46121Lrb.A02;
                bitSet2.set(3);
                AbstractC88894Cm.A05(bitSet2, c46121Lrb.A03, 6);
                c46121Lrb.A0D();
                C25475BxD c25475BxD3 = c46121Lrb.A01;
                C24750yX.A0C(c25475BxD3);
                LithoView lithoView = (LithoView) this.A03;
                ComponentTree componentTree = lithoView.A00;
                if (componentTree == null) {
                    AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c25475BxD3, c41681s6);
                    anonymousClass209A01.A01(false);
                    lithoView.A12(anonymousClass209A01.A00());
                } else {
                    componentTree.A0M(c25475BxD3);
                }
                if (ht42 != null && (treeJNIA0L = ht42.A0L(1246365476, C45615Lgw.class, 911235172)) != null) {
                    booleanValue = treeJNIA0L.getBooleanValue(-958911557);
                }
                dialogC39082Ift.setOnShowListener(new DDL(0, cTACustomerFeedback, customerFeedbackActivity, booleanValue));
                dialogC39082Ift.setOnDismissListener(new DDH(lithoView, cTACustomerFeedback, customerFeedbackActivity, booleanValue));
                dialogC39082Ift.A0F(true, false);
                quickPerformanceLoggerA0C = C273418w.A0C(customerFeedbackActivity.A04);
                s = 2;
            }
        }
        quickPerformanceLoggerA0C.markerEnd(508638616, s);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        if (this.f2740$t == 0) {
            C273418w.A0C(((CustomerFeedbackActivity) this.A05).A04).markerEnd(508638616, (short) 3);
            return;
        }
        NwA nwA = (NwA) this.A00;
        AbstractC48732NOf.A01(nwA.A00, (FbUserSession) this.A04, new LxY(nwA, th), th);
        nwA.A04.A03(((CardFormParams) this.A03).AeC().cardFormAnalyticsParams, th);
    }
}
