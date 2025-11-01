package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.litho.LithoView;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.L8r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44855L8r implements InterfaceC89984Hr {

    /* renamed from: $t */
    public final int f2659$t;
    public final Object A00;

    public C44855L8r(Object obj, int i) {
        this.f2659$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC89984Hr
    public void BrA() {
        if (this.f2659$t == 0) {
            C6Y0 c6y0 = (C6Y0) this.A00;
            c6y0.A03 = null;
            C6Y0.A00(c6y0);
        } else {
            InterfaceC89984Hr interfaceC89984Hr = ((C135206Vq) this.A00).A01;
            if (interfaceC89984Hr != null) {
                interfaceC89984Hr.BrA();
            }
        }
    }

    @Override // p000X.InterfaceC89984Hr
    public void BrB(View view, Class cls) {
        LithoView lithoView;
        QuickPromotionDefinition quickPromotionDefinition;
        List<InterstitialTrigger> list;
        if (this.f2659$t == 0) {
            C24750yX.A0G(cls, 1);
            C6Y0 c6y0 = (C6Y0) this.A00;
            C40191pC c40191pC = c6y0.A01;
            C24750yX.A0F(c40191pC);
            AnonymousClass482 anonymousClass482A02 = c40191pC.A02();
            C24750yX.A0F(anonymousClass482A02);
            C40191pC c40191pC2 = c6y0.A01;
            C24750yX.A0F(c40191pC2);
            int iAbB = c40191pC2.A02.AbB(cls);
            C24750yX.A0G(anonymousClass482A02, 2);
            C46805MQv c46805MQv = new C46805MQv();
            c46805MQv.A01 = anonymousClass482A02;
            c46805MQv.A00 = iAbB;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6y0.A03 = c46805MQv;
            C6Y0.A00(c6y0);
            return;
        }
        if (cls != AbstractC135366Wg.class) {
            C135206Vq c135206Vq = (C135206Vq) this.A00;
            Integer num = C0RG.A0C;
            InterstitialTrigger interstitialTrigger = AbstractC464322m.A0C;
            if (((C40191pC) c135206Vq.A0A.get()).A07.A03() != null) {
                C135206Vq.A02(c135206Vq);
            } else {
                C171527zV c171527zV = (C171527zV) c135206Vq.A0H.get();
                FbUserSession fbUserSession = c135206Vq.A08;
                Context context = c135206Vq.A07;
                InterstitialTriggerContext interstitialTriggerContextA00 = c171527zV.A00(context, fbUserSession, c135206Vq.A02, c135206Vq.A03, c135206Vq.A04, null);
                c135206Vq.A02 = interstitialTriggerContextA00;
                InterstitialTrigger interstitialTrigger2 = new InterstitialTrigger(interstitialTrigger, interstitialTriggerContextA00);
                QuickPromotionDefinition quickPromotionDefinitionA00 = ((C136386aP) c135206Vq.A0E.get()).A00(context, fbUserSession, interstitialTrigger2);
                if (quickPromotionDefinitionA00 != null) {
                    ((InterfaceC88614Az) c135206Vq.A09.get()).DDo(num, C0RG.A00, new RunnableC50156OEq(interstitialTrigger2, c135206Vq, quickPromotionDefinitionA00, num), "maybeShowQuickPromotionBanner");
                    return;
                }
                C0M4 c0m4 = c135206Vq.A0B;
                if (c0m4.get() != null && (lithoView = ((C135316Wb) c0m4.get()).A01) != null && lithoView.getVisibility() == 0 && (quickPromotionDefinition = ((C135316Wb) c0m4.get()).A04) != null && (list = quickPromotionDefinition.triggers) != null && AbstractC12100Xa.A15(list, interstitialTrigger)) {
                    ((C135316Wb) c0m4.get()).A00();
                }
            }
            InterfaceC89984Hr interfaceC89984Hr = c135206Vq.A01;
            if (interfaceC89984Hr != null) {
                interfaceC89984Hr.BrB(view, cls);
            }
        }
    }
}
