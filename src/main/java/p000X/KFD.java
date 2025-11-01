package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.ctabutton.SingleTextCtaButtonView;
import com.facebook.payments.transactionhub.views.HubBrandingPaymentIconSectionView;
import com.facebook.payments.transactionhub.views.HubBrandingPromiseInfoSectionView;
import com.facebook.payments.transactionhub.views.HubIntroBrandingView;
import com.facebook.resources.p103ui.FbTextView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KFD implements InterfaceC44320Kuf {
    public C0M4 A00;
    public InterfaceC76673fl A01;

    @Override // p000X.InterfaceC44320Kuf
    public InterfaceC44319Kue B4t(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC46592MHa enumC46592MHa) {
        Context context = (Context) this.A00.get();
        C38967IdB c38967IdB = new C38967IdB(context, null, 0);
        ((HubIntroBrandingView) c38967IdB).A04 = AbstractC36439HSu.A0Q();
        View.inflate(context, C01932._name_removed__res_0x7f1e028c, c38967IdB);
        ((HubIntroBrandingView) c38967IdB).A03 = (FbDraweeView) c38967IdB.findViewById(R.id._name_removed__res_0x7f0b0a3d);
        ((HubIntroBrandingView) c38967IdB).A02 = (FbDraweeView) c38967IdB.findViewById(R.id._name_removed__res_0x7f0b02ed);
        ((HubIntroBrandingView) c38967IdB).A07 = (SingleTextCtaButtonView) c38967IdB.requireViewById(R.id._name_removed__res_0x7f0b0057);
        ((HubIntroBrandingView) c38967IdB).A09 = AbstractC36435HSq.A0z(c38967IdB, R.id._name_removed__res_0x7f0b0d05);
        ((HubIntroBrandingView) c38967IdB).A08 = (FbTextView) c38967IdB.requireViewById(R.id._name_removed__res_0x7f0b0c67);
        ((HubIntroBrandingView) c38967IdB).A06 = (HubBrandingPromiseInfoSectionView) c38967IdB.findViewById(R.id._name_removed__res_0x7f0b1244);
        ((HubIntroBrandingView) c38967IdB).A05 = (HubBrandingPaymentIconSectionView) c38967IdB.findViewById(R.id._name_removed__res_0x7f0b10d3);
        SingleTextCtaButtonView singleTextCtaButtonView = ((HubIntroBrandingView) c38967IdB).A07;
        Context context2 = singleTextCtaButtonView.getContext();
        singleTextCtaButtonView.setBackground(context2.getDrawable(C01903.txn_hub_welcome_button_enabled_background));
        if (JCU.A00(context2, C41611rx.A00)) {
            AbstractC36439HSu.A0z(context2, singleTextCtaButtonView.A01, C01872._name_removed__res_0x7f180262);
        }
        ((HubIntroBrandingView) c38967IdB).A00 = (ScrollView) c38967IdB.requireViewById(R.id._name_removed__res_0x7f0b13b5);
        ((HubIntroBrandingView) c38967IdB).A01 = (ConstraintLayout) c38967IdB.findViewById(R.id._name_removed__res_0x7f0b005c);
        K07.A01(((HubIntroBrandingView) c38967IdB).A08, c38967IdB, 37);
        ((HubIntroBrandingView) c38967IdB).A00.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC36744HcY(c38967IdB, 6));
        c38967IdB.A00 = C271818c.A00(49324);
        c38967IdB.A01 = C271918d.A00(68409);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38967IdB.A02 = enumC46592MHa;
        Context context3 = c38967IdB.getContext();
        Resources resources = context3.getResources();
        C0M4 c0m4 = c38967IdB.A01;
        ((HubIntroBrandingView) c38967IdB).A09.setText(C18O.A0k(AbstractC36439HSu.A0X(c0m4), 36875601362289218L));
        ((HubIntroBrandingView) c38967IdB).A07.A05(resources.getString(2132029419));
        String strA0k = C18O.A0k(AbstractC36439HSu.A0X(c0m4), 36875601362354755L);
        String strA0k2 = C18O.A0k(AbstractC36439HSu.A0X(c0m4), 36875601362420292L);
        String strA0k3 = C18O.A0k(AbstractC36439HSu.A0X(c0m4), 36875601362485829L);
        HubBrandingPromiseInfoSectionView hubBrandingPromiseInfoSectionView = ((HubIntroBrandingView) c38967IdB).A06;
        hubBrandingPromiseInfoSectionView.A00.A00.setText(strA0k);
        hubBrandingPromiseInfoSectionView.A01.A00.setText(strA0k2);
        hubBrandingPromiseInfoSectionView.A02.A00.setText(strA0k3);
        Drawable drawableA01 = AbstractC125515vV.A01(context3.getDrawable(C01903.payment_fbp_mobile_intro_logo));
        String str = drawableA01 instanceof C2FW ? ((AnonymousClass486) drawableA01).A00.A02.A02 : null;
        if (!TextUtils.isEmpty(str) && URLUtil.isValidUrl(str)) {
            ((HubIntroBrandingView) c38967IdB).A02.A08(C0C4.A04(str), HubIntroBrandingView.A0A);
        }
        Drawable drawableA012 = AbstractC125515vV.A01(context3.getDrawable(C01892.payment_fbpay_messenger_intro_illu));
        String str2 = drawableA012 instanceof C2FW ? ((AnonymousClass486) drawableA012).A00.A02.A02 : null;
        if (!TextUtils.isEmpty(str2) && URLUtil.isValidUrl(str2)) {
            ((HubIntroBrandingView) c38967IdB).A03.A08(C0C4.A04(str2), HubIntroBrandingView.A0A);
        }
        return c38967IdB;
    }
}
