package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.Lzs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46422Lzs extends LT0 implements CallerContextable {
    public static final CallerContext A0C = CallerContext.A08(C46422Lzs.class, "messenger");
    public static final String __redex_internal_original_name = "NeueStyleQuickPromotionInterstitialFragment";
    public Button A00;
    public TextView A01;
    public TextView A02;
    public TextView A03;
    public FbUserSession A04;
    public C02S A05;
    public InterfaceC44586Kz6 A06;
    public FbDraweeView A07;
    public final C273418w A09 = AbstractC22354AkF.A09();
    public final NjJ A0B = (NjJ) C272118f.A01(131908);
    public final C34911ev A0A = (C34911ev) C272118f.A01(67673);
    public final C273418w A08 = C273518x.A00(16469);

    @Override // p000X.LT0, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A04 = C18P.A0L(this);
        this.A05 = (C02S) C272118f.A01(131140);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        QuickPromotionDefinition quickPromotionDefinition;
        String strA00;
        String str;
        String str2;
        Resources resources;
        int i;
        int iA02 = C0DX.A02(78797428);
        super.onActivityCreated(bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        try {
            quickPromotionDefinition = super.A03;
            C24750yX.A0F(quickPromotionDefinition);
            String strA002 = quickPromotionDefinition.title;
            String strA003 = quickPromotionDefinition.content;
            QuickPromotionDefinition.Action action = quickPromotionDefinition.primaryAction;
            String strA004 = "";
            strA00 = action != null ? action.title : "";
            QuickPromotionDefinition.Action action2 = quickPromotionDefinition.secondaryAction;
            str = action2 != null ? action2.title : "";
            Bundle extras = fragmentActivityRequireActivity.getIntent().getExtras();
            if (extras != null) {
                Object obj = extras.get("qp_trigger");
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.interstitial.triggers.InterstitialTrigger");
                InterstitialTriggerContext interstitialTriggerContext = ((InterstitialTrigger) obj).A01;
                C24750yX.A0F(interstitialTriggerContext);
                strA002 = (strA002 == null || strA002.length() == 0) ? strA004 : AbstractC157667aQ.A00(interstitialTriggerContext, strA002);
                strA003 = (strA003 == null || strA003.length() == 0) ? strA004 : AbstractC157667aQ.A00(interstitialTriggerContext, strA003);
                strA00 = (strA00 == null || strA00.length() == 0) ? strA004 : AbstractC157667aQ.A00(interstitialTriggerContext, strA00);
                if (str != null && str.length() != 0) {
                    strA004 = AbstractC157667aQ.A00(interstitialTriggerContext, str);
                }
                str = strA004;
            }
            TextView textView = this.A03;
            C24750yX.A0F(textView);
            textView.setText(strA002);
            if (strA003 == null || strA003.length() == 0) {
                TextView textView2 = this.A01;
                C24750yX.A0F(textView2);
                textView2.setVisibility(8);
            } else {
                TextView textView3 = this.A01;
                C24750yX.A0F(textView3);
                textView3.setText(strA003);
            }
        } catch (IllegalArgumentException e) {
            C18960nH.A0J(__redex_internal_original_name, "Exception when parsing client side params", e);
            fragmentActivityRequireActivity.finish();
        }
        if (this.A06 == null) {
            C0DX.A08(2127209245, iA02);
            return;
        }
        NjJ njJ = this.A0B;
        if (this.A04 == null) {
            str2 = "fbUserSession";
        } else {
            FbDraweeView fbDraweeView = this.A07;
            C24750yX.A0F(fbDraweeView);
            QuickPromotionDefinition.Creative creativeA05 = quickPromotionDefinition.A05();
            CallerContext callerContext = A0C;
            InterfaceC44586Kz6 interfaceC44586Kz6 = this.A06;
            C24750yX.A0K(interfaceC44586Kz6, "null cannot be cast to non-null type com.facebook.drawee.controller.ControllerListener<com.facebook.imagepipeline.image.ImageInfo>");
            boolean z = true;
            AbstractC165637oT.A11(1, fbDraweeView, creativeA05, interfaceC44586Kz6);
            Integer num = C0RG.A00;
            C2CD c2cdA00 = NjJ.A00(creativeA05, num);
            if (c2cdA00 != null) {
                fbDraweeView.A09(callerContext, interfaceC44586Kz6, c2cdA00);
            } else {
                z = false;
            }
            if (z) {
                QuickPromotionDefinition.Creative creativeA052 = quickPromotionDefinition.A05();
                FbDraweeView fbDraweeView2 = this.A07;
                C24750yX.A0F(fbDraweeView2);
                N6L.A01(fbDraweeView2, creativeA052);
                if (QuickPromotionDefinition.TemplateType.A0d == quickPromotionDefinition.A05().template) {
                    FbDraweeView fbDraweeView3 = this.A07;
                    C24750yX.A0F(fbDraweeView3);
                    fbDraweeView3.A0B(InterfaceC84623wX.A01);
                } else {
                    FbDraweeView fbDraweeView4 = this.A07;
                    C24750yX.A0F(fbDraweeView4);
                    fbDraweeView4.A0B(InterfaceC84623wX.A02);
                }
                QuickPromotionDefinition.ImageParameters imageParametersA00 = N6L.A00(quickPromotionDefinition.A05(), num);
                C24750yX.A0F(imageParametersA00);
                int iA01 = njJ.A01(quickPromotionDefinition.A05(), imageParametersA00);
                QuickPromotionDefinition.Creative creativeA053 = quickPromotionDefinition.A05();
                C24750yX.A0I(imageParametersA00, creativeA053);
                int iMin = imageParametersA00.height;
                float f = Resources.getSystem().getDisplayMetrics().density;
                float f2 = imageParametersA00.scale;
                if (f2 > 0.0f && f < f2) {
                    iMin = (int) ((imageParametersA00.height * (f / f2)) + 0.5d);
                }
                QuickPromotionDefinition.TemplateType templateType = creativeA053.template;
                if (templateType != null && templateType != QuickPromotionDefinition.TemplateType.A0w) {
                    switch (templateType.ordinal()) {
                        case 3:
                        case 4:
                        case 5:
                            resources = njJ.A00.getResources();
                            i = C01882._name_removed__res_0x7f1900b7;
                            break;
                        case 6:
                        case 7:
                        case 8:
                        case 13:
                            resources = njJ.A00.getResources();
                            i = 2132344937;
                            break;
                    }
                    int dimensionPixelSize = resources.getDimensionPixelSize(i);
                    if (dimensionPixelSize != -1) {
                        iMin = Math.min(iMin, dimensionPixelSize);
                    }
                }
                FbDraweeView fbDraweeView5 = this.A07;
                C24750yX.A0F(fbDraweeView5);
                ViewGroup.LayoutParams layoutParams = fbDraweeView5.getLayoutParams();
                layoutParams.width = iA01;
                layoutParams.height = iMin;
                FbDraweeView fbDraweeView6 = this.A07;
                C24750yX.A0F(fbDraweeView6);
                fbDraweeView6.setLayoutParams(layoutParams);
                TextView textView4 = this.A03;
                C24750yX.A0F(textView4);
                textView4.setMaxLines(3);
                TextView textView5 = this.A01;
                C24750yX.A0F(textView5);
                textView5.setMaxLines(6);
                FbDraweeView fbDraweeView7 = this.A07;
                C24750yX.A0F(fbDraweeView7);
                fbDraweeView7.setVisibility(0);
            } else {
                TextView textView6 = this.A03;
                C24750yX.A0F(textView6);
                textView6.setMaxLines(6);
                TextView textView7 = this.A03;
                C24750yX.A0F(textView7);
                textView7.setMaxLines(12);
                FbDraweeView fbDraweeView8 = this.A07;
                C24750yX.A0F(fbDraweeView8);
                fbDraweeView8.setVisibility(8);
            }
            if (strA00 != null && strA00.length() != 0) {
                String strA0u = AbstractC44810L6p.A0u(((C1D3) C273418w.A0D(this.A08)).A04(), strA00);
                TextView textView8 = this.A02;
                C24750yX.A0F(textView8);
                textView8.setText(strA0u);
                TextView textView9 = this.A02;
                C24750yX.A0F(textView9);
                ViewOnClickListenerC48818NbV.A01(textView9, this, 98);
            }
            str2 = "secondaryButton";
            if (str == null || str.length() == 0) {
                Button button = this.A00;
                if (button != null) {
                    button.setVisibility(8);
                    C0DX.A08(295286239, iA02);
                    return;
                }
            } else {
                Button button2 = this.A00;
                if (button2 != null) {
                    button2.setText(str);
                    Button button3 = this.A00;
                    if (button3 != null) {
                        ViewOnClickListenerC48818NbV.A01(button3, this, 99);
                        C0DX.A08(295286239, iA02);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2004142120);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), C01942._name_removed__res_0x7f1f04e4)).inflate(C01932._name_removed__res_0x7f1e0689, viewGroup, false);
        this.A02 = ECG.A08(viewInflate, R.id._name_removed__res_0x7f0b1201);
        this.A00 = (Button) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b13ec);
        this.A03 = ECG.A08(viewInflate, R.id._name_removed__res_0x7f0b1707);
        this.A01 = ECG.A08(viewInflate, R.id._name_removed__res_0x7f0b0588);
        this.A07 = (FbDraweeView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0a1d);
        this.A06 = new Hz9(2);
        C34911ev c34911ev = this.A0A;
        C24750yX.A0F(viewInflate);
        c34911ev.A01(viewInflate, this, "quick_promotion_interstitial");
        C24750yX.A0F(this.A05);
        C0DX.A08(1231974593, iA02);
        return viewInflate;
    }
}
