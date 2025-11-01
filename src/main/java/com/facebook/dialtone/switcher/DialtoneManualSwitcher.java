package com.facebook.dialtone.switcher;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.LightingColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.resources.p103ui.FbToggleButton;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.google.common.base.Preconditions;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass539;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1Vd;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C39293IlR;
import p000X.C41601rw;
import p000X.C41611rx;
import p000X.C41752Jmx;
import p000X.C45801zo;
import p000X.ECF;
import p000X.EnumC41571rt;
import p000X.InterfaceC90164Io;
import p000X.JJZ;
import p000X.JPW;
import p000X.K09;
import p000X.K0A;
import p000X.K4Z;
import p000X.SY2;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC42268K0z;

/* loaded from: classes8.dex */
public class DialtoneManualSwitcher extends CustomLinearLayout {
    public int A00;
    public int A01;
    public JPW A02;
    public GlyphView A03;
    public GlyphView A04;
    public GlyphView A05;
    public GlyphView A06;
    public GlyphView A07;
    public GlyphView A08;
    public EnumC41571rt A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public FbButton A0E;
    public FbTextView A0F;
    public FbTextView A0G;
    public FbTextView A0H;
    public FbTextView A0I;
    public FbToggleButton A0J;
    public boolean A0K;
    public boolean A0L;
    public int A0M;
    public final View.OnClickListener A0N;
    public final C0M4 A0O;
    public final C0M4 A0P;
    public final C0M4 A0Q;
    public final C0M4 A0R;

    public DialtoneManualSwitcher(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.A0Q = AbstractC36436HSr.A0b();
        this.A0R = AbstractC36436HSr.A0Z();
        this.A0O = C271818c.A00(115091);
        this.A0P = AbstractC36436HSr.A0c();
        this.A0K = false;
        this.A0N = K09.A00(this, 14);
        A02();
    }

    public static float A00(DialtoneManualSwitcher dialtoneManualSwitcher) {
        int length = dialtoneManualSwitcher.A0I.getText().length() + dialtoneManualSwitcher.A0H.getText().length();
        int i = dialtoneManualSwitcher.A0M;
        Resources resources = dialtoneManualSwitcher.getResources();
        int i2 = C01882._name_removed__res_0x7f190031;
        if (length > i) {
            i2 = C01882._name_removed__res_0x7f190030;
        }
        return resources.getDimension(i2);
    }

