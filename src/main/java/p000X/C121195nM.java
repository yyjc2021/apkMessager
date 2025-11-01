package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.5nM */
/* loaded from: classes4.dex */
public final class C121195nM extends AbstractC120575mF implements InterfaceC162227iO {
    public C121195nM() {
        super(C18N.A0D());
    }

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "9054";
    }

    @Override // p000X.InterfaceC162227iO
    public void Cgx(Context context, InterstitialTrigger interstitialTrigger, Object obj) {
        C24750yX.A0I(context, interstitialTrigger);
        if (obj != null && (obj instanceof ViewStub) && interstitialTrigger.A00 == 161) {
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            C24750yX.A0G(fbUserSessionA08, 0);
            C61002pe c61002pe = this.A00;
            c61002pe.A01 = interstitialTrigger;
            if (C61002pe.A01(fbUserSessionA08, interstitialTrigger, c61002pe, null).A00 != null) {
                c61002pe.A03 = !r1.A01;
            }
            QuickPromotionDefinition quickPromotionDefinitionA00 = C61002pe.A00(c61002pe);
            if (quickPromotionDefinitionA00 != null) {
                ViewStub viewStub = (ViewStub) obj;
                viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e0693);
                View viewInflate = viewStub.inflate();
                C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
                ViewGroup viewGroup = (ViewGroup) viewInflate;
                IRU iru = new IRU(context, null);
                iru.setOnTouchListener(ViewOnTouchListenerC42251K0i.A00);
                C38389IJm c38389IJmA05 = C38678IUt.A05(((LithoView) iru).A0A);
                c38389IJmA05.A2P(fbUserSessionA08);
                c38389IJmA05.A2R(quickPromotionDefinitionA00);
                c38389IJmA05.A2T("9054");
                c38389IJmA05.A2Q(interstitialTrigger);
                Runnable runnable = iru.A01;
                if (runnable == null) {
                    throw C18N.A0j();
                }
                c38389IJmA05.A2S(runnable);
                c38389IJmA05.A01.A04 = iru.A00;
                iru.A10(c38389IJmA05.A2N());
                viewGroup.addView(iru);
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.LayoutParams) marginLayoutParams).height = -2;
                marginLayoutParams.topMargin = (int) context.getResources().getDimension(C01882._name_removed__res_0x7f190002);
                viewGroup.setLayoutParams(marginLayoutParams);
            }
        }
    }
}
