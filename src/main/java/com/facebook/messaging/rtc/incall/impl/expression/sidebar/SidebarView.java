package com.facebook.messaging.rtc.incall.impl.expression.sidebar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.FbImageView;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.A7l;
import p000X.A8B;
import p000X.ADY;
import p000X.AYM;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC209969yr;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass016;
import p000X.AnonymousClass701;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C187138rF;
import p000X.C18N;
import p000X.C18P;
import p000X.C191188zH;
import p000X.C1921693w;
import p000X.C1928898c;
import p000X.C197389Rl;
import p000X.C21064A0u;
import p000X.C24277BdC;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28061Ce;
import p000X.C2KC;
import p000X.C36896Hf6;
import p000X.C37071Hi4;
import p000X.C45761zk;
import p000X.C48c;
import p000X.C53F;
import p000X.C53G;
import p000X.C8r3;
import p000X.C92L;
import p000X.EnumC34131dQ;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC22319Ajg;
import p000X.TFE;
import p000X.TwC;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class SidebarView extends CustomLinearLayout implements InterfaceC22319Ajg {
    public View A00;
    public View A01;
    public C37071Hi4 A02;
    public SidebarButton A03;
    public SidebarButton A04;
    public SidebarButton A05;
    public SidebarButton A06;
    public SidebarButton A07;
    public SidebarButton A08;
    public FbProgressBar A09;
    public FbImageView A0A;
    public FbImageView A0B;
    public FbImageView A0C;
    public boolean A0D;
    public final Context A0E;
    public final FbUserSession A0F;
    public final CallerContext A0G;
    public final C0M4 A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C0K4 A0M;
    public final C0K4 A0N;
    public final C0K4 A0O;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SidebarView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    private final SidebarButton A00(Drawable drawable, Drawable drawable2, C197389Rl c197389Rl, Integer num, int i) {
        FbImageView fbImageView;
        int i2;
        View viewRequireViewById = requireViewById(i);
        C24750yX.A0C(viewRequireViewById);
        SidebarButton sidebarButton = (SidebarButton) viewRequireViewById;
        boolean zA01 = ((C92L) C273418w.A0D(this.A0J)).A01();
        C24750yX.A0J(num, c197389Rl);
        sidebarButton.A03 = drawable;
        sidebarButton.A01 = drawable2;
        sidebarButton.A09 = num;
        sidebarButton.A06 = c197389Rl;
        Integer num2 = C0RG.A01;
        if (num != num2) {
            if (zA01) {
                fbImageView = sidebarButton.A0D;
                i2 = C01903.dark_circle_background;
            }
            sidebarButton.setOnClickListener(new A7l(c197389Rl, num, 14));
            C2KC.A01(sidebarButton, num2);
            return sidebarButton;
        }
        fbImageView = sidebarButton.A0D;
        i2 = C01903.white_circle_background;
        fbImageView.setBackgroundResource(i2);
        sidebarButton.setOnClickListener(new A7l(c197389Rl, num, 14));
        C2KC.A01(sidebarButton, num2);
        return sidebarButton;
    }

    private final SidebarButton A01(EnumC34131dQ enumC34131dQ, C197389Rl c197389Rl, Integer num, int i) {
        C0M4 c0m4 = this.A0H;
        int iBOc = ((MigColorScheme) c0m4.get()).BOc();
        C0M4 c0m42 = this.A0L.A00;
        Drawable drawableA0A = ((C45761zk) c0m42.get()).A0A(enumC34131dQ, iBOc);
        C24750yX.A0F(drawableA0A);
        return A00(drawableA0A, new LayerDrawable(new Drawable[]{getContext().getDrawable(C01903.white_circle_background), ((C45761zk) c0m42.get()).A0A(enumC34131dQ, ((MigColorScheme) c0m4.get()).Abf())}), c197389Rl, num, i);
    }

    public static final void A02(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
            return;
        }
        marginLayoutParams.setMargins(i2, i, i2, i);
        view.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:179:0x037c, code lost:
    
        if (null == r3.A02) goto L159;
     */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011d  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        SidebarButton sidebarButton;
        SidebarButton sidebarButton2;
        Uri uri;
        FbImageView fbImageView;
        FbImageView fbImageView2;
        int i;
        FbImageView fbImageView3;
        ADY ady = (ADY) interfaceC21880Abz;
        C24750yX.A0G(ady, 0);
        setOrientation(ady.A0E ? 1 : 0);
        if (ady.A0N) {
            AbstractC209969yr.A01(this);
            C197389Rl c197389Rl = (C197389Rl) this.A0O.getValue();
            Set set = c197389Rl.A0h;
            if (!set.contains("sidebar")) {
                C191188zH c191188zH = (C191188zH) AbstractC165627oS.A0m(c197389Rl.A0T);
                if (!C191188zH.A04(c191188zH)) {
                    AbstractC165637oT.A0n().A04(c191188zH.A01, "ar_effects_entry_point_impression", "sidebar");
                }
                set.add("sidebar");
            }
        } else {
            AbstractC209969yr.A00(this);
        }
        setPaddingRelative(ady.A04, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
        setTranslationY(ady.A00);
        setGravity(ady.A03);
        FbImageView fbImageView4 = this.A0C;
        String str = "gradientBackground";
        if (fbImageView4 != null) {
            Drawable drawable = fbImageView4.getDrawable();
            C24750yX.A0K(drawable, AbstractC36434HSp.A00(1));
            ((GradientDrawable) drawable).setOrientation(ady.A0E ? GradientDrawable.Orientation.TOP_BOTTOM : GradientDrawable.Orientation.LEFT_RIGHT);
            boolean z = ady.A0N;
            FbImageView fbImageView5 = this.A0C;
            if (z) {
                if (fbImageView5 != null) {
                    AbstractC209969yr.A01(fbImageView5);
                    boolean z2 = ady.A08;
                    sidebarButton = this.A04;
                    if (sidebarButton == null) {
                        sidebarButton.A0G(z2);
                        SidebarButton sidebarButton3 = this.A06;
                        if (sidebarButton3 == null) {
                            str = "effectsButton";
                        } else {
                            sidebarButton3.A0G(z2);
                            SidebarButton sidebarButton4 = this.A07;
                            if (sidebarButton4 != null) {
                                sidebarButton4.A0G(z2);
                                SidebarButton sidebarButton5 = this.A08;
                                if (sidebarButton5 != null) {
                                    sidebarButton5.A0G(z2);
                                    SidebarButton sidebarButton6 = this.A04;
                                    String str2 = "avatarButton";
                                    if (sidebarButton6 != null) {
                                        boolean z3 = ady.A0G;
                                        sidebarButton6.A0I(z3);
                                        View view = this.A00;
                                        if (view != null) {
                                            view.setVisibility(AbstractC165627oS.A01(z3 ? 1 : 0));
                                            SidebarButton sidebarButton7 = this.A05;
                                            if (sidebarButton7 != null) {
                                                boolean z4 = ady.A0H;
                                                sidebarButton7.A0I(z4);
                                                View view2 = this.A01;
                                                if (view2 != null) {
                                                    view2.setVisibility(AbstractC165627oS.A01(z4 ? 1 : 0));
                                                    Integer num = ady.A07;
                                                    str = "sidebarProgressDrawable";
                                                    C37071Hi4 c37071Hi4 = this.A02;
                                                    if (num == null) {
                                                        if (c37071Hi4 != null) {
                                                            C187138rF c187138rF = new C187138rF(this, 34);
                                                            if (!c37071Hi4.A0A) {
                                                                c37071Hi4.A01 = 0;
                                                                c37071Hi4.A0A = true;
                                                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) c37071Hi4.A00);
                                                                valueAnimatorOfInt.setDuration(125L);
                                                                valueAnimatorOfInt.addUpdateListener(new C1921693w(c37071Hi4, 0));
                                                                valueAnimatorOfInt.addListener(new C36896Hf6(c187138rF, 5));
                                                                C0ID.A00(valueAnimatorOfInt);
                                                            }
                                                            sidebarButton2 = this.A06;
                                                            str = "effectsButton";
                                                            if (sidebarButton2 == null) {
                                                                sidebarButton2.A0I(ady.A0J);
                                                                SidebarButton sidebarButton8 = this.A03;
                                                                if (sidebarButton8 != null) {
                                                                    sidebarButton8.A0I(ady.A0F);
                                                                    SidebarButton sidebarButton9 = this.A07;
                                                                    if (sidebarButton9 != null) {
                                                                        sidebarButton9.A0I(ady.A0K);
                                                                        SidebarButton sidebarButton10 = this.A08;
                                                                        if (sidebarButton10 != null) {
                                                                            sidebarButton10.A0I(ady.A0O);
                                                                            int i2 = ady.A02;
                                                                            int i3 = ady.A01;
                                                                            SidebarButton sidebarButton11 = this.A04;
                                                                            if (sidebarButton11 != null) {
                                                                                A02(sidebarButton11, i2, i3);
                                                                                View view3 = this.A00;
                                                                                if (view3 != null) {
                                                                                    A02(view3, i2, i3);
                                                                                    View view4 = this.A01;
                                                                                    if (view4 != null) {
                                                                                        A02(view4, i2, i3);
                                                                                        SidebarButton sidebarButton12 = this.A06;
                                                                                        if (sidebarButton12 != null) {
                                                                                            A02(sidebarButton12, i2, i3);
                                                                                            SidebarButton sidebarButton13 = this.A03;
                                                                                            if (sidebarButton13 != null) {
                                                                                                A02(sidebarButton13, i2, i3);
                                                                                                SidebarButton sidebarButton14 = this.A07;
                                                                                                if (sidebarButton14 != null) {
                                                                                                    A02(sidebarButton14, i2, i3);
                                                                                                    SidebarButton sidebarButton15 = this.A08;
                                                                                                    if (sidebarButton15 != null) {
                                                                                                        A02(sidebarButton15, i2, i3);
                                                                                                        SidebarButton sidebarButton16 = this.A04;
                                                                                                        if (sidebarButton16 != null) {
                                                                                                            FbUserSession fbUserSession = this.A0F;
                                                                                                            boolean z5 = ady.A0I && ady.A0M;
                                                                                                            C24750yX.A0G(fbUserSession, 0);
                                                                                                            LithoView lithoView = sidebarButton16.A05;
                                                                                                            if (z5) {
                                                                                                                if (lithoView == null) {
                                                                                                                    Context context = sidebarButton16.getContext();
                                                                                                                    MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66204);
                                                                                                                    String strA0t = C18N.A0t(context, 2132035167);
                                                                                                                    C24750yX.A0G(migColorSchemeA0Z, 2);
                                                                                                                    C24277BdC c24277BdC = new C24277BdC();
                                                                                                                    c24277BdC.A00 = fbUserSession;
                                                                                                                    c24277BdC.A01 = migColorSchemeA0Z;
                                                                                                                    c24277BdC.A02 = strA0t;
                                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                                    sidebarButton16.A05 = LithoView.A01(context, c24277BdC);
                                                                                                                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                                                                                                                    layoutParams.gravity = 16;
                                                                                                                    layoutParams.setMargins(sidebarButton16.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b), 0, 0, 0);
                                                                                                                    CustomLinearLayout customLinearLayout = sidebarButton16.A07;
                                                                                                                    if (customLinearLayout == null) {
                                                                                                                        str2 = "sidebarButtonLayout";
                                                                                                                    } else {
                                                                                                                        customLinearLayout.addView(sidebarButton16.A05, layoutParams);
                                                                                                                    }
                                                                                                                }
                                                                                                                LithoView lithoView2 = sidebarButton16.A05;
                                                                                                                if (lithoView2 != null) {
                                                                                                                    AbstractC209969yr.A01(lithoView2);
                                                                                                                }
                                                                                                            } else if (lithoView != null) {
                                                                                                                AbstractC209969yr.A00(lithoView);
                                                                                                            }
                                                                                                            SidebarButton sidebarButton17 = this.A04;
                                                                                                            if (sidebarButton17 != null) {
                                                                                                                Context context2 = this.A0E;
                                                                                                                AbstractC165607oQ.A1E(context2, sidebarButton17, ady.A09 ? 2132035153 : 2132035154);
                                                                                                                SidebarButton sidebarButton18 = this.A05;
                                                                                                                if (sidebarButton18 != null) {
                                                                                                                    AbstractC165607oQ.A1E(context2, sidebarButton18, ady.A06 != null ? 2132035149 : 2132035150);
                                                                                                                    SidebarButton sidebarButton19 = this.A06;
                                                                                                                    if (sidebarButton19 != null) {
                                                                                                                        AbstractC165607oQ.A1E(context2, sidebarButton19, ady.A0B ? 2132035158 : 2132035159);
                                                                                                                        SidebarButton sidebarButton20 = this.A03;
                                                                                                                        if (sidebarButton20 != null) {
                                                                                                                            AbstractC165607oQ.A1E(context2, sidebarButton20, ady.A0A ? 2132035142 : 2132035143);
                                                                                                                            SidebarButton sidebarButton21 = this.A07;
                                                                                                                            if (sidebarButton21 != null) {
                                                                                                                                AbstractC165607oQ.A1E(context2, sidebarButton21, ady.A0C ? 2132035163 : 2132035164);
                                                                                                                                SidebarButton sidebarButton22 = this.A08;
                                                                                                                                if (sidebarButton22 != null) {
                                                                                                                                    AbstractC165607oQ.A1E(context2, sidebarButton22, ady.A0D ? 2132035170 : 2132035171);
                                                                                                                                    SidebarButton sidebarButton23 = this.A04;
                                                                                                                                    if (sidebarButton23 != null) {
                                                                                                                                        sidebarButton23.A0F(ady.A0I);
                                                                                                                                        SidebarButton sidebarButton24 = this.A05;
                                                                                                                                        if (sidebarButton24 == null) {
                                                                                                                                            str = "avatarThumbnailButton";
                                                                                                                                        } else {
                                                                                                                                            boolean z6 = ady.A0L;
                                                                                                                                            sidebarButton24.A0F(z6);
                                                                                                                                            SidebarButton sidebarButton25 = this.A06;
                                                                                                                                            if (sidebarButton25 != null) {
                                                                                                                                                int i4 = ady.A09 ? 2132035161 : 2132035160;
                                                                                                                                                if (sidebarButton25.A00 != i4) {
                                                                                                                                                    sidebarButton25.A00 = i4;
                                                                                                                                                    sidebarButton25.A0C.setText(i4);
                                                                                                                                                }
                                                                                                                                                SidebarButton sidebarButton26 = this.A06;
                                                                                                                                                if (sidebarButton26 != null) {
                                                                                                                                                    sidebarButton26.A0F(z6);
                                                                                                                                                    SidebarButton sidebarButton27 = this.A03;
                                                                                                                                                    if (sidebarButton27 == null) {
                                                                                                                                                        str = "avatarBackgroundsButton";
                                                                                                                                                    } else {
                                                                                                                                                        sidebarButton27.A0F(z6);
                                                                                                                                                        SidebarButton sidebarButton28 = this.A07;
                                                                                                                                                        if (sidebarButton28 != null) {
                                                                                                                                                            sidebarButton28.A0F(z6);
                                                                                                                                                            SidebarButton sidebarButton29 = this.A08;
                                                                                                                                                            if (sidebarButton29 != null) {
                                                                                                                                                                sidebarButton29.A0F(z6);
                                                                                                                                                                SidebarButton sidebarButton30 = this.A04;
                                                                                                                                                                Drawable drawable2 = null;
                                                                                                                                                                if (sidebarButton30 != null) {
                                                                                                                                                                    boolean z7 = ady.A09;
                                                                                                                                                                    sidebarButton30.A0H(z7);
                                                                                                                                                                    SidebarButton sidebarButton31 = this.A04;
                                                                                                                                                                    if (z7) {
                                                                                                                                                                        if (sidebarButton31 != null) {
                                                                                                                                                                            drawable2 = (Drawable) this.A0N.getValue();
                                                                                                                                                                            if (drawable2 != sidebarButton31.A02) {
                                                                                                                                                                                if (drawable2 != null) {
                                                                                                                                                                                    FbImageView fbImageView6 = sidebarButton31.A08;
                                                                                                                                                                                    if (fbImageView6 == null) {
                                                                                                                                                                                        ViewGroup viewGroup = (ViewGroup) sidebarButton31.findViewById(R.id._name_removed__res_0x7f0b149a);
                                                                                                                                                                                        LayoutInflater.from(sidebarButton31.getContext()).inflate(C01932._name_removed__res_0x7f1e0725, viewGroup);
                                                                                                                                                                                        fbImageView6 = (FbImageView) viewGroup.findViewById(R.id._name_removed__res_0x7f0b149c);
                                                                                                                                                                                        float dimensionPixelSize = sidebarButton31.getResources().getDimensionPixelSize(2132344832);
                                                                                                                                                                                        ViewGroup.LayoutParams layoutParams2 = fbImageView6.getLayoutParams();
                                                                                                                                                                                        C24750yX.A0K(layoutParams2, AbstractC36434HSp.A00(7));
                                                                                                                                                                                        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                                                                                                                                                                                        layoutParams3.addRule(12);
                                                                                                                                                                                        layoutParams3.addRule(21);
                                                                                                                                                                                        fbImageView6.setTranslationX(dimensionPixelSize);
                                                                                                                                                                                        fbImageView6.setTranslationY(dimensionPixelSize);
                                                                                                                                                                                    }
                                                                                                                                                                                    sidebarButton31.A08 = fbImageView6;
                                                                                                                                                                                    if (!C24750yX.areEqual(fbImageView6.getDrawable(), drawable2) && (fbImageView3 = sidebarButton31.A08) != null) {
                                                                                                                                                                                        fbImageView3.setImageDrawable(drawable2);
                                                                                                                                                                                    }
                                                                                                                                                                                    fbImageView2 = sidebarButton31.A08;
                                                                                                                                                                                    if (fbImageView2 != null) {
                                                                                                                                                                                        i = 0;
                                                                                                                                                                                        fbImageView2.setVisibility(i);
                                                                                                                                                                                    }
                                                                                                                                                                                    sidebarButton31.A02 = drawable2;
                                                                                                                                                                                } else {
                                                                                                                                                                                    fbImageView2 = sidebarButton31.A08;
                                                                                                                                                                                    if (fbImageView2 != null) {
                                                                                                                                                                                        i = 8;
                                                                                                                                                                                        fbImageView2.setVisibility(i);
                                                                                                                                                                                    }
                                                                                                                                                                                    sidebarButton31.A02 = drawable2;
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            SidebarButton sidebarButton32 = this.A06;
                                                                                                                                                                            if (sidebarButton32 != null) {
                                                                                                                                                                                sidebarButton32.A0H(ady.A0B);
                                                                                                                                                                                SidebarButton sidebarButton33 = this.A03;
                                                                                                                                                                                if (sidebarButton33 != null) {
                                                                                                                                                                                    sidebarButton33.A0H(ady.A0A);
                                                                                                                                                                                    SidebarButton sidebarButton34 = this.A07;
                                                                                                                                                                                    if (sidebarButton34 != null) {
                                                                                                                                                                                        sidebarButton34.A0H(ady.A0C);
                                                                                                                                                                                        SidebarButton sidebarButton35 = this.A08;
                                                                                                                                                                                        if (sidebarButton35 != null) {
                                                                                                                                                                                            sidebarButton35.A0H(ady.A0D);
                                                                                                                                                                                            SidebarButton sidebarButton36 = this.A05;
                                                                                                                                                                                            if (sidebarButton36 != null) {
                                                                                                                                                                                                Uri uri2 = ady.A06;
                                                                                                                                                                                                if (!C24750yX.areEqual(sidebarButton36.A04, uri2)) {
                                                                                                                                                                                                    AbstractC1286864n.A01(uri2, sidebarButton36.A0D, sidebarButton36.A0B, sidebarButton36.A0A);
                                                                                                                                                                                                    sidebarButton36.A04 = uri2;
                                                                                                                                                                                                }
                                                                                                                                                                                                Integer num2 = ady.A07;
                                                                                                                                                                                                if (num2 != null) {
                                                                                                                                                                                                    int iIntValue = num2.intValue();
                                                                                                                                                                                                    FbProgressBar fbProgressBar = this.A09;
                                                                                                                                                                                                    if (fbProgressBar == null) {
                                                                                                                                                                                                        str = "avatarThumbnailLoader";
                                                                                                                                                                                                    } else {
                                                                                                                                                                                                        fbProgressBar.setProgress(iIntValue);
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                C1928898c c1928898c = (C1928898c) AbstractC29061Hl.A06(fbUserSession, 66833);
                                                                                                                                                                                                C0M4 c0m4 = this.A0K.A00;
                                                                                                                                                                                                if (!c1928898c.A03(C18P.A0F(c0m4)) || this.A0D || (uri = ady.A05) == null || (fbImageView = this.A0A) == null) {
                                                                                                                                                                                                    return;
                                                                                                                                                                                                }
                                                                                                                                                                                                C53G c53gA0E = AbstractC165607oQ.A0E();
                                                                                                                                                                                                c53gA0E.A0J = true;
                                                                                                                                                                                                C53F c53f = new C53F(c53gA0E);
                                                                                                                                                                                                C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(this.A0I);
                                                                                                                                                                                                AbstractC93764aE.A13(fbUserSession, "avatar_in_call_upsell_impression", "avatar_in_call_upsell_promo");
                                                                                                                                                                                                C21064A0u.A00(fbUserSession, c21064A0u, "avatar_in_call_upsell_impression", "avatar_in_call_upsell_promo");
                                                                                                                                                                                                ((C197389Rl) this.A0O.getValue()).A0m = true;
                                                                                                                                                                                                C28061Ce c28061Ce = C1928898c.A07;
                                                                                                                                                                                                C1928898c.A02(c1928898c, c28061Ce, C1928898c.A00(c1928898c, c28061Ce) + 1);
                                                                                                                                                                                                long jA0F = C18P.A0F(c0m4);
                                                                                                                                                                                                C28061Ce c28061Ce2 = C1928898c.A0D;
                                                                                                                                                                                                String str3 = ((FbUserSessionImpl) c1928898c.A00).A00;
                                                                                                                                                                                                C48c c48cA0A = C273418w.A0A(c1928898c.A03);
                                                                                                                                                                                                c48cA0A.CkB(C28061Ce.A01.A03(c28061Ce2, str3), jA0F);
                                                                                                                                                                                                c48cA0A.commit();
                                                                                                                                                                                                this.A0D = true;
                                                                                                                                                                                                AbstractC1286864n.A01(uri, fbImageView, c53f, this.A0G);
                                                                                                                                                                                                TFE tfe = (TFE) this.A0M.getValue();
                                                                                                                                                                                                FbImageView fbImageView7 = this.A0B;
                                                                                                                                                                                                if (fbImageView7 == null) {
                                                                                                                                                                                                    str2 = "animatedAvatarCircleBackground";
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    SidebarButton sidebarButton37 = this.A04;
                                                                                                                                                                                                    if (sidebarButton37 != null) {
                                                                                                                                                                                                        TwC twC = new TwC(fbImageView, fbImageView7, sidebarButton37, tfe);
                                                                                                                                                                                                        tfe.A06 = twC;
                                                                                                                                                                                                        fbImageView.postDelayed(twC, 2000L);
                                                                                                                                                                                                        return;
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            } else {
                                                                                                                                                                                                str2 = "avatarThumbnailButton";
                                                                                                                                                                                            }
                                                                                                                                                                                        } else {
                                                                                                                                                                                            str2 = "touchUpButton";
                                                                                                                                                                                        }
                                                                                                                                                                                    } else {
                                                                                                                                                                                        str2 = "filtersButton";
                                                                                                                                                                                    }
                                                                                                                                                                                } else {
                                                                                                                                                                                    str2 = "avatarBackgroundsButton";
                                                                                                                                                                                }
                                                                                                                                                                            } else {
                                                                                                                                                                                str2 = "effectsButton";
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    } else if (sidebarButton31 != null) {
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                str = "touchUpButton";
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            str = "filtersButton";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        str = "avatarButton";
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                C24750yX.A0O("filtersButton");
                                                                                            }
                                                                                            C24750yX.A0O("avatarBackgroundsButton");
                                                                                        }
                                                                                    }
                                                                                    C24750yX.A0O("avatarThumbnailLayout");
                                                                                }
                                                                                C24750yX.A0O("avatarButtonLayout");
                                                                            }
                                                                            C24750yX.A0O(str2);
                                                                        }
                                                                        C24750yX.A0O("touchUpButton");
                                                                    } else {
                                                                        C24750yX.A0O("filtersButton");
                                                                    }
                                                                } else {
                                                                    C24750yX.A0O("avatarBackgroundsButton");
                                                                }
                                                            }
                                                        }
                                                    } else if (c37071Hi4 != null) {
                                                        c37071Hi4.A0A = false;
                                                        c37071Hi4.A01 = 0;
                                                        FbProgressBar fbProgressBar2 = this.A09;
                                                        if (fbProgressBar2 == null) {
                                                            str2 = "avatarThumbnailLoader";
                                                            C24750yX.A0O(str2);
                                                        } else {
                                                            fbProgressBar2.setVisibility(0);
                                                            sidebarButton2 = this.A06;
                                                            str = "effectsButton";
                                                            if (sidebarButton2 == null) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    C24750yX.A0O("avatarThumbnailLayout");
                                                }
                                            }
                                        } else {
                                            C24750yX.A0O("avatarButtonLayout");
                                        }
                                    } else {
                                        C24750yX.A0O(str2);
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
            } else {
                if (fbImageView5 != null) {
                    AbstractC209969yr.A00(fbImageView5);
                    boolean z22 = ady.A08;
                    sidebarButton = this.A04;
                    if (sidebarButton == null) {
                    }
                }
                C24750yX.A0O(str);
            }
        } else {
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(546806691);
        super.onAttachedToWindow();
        Object parent = getParent();
        C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.A0C = (FbImageView) AbstractC165617oR.A0B((View) parent, R.id._name_removed__res_0x7f0b1495);
        C8r3.A0Q(this, this.A0O);
        C0DX.A0C(1043539553, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-834591915);
        C8r3.A0R(this.A0O);
        if (this.A0D) {
            ((TFE) this.A0M.getValue()).A00();
        }
        super.onDetachedFromWindow();
        C0DX.A0C(-1898975723, iA06);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        String str;
        int iA06 = C0DX.A06(-1530584193);
        super.onFinishInflate();
        EnumC34131dQ enumC34131dQ = AnonymousClass701.A00().migIconName;
        Integer num = C0RG.A00;
        C0K4 c0k4 = this.A0O;
        this.A04 = A01(enumC34131dQ, (C197389Rl) c0k4.getValue(), num, R.id._name_removed__res_0x7f0b01c2);
        this.A05 = A00(null, null, (C197389Rl) c0k4.getValue(), C0RG.A01, R.id._name_removed__res_0x7f0b01d6);
        this.A00 = requireViewById(R.id._name_removed__res_0x7f0b01c3);
        this.A09 = (FbProgressBar) requireViewById(R.id._name_removed__res_0x7f0b01d8);
        Context context = this.A0E;
        int color = context.getColor(C01872._name_removed__res_0x7f180288);
        int color2 = context.getColor(C01872._name_removed__res_0x7f180287);
        int color3 = context.getColor(C01872._name_removed__res_0x7f180286);
        C37071Hi4 c37071Hi4 = new C37071Hi4();
        c37071Hi4.A00 = 9.0f;
        c37071Hi4.A02 = color;
        c37071Hi4.A03 = color2;
        c37071Hi4.A05 = new Paint(1);
        Paint paint = new Paint(1);
        c37071Hi4.A04 = paint;
        c37071Hi4.A06 = new Path();
        c37071Hi4.A07 = new Path();
        c37071Hi4.A09 = true;
        c37071Hi4.A08 = true;
        paint.setColor(color3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c37071Hi4;
        FbProgressBar fbProgressBar = this.A09;
        if (fbProgressBar != null) {
            fbProgressBar.setProgressDrawable(c37071Hi4);
            this.A01 = requireViewById(R.id._name_removed__res_0x7f0b01d7);
            this.A06 = A01(EnumC34131dQ.A3A, (C197389Rl) c0k4.getValue(), C0RG.A0C, R.id._name_removed__res_0x7f0b0773);
            this.A03 = A01(EnumC34131dQ.A5k, (C197389Rl) c0k4.getValue(), C0RG.A0N, R.id._name_removed__res_0x7f0b01c1);
            this.A07 = A01(EnumC34131dQ.A1N, (C197389Rl) c0k4.getValue(), C0RG.A0Y, R.id._name_removed__res_0x7f0b0886);
            this.A08 = A01(EnumC34131dQ.A4r, (C197389Rl) c0k4.getValue(), C0RG.A0j, R.id._name_removed__res_0x7f0b1777);
            if (((C1928898c) AbstractC29061Hl.A06(this.A0F, 66833)).A03(C273418w.A00(this.A0K))) {
                this.A0A = (FbImageView) requireViewById(R.id._name_removed__res_0x7f0b010a);
                FbImageView fbImageView = (FbImageView) requireViewById(R.id._name_removed__res_0x7f0b010b);
                this.A0B = fbImageView;
                str = "animatedAvatarCircleBackground";
                if (fbImageView != null) {
                    fbImageView.setBackgroundResource(C01903.white_circle_background);
                    FbImageView fbImageView2 = this.A0A;
                    if (fbImageView2 != null) {
                        fbImageView2.setBackgroundResource(C01903.transparent_circle_background);
                    }
                    FbImageView fbImageView3 = this.A0A;
                    if (fbImageView3 != null) {
                        fbImageView3.setClipToOutline(true);
                    }
                    FbImageView fbImageView4 = this.A0A;
                    if (fbImageView4 != null) {
                        fbImageView4.setVisibility(4);
                    }
                    FbImageView fbImageView5 = this.A0B;
                    if (fbImageView5 != null) {
                        fbImageView5.setVisibility(4);
                        FbImageView fbImageView6 = this.A0A;
                        if (fbImageView6 != null) {
                            A8B.A01(fbImageView6, this, 48);
                        }
                    }
                }
            }
            C0DX.A0C(-1637831489, iA06);
            return;
        }
        str = "avatarThumbnailLoader";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SidebarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0E = context;
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "SidebarView");
        this.A0F = fbUserSessionA01;
        this.A0O = C187138rF.A01(this, 33);
        this.A0L = AbstractC165607oQ.A0M();
        this.A0H = C273318u.A01(context, 66203);
        this.A0G = CallerContext.A0B("SidebarView");
        this.A0M = AnonymousClass016.A01(AYM.A00);
        this.A0I = C273318u.A01(context, 66769);
        this.A0J = AbstractC29061Hl.A02(fbUserSessionA01, 66858);
        this.A0N = C187138rF.A01(this, 32);
        this.A0K = AbstractC93734aB.A0d();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SidebarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ SidebarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
