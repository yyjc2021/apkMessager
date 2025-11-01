package com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.xapp.messaging.generativeai.suggestions.model.GeneratedThemeSuggestion;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC08010Dg;
import p000X.AbstractC08260Ek;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC16950jO;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22364AkP;
import p000X.AbstractC29281Ij;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC43401vU;
import p000X.AbstractC48312Ay;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass277;
import p000X.B6H;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1071551n;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C1287464t;
import p000X.C131156Fa;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C1OB;
import p000X.C22395Akv;
import p000X.C22409Al9;
import p000X.C22997Av8;
import p000X.C23061AwO;
import p000X.C23534BBz;
import p000X.C24351BeO;
import p000X.C24449Bfy;
import p000X.C24750Bkp;
import p000X.C24750yX;
import p000X.C25073Bq2;
import p000X.C25824CEs;
import p000X.C26819Ck4;
import p000X.C26821Ck6;
import p000X.C26822Ck7;
import p000X.C27277Crq;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28446Dar;
import p000X.C28510Dc0;
import p000X.C29V;
import p000X.C2AA;
import p000X.C2AH;
import p000X.C2H9;
import p000X.C2HE;
import p000X.C2I4;
import p000X.C2J0;
import p000X.C2O6;
import p000X.C33291be;
import p000X.C33331bj;
import p000X.C34781ei;
import p000X.C41681s6;
import p000X.C43411vV;
import p000X.C45761zk;
import p000X.C45I;
import p000X.C49302Fg;
import p000X.C49312Fh;
import p000X.C4D0;
import p000X.C4K3;
import p000X.C50202Iy;
import p000X.C5NW;
import p000X.C64X;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C865641e;
import p000X.C93784aG;
import p000X.C9OK;
import p000X.CXI;
import p000X.D4N;
import p000X.DDF;
import p000X.DEV;
import p000X.DEi;
import p000X.DFG;
import p000X.DW7;
import p000X.EnumC125495vT;
import p000X.EnumC34131dQ;
import p000X.GDQ;
import p000X.HU6;
import p000X.InterfaceC78153k7;
import p000X.InterfaceC880948m;
import p000X.RunnableC28593DdL;
import p000X.RunnableC28594DdM;
import p000X.RunnableC28715Dfc;
import p000X.RunnableC28716Dfd;
import p000X.RunnableC28717Dfe;
import p000X.ViewOnClickListenerC27923DEw;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC27931DFe;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class GeneratedThemeCreationFragment extends AbstractC48312Ay {
    public int A00;
    public RuntimeShader A01;
    public EditText A02;
    public FbUserSession A03;
    public C45I A04;
    public LithoView A05;
    public LithoView A06;
    public LithoView A07;
    public InterfaceC78153k7 A08;
    public InterfaceC78153k7 A09;
    public C26819Ck4 A0A;
    public B6H A0B;
    public ThreadKey A0C;
    public FbImageButton A0D;
    public FbImageButton A0E;
    public FbLinearLayout A0F;
    public FbLinearLayout A0G;
    public FbLinearLayout A0H;
    public C113475Ty A0I;
    public AnimatedHintsTextLayout A0J;
    public CXI A0K;
    public ThreadThemeInfo A0L;
    public ListenableFuture A0M;
    public Boolean A0N;
    public Boolean A0O;
    public Float A0P;
    public Integer A0Q;
    public String A0R;
    public String A0S;
    public C4D0 A0T;
    public InterfaceC880948m A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public int A0Y;
    public EnumC34131dQ A0Z;
    public C1GB A0a;
    public GDQ A0b;
    public FbLinearLayout A0c;
    public HU6 A0d;
    public String A0e;
    public ScheduledFuture A0f;
    public final C273418w A0g;
    public final C273418w A0h;
    public final C273418w A0i;
    public final C273418w A0j;
    public final C273418w A0k;
    public final C273418w A0l;
    public final C273418w A0m;
    public final C273418w A0n;
    public final C273418w A0o;
    public final C273418w A0p;
    public final C1287464t A0q;
    public final List A0r;
    public final C273418w A0s;
    public final C93784aG A0t;

    public GeneratedThemeCreationFragment() {
        Boolean boolA0g = C18N.A0g();
        this.A0O = boolA0g;
        this.A0N = boolA0g;
        this.A0o = C273318u.A00(49282);
        this.A0Q = C0RG.A00;
        this.A0n = AbstractC165607oQ.A0M();
        this.A0q = new C1287464t();
        this.A0r = AnonymousClass001.A0t();
        this.A0h = C273318u.A00(69344);
        this.A0g = AbstractC22354AkF.A0G();
        this.A0i = AbstractC22354AkF.A0V(this);
        this.A0t = AbstractC22358AkJ.A0l();
        this.A0p = C273518x.A00(16426);
        this.A0j = C273318u.A02(this, 82920);
        this.A0s = C273518x.A00(66149);
        this.A0m = C273518x.A00(16469);
        this.A00 = AbstractC08010Dg.A01.A05(4);
        this.A0l = C273318u.A00(82604);
        this.A0k = C273518x.A00(82594);
    }

    @NeverInline
    public static final C131156Fa A06(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        return (C131156Fa) C273418w.A0D(generatedThemeCreationFragment.A0s);
    }

    public static final String A08(GeneratedThemeCreationFragment generatedThemeCreationFragment, String str) {
        if (str.length() == 0 || AbstractC18130li.A0Q(str)) {
            return str;
        }
        CharSequence charSequenceA03 = AbstractC29281Ij.A03(str, true);
        C24750yX.A0F(charSequenceA03);
        String upperCase = AbstractC22356AkH.A0u(charSequenceA03, 0, 1).toUpperCase(AbstractC165637oT.A0y(generatedThemeCreationFragment.A0m.A00));
        C24750yX.A0C(upperCase);
        return AbstractC10760Rg.A0Z(upperCase, AbstractC22356AkH.A0u(charSequenceA03, 1, charSequenceA03.length()));
    }

    public static final List A09(GeneratedThemeCreationFragment generatedThemeCreationFragment) throws Resources.NotFoundException {
        String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(generatedThemeCreationFragment), 2132018238);
        Drawable drawable = generatedThemeCreationFragment.requireContext().getDrawable(C01925.f3748x84f86b8d);
        if (drawable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        GeneratedThemeSuggestion generatedThemeSuggestion = new GeneratedThemeSuggestion(strA0k, "", drawable);
        String strA0k2 = AbstractC93744aC.A0k(AbstractC93744aC.A05(generatedThemeCreationFragment), 2132018239);
        Drawable drawable2 = generatedThemeCreationFragment.requireContext().getDrawable(C01925.ai_chat_theme_test_images_ai_theme_beautiful_tropical_beach);
        if (drawable2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        GeneratedThemeSuggestion generatedThemeSuggestion2 = new GeneratedThemeSuggestion(strA0k2, "", drawable2);
        String strA0k3 = AbstractC93744aC.A0k(AbstractC93744aC.A05(generatedThemeCreationFragment), 2132018240);
        Drawable drawable3 = generatedThemeCreationFragment.requireContext().getDrawable(C01925.ai_chat_theme_test_images_ai_theme_confetti_and_birthday_cake);
        if (drawable3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        GeneratedThemeSuggestion generatedThemeSuggestion3 = new GeneratedThemeSuggestion(strA0k3, "", drawable3);
        String strA0k4 = AbstractC93744aC.A0k(AbstractC93744aC.A05(generatedThemeCreationFragment), 2132018241);
        Drawable drawable4 = generatedThemeCreationFragment.requireContext().getDrawable(C01925.f3749xe91066c4);
        if (drawable4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        GeneratedThemeSuggestion generatedThemeSuggestion4 = new GeneratedThemeSuggestion(strA0k4, "", drawable4);
        String strA0k5 = AbstractC93744aC.A0k(AbstractC93744aC.A05(generatedThemeCreationFragment), 2132018242);
        Drawable drawable5 = generatedThemeCreationFragment.requireContext().getDrawable(C01925.ai_chat_theme_test_images_ai_theme_fluffy_cat_samurai);
        if (drawable5 != null) {
            return AbstractC16950jO.A1N(AbstractC16250gj.A1E(generatedThemeSuggestion, generatedThemeSuggestion2, generatedThemeSuggestion3, generatedThemeSuggestion4, new GeneratedThemeSuggestion(strA0k5, "", drawable5)));
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    private final void A0A() {
        B6H b6h = this.A0B;
        if (b6h != null) {
            b6h.dispose();
        }
        C27277Crq c27277Crq = (C27277Crq) C273418w.A0D(this.A0j);
        if (this.A03 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ((C4K3) C273418w.A0D(c27277Crq.A03)).AEE();
        ScheduledFuture scheduledFuture = this.A0f;
        if (scheduledFuture != null && !scheduledFuture.isCancelled() && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(true);
        }
        ListenableFuture listenableFuture = this.A0M;
        if (listenableFuture != null && !listenableFuture.isCancelled() && !listenableFuture.isDone()) {
            listenableFuture.cancel(true);
        }
        C45I c45i = this.A04;
        if (c45i != null) {
            c45i.dispose();
        }
    }

    private final void A0B() {
        FbLinearLayout fbLinearLayout = this.A0c;
        if (fbLinearLayout != null) {
            if (AbstractC22364AkP.A1F(this)) {
                AbstractC22354AkF.A16(fbLinearLayout.animate().setDuration(EnumC125495vT.A07.A00()).alpha(0.0f), new RunnableC28715Dfc(this, fbLinearLayout));
                return;
            }
            fbLinearLayout.setVisibility(8);
            InterfaceC78153k7 interfaceC78153k7 = this.A08;
            if (interfaceC78153k7 != null) {
                interfaceC78153k7.Bki(C0RG.A01);
            }
        }
    }

    private final void A0C() {
        EditText editText = this.A02;
        if (editText != null) {
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            AbstractC22359AkK.A1A(editText, (InputMethodManager) systemService);
        }
    }

    public static final void A0D(View view, GeneratedThemeCreationFragment generatedThemeCreationFragment, List list) {
        generatedThemeCreationFragment.A0c = (FbLinearLayout) view.requireViewById(R.id._name_removed__res_0x7f0b094b);
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(generatedThemeCreationFragment);
        generatedThemeCreationFragment.A08 = new C1071551n(generatedThemeCreationFragment);
        C33331bj c33331bj = C5NW.A01;
        C5NW c5nwA0j = AbstractC22355AkG.A0j(AbstractC165627oS.A0o(generatedThemeCreationFragment.A0i));
        C28446Dar c28446Dar = new C28446Dar(generatedThemeCreationFragment);
        boolean zA1X = C18N.A1X(AbstractC22355AkG.A0Y(generatedThemeCreationFragment), 36323045229612852L);
        C1287464t c1287464t = generatedThemeCreationFragment.A0q;
        int i = generatedThemeCreationFragment.A0Y;
        Handler handlerA09 = AnonymousClass001.A09();
        C24750yX.A0H(c5nwA0j, 1, list);
        C9OK c9ok = new C9OK();
        c9ok.A03 = c5nwA0j;
        c9ok.A05 = list;
        c9ok.A01 = handlerA09;
        c9ok.A04 = c28446Dar;
        c9ok.A07 = zA1X;
        c9ok.A02 = c1287464t;
        c9ok.A06 = true;
        c9ok.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA02 = LithoView.A02(generatedThemeCreationFragment, c9ok, c41681s6A0I, generatedThemeCreationFragment.A08);
        FbLinearLayout fbLinearLayout = generatedThemeCreationFragment.A0c;
        if (fbLinearLayout != null) {
            fbLinearLayout.addView(lithoViewA02);
        }
    }

    public static final void A0E(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        InterfaceC880948m interfaceC880948m;
        FbLinearLayout fbLinearLayout = generatedThemeCreationFragment.A0G;
        if (fbLinearLayout != null) {
            if (AbstractC22364AkP.A1F(generatedThemeCreationFragment)) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = fbLinearLayout.animate();
                EnumC125495vT enumC125495vT = EnumC125495vT.A07;
                AbstractC22354AkF.A16(viewPropertyAnimatorAnimate.setDuration(enumC125495vT.A00()).alpha(0.0f), new RunnableC28716Dfd(generatedThemeCreationFragment, fbLinearLayout));
                FbLinearLayout fbLinearLayout2 = generatedThemeCreationFragment.A0F;
                if (fbLinearLayout2 != null) {
                    AbstractC22354AkF.A16(fbLinearLayout2.animate().setDuration(enumC125495vT.A00()).alpha(0.0f), new RunnableC28593DdL(generatedThemeCreationFragment));
                    return;
                }
                return;
            }
            fbLinearLayout.setVisibility(8);
            FbLinearLayout fbLinearLayout3 = generatedThemeCreationFragment.A0F;
            if (fbLinearLayout3 != null) {
                fbLinearLayout3.setVisibility(8);
            }
            InterfaceC78153k7 interfaceC78153k7 = generatedThemeCreationFragment.A09;
            if (interfaceC78153k7 != null) {
                interfaceC78153k7.Bki(C0RG.A01);
            }
            InterfaceC880948m interfaceC880948m2 = generatedThemeCreationFragment.A0U;
            if ((interfaceC880948m2 == null || !interfaceC880948m2.BVw()) && (interfaceC880948m = generatedThemeCreationFragment.A0U) != null) {
                interfaceC880948m.ADv(null);
            }
        }
    }

    public static final void A0F(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        LithoView lithoView = generatedThemeCreationFragment.A06;
        if (lithoView != null) {
            if (AbstractC22364AkP.A1F(generatedThemeCreationFragment)) {
                C24750yX.A0F(lithoView.animate().setDuration(EnumC125495vT.A07.A00()).alpha(0.0f).withEndAction(new RunnableC28594DdM(lithoView)));
            } else {
                lithoView.setVisibility(8);
            }
        }
    }

    public static final void A0G(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        LithoView lithoView = generatedThemeCreationFragment.A07;
        if (lithoView != null) {
            int iA04 = AbstractC165617oR.A0D(generatedThemeCreationFragment.A0n).A04(EnumC34131dQ.A0h);
            C50202Iy c50202Iy = C50202Iy.A01;
            C24750yX.A0C(c50202Iy);
            Context contextRequireContext = generatedThemeCreationFragment.requireContext();
            FbUserSession fbUserSession = generatedThemeCreationFragment.A03;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            Drawable drawableA04 = c50202Iy.A04(contextRequireContext, fbUserSession, C2J0.A0B);
            C2O6 c2o6A0R = !C18N.A1X(AbstractC22355AkG.A0Y(generatedThemeCreationFragment), 36325175532214462L) ? AbstractC22364AkP.A0R(generatedThemeCreationFragment) : null;
            C33331bj c33331bj = C5NW.A01;
            C5NW c5nwA0j = AbstractC22355AkG.A0j(AbstractC165627oS.A0o(generatedThemeCreationFragment.A0i));
            C22395Akv c22395Akv = new C22395Akv(generatedThemeCreationFragment, 6);
            A06(generatedThemeCreationFragment);
            C1BN.A0A();
            String string = C18N.A1X(C1CO.A03(), 72343617385277522L) ? generatedThemeCreationFragment.getString(2132023183) : null;
            boolean zA1W = C18O.A1W(generatedThemeCreationFragment.A0Q, C0RG.A0C);
            C2HE c2heA05 = C2H9.A05(AbstractC22357AkI.A0I(generatedThemeCreationFragment), 0);
            c2heA05.A2q(AbstractC93744aC.A05(generatedThemeCreationFragment).getString(2132023171));
            c2heA05.A2d();
            c2heA05.A2n(zA1W ? C29V.A07 : C29V.A05);
            c2heA05.A2p(AbstractC165627oS.A0o(generatedThemeCreationFragment.A0i));
            AbstractC165617oR.A1S(c2heA05, new C22409Al9(4, generatedThemeCreationFragment, zA1W));
            c2heA05.A21(AnonymousClass277.END, C01882._name_removed__res_0x7f19000e);
            lithoView.A11(new C25073Bq2(drawableA04, c2heA05.A2N(), c5nwA0j, c2o6A0R != null ? Integer.valueOf(AbstractC165627oS.A0o(generatedThemeCreationFragment.A0i).CsG(c2o6A0R)) : null, string, null, c22395Akv, iA04));
        }
    }

    public static final void A0H(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(generatedThemeCreationFragment, generatedThemeCreationFragment.A0t);
        c23061AwOA0V.A0K(false);
        AbstractC22355AkG.A14(AbstractC93744aC.A05(generatedThemeCreationFragment), c23061AwOA0V, 2132023168);
        AbstractC22354AkF.A13(AbstractC93744aC.A05(generatedThemeCreationFragment), c23061AwOA0V, 2132023167);
        DDF.A01(c23061AwOA0V, AbstractC93744aC.A05(generatedThemeCreationFragment).getString(2132023169), generatedThemeCreationFragment, 53);
        c23061AwOA0V.A03();
    }

    public static final void A0I(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        FbLinearLayout fbLinearLayout = generatedThemeCreationFragment.A0c;
        if (fbLinearLayout != null) {
            if (C18N.A1X(AbstractC22355AkG.A0Y(generatedThemeCreationFragment), 36323045229285168L)) {
                fbLinearLayout.setAlpha(0.0f);
            }
            fbLinearLayout.setVisibility(0);
            InterfaceC78153k7 interfaceC78153k7 = generatedThemeCreationFragment.A08;
            if (interfaceC78153k7 != null) {
                interfaceC78153k7.Bki(C0RG.A00);
            }
            if (C18N.A1X(AbstractC22355AkG.A0Y(generatedThemeCreationFragment), 36323045229285168L)) {
                AbstractC22364AkP.A0r(fbLinearLayout.animate(), EnumC125495vT.A06);
            }
        }
    }

    public static final void A0J(GeneratedThemeCreationFragment generatedThemeCreationFragment) throws Resources.NotFoundException {
        FbLinearLayout fbLinearLayout;
        RuntimeShader runtimeShader;
        generatedThemeCreationFragment.A0Q = C0RG.A01;
        LithoView lithoView = generatedThemeCreationFragment.A05;
        if (lithoView != null) {
            ViewParent parent = lithoView.getParent();
            C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(generatedThemeCreationFragment.A05);
            generatedThemeCreationFragment.A05 = null;
        }
        generatedThemeCreationFragment.A0C();
        generatedThemeCreationFragment.A0B();
        A0F(generatedThemeCreationFragment);
        FbLinearLayout fbLinearLayout2 = generatedThemeCreationFragment.A0G;
        if (fbLinearLayout2 != null) {
            if (AbstractC22364AkP.A1F(generatedThemeCreationFragment)) {
                fbLinearLayout2.setAlpha(0.0f);
                FbLinearLayout fbLinearLayout3 = generatedThemeCreationFragment.A0F;
                if (fbLinearLayout3 != null) {
                    fbLinearLayout3.setAlpha(0.0f);
                }
                fbLinearLayout2.setVisibility(0);
                FbLinearLayout fbLinearLayout4 = generatedThemeCreationFragment.A0F;
                if (fbLinearLayout4 != null) {
                    fbLinearLayout4.setVisibility(0);
                }
                InterfaceC78153k7 interfaceC78153k7 = generatedThemeCreationFragment.A09;
                if (interfaceC78153k7 != null) {
                    interfaceC78153k7.Bki(C0RG.A00);
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = fbLinearLayout2.animate();
                EnumC125495vT enumC125495vT = EnumC125495vT.A07;
                AbstractC22364AkP.A0r(viewPropertyAnimatorAnimate.setStartDelay(enumC125495vT.A00()), EnumC125495vT.A06);
                FbLinearLayout fbLinearLayout5 = generatedThemeCreationFragment.A0F;
                if (fbLinearLayout5 != null) {
                    fbLinearLayout5.animate().setStartDelay(enumC125495vT.A00()).setDuration(r3.A00()).alpha(0.2f).start();
                }
            } else {
                fbLinearLayout2.setVisibility(0);
                FbLinearLayout fbLinearLayout6 = generatedThemeCreationFragment.A0F;
                if (fbLinearLayout6 != null) {
                    fbLinearLayout6.setAlpha(0.1f);
                }
                FbLinearLayout fbLinearLayout7 = generatedThemeCreationFragment.A0F;
                if (fbLinearLayout7 != null) {
                    fbLinearLayout7.setVisibility(0);
                }
                InterfaceC78153k7 interfaceC78153k72 = generatedThemeCreationFragment.A09;
                if (interfaceC78153k72 != null) {
                    interfaceC78153k72.Bki(C0RG.A00);
                }
            }
            if (A06(generatedThemeCreationFragment).A02() && (fbLinearLayout = generatedThemeCreationFragment.A0F) != null && (runtimeShader = generatedThemeCreationFragment.A01) != null) {
                runtimeShader.setFloatUniform("iResolution", fbLinearLayout.getWidth(), fbLinearLayout.getHeight());
                C4D0 c4d0A02 = generatedThemeCreationFragment.A0T;
                if (c4d0A02 == null) {
                    c4d0A02 = AbstractC43061un.A02(AbstractC43031uk.A05(false));
                    generatedThemeCreationFragment.A0T = c4d0A02;
                }
                generatedThemeCreationFragment.A0U = c4d0A02 != null ? AbstractC42681u7.A02(null, null, new GeneratedThemeCreationFragment$showLoadingStateView$2(runtimeShader, fbLinearLayout, null), c4d0A02, 3) : null;
            }
        }
        A0N(generatedThemeCreationFragment, false);
        A0G(generatedThemeCreationFragment);
    }

    public static final void A0K(GeneratedThemeCreationFragment generatedThemeCreationFragment) throws Resources.NotFoundException {
        generatedThemeCreationFragment.A0Q = C0RG.A0C;
        generatedThemeCreationFragment.A0C();
        generatedThemeCreationFragment.A0B();
        A0E(generatedThemeCreationFragment);
        A0L(generatedThemeCreationFragment);
        LithoView lithoView = generatedThemeCreationFragment.A06;
        if (lithoView != null) {
            if (AbstractC22364AkP.A1F(generatedThemeCreationFragment)) {
                lithoView.setAlpha(0.0f);
                lithoView.setVisibility(0);
                AbstractC22364AkP.A0r(lithoView.animate().setStartDelay(EnumC125495vT.A07.A00()), EnumC125495vT.A06);
            } else {
                lithoView.setVisibility(0);
            }
        }
        A0N(generatedThemeCreationFragment, true);
        A0G(generatedThemeCreationFragment);
    }

    public static final void A0L(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        CXI cxi;
        LithoView lithoView = generatedThemeCreationFragment.A06;
        if (lithoView == null || (cxi = generatedThemeCreationFragment.A0K) == null) {
            return;
        }
        List listA0m = AbstractC12100Xa.A0m(generatedThemeCreationFragment.A0r);
        Float f = generatedThemeCreationFragment.A0P;
        boolean z = !generatedThemeCreationFragment.A0V;
        int i = generatedThemeCreationFragment.A0Y;
        int color = lithoView.getContext().getColor(C01872._name_removed__res_0x7f180047);
        C26822Ck7 c26822Ck7 = new C26822Ck7(generatedThemeCreationFragment);
        C1GB c1gb = generatedThemeCreationFragment.A0a;
        if (c1gb == null) {
            C24750yX.A0O("feedbackEntryComponent");
            throw C0RU.createAndThrow();
        }
        C24750Bkp c24750Bkp = new C24750Bkp();
        c24750Bkp.A04 = cxi;
        c24750Bkp.A06 = listA0m;
        c24750Bkp.A05 = f;
        c24750Bkp.A07 = z;
        c24750Bkp.A00 = i;
        c24750Bkp.A01 = color;
        c24750Bkp.A03 = c26822Ck7;
        c24750Bkp.A02 = c1gb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c24750Bkp);
    }

    public static final void A0M(GeneratedThemeCreationFragment generatedThemeCreationFragment, String str) {
        generatedThemeCreationFragment.A0A();
        EditText editText = generatedThemeCreationFragment.A02;
        if (editText != null) {
            editText.clearFocus();
        }
        EditText editText2 = generatedThemeCreationFragment.A02;
        if (editText2 != null) {
            editText2.setText(str);
        }
        generatedThemeCreationFragment.A0B = new B6H(generatedThemeCreationFragment, str);
        generatedThemeCreationFragment.A0f = AbstractC93754aD.A0z(generatedThemeCreationFragment.A0p).schedule(new RunnableC28717Dfe(generatedThemeCreationFragment, str), 200L, TimeUnit.MILLISECONDS);
    }

    public static final void A0N(GeneratedThemeCreationFragment generatedThemeCreationFragment, boolean z) throws Resources.NotFoundException {
        FbImageButton fbImageButton = generatedThemeCreationFragment.A0D;
        if (fbImageButton != null) {
            EditText editText = generatedThemeCreationFragment.A02;
            String strA08 = A08(generatedThemeCreationFragment, String.valueOf(editText != null ? editText.getText() : null));
            CXI cxi = generatedThemeCreationFragment.A0K;
            boolean zAreEqual = C24750yX.areEqual(strA08, cxi != null ? cxi.A04 : null);
            if (AbstractC18130li.A0Q(strA08) || strA08.length() == 0) {
                fbImageButton.setVisibility(8);
                generatedThemeCreationFragment.A0Z = null;
                return;
            }
            EnumC34131dQ enumC34131dQ = zAreEqual ? EnumC34131dQ.A6G : EnumC34131dQ.A0l;
            C0M4 c0m4 = generatedThemeCreationFragment.A0n.A00;
            C45761zk c45761zk = (C45761zk) c0m4.get();
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(generatedThemeCreationFragment.A0i);
            fbImageButton.setImageDrawable(c45761zk.A0A(enumC34131dQ, z ? migColorSchemeA0o.B7L() : migColorSchemeA0o.Ak6()));
            fbImageButton.setClickable(z);
            FbImageButton fbImageButton2 = generatedThemeCreationFragment.A0E;
            if (fbImageButton2 != null) {
                C45761zk c45761zk2 = (C45761zk) c0m4.get();
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A2a;
                MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(generatedThemeCreationFragment.A0i);
                fbImageButton2.setImageDrawable(c45761zk2.A0A(enumC34131dQ2, z ? migColorSchemeA0o2.B7L() : migColorSchemeA0o2.Ak6()));
                fbImageButton2.setClickable(z);
            }
            if (z) {
                fbImageButton.setOnClickListener(new ViewOnClickListenerC27923DEw(fbImageButton, generatedThemeCreationFragment, strA08, 1, zAreEqual));
            }
            fbImageButton.setContentDescription(AbstractC93744aC.A05(generatedThemeCreationFragment).getString(2132023170));
            if (enumC34131dQ != generatedThemeCreationFragment.A0Z && C18N.A1X(AbstractC22355AkG.A0Y(generatedThemeCreationFragment), 36323045229416242L)) {
                int dimensionPixelSize = AbstractC93744aC.A05(generatedThemeCreationFragment).getDimensionPixelSize(C01882._name_removed__res_0x7f19000b);
                C113475Ty c113475Ty = generatedThemeCreationFragment.A0I;
                if (c113475Ty != null) {
                    c113475Ty.A01();
                }
                C113475Ty c113475Ty2 = generatedThemeCreationFragment.A0I;
                if (c113475Ty2 == null) {
                    c113475Ty2 = new C113475Ty((C113465Tw) C273418w.A0D(generatedThemeCreationFragment.A0o));
                    c113475Ty2.A09(C865641e.A02(16.0d, 8.0d));
                    c113475Ty2.A05 = false;
                    ViewGroup.LayoutParams layoutParams = fbImageButton.getLayoutParams();
                    C24750yX.A0K(layoutParams, AbstractC93724aA.A00(0));
                    c113475Ty2.A0A(new C25824CEs((ViewGroup.MarginLayoutParams) layoutParams, fbImageButton, AbstractC93744aC.A05(generatedThemeCreationFragment).getDimensionPixelSize(C01882._name_removed__res_0x7f19000b), AbstractC93744aC.A05(generatedThemeCreationFragment).getDimensionPixelSize(2132344832)));
                }
                generatedThemeCreationFragment.A0I = c113475Ty2;
                c113475Ty2.A06(0.0d);
                c113475Ty2.A07(dimensionPixelSize);
            }
            generatedThemeCreationFragment.A0Z = enumC34131dQ;
            if (!zAreEqual) {
                fbImageButton.setRotation(0.0f);
            }
            fbImageButton.setVisibility(0);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(874379683);
        super.onCreate(bundle);
        A0q(2, android.R.style.Theme.NoTitleBar);
        this.A03 = C18P.A0L(this);
        C0DX.A08(-628470257, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1854397539);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0269, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0948);
        viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC27931DFe(viewFindViewById, this, 0));
        C0DX.A08(853561439, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-559699853);
        super.onDestroyView();
        this.A07 = null;
        this.A0J = null;
        this.A0H = null;
        this.A02 = null;
        this.A0D = null;
        this.A0E = null;
        this.A06 = null;
        FbLinearLayout fbLinearLayout = this.A0c;
        if (fbLinearLayout != null) {
            fbLinearLayout.removeAllViews();
        }
        this.A0c = null;
        FbLinearLayout fbLinearLayout2 = this.A0G;
        if (fbLinearLayout2 != null) {
            fbLinearLayout2.removeAllViews();
        }
        this.A0G = null;
        this.A0F = null;
        this.A01 = null;
        this.A0T = null;
        this.A0U = null;
        this.A0b = null;
        A0A();
        this.A05 = null;
        C0DX.A08(701928321, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Drawable drawable;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        this.A0C = (ThreadKey) AbstractC22359AkK.A0x(bundle2 != null ? bundle2.getParcelable("thread_key") : null);
        Bundle bundle3 = this.mArguments;
        Parcelable parcelable = bundle3 != null ? bundle3.getParcelable("current_thread_theme_info") : null;
        Parcelable.Creator creator = ThreadThemeInfo.CREATOR;
        C24750yX.A0D(creator);
        this.A0L = (ThreadThemeInfo) AbstractC08260Ek.A01(creator, parcelable, ThreadThemeInfo.class);
        Bundle bundle4 = this.mArguments;
        this.A0O = bundle4 != null ? AbstractC22355AkG.A0m(bundle4, "is_current_theme_deprecated") : null;
        Bundle bundle5 = this.mArguments;
        this.A0N = bundle5 != null ? AbstractC22355AkG.A0m(bundle5, "has_available_ai_generated_theme") : null;
        Bundle bundle6 = this.mArguments;
        this.A0W = bundle6 != null ? bundle6.getBoolean("should_also_close_parent_fragment") : this.A0W;
        Bundle bundle7 = this.mArguments;
        this.A0X = bundle7 != null ? bundle7.getBoolean("should_show_selection_toast") : this.A0X;
        Bundle bundle8 = this.mArguments;
        this.A0R = bundle8 != null ? bundle8.getString("prompt_session_id") : null;
        Bundle bundle9 = this.mArguments;
        this.A0S = bundle9 != null ? bundle9.getString("thread_session_id") : null;
        Bundle bundle10 = this.mArguments;
        if (bundle10 != null && bundle10.containsKey("initial_prompt")) {
            this.A0e = bundle10.getString("initial_prompt");
        }
        Dialog dialog = this.mDialog;
        Window window = dialog != null ? dialog.getWindow() : null;
        boolean zA1X = C18N.A1X(AbstractC22355AkG.A0Y(this), 36325175532214462L);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0i);
        this.A0Y = zA1X ? migColorSchemeA0o.BHB() : migColorSchemeA0o.CsG(AbstractC22364AkP.A0R(this));
        if (C18N.A1X(AbstractC22355AkG.A0Y(this), 36325175532214462L)) {
            drawable = AbstractC22352AkD.A06(this.A0Y);
        } else {
            Context contextRequireContext = requireContext();
            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(this.A0i);
            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
            AbstractC22353AkE.A1O(c33291beA0Z, C01914.msgr__meta_ai_branding_msgr_meta_ai_bg_seamless__light);
            drawable = contextRequireContext.getDrawable(AbstractC22362AkN.A03(c33291beA0Z, migColorSchemeA0o2, C01914.msgr__meta_ai_branding_msgr_meta_ai_bg_seamless__dark));
        }
        if (window != null) {
            window.setSoftInputMode(16);
            window.setBackgroundDrawable(drawable);
            AbstractC43401vU.A03(window, this.A0Y);
            C43411vV.A03(window, false);
            C43411vV.A02(window, this.A0Y);
        }
        this.A0b = (GDQ) AbstractC165617oR.A0l(this, 82473);
        if (Build.VERSION.SDK_INT < 35 || requireContext().getApplicationInfo().targetSdkVersion < 35) {
            HU6 hu6 = new HU6(view);
            this.A0d = hu6;
            DW7.A00(hu6, this, 2);
        } else {
            view.setOnApplyWindowInsetsListener(new DEi(this));
        }
        this.A07 = (LithoView) view.requireViewById(R.id._name_removed__res_0x7f0b0949);
        A0G(this);
        this.A0H = (FbLinearLayout) view.requireViewById(R.id._name_removed__res_0x7f0b0954);
        this.A0J = (AnimatedHintsTextLayout) view.requireViewById(R.id._name_removed__res_0x7f0b0947);
        EditText editText = (EditText) view.requireViewById(R.id._name_removed__res_0x7f0b0953);
        this.A02 = editText;
        if (editText != null) {
            editText.setTypeface(C2I4.A04.A00(requireContext()));
            AbstractC22355AkG.A16(editText, AbstractC165627oS.A0o(this.A0i));
            editText.setHintTextColor(AbstractC165627oS.A0o(this.A0i).B5o());
            int dimensionPixelSize = AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
            int dimensionPixelSize2 = AbstractC93744aC.A05(this).getDimensionPixelSize(2132344837);
            editText.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
            FbLinearLayout fbLinearLayout = this.A0H;
            if (fbLinearLayout != null) {
                boolean zA1X2 = C18N.A1X(AbstractC22355AkG.A0Y(this), 36325175532214462L);
                MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(this.A0i);
                fbLinearLayout.setBackground(new C64X(AbstractC93744aC.A05(this).getDimensionPixelSize(2132344837), zA1X2 ? migColorSchemeA0o3.B7V() : migColorSchemeA0o3.CsG(new C2O6(AbstractC165627oS.A0o(this.A0i).BHB(), AbstractC165627oS.A0o(this.A0i).B7V()))));
                AnimatedHintsTextLayout animatedHintsTextLayout = this.A0J;
                if (animatedHintsTextLayout != null) {
                    animatedHintsTextLayout.A06(C24750yX.A07(AbstractC93744aC.A05(this).getString(2132023178)));
                    editText.addTextChangedListener(new DEV(this, 4));
                    editText.requestFocus();
                    if (C18N.A1X(AbstractC22355AkG.A0Y(this), 36323045229678389L)) {
                        fbLinearLayout.getLayoutParams().width = ((AbstractC93744aC.A05(this).getDisplayMetrics().widthPixels - (AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) * 2)) - AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19000b)) - AbstractC93744aC.A05(this).getDimensionPixelSize(2132344832);
                        FbImageButton fbImageButton = (FbImageButton) view.requireViewById(R.id._name_removed__res_0x7f0b094a);
                        this.A0E = fbImageButton;
                        if (fbImageButton != null) {
                            fbImageButton.setVisibility(0);
                            fbImageButton.setImageDrawable(AbstractC165617oR.A0D(this.A0n).A0A(EnumC34131dQ.A2a, AbstractC165627oS.A0o(this.A0i).B7L()));
                            fbImageButton.setOnClickListener(DFG.A00(this, 81));
                        }
                    }
                    FbImageButton fbImageButton2 = (FbImageButton) view.requireViewById(R.id._name_removed__res_0x7f0b0946);
                    this.A0D = fbImageButton2;
                    if (fbImageButton2 != null) {
                        fbImageButton2.setHapticFeedbackEnabled(C18N.A1X(AbstractC22355AkG.A0Y(this), 36323045229481779L));
                    }
                    A0N(this, false);
                }
            }
        }
        C27277Crq c27277Crq = (C27277Crq) C273418w.A0D(this.A0j);
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C23534BBz.class, null, "GenerateAIThemeNullStatePromptsQuery", null, "fbandroid", null, -172827265, 0, 1925349727L, 1925349727L, false, true));
        ((AbstractC91064Mx) c84793wtA0F).A03 = TimeUnit.HOURS.toMillis(6L);
        C2AH c2ahA02 = C2AA.A02(new C28510Dc0((Function1) new C22395Akv(c27277Crq, 4), 4), ((C1OB) AbstractC93754aD.A0m(c27277Crq.A00, fbUserSession, 16586)).A06(c84793wtA0F), C273418w.A0E(c27277Crq.A03));
        C24750yX.A0F(c2ahA02);
        C22997Av8 c22997Av8 = new C22997Av8(view, this, 2);
        this.A04 = c22997Av8;
        C273418w.A0J(this.A0p, c22997Av8, c2ahA02);
        this.A0G = (FbLinearLayout) view.requireViewById(R.id._name_removed__res_0x7f0b094c);
        if (A06(this).A02()) {
            this.A0F = (FbLinearLayout) view.requireViewById(R.id._name_removed__res_0x7f0b094d);
            this.A01 = new RuntimeShader("\n        uniform float2 iResolution;\n        uniform float iTime;\n        uniform shader background;\n\n        // Create a 2x2 rotation matrix for a given angle a (in radians).\n        mat2 RotationMatrix(float a)\n        {\n            float s = sin(a);\n            float c = cos(a);\n            return mat2(c, -s, s, c);\n        }\n        // Generate a pseudo-random hash value from a 2D point p.\n        vec2 hash( vec2 p )\n        {\n            // sine function and a large constant to ensure a wide range.\n            p = vec2( dot(p,vec2(2127.1,81.17)), dot(p,vec2(1269.5,283.37)) );\n          return fract(sin(p)*78642.2211);\n        }\n        // Compute Perlin-like noise at point p.\n        float noise( in vec2 p )\n        {\n            vec2 i = floor( p );\n            vec2 f = fract( p );\n\n          vec2 u = f*f*(3.0-2.0*f);\n            float n = mix( mix( dot( -1.0+2.0*hash( i + vec2(0.0,0.0) ), f - vec2(0.0,0.0) ),\n                                dot( -1.0+2.0*hash( i + vec2(1.0,0.0) ), f - vec2(1.0,0.0) ), u.x),\n                          mix( dot( -1.0+2.0*hash( i + vec2(0.0,1.0) ), f - vec2(0.0,1.0) ),\n                                dot( -1.0+2.0*hash( i + vec2(1.0,1.0) ), f - vec2(1.0,1.0) ), u.x), u.y);\n          return 0.5 + 0.15*n;\n        }\n        vec4 main(vec2 fragCoord)\n        {\n            // Coordinate Normalization and Aspect Ratio Adjustment\n            vec2 uv = fragCoord/iResolution.xy;\n            float ratio = iResolution.x / iResolution.y;\n            vec2 tuv = uv;\n            tuv -= .5;\n\n            // Rotate with noise\n            float processing = smoothstep(0.0, 1.0, iTime * 0.5);\n            float rotationCoefficient = processing * 0.04 + (1.0 - processing) * 0.18; //this is 0.02 in idle state, and 0.08 when proccessing\n            float degree = noise(vec2(iTime*.1, tuv.x*tuv.y))+iTime*rotationCoefficient;\n            tuv.y *= 1./ratio;\n            tuv *= RotationMatrix(radians((degree-1.5)*720.+180.));\n            tuv.y *= ratio;\n\n            // Defining mix colors\n            vec3 colorBlue = vec3(0, .474, .925);\n            vec3 colorGreen = vec3(.372, .980, .756);\n            vec3 colorPink = vec3(.988, .568, .854);\n            vec3 colorPurple = vec3(0.278, 0, .866);\n\n            //trying different mixes of folds and colors\n            vec3 layer1 = mix(colorPurple, colorGreen, smoothstep(-.3, .2, (tuv*RotationMatrix(radians(-5.))).x));\n            vec3 layer2 = mix(colorPink, colorBlue, smoothstep(-.3, .2, (tuv*RotationMatrix(radians(-5.))).x));\n\n            vec3 colorComp = mix(layer1, layer2, smoothstep(.5, -.3, tuv.y));\n\n            // final mix\n            return vec4(colorComp,1.0);\n        }\n        ");
        }
        this.A09 = new C1071551n(this);
        C33331bj c33331bj = C5NW.A01;
        C5NW c5nwA0j = AbstractC22355AkG.A0j(AbstractC165627oS.A0o(this.A0i));
        ThreadKey threadKey = this.A0C;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        List listA1H = AbstractC16250gj.A1H(2132023173, 2132023174, 2132023172);
        Handler handlerA09 = AnonymousClass001.A09();
        C24351BeO c24351BeO = new C24351BeO();
        c24351BeO.A02 = c5nwA0j;
        c24351BeO.A01 = threadKey;
        c24351BeO.A03 = listA1H;
        c24351BeO.A00 = handlerA09;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA02 = LithoView.A02(this, c24351BeO, AbstractC22357AkI.A0I(this), this.A09);
        FbLinearLayout fbLinearLayout2 = this.A0G;
        if (fbLinearLayout2 != null) {
            fbLinearLayout2.addView(lithoViewA02);
        }
        A0E(this);
        this.A06 = (LithoView) view.requireViewById(R.id._name_removed__res_0x7f0b0952);
        A0L(this);
        AbstractC93754aD.A17(this.A06);
        C0M4 c0m4 = this.A0l.A00;
        if (!C273418w.A0B(((D4N) c0m4.get()).A00).Ac7(D4N.A01, false)) {
            ((D4N) c0m4.get()).A00(true);
            this.A05 = (LithoView) view.requireViewById(R.id._name_removed__res_0x7f0b094e);
            C273418w.A0G(this.A0g);
            boolean z = !C34781ei.A0k(false);
            C5NW c5nwA0j2 = AbstractC22355AkG.A0j(AbstractC165627oS.A0o(this.A0i));
            C26821Ck6 c26821Ck6 = new C26821Ck6(this);
            boolean zA1X3 = C18N.A1X(AbstractC22355AkG.A0Y(this), 36323045230137143L);
            C24449Bfy c24449Bfy = new C24449Bfy();
            c24449Bfy.A01 = c5nwA0j2;
            c24449Bfy.A00 = c26821Ck6;
            c24449Bfy.A03 = z;
            c24449Bfy.A02 = zA1X3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LithoView lithoView = this.A05;
            if (lithoView != null) {
                lithoView.A11(c24449Bfy);
            }
        }
        FbLinearLayout fbLinearLayout3 = this.A0c;
        if (fbLinearLayout3 != null) {
            fbLinearLayout3.bringToFront();
        }
        A0I(this);
        C49312Fh c49312FhA05 = C49302Fg.A05(AbstractC22357AkI.A0I(this), 0);
        c49312FhA05.A2S(AbstractC165617oR.A0D(this.A0n).A09(EnumC34131dQ.A2l));
        c49312FhA05.A2E(true);
        AbstractC165617oR.A1L(c49312FhA05, new C22395Akv(this, 5));
        C49302Fg c49302FgA2N = c49312FhA05.A2N();
        C24750yX.A0F(c49302FgA2N);
        this.A0a = c49302FgA2N;
        String str = this.A0e;
        if (str != null) {
            EditText editText2 = this.A02;
            if (editText2 != null) {
                editText2.setText(str);
            }
            A0M(this, str);
        }
    }
}
