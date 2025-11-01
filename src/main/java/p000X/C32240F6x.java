package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.business.common.calltoaction.CallToActionContainerView;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.F6x */
/* loaded from: classes7.dex */
public final class C32240F6x extends AEU implements CallerContextable {
    public static final String __redex_internal_original_name = "CommerceProductItemStyleRenderer";
    public final C273418w A00;
    public final C1Ae A01;

    @NeverInline
    public C32240F6x(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A00 = AbstractC165647oU.A0L(c1Ae, 66026);
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        Context context = (Context) C273418w.A0D(this.A00);
        C24750yX.A0G(context, 1);
        F71 f71 = new F71(context, null, 0);
        f71.A05 = (G21) AbstractC272018e.A05(101078);
        f71.A04 = AbstractC165607oQ.A0O();
        f71.A0E(C01932._name_removed__res_0x7f1e012d);
        f71.setOrientation(1);
        f71.A03 = (FbDraweeView) AbstractC07540Bh.A02(f71, R.id._name_removed__res_0x7f0b0a1d);
        f71.A02 = ECG.A08(f71, R.id._name_removed__res_0x7f0b1717);
        f71.A00 = ECG.A08(f71, R.id._name_removed__res_0x7f0b0694);
        f71.A01 = ECG.A08(f71, R.id._name_removed__res_0x7f0b14f9);
        f71.A06 = (CallToActionContainerView) AbstractC07540Bh.A02(f71, R.id._name_removed__res_0x7f0b0603);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C32235F6s(f71);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        C118265hN c118265hNBG0;
        String strA0o;
        ThreadKey threadKey;
        ImmutableList immutableListA0c;
        ImmutableList immutableListA0c2;
        HT4 ht4A0P;
        String strA0m;
        String strA0k;
        String strA0k2;
        String strA0k3;
        C119085j7 c119085j7A0x;
        String strA15;
        AbstractC93764aE.A13(fbUserSession, jo0, interfaceC22304AjR);
        View view = jo0.A00;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.business.commerceui.checkout.bubble.CommerceProductItemView");
        F71 f71 = (F71) view;
        C181488gO c181488gO = super.A00;
        Message message = c181488gO != null ? c181488gO.A03 : null;
        C0M4 c0m4 = f71.A04;
        if (c0m4 == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null) {
            return;
        }
        G21 g21 = f71.A05;
        f71.setOnClickListener(g21 != null ? new ViewOnClickListenerC34484GaH(fbUserSession, f71, g21, c118265hNBG0.A0o(), 1) : null);
        C138736ef c138736efAyI = c118265hNBG0.AyI();
        if (c138736efAyI == null || (c119085j7A0x = c138736efAyI.A0x()) == null || (strA15 = AbstractC165607oQ.A15(c119085j7A0x)) == null || strA15.length() <= 0) {
            f71.A03.setVisibility(8);
        } else {
            FbDraweeView fbDraweeView = f71.A03;
            fbDraweeView.setVisibility(0);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA15);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            fbDraweeView.A08(uriA04, CallerContext.A06(F71.class));
        }
        String strA0q = c118265hNBG0.A0q();
        if (strA0q == null || strA0q.length() == 0) {
            f71.A02.setVisibility(8);
        } else {
            TextView textView = f71.A02;
            textView.setVisibility(0);
            textView.setText(strA0q);
        }
        C24750yX.A0C(c0m4.get());
        C183048jR c183048jRA0x = c118265hNBG0.A0x();
        if (c183048jRA0x == null || (strA0k2 = c183048jRA0x.A0k()) == null || strA0k2.length() == 0) {
            f71.A00.setVisibility(8);
        } else {
            TextView textView2 = f71.A00;
            textView2.setVisibility(0);
            try {
                textView2.setText(strA0k2);
            } catch (NullPointerException e) {
                textView2.setVisibility(8);
                G21 g212 = f71.A05;
                if (g212 != null) {
                    C183048jR c183048jRAje = c118265hNBG0 instanceof InterfaceC22305AjS ? c118265hNBG0.Aje() : null;
                    String string = e.toString();
                    if (c183048jRAje == null || (strA0k3 = c183048jRAje.A0k()) == null) {
                        strA0k3 = "";
                    }
                    C273418w.A06(g212.A01).DBH(C09D.A00("CommerceProductItemStyleRendererNullPointerException", AbstractC10760Rg.A12(string, " Caused by: ", strA0k3, " XMA ID: ", ((HT4) interfaceC22304AjR).A0m())));
                }
            }
        }
        HT4 ht4A0J = C18N.A0J(c118265hNBG0, C138726ee.class, -896505829, -389312696);
        if (ht4A0J == null || (strA0k = ht4A0J.A0k()) == null || strA0k.length() == 0) {
            f71.A01.setVisibility(8);
        } else {
            TextView textView3 = f71.A01;
            textView3.setVisibility(0);
            textView3.setText(strA0k);
        }
        G21 g213 = f71.A05;
        if (g213 != null) {
            ViewerContext viewerContextA02 = C1CL.A02(fbUserSession);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (viewerContextA02.mIsPageContext) {
                C77873ja c77873ja = new C77873ja();
                c77873ja.A07 = C3jX.A03;
                c77873ja.A0I = g213.A00.getResources().getString(2132020285);
                arrayListA0t.add(new CallToAction(c77873ja));
            }
            if (message != null && (threadKey = message.A0V) != null) {
                String strValueOf = String.valueOf(viewerContextA02.mIsPageContext ? threadKey.A05 : threadKey.A02);
                if (strValueOf != null && strValueOf.length() != 0 && (immutableListA0c = c118265hNBG0.A0c(-1685376370, C121885oW.class, 423528630)) != null && !immutableListA0c.isEmpty() && (immutableListA0c2 = c118265hNBG0.A0c(38267255, C58462jc.class, 347867967)) != null && !immutableListA0c2.isEmpty() && AbstractC165607oQ.A0G(immutableListA0c2, 0).A0U(C58462jc.class, -1724729451) != null && (ht4A0P = ECF.A0P(AbstractC165607oQ.A0G(immutableListA0c2, 0), C58462jc.class, -1724729451)) != null && (strA0m = ht4A0P.A0m()) != null && strA0m.length() != 0) {
                    HT4 ht4A0P2 = ECF.A0P(AbstractC165607oQ.A0G(immutableListA0c2, 0), C58462jc.class, -1724729451);
                    if (C24750yX.areEqual(ht4A0P2 != null ? ht4A0P2.A0m() : null, strValueOf)) {
                        arrayListA0t.addAll(AbstractC121895oX.A03(immutableListA0c));
                    }
                }
            }
            if (!arrayListA0t.isEmpty() && (strA0o = c118265hNBG0.A0o()) != null && Boolean.valueOf(C18O.A1T(strA0o.length())) != null) {
                CallToActionContainerView callToActionContainerView = f71.A06;
                callToActionContainerView.A0H(EnumC32459FLb.A06, strA0o, arrayListA0t);
                callToActionContainerView.setVisibility(0);
                f71.setPadding(0, 0, 0, 0);
                return;
            }
        }
        f71.A06.setVisibility(8);
        f71.setPadding(0, 0, 0, (int) (10.0f * f71.getResources().getDisplayMetrics().density));
    }
}