    public static int A01(View view) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return view.getWidth();
    }

    private void A02() throws Resources.NotFoundException {
        this.A0D = AbstractC36436HSr.A0d();
        this.A0B = C271918d.A00(49251);
        Context context = getContext();
        this.A0C = ECF.A0U(context, 115188);
        this.A0A = C271918d.A00(115190);
        Resources resources = getResources();
        this.A0L = false;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(FbInjector.A00());
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A0M = C1Vd.A00(JJZ.A01, interfaceC90164IoA08, 20);
        this.A01 = C1Vd.A00(JJZ.A00, interfaceC90164IoA08, 15);
        A0E(C01932._name_removed__res_0x7f1e01a6);
        View viewRequireViewById = requireViewById(R.id._name_removed__res_0x7f0b06b3);
        viewRequireViewById.setClickable(true);
        viewRequireViewById.setFocusable(true);
        ViewGroup.LayoutParams layoutParams = viewRequireViewById.getLayoutParams();
        this.A0F = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b06b2);
        this.A0G = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b18cb);
        this.A0I = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b162a);
        this.A0H = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b0208);
        this.A0J = (FbToggleButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b162b);
        this.A0E = (FbButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b040e);
        this.A04 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b06de);
        this.A05 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0965);
        this.A03 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b044f);
        this.A07 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1791);
        this.A08 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b188f);
        this.A06 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0f8a);
        K09.A01(this.A0J, this, 15);
        this.A0E.setOnClickListener(this.A0N);
        K09.A01(this.A04, this, 16);
        this.A0I.setTextSize(0, A00(this));
        this.A0F.setVisibility(0);
        this.A0G.setVisibility(8);
        this.A0J.setBackgroundDrawable(context.getDrawable(C01903.dialtone_switch_button));
        this.A0J.setGravity(17);
        this.A0J.setTextSize(0, resources.getDimension(C01882._name_removed__res_0x7f190030));
        int dimensionPixelSize = resources.getDimensionPixelSize(2132344837);
        this.A0J.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
        this.A0E.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        this.A0E.setTextSize(0, resources.getDimension(C01882._name_removed__res_0x7f190030));
        layoutParams.height = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19005b);
        viewRequireViewById.setLayoutParams(layoutParams);
        this.A04.setVisibility(8);
        this.A05.setVisibility(8);
        this.A03.setVisibility(8);
        this.A07.setVisibility(8);
        this.A08.setVisibility(8);
        this.A06.setVisibility(8);
        A0A(this);
        String strA03 = AbstractC36435HSq.A12(this.A0Q).A03(fbUserSessionA0N, "toggle_flex_plus_banner_button", 2132034631);
        this.A0J.setTextOn(strA03);
        this.A0J.setTextOff(strA03);
        this.A0J.setTransformationMethod(null);
        this.A0E.setVisibility(8);
    }

    public static void A03(Typeface typeface, FbUserSession fbUserSession, DialtoneManualSwitcher dialtoneManualSwitcher, EnumC41571rt enumC41571rt) {
        Context context = dialtoneManualSwitcher.getContext();
        C41611rx c41611rx = C41601rw.A02;
        int iA03 = c41611rx.A03(context, enumC41571rt);
        C45801zo c45801zo = (C45801zo) dialtoneManualSwitcher.A0P.get();
        boolean zA08 = AbstractC36437HSs.A0d(dialtoneManualSwitcher).A08();
        int i = C01892.fb_ic_signal_tower_filled_16;
        if (zA08) {
            i = C01892.fb_ic_trending_arrow_filled_16;
        }
        Drawable drawableA01 = c45801zo.A01(i, iA03);
        if (drawableA01 != null) {
            int lineHeight = dialtoneManualSwitcher.A0I.getLineHeight();
            drawableA01.setBounds(0, 0, lineHeight, lineHeight);
            dialtoneManualSwitcher.A0E.setCompoundDrawablesWithIntrinsicBounds(drawableA01, (Drawable) null, (Drawable) null, (Drawable) null);
            String strA03 = AbstractC36437HSs.A0d(dialtoneManualSwitcher).A03(fbUserSession);
            dialtoneManualSwitcher.A0K = false;
            dialtoneManualSwitcher.A0E.setText(strA03);
            AbstractC36436HSr.A10(context, dialtoneManualSwitcher.A0E, enumC41571rt, c41611rx);
            dialtoneManualSwitcher.A0E.setCompoundDrawablePadding(dialtoneManualSwitcher.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
            dialtoneManualSwitcher.A0E.setTypeface(typeface);
            dialtoneManualSwitcher.A0E.setVisibility(0);
            dialtoneManualSwitcher.A09 = enumC41571rt;
            dialtoneManualSwitcher.A0E.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC42268K0z(dialtoneManualSwitcher, fbUserSession, 1));
        }
    }

    public static void A04(Typeface typeface, DialtoneManualSwitcher dialtoneManualSwitcher, EnumC41571rt enumC41571rt, CharSequence charSequence, float f, float f2) {
        dialtoneManualSwitcher.A0I.setText(charSequence);
        dialtoneManualSwitcher.A0I.setContentDescription(charSequence);
        AbstractC36436HSr.A10(dialtoneManualSwitcher.getContext(), dialtoneManualSwitcher.A0I, enumC41571rt, C41601rw.A02);
        dialtoneManualSwitcher.A0I.setAlpha(f2);
        dialtoneManualSwitcher.A0I.setTypeface(typeface);
        dialtoneManualSwitcher.A0I.setTextSize(0, f);
    }

    private void A05(View view, View view2, int i) {
        Resources resources = getResources();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19009a));
        ((ViewGroup.LayoutParams) layoutParams).height = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190020);
        if (view2 != null) {
            layoutParams.addRule(16, view2.getId());
            layoutParams.setMargins(0, 0, i, 0);
            layoutParams.setMarginEnd(i);
        } else {
            layoutParams.addRule(11);
            layoutParams.addRule(21);
        }
        layoutParams.addRule(15);
        view.setLayoutParams(layoutParams);
    }

    private void A06(Button button) {
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b06b3);
        if (viewFindViewById != null) {
            boolean zA00 = AnonymousClass539.A00(AbstractC36437HSs.A0d(this));
            int i = zA00 ? 6 : 14;
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            Resources resources = getResources();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19009a));
            layoutParams2.addRule(11);
            int i2 = C01882._name_removed__res_0x7f19005b;
            if (zA00) {
                i2 = C01882._name_removed__res_0x7f190043;
            }
            layoutParams.height = resources.getDimensionPixelSize(i2);
            viewFindViewById.setLayoutParams(layoutParams);
            int i3 = C01882._name_removed__res_0x7f190020;
            if (zA00) {
                i3 = C01882._name_removed__res_0x7f190015;
            }
            ((ViewGroup.LayoutParams) layoutParams2).height = resources.getDimensionPixelSize(i3);
            layoutParams2.addRule(21);
            layoutParams2.addRule(15);
            button.setLayoutParams(layoutParams2);
            GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
            gradientDrawableA0c.setCornerRadius(TypedValue.applyDimension(1, i, resources.getDisplayMetrics()));
            AbstractC36436HSr.A0x(getContext(), gradientDrawableA0c, EnumC41571rt.A1m, C41601rw.A02);
            button.setBackground(gradientDrawableA0c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A07(FbUserSession fbUserSession, DialtoneManualSwitcher dialtoneManualSwitcher) {
        Context context;
        Drawable drawableA01;
        FbTextView fbTextView;
        int i;
        EnumC41571rt enumC41571rt = EnumC41571rt.A1U;
        C0M4 c0m4 = dialtoneManualSwitcher.A0R;
        if (AbstractC93734aB.A0t(c0m4).A05("freemium_models_banner_tooltip")) {
            context = dialtoneManualSwitcher.getContext();
            drawableA01 = ((C45801zo) dialtoneManualSwitcher.A0P.get()).A01(C01892.fb_ic_question_circle_filled_24, AbstractC22353AkE.A03(context, enumC41571rt));
            fbTextView = dialtoneManualSwitcher.A0I;
            i = 11;
        } else {
            if ((!AbstractC93734aB.A0t(c0m4).A05("special_pricing_free_photo_banner") && !AbstractC93734aB.A0t(c0m4).A05("special_pricing_free_photo_video_banner")) || !C18N.A1X(C1CO.A08(), 36310632775746486L)) {
                K4Z k4z = (K4Z) dialtoneManualSwitcher.A0O.get();
                context = dialtoneManualSwitcher.getContext();
                drawableA01 = k4z.A04(context, SY2.AGN);
                dialtoneManualSwitcher.A0I.setOnClickListener(dialtoneManualSwitcher.A0N);
                if (drawableA01 == null) {
                    C41611rx c41611rx = C41601rw.A02;
                    drawableA01.setColorFilter(new LightingColorFilter(c41611rx.A03(context, enumC41571rt), c41611rx.A03(context, enumC41571rt)));
                    if (AbstractC93734aB.A0t(c0m4).A05("freemium_models_fup_banner")) {
                        drawableA01.setAlpha(204);
                    }
                    int lineHeight = dialtoneManualSwitcher.A0I.getLineHeight();
                    drawableA01.setBounds(0, 0, lineHeight, lineHeight);
                    SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(dialtoneManualSwitcher.A0I.getText());
                    spannableStringBuilderA0A.append((CharSequence) "  ");
                    spannableStringBuilderA0A.append((CharSequence) " ");
                    spannableStringBuilderA0A.setSpan(new ImageSpan(drawableA01, 2), spannableStringBuilderA0A.length() - 1, spannableStringBuilderA0A.length(), 33);
                    dialtoneManualSwitcher.A0I.setText(spannableStringBuilderA0A);
                    return;
                }
                return;
            }
            context = dialtoneManualSwitcher.getContext();
            drawableA01 = ((C45801zo) dialtoneManualSwitcher.A0P.get()).A01(C01892.fb_ic_question_circle_filled_24, C41601rw.A02.A01(context));
            fbTextView = dialtoneManualSwitcher.A0I;
            i = 12;
        }
        K0A.A02(fbTextView, fbUserSession, dialtoneManualSwitcher, i);
        dialtoneManualSwitcher.A0I.setClickable(true);
        if (drawableA01 == null) {
        }
    }

    public static void A08(FbUserSession fbUserSession, DialtoneManualSwitcher dialtoneManualSwitcher) throws Resources.NotFoundException {
        if (AnonymousClass539.A00(AbstractC36437HSs.A0d(dialtoneManualSwitcher)) && !AbstractC36437HSs.A0d(dialtoneManualSwitcher).A09()) {
            dialtoneManualSwitcher.A0E.setVisibility(8);
            dialtoneManualSwitcher.A0J.setVisibility(0);
            dialtoneManualSwitcher.A09(fbUserSession, EnumC41571rt.A0Z, true);
            dialtoneManualSwitcher.A06(dialtoneManualSwitcher.A0J);
            FbToggleButton fbToggleButton = dialtoneManualSwitcher.A0J;
            Resources resources = dialtoneManualSwitcher.getResources();
            int iA0A = AbstractC36436HSr.A0A(resources);
            fbToggleButton.setPadding(iA0A, 0, iA0A, 0);
            fbToggleButton.setTextSize(0, resources.getDimension(C01882._name_removed__res_0x7f19005e));
            return;
        }
        if (AnonymousClass539.A00(AbstractC36437HSs.A0d(dialtoneManualSwitcher))) {
            FbButton fbButton = dialtoneManualSwitcher.A0E;
            Resources resources2 = dialtoneManualSwitcher.getResources();
            int iA0A2 = AbstractC36436HSr.A0A(resources2);
            fbButton.setPadding(iA0A2, 0, iA0A2, 0);
            fbButton.setTextSize(0, resources2.getDimension(C01882._name_removed__res_0x7f19005e));
        }
        dialtoneManualSwitcher.A06(dialtoneManualSwitcher.A0E);
        dialtoneManualSwitcher.A0E.setOnClickListener(dialtoneManualSwitcher.A0N);
        A03(Typeface.DEFAULT_BOLD, fbUserSession, dialtoneManualSwitcher, EnumC41571rt.A1X);
        if (dialtoneManualSwitcher.A0L) {
            if (!AbstractC93734aB.A0t(AbstractC36437HSs.A0d(dialtoneManualSwitcher).A02).A05("banner_notifications")) {
                dialtoneManualSwitcher.A0L = false;
                dialtoneManualSwitcher.A06.setVisibility(8);
            }
            if (dialtoneManualSwitcher.A0L) {
                Resources resources3 = dialtoneManualSwitcher.getResources();
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(dialtoneManualSwitcher.A0E);
                marginLayoutParamsA0i.setMargins(0, AbstractC36436HSr.A07(resources3), AbstractC36436HSr.A09(resources3), 0);
                dialtoneManualSwitcher.A0E.setLayoutParams(marginLayoutParamsA0i);
                dialtoneManualSwitcher.A06.A00(AbstractC22353AkE.A03(dialtoneManualSwitcher.getContext(), EnumC41571rt.A0z));
                dialtoneManualSwitcher.A06.setVisibility(0);
                dialtoneManualSwitcher.A06.bringToFront();
            }
        }
    }

    private void A09(FbUserSession fbUserSession, EnumC41571rt enumC41571rt, boolean z) throws Resources.NotFoundException {
        String strA03 = AbstractC36435HSq.A12(this.A0Q).A03(fbUserSession, AbstractC93724aA.A00(992), 2132019083);
        this.A0J.setText(strA03);
        this.A0J.setTextOff(strA03);
        this.A0J.setTextOn(strA03);
        AbstractC36436HSr.A10(getContext(), this.A0J, enumC41571rt, C41601rw.A02);
        if (z) {
            this.A0J.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Resources resources = getResources();
        FbToggleButton fbToggleButton = this.A0J;
        int iA06 = AbstractC22358AkJ.A06(strA03);
        int i = this.A01;
        int i2 = C01882._name_removed__res_0x7f190030;
        if (iA06 > i) {
            i2 = C01882._name_removed__res_0x7f1900b9;
        }
        fbToggleButton.setTextSize(0, resources.getDimension(i2));
        int dimensionPixelSize = resources.getDimensionPixelSize(iA06 > this.A01 ? 2132344832 : 2132344837);
        this.A0J.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        this.A0J.setVisibility(0);
    }

    public static void A0A(DialtoneManualSwitcher dialtoneManualSwitcher) throws Resources.NotFoundException {
        Resources resources = dialtoneManualSwitcher.getResources();
        View view = null;
        int dimensionPixelSize = 0;
        if (dialtoneManualSwitcher.A04.getVisibility() == 0) {
            dialtoneManualSwitcher.A05(dialtoneManualSwitcher.A04, null, 0);
            view = dialtoneManualSwitcher.A04;
            dimensionPixelSize = AbstractC36436HSr.A0A(resources);
        }
        if (dialtoneManualSwitcher.A0J.getVisibility() == 0) {
            dialtoneManualSwitcher.A05(dialtoneManualSwitcher.A0J, view, dimensionPixelSize);
            view = dialtoneManualSwitcher.A0J;
            dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
        }
        if (dialtoneManualSwitcher.A0E.getVisibility() == 0) {
            dialtoneManualSwitcher.A05(dialtoneManualSwitcher.A0E, view, dimensionPixelSize);
        }
    }

    public static void A0B(DialtoneManualSwitcher dialtoneManualSwitcher) {
        FbToggleButton fbToggleButton = dialtoneManualSwitcher.A0J;
        Context context = dialtoneManualSwitcher.getContext();
        EnumC41571rt enumC41571rt = EnumC41571rt.A0Z;
        C41611rx c41611rx = C41601rw.A02;
        AbstractC36436HSr.A10(context, fbToggleButton, enumC41571rt, c41611rx);
        boolean zA0p = AbstractC36441HSw.A0p(context, dialtoneManualSwitcher, c41611rx);
        dialtoneManualSwitcher.setBackgroundColor(c41611rx.A03(context, EnumC41571rt.A0I));
        View viewFindViewById = dialtoneManualSwitcher.findViewById(R.id._name_removed__res_0x7f0b06b3);
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(25, zA0p ? 1 : 0, 25, zA0p ? 1 : 0);
        }
    }

    public static void A0C(DialtoneManualSwitcher dialtoneManualSwitcher, EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, String str, int i) throws Resources.NotFoundException {
        boolean z;
        EnumC41571rt enumC41571rt3;
        Typeface typeface;
        if (AbstractC36437HSs.A0d(dialtoneManualSwitcher).A05() || AbstractC36437HSs.A0d(dialtoneManualSwitcher).A07()) {
            z = true;
            enumC41571rt3 = EnumC41571rt.A04;
            typeface = Typeface.DEFAULT_BOLD;
        } else {
            z = false;
            enumC41571rt3 = enumC41571rt;
            typeface = Typeface.DEFAULT;
        }
        A04(typeface, dialtoneManualSwitcher, enumC41571rt3, str, A00(dialtoneManualSwitcher), 1.0f);
        Resources resources = dialtoneManualSwitcher.getResources();
        dialtoneManualSwitcher.A0H.setVisibility(8);
        A0A(dialtoneManualSwitcher);
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        AbstractC36440HSv.A0n(resources, gradientDrawableA0c, z ? 6.0f : 2.0f);
        Context context = dialtoneManualSwitcher.getContext();
        C41611rx c41611rx = C41601rw.A02;
        gradientDrawableA0c.setStroke(2, c41611rx.A03(context, enumC41571rt2));
        gradientDrawableA0c.setColor(z ? c41611rx.A03(context, EnumC41571rt.A1m) : context.getColor(i));
        dialtoneManualSwitcher.A0E.setBackground(gradientDrawableA0c);
        dialtoneManualSwitcher.A0J.setBackground(gradientDrawableA0c);
        dialtoneManualSwitcher.A04.A00(enumC41571rt.lightModeFallBackColorInt);
        dialtoneManualSwitcher.setBackgroundResource(i);
        if (z) {
            FbToggleButton fbToggleButton = dialtoneManualSwitcher.A0J;
            EnumC41571rt enumC41571rt4 = EnumC41571rt.A0Z;
            AbstractC36436HSr.A10(context, fbToggleButton, enumC41571rt4, c41611rx);
            boolean zA0p = AbstractC36441HSw.A0p(context, dialtoneManualSwitcher, c41611rx);
            dialtoneManualSwitcher.setBackgroundColor(c41611rx.A01(context));
            AbstractC36436HSr.A10(context, dialtoneManualSwitcher.A0E, enumC41571rt4, c41611rx);
            View viewFindViewById = dialtoneManualSwitcher.findViewById(R.id._name_removed__res_0x7f0b06b3);
            if (viewFindViewById != null) {
                viewFindViewById.setPadding(25, zA0p ? 1 : 0, 25, zA0p ? 1 : 0);
            }
        }
    }

    public static boolean A0D(DialtoneManualSwitcher dialtoneManualSwitcher) {
        if (AbstractC36437HSs.A0d(dialtoneManualSwitcher).A09()) {
            return true;
        }
        return AbstractC93734aB.A0t(dialtoneManualSwitcher.A0R).A05(C18M.A00(30));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0F(FbUserSession fbUserSession, C39293IlR c39293IlR, String str) throws Resources.NotFoundException {
        boolean z;
        C0M4 c0m4;
        GlyphView glyphView;
        c39293IlR.BiQ("start_redesigned_freemium_banner");
        this.A05.setVisibility(8);
        this.A03.setVisibility(8);
        this.A07.setVisibility(8);
        FbRelativeLayout fbRelativeLayout = (FbRelativeLayout) findViewById(R.id._name_removed__res_0x7f0b06b3);
        if (fbRelativeLayout == null) {
            c39293IlR.BiQ("banner_wrapper_is_null");
            return;
        }
        A04(Typeface.DEFAULT_BOLD, this, EnumC41571rt.A1X, str, getResources().getDimension(C01882._name_removed__res_0x7f19005e), 1.0f);
        Context context = getContext();
        EnumC41571rt enumC41571rt = EnumC41571rt.A0I;
        C41611rx c41611rx = C41601rw.A02;
        AbstractC165617oR.A11(fbRelativeLayout, c41611rx.A03(context, enumC41571rt));
        if (A0D(this)) {
            A08(fbUserSession, this);
        }
        C0M4 c0m42 = this.A0R;
        if (!AbstractC93734aB.A0t(c0m42).A05("zorp_paid_mode_banner")) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            EnumC41571rt enumC41571rt2 = EnumC41571rt.A1U;
            Drawable drawableA02 = ((K4Z) C272118f.A01(115091)).A02(context, SY2.ADC);
            if (drawableA02 != null) {
                drawableA02.setColorFilter(new LightingColorFilter(c41611rx.A03(context, enumC41571rt2), c41611rx.A03(context, enumC41571rt2)));
                int lineHeight = this.A0I.getLineHeight();
                drawableA02.setBounds(0, 0, lineHeight, lineHeight);
                SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(this.A0I.getText());
                if (C18N.A1X(interfaceC90164IoA08, 36310632782431196L)) {
                    this.A05.setVisibility(0);
                } else {
                    spannableStringBuilderA0A.insert(0, (CharSequence) "   ");
                    spannableStringBuilderA0A.setSpan(new ImageSpan(drawableA02, 2), 0, 1, 33);
                }
                this.A0I.setText(spannableStringBuilderA0A);
                K0A.A02(this.A05, fbUserSession, this, 10);
                this.A05.setClickable(true);
            }
            if (((C41752Jmx) this.A0A.get()).A03()) {
                int currentTextColor = this.A0I.getCurrentTextColor();
                if (C18N.A1X(C1CO.A09(this.A0A), 36310632783086564L)) {
                    K0A.A02(this.A03, fbUserSession, this, 16);
                    this.A03.A00(currentTextColor);
                    this.A03.setVisibility(0);
                    glyphView = this.A03;
                } else if (C18N.A1X(C1CO.A09(this.A0A), 36310632783021027L)) {
                    K0A.A02(this.A07, fbUserSession, this, 17);
                    this.A07.A00(currentTextColor);
                    this.A07.setVisibility(0);
                    glyphView = this.A07;
                }
                glyphView.setClickable(true);
            }
            K0A.A02(this.A0I, fbUserSession, this, 13);
        }
        AbstractC165617oR.A11(this.A0G, c41611rx.A03(context, EnumC41571rt.A2U));
        this.A0G.setVisibility(0);
        if (AbstractC36437HSs.A0d(this).A09() || !A0D(this)) {
            this.A0J.setVisibility(8);
        }
        this.A0H.setVisibility(8);
        this.A0F.setVisibility(4);
        this.A04.setVisibility(8);
        if (AbstractC93734aB.A0t(c0m42).A05("banner_touch_target_expansion") && ((c0m4 = this.A0D) == null || !AbstractC36438HSt.A1Z(c0m4))) {
            K09 k09A00 = K09.A00(this, 17);
            this.A0I.setOnClickListener(k09A00);
            fbRelativeLayout.setOnClickListener(k09A00);
        }
        ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) this.A0Q.get();
        C0M4 c0m43 = this.A0D;
        Preconditions.checkNotNull(c0m43);
        boolean zA1Z = AbstractC36438HSt.A1Z(c0m43);
        boolean zA1O = AnonymousClass001.A1O(getWindowVisibility());
        String string = this.A0I.getText().toString();
        boolean zA0D = A0D(this);
        boolean zA09 = AbstractC36437HSs.A0d(this).A09();
        if (this.A0J.getVisibility() != 0) {
            z = this.A0E.getVisibility() == 0;
        }
        boolean zA1O2 = AnonymousClass001.A1O(this.A0E.getVisibility());
        boolean zA1O3 = AnonymousClass001.A1O(this.A05.getVisibility());
        C18P.A1I(fbUserSession, zeroCmsUtil);
        C24750yX.A0G(string, 5);
        c39293IlR.A5J("banner_text", string);
        String strA04 = zeroCmsUtil.A04(fbUserSession, (zA1Z ? C0RG.A00 : C0RG.A01).intValue() != 0 ? "flex_banner_data_mode_title_short" : "zorp_banner_text", "");
        C24750yX.A0C(strA04);
        c39293IlR.A5J("expected_banner_text", strA04);
        c39293IlR.A03("is_eligible_buy_data", zA0D);
        c39293IlR.A03("is_eligible_mobile_center", zA09);
        c39293IlR.A03("is_buy_data_visible", z);
        c39293IlR.A03("is_mobile_center_icon_visible", zA1O2);
        c39293IlR.A03("is_gift_icon_visible", zA1O3);
        c39293IlR.A03("is_banner_visible", zA1O);
    }

    public void A0G(String str) throws Resources.NotFoundException {
        C0M4 c0m4 = this.A0R;
        boolean zA05 = AbstractC93734aB.A0t(c0m4).A05("freemium_models_fup_banner");
        Context context = getContext();
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(context);
        A04(Typeface.DEFAULT_BOLD, this, EnumC41571rt.A1X, str, getResources().getDimension(C01882._name_removed__res_0x7f19005e), zA05 ? 0.2f : 1.0f);
        setBackgroundColor(AbstractC22353AkE.A03(context, EnumC41571rt.A2W));
        if (AbstractC36437HSs.A0d(this).A09()) {
            A08(fbUserSessionA0N, this);
        }
        if (AbstractC93734aB.A0t(c0m4).A05("freemium_models_banner_tooltip")) {
            A07(fbUserSessionA0N, this);
        }
        this.A0J.setVisibility(8);
        this.A0H.setVisibility(8);
        this.A0F.setVisibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0H(String str, int i) throws Resources.NotFoundException {
        FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(this);
        boolean zA09 = AbstractC36437HSs.A0d(this).A09();
        AnonymousClass539 anonymousClass539 = (AnonymousClass539) this.A0B.get();
        if (zA09) {
            if (!anonymousClass539.A05()) {
                boolean z = AbstractC36437HSs.A0d(this).A07();
                this.A0E.setVisibility(0);
                this.A0J.setVisibility(8);
                A03(Typeface.DEFAULT, fbUserSessionA0I, this, z ? EnumC41571rt.A04 : EnumC41571rt.A07);
            }
        } else if (!anonymousClass539.A09()) {
            C0M4 c0m4 = this.A0R;
            if (AbstractC93734aB.A0t(c0m4).A05(C18M.A00(30)) && AbstractC93734aB.A0t(c0m4).A05(C18M.A00(976))) {
                this.A0E.setVisibility(8);
                this.A0J.setVisibility(0);
                A09(fbUserSessionA0I, EnumC41571rt.A07, false);
            } else {
                this.A0J.setVisibility(8);
            }
        }
        EnumC41571rt enumC41571rt = EnumC41571rt.A07;
        A0C(this, enumC41571rt, enumC41571rt, str, i);
        if (!AbstractC93734aB.A0t(AbstractC36437HSs.A0d(this).A02).A05("autoflex_banner") || !C18N.A1X(C1CO.A08(), 36310632782496733L)) {
            if (C18N.A1X(C1CO.A08(), 36310632775746486L)) {
                A07(fbUserSessionA0I, this);
            }
        } else {
            this.A08.A00(this.A0I.getCurrentTextColor());
            K0A.A02(this.A0I, fbUserSessionA0I, this, 14);
            K0A.A02(this.A08, fbUserSessionA0I, this, 15);
            this.A08.setClickable(true);
            this.A0I.setClickable(true);
            this.A08.setVisibility(0);
        }
    }

    public DialtoneManualSwitcher(Context context) throws Resources.NotFoundException {
        super(context);
        this.A0Q = AbstractC36436HSr.A0b();
        this.A0R = AbstractC36436HSr.A0Z();
        this.A0O = C271818c.A00(115091);
        this.A0P = AbstractC36436HSr.A0c();
        this.A0K = false;
        this.A0N = K09.A00(this, 14);
        A02();
    }

    public DialtoneManualSwitcher(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.A0Q = AbstractC36436HSr.A0b();
        this.A0R = AbstractC36436HSr.A0Z();
        this.A0O = C271818c.A00(115091);
        this.A0P = AbstractC36436HSr.A0c();
        this.A0K = false;
        this.A0N = K09.A00(this, 14);
        A02();
    }
}
