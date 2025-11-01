package com.facebook.messaging.rtc.incall.impl.active;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.p070ui.name.ThreadNameView;
import com.facebook.messaging.rtc.incall.impl.actionbar.InCallActionBar;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.messaging.rtc.incall.impl.active.callcontrols.p063ui.MsgrCallControlsView;
import com.facebook.messaging.rtc.incall.impl.expression.ExpressionListControl;
import com.facebook.messaging.sup.plugins.videocalling.impl.SUPVideoCallingImpl;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.systrace.Systrace;
import com.facebook.wearable.mediastream.layouts.SupToggle;
import com.facebook.wearable.mediastream.model.SUPToggleState;
import com.facebook.widget.CustomFrameLayout;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.A7j;
import p000X.AGS;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC190188xX;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36501HVv;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC58313T9a;
import p000X.AbstractC59561TsQ;
import p000X.AbstractC81593qX;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass473;
import p000X.BTS;
import p000X.C0A0;
import p000X.C0CT;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0SJ;
import p000X.C175538Hh;
import p000X.C176178Kg;
import p000X.C186548qD;
import p000X.C186648qN;
import p000X.C186668qQ;
import p000X.C188508ub;
import p000X.C189728wg;
import p000X.C189828wt;
import p000X.C189978xB;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1917791u;
import p000X.C1918191y;
import p000X.C1918792e;
import p000X.C199509bp;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C207459sy;
import p000X.C22556Anb;
import p000X.C22689App;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30379EKm;
import p000X.C37614Htn;
import p000X.C40531pn;
import p000X.C40601pw;
import p000X.C43961wV;
import p000X.C45761zk;
import p000X.C49W;
import p000X.C4JB;
import p000X.C50876OgD;
import p000X.C51176Olb;
import p000X.C51240OoF;
import p000X.C53062Yh;
import p000X.C56343S1r;
import p000X.C56460S8l;
import p000X.C78343kV;
import p000X.C8GI;
import p000X.C8GR;
import p000X.C8HQ;
import p000X.C8HS;
import p000X.C8IE;
import p000X.C8J0;
import p000X.C8J1;
import p000X.C8J7;
import p000X.C8KO;
import p000X.C8KP;
import p000X.C8KV;
import p000X.C8KW;
import p000X.C8r3;
import p000X.C8r4;
import p000X.C92L;
import p000X.C95364dN;
import p000X.C95544dg;
import p000X.C95584dk;
import p000X.C95764e4;
import p000X.C9JX;
import p000X.C9PZ;
import p000X.DialogInterfaceC37358Hog;
import p000X.EnumC34131dQ;
import p000X.EnumC45771zl;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC22125Ag9;
import p000X.InterfaceC22287Aj7;
import p000X.InterfaceC22289Aj9;
import p000X.InterfaceC22315Ajc;
import p000X.InterfaceC76263er;
import p000X.InterfaceC880948m;
import p000X.QPJ;
import p000X.QZV;
import p000X.RunnableC36500HVu;
import p000X.S8m;
import p000X.S8n;
import p000X.S8o;
import p000X.S8w;
import p000X.S92;
import p000X.TNq;
import p000X.Tg6;
import p000X.ViewOnLayoutChangeListenerC36489HVh;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ActiveCallControls extends CustomFrameLayout implements InterfaceC22315Ajc {
    public float A00;
    public float A01;
    public int A02;
    public View A03;
    public View A04;
    public View A05;
    public View A06;
    public View A07;
    public ViewGroup A08;
    public LinearLayout A09;
    public LinearLayout A0A;
    public DialogInterfaceC37358Hog A0B;
    public C8KO A0C;
    public C8KO A0D;
    public LithoView A0E;
    public InCallActionBar A0F;
    public MsgrCallControlsView A0G;
    public C8KP A0H;
    public C199509bp A0I;
    public ExpressionListControl A0J;
    public ThreadNameView A0K;
    public FbImageButton A0L;
    public FbImageButton A0M;
    public FbTextView A0N;
    public FbTextView A0O;
    public C43961wV A0P;
    public C43961wV A0Q;
    public C43961wV A0R;
    public C43961wV A0S;
    public C43961wV A0T;
    public C43961wV A0U;
    public C43961wV A0V;
    public C43961wV A0W;
    public C43961wV A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public ViewPropertyAnimator A0c;
    public LinearLayout A0d;
    public Space A0e;
    public C8KO A0f;
    public C43961wV A0g;
    public C43961wV A0h;
    public final Animator.AnimatorListener A0i;
    public final Animator.AnimatorListener A0j;
    public final DecelerateInterpolator A0k;
    public final C273418w A0l;
    public final C273418w A0m;
    public final C273418w A0n;
    public final C273418w A0o;
    public final C273418w A0p;
    public final C273418w A0q;
    public final C273418w A0r;
    public final C273418w A0s;
    public final C273418w A0t;
    public final C273418w A0u;
    public final C273418w A0v;
    public final C273418w A0w;
    public final C273418w A0x;
    public final C273418w A0y;
    public final C273418w A0z;
    public final C0K4 A10;
    public final C0K4 A11;
    public final C0K4 A12;
    public final Animator.AnimatorListener A13;
    public final Animator.AnimatorListener A14;
    public final View.OnSystemUiVisibilityChangeListener A15;
    public final C4JB A16;
    public final C4JB A17;
    public final C95364dN A18;
    public final AbstractC36501HVv A19;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveCallControls(Context context) throws Resources.NotFoundException {
        super(context);
        C24750yX.A0G(context, 1);
        this.A11 = AnonymousClass016.A01(new C186648qN(this, 48));
        this.A0r = C273518x.A00(66440);
        this.A0z = C273318u.A00(164034);
        this.A0q = C273318u.A01(AbstractC93734aB.A0B(this), 66204);
        this.A0y = C273318u.A00(147967);
        this.A0v = AbstractC165607oQ.A0M();
        this.A0l = C273318u.A00(68186);
        this.A0o = AbstractC165647oU.A0M(this, 66858);
        this.A0p = AbstractC165647oU.A0M(this, 67894);
        this.A0s = C273318u.A00(66851);
        this.A0m = AbstractC165647oU.A0M(this, 66071);
        this.A0w = AbstractC165647oU.A0M(this, 66850);
        this.A0n = AbstractC165647oU.A0M(this, 68165);
        this.A0x = AbstractC165647oU.A0M(this, 68132);
        Integer num = C0RG.A0C;
        this.A12 = C186548qD.A00(num, this, 1);
        this.A0t = C273518x.A00(98308);
        this.A18 = C95364dN.A00(AbstractC165607oQ.A0C(this.A11));
        this.A0u = C273318u.A00(68401);
        this.A10 = AnonymousClass016.A00(num, new C186648qN(this, 47));
        this.A0k = new DecelerateInterpolator();
        this.A16 = new C188508ub(this, 0);
        this.A17 = new C188508ub(this, 1);
        this.A19 = new AbstractC36501HVv() { // from class: X.8KJ
            @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ViewGroup viewGroup;
                ActiveCallControls activeCallControls = this.A00;
                if ((!((C8IE) C273418w.A0D(activeCallControls.A0p)).A0K || activeCallControls.A00 == 0.0f) && (viewGroup = activeCallControls.A08) != null) {
                    viewGroup.setVisibility(8);
                }
            }
        };
        this.A13 = new C189828wt(this, 1);
        this.A0j = new C189828wt(this, 3);
        this.A14 = new AnimatorListenerAdapter() { // from class: X.8KK
            public boolean A00;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.A00 = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C43961wV c43961wV;
                View viewA01;
                if (this.A00 || (c43961wV = this.A01.A0X) == null || (viewA01 = c43961wV.A01()) == null) {
                    return;
                }
                viewA01.setVisibility(8);
            }
        };
        this.A15 = new View.OnSystemUiVisibilityChangeListener() { // from class: X.8KL
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i) {
                boolean zA1O = AnonymousClass001.A1O(i & 4);
                C8GI c8gi = (C8GI) this.A00.A12.getValue();
                Integer num2 = (AbstractC165627oS.A0f(c8gi.A0B).A07 || zA1O) ? C0RG.A00 : C0RG.A01;
                if (C8GI.A08(c8gi).A07 != num2) {
                    C8GI.A08(c8gi).A0A(num2);
                    C8GI.A0F(c8gi);
                }
            }
        };
        this.A0i = new C189828wt(this, 2);
        A02();
    }

    public static final C56460S8l A00(long j) {
        C56460S8l c56460S8l = new C56460S8l();
        C37614Htn c37614Htn = new C37614Htn();
        c37614Htn.A00 = C37614Htn.A01;
        c37614Htn.A00 = C37614Htn.A02;
        S8w s8w = new S8w();
        s8w.A00 = 8388613;
        c37614Htn.A0e(s8w);
        c56460S8l.A0o(c37614Htn);
        ((AbstractC59561TsQ) c56460S8l).A03 = j;
        c56460S8l.A0O(R.id._name_removed__res_0x7f0b1833);
        c56460S8l.A0n(250L);
        return c56460S8l;
    }

    public static final C51176Olb A01() {
        C51176Olb c51176OlbA00;
        C95764e4 c95764e4 = (C95764e4) C272118f.A01(68241);
        if (c95764e4 == null || c95764e4.A00() == null || (c51176OlbA00 = c95764e4.A00()) == null || !c51176OlbA00.A07()) {
            return null;
        }
        return c95764e4.A00();
    }

    private final void A02() throws Resources.NotFoundException {
        View viewA01;
        A0T(C01932._name_removed__res_0x7f1e003e);
        this.A08 = (ViewGroup) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0498);
        this.A02 = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
        this.A0F = (InCallActionBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b004f);
        AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0053).setVisibility(8);
        ViewGroup viewGroup = this.A08;
        if (viewGroup == null) {
            C24750yX.A0K(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
            throw C0RU.createAndThrow();
        }
        Context context = getContext();
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(R.id._name_removed__res_0x7f0b1785);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(R.id._name_removed__res_0x7f0b1785, sparseArray);
        }
        C8KO c8ko = (C8KO) sparseArray.get(C01932._name_removed__res_0x7f1e0040);
        if (c8ko == null) {
            c8ko = new C8KO();
            c8ko.A01 = context;
            c8ko.A03 = viewGroup;
            c8ko.A00 = C01932._name_removed__res_0x7f1e0040;
            sparseArray.put(C01932._name_removed__res_0x7f1e0040, c8ko);
        }
        this.A0C = c8ko;
        C0M4 c0m4 = this.A0s.A00;
        c0m4.get();
        C0K4 c0k4 = this.A11;
        if (!C175538Hh.A00((FbUserSession) c0k4.getValue())) {
            A03();
        }
        this.A0X = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1831));
        this.A06 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0c6a);
        this.A0P = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09b0));
        C43961wV c43961wVA00 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09b2));
        this.A0Q = c43961wVA00;
        c43961wVA00.A02 = new C1917791u(this, 1);
        c0m4.get();
        if (!C175538Hh.A01((FbUserSession) c0k4.getValue())) {
            this.A0V = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b1498);
        }
        C43961wV c43961wVA002 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b10a2));
        this.A0R = c43961wVA002;
        c43961wVA002.A02 = new C1917791u(this, 2);
        this.A0S = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b10a3));
        this.A0T = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1101));
        this.A05 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0a6b);
        this.A0H = new C8KP(AbstractC175878It.A01(this, "ActiveCallControls"), (MigColorScheme) this.A0q.A00.get(), C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b079d)), C8J1.A01(this), new C186648qN(this, 49), new C186548qD(this, 0));
        C43961wV c43961wVA003 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b038b));
        this.A0g = c43961wVA003;
        c43961wVA003.A01();
        this.A0G = (MsgrCallControlsView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0379);
        this.A0A = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0386);
        this.A0d = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0019);
        this.A09 = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b037a);
        c0m4.get();
        if (C175538Hh.A01((FbUserSession) c0k4.getValue())) {
            C43961wV c43961wVA004 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0760));
            this.A0h = c43961wVA004;
            c43961wVA004.A01();
            C43961wV c43961wV = this.A0h;
            if (c43961wV != null && (viewA01 = c43961wV.A01()) != null) {
                viewA01.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36489HVh(this, 3));
            }
        }
        this.A0e = (Space) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b038a);
        Object objA05 = AbstractC272018e.A05(68185);
        MsgrCallControlsView msgrCallControlsView = this.A0G;
        if (msgrCallControlsView != null) {
            msgrCallControlsView.A01 = new C186668qQ(26, objA05, this);
        }
        A08(new C8KW(new C8KV()));
        C43961wV c43961wV2 = this.A0P;
        FbImageButton fbImageButton = c43961wV2 != null ? (FbImageButton) c43961wV2.A01() : null;
        this.A0L = fbImageButton;
        if (fbImageButton != null) {
            fbImageButton.setImageDrawable(((C45761zk) this.A0v.A00.get()).A0B(EnumC34131dQ.A2o, EnumC45771zl.SIZE_32, -1));
        }
        FbImageButton fbImageButton2 = this.A0L;
        if (fbImageButton2 != null) {
            fbImageButton2.setOnClickListener(new C8r4(this, 29));
        }
        c0m4.get();
        if (!C175538Hh.A01((FbUserSession) c0k4.getValue())) {
            C43961wV c43961wVA0e = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b1496);
            this.A0U = c43961wVA0e;
            c43961wVA0e.A01();
        }
        boolean zA05 = ((C8J0) this.A0w.A00.get()).A05();
        int i = R.id._name_removed__res_0x7f0b1756;
        if (zA05) {
            i = R.id._name_removed__res_0x7f0b174e;
        }
        C43961wV c43961wVA005 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, i));
        this.A0W = c43961wVA005;
        c43961wVA005.A01();
        this.A07 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1767);
        findViewById(R.id._name_removed__res_0x7f0b004f).addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36489HVh(this, 4));
    }

    private final void A03() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C01932._name_removed__res_0x7f1e07e9, this.A08, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ExpressionListControl expressionListControl = (ExpressionListControl) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1835);
        this.A0J = expressionListControl;
        if (expressionListControl != null) {
            expressionListControl.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36489HVh(this, 2));
        }
        ViewGroup viewGroup = this.A08;
        if (viewGroup != null) {
            C8KO c8ko = new C8KO();
            c8ko.A00 = -1;
            c8ko.A03 = viewGroup;
            c8ko.A02 = viewInflate;
            this.A0D = c8ko;
            AbstractC272018e.A05(147927);
            C8KO c8ko2 = this.A0D;
            if (c8ko2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C8KO c8ko3 = this.A0C;
            if (c8ko3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C199509bp c199509bp = new C199509bp();
            C56343S1r c56343S1r = new C56343S1r();
            AbstractC59561TsQ c56460S8l = new C56460S8l();
            c56343S1r.A06(c8ko2, c8ko2, c56460S8l);
            c56343S1r.A06(c8ko3, c8ko3, c56460S8l);
            C56460S8l c56460S8l2 = new C56460S8l();
            S92 s92 = new S92();
            ((S8o) s92).A00 = 2;
            c56460S8l2.A0o(s92);
            c56460S8l2.A0J();
            c56460S8l2.A0n(80L);
            C56460S8l c56460S8l3 = new C56460S8l();
            c56460S8l3.A0o(new S8m());
            c56460S8l3.A0o(new S8n());
            c56460S8l3.A0O(R.id._name_removed__res_0x7f0b0389);
            c56460S8l3.A0n(220L);
            C56460S8l c56460S8l4 = new C56460S8l();
            c56460S8l4.A0o(c56460S8l3);
            c56460S8l4.A0o(A00(150L));
            C56460S8l c56460S8l5 = new C56460S8l();
            c56460S8l5.A0o(c56460S8l2);
            c56460S8l5.A0o(c56460S8l4);
            c56343S1r.A06(c8ko3, c8ko2, c56460S8l5);
            C56460S8l c56460S8l6 = new C56460S8l();
            S92 s922 = new S92();
            ((S8o) s922).A00 = 1;
            c56460S8l6.A0o(s922);
            c56460S8l6.A0J();
            c56460S8l6.A0n(80L);
            ((AbstractC59561TsQ) c56460S8l6).A03 = 180L;
            C56460S8l c56460S8l7 = new C56460S8l();
            c56460S8l7.A0o(new S8m());
            c56460S8l7.A0o(new S8n());
            c56460S8l7.A0O(R.id._name_removed__res_0x7f0b0389);
            c56460S8l7.A0n(220L);
            ((AbstractC59561TsQ) c56460S8l7).A03 = 100L;
            C56460S8l c56460S8l8 = new C56460S8l();
            c56460S8l8.A0o(c56460S8l7);
            c56460S8l8.A0o(A00(0L));
            C56460S8l c56460S8l9 = new C56460S8l();
            c56460S8l9.A0o(c56460S8l6);
            c56460S8l9.A0o(c56460S8l8);
            c56343S1r.A06(c8ko2, c8ko3, c56460S8l9);
            c199509bp.A00 = c56343S1r;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0I = c199509bp;
            A06(this.A0C);
        }
    }

    private final void A04() {
        setOnSystemUiVisibilityChangeListener(this.A15);
    }

    private final void A05(float f) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimator;
        if (this.A00 != f) {
            this.A00 = f;
            C0M4 c0m4 = this.A0p.A00;
            if (((C8IE) c0m4.get()).A0K && (viewPropertyAnimator = this.A0c) != null) {
                viewPropertyAnimator.cancel();
            }
            ViewGroup viewGroup = this.A08;
            boolean z = false;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            ViewGroup viewGroup2 = this.A08;
            ViewPropertyAnimator viewPropertyAnimatorAlpha = null;
            if (viewGroup2 != null && (viewPropertyAnimatorAnimate3 = viewGroup2.animate()) != null && (listener = viewPropertyAnimatorAnimate3.setListener(null)) != null) {
                listener.cancel();
            }
            LinearLayout linearLayout = this.A0A;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            boolean z2 = ((C8IE) c0m4.get()).A0K;
            ViewGroup viewGroup3 = this.A08;
            if (z2) {
                ViewPropertyAnimator viewPropertyAnimatorAlpha2 = (viewGroup3 == null || (viewPropertyAnimatorAnimate2 = viewGroup3.animate()) == null) ? null : viewPropertyAnimatorAnimate2.alpha(f);
                this.A0c = viewPropertyAnimatorAlpha2;
                if (f != 0.0f) {
                    if (viewPropertyAnimatorAlpha2 != null) {
                        viewPropertyAnimatorAlpha2.setListener(null);
                    }
                    z = true;
                } else if (viewPropertyAnimatorAlpha2 != null) {
                    viewPropertyAnimatorAlpha2.setListener(this.A19);
                }
            } else {
                if (viewGroup3 != null && (viewPropertyAnimatorAnimate = viewGroup3.animate()) != null) {
                    viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(f);
                }
                if (f != 0.0f) {
                    z = true;
                } else if (viewPropertyAnimatorAlpha != null) {
                    viewPropertyAnimatorAlpha.setListener(this.A19);
                }
            }
            post(new RunnableC36500HVu(this, z));
        }
    }

    private final void A06(C8KO c8ko) {
        AbstractC59561TsQ abstractC59561TsQ;
        C0SJ c0sj;
        if (c8ko == null || this.A0f == c8ko || this.A0I == null) {
            return;
        }
        C56343S1r.A02(this.A08);
        this.A0f = c8ko;
        C199509bp c199509bp = this.A0I;
        if (c199509bp != null) {
            C56343S1r c56343S1r = c199509bp.A00;
            Object tag = c8ko.A03.getTag(R.id._name_removed__res_0x7f0b1782);
            if ((tag == null || (c0sj = (C0SJ) c56343S1r.A00.get(c8ko)) == null || (abstractC59561TsQ = (AbstractC59561TsQ) c0sj.get(tag)) == null) && (abstractC59561TsQ = (AbstractC59561TsQ) c56343S1r.A01.get(c8ko)) == null) {
                abstractC59561TsQ = C56343S1r.A02;
            }
            ViewGroup viewGroup = c8ko.A03;
            ArrayList arrayList = C56343S1r.A03;
            if (arrayList.contains(viewGroup)) {
                return;
            }
            C8KO c8ko2 = (C8KO) viewGroup.getTag(R.id._name_removed__res_0x7f0b1782);
            arrayList.add(viewGroup);
            AbstractC59561TsQ abstractC59561TsQClone = abstractC59561TsQ.clone();
            if (c8ko2 != null && c8ko2.A00 > 0) {
                abstractC59561TsQClone.A0M();
            }
            C56343S1r.A05(viewGroup, abstractC59561TsQClone);
            int i = c8ko.A00;
            if (i > 0 || c8ko.A02 != null) {
                c8ko.A03.removeAllViews();
                if (i > 0) {
                    LayoutInflater.from(c8ko.A01).inflate(i, c8ko.A03);
                } else {
                    c8ko.A03.addView(c8ko.A02);
                }
            }
            c8ko.A03.setTag(R.id._name_removed__res_0x7f0b1782, c8ko);
            C56343S1r.A04(viewGroup, abstractC59561TsQClone);
        }
    }

    public static final void A07(ActiveCallControls activeCallControls, boolean z) {
        C1YE c1ye;
        C1YE c1ye2;
        long j;
        boolean zA0F;
        C95544dg c95544dg = activeCallControls.A18.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        if (z) {
            c1ye = c95544dg.A01;
            c1ye.A05("messaging.sup.videocalling.SUPVideoCallingSpec", "showComponent");
            try {
                if (C95544dg.A00(c95544dg)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04(AbstractC93724aA.A00(176), "showComponent");
                    try {
                        try {
                            throw AnonymousClass001.A0R("mediaStreamControllerDelegate$delegate");
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        th = th;
                        if (!zA0F) {
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                }
            } finally {
                c1ye2.A00();
            }
        } else {
            c1ye = c95544dg.A01;
            c1ye.A05("messaging.sup.videocalling.SUPVideoCallingSpec", "hideComponent");
            try {
                if (C95544dg.A00(c95544dg)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04(AbstractC93724aA.A00(176), "hideComponent");
                    try {
                        try {
                            throw AnonymousClass001.A0R("mediaStreamControllerDelegate$delegate");
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        C51176Olb c51176OlbA01 = A01();
        if (c51176OlbA01 != null) {
            C1918792e c1918792e = c51176OlbA01.A00.A00;
            atomicInteger.getAndIncrement();
            c1ye2 = c1918792e.A04;
            c1ye2.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "updateToggleButtonVisibility");
            if (C1918792e.A00(c1918792e)) {
                atomicInteger.getAndIncrement();
                c1ye2.A04("messaging.wearable.hera.impl.HeraMessengerPluginImplementation", "updateToggleButtonVisibility");
                try {
                    try {
                        C51240OoF c51240OoF = (C51240OoF) c1918792e.A05.A0a.getValue();
                        if (c51240OoF != null && SUPToggleState.viewVisible != z) {
                            SUPToggleState.viewVisible = z;
                            C51240OoF.A01(c51240OoF);
                        }
                        long j2 = c1ye2.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } catch (Exception e3) {
                    throw e3;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A08(C8KW c8kw) throws Resources.NotFoundException {
        boolean z;
        Space space;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Activity activityA00;
        ViewGroup.LayoutParams layoutParams3;
        int dimensionPixelSize = 0;
        if (c8kw.A04() == C0RG.A01 || !(c8kw.A0X || ((C95584dk) this.A0t.A00.get()).A00())) {
            z = false;
        } else {
            z = true;
            if (((C40601pw) this.A0x.A00.get()).A05()) {
            }
        }
        A07(this, z);
        if (this.A0G == null || (space = this.A0e) == null || this.A09 == null || this.A0A == null || this.A0d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = null;
        ViewGroup.LayoutParams layoutParams5 = space.getLayoutParams();
        if (layoutParams5 == null) {
            C24750yX.A0K(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        } else {
            LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
            LinearLayout linearLayout = this.A09;
            if (linearLayout != null) {
                layoutParams = linearLayout.getLayoutParams();
                if (layoutParams != null) {
                    MsgrCallControlsView msgrCallControlsView = this.A0G;
                    if (msgrCallControlsView != null && (layoutParams4 = msgrCallControlsView.getLayoutParams()) != null) {
                        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams4;
                        boolean z2 = c8kw.A03() instanceof C8HS;
                        MsgrCallControlsView msgrCallControlsView2 = this.A0G;
                        if (msgrCallControlsView2 != null) {
                            msgrCallControlsView2.setPadding(0, 0, 0, getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e));
                        }
                        this.A11.getValue();
                        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325935741492065L)) {
                            Resources resources = getResources();
                            ((ViewGroup.MarginLayoutParams) layoutParams7).rightMargin = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                            ((ViewGroup.MarginLayoutParams) layoutParams7).leftMargin = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                            MsgrCallControlsView msgrCallControlsView3 = this.A0G;
                            if (msgrCallControlsView3 != null) {
                                msgrCallControlsView3.setBackgroundResource(C01903.active_drawer_sheet_background_translucent);
                            }
                        }
                        if (A09() && z2) {
                            layoutParams6.weight = 0.0f;
                            layoutParams7.weight = 2.0f;
                            MsgrCallControlsView msgrCallControlsView4 = this.A0G;
                            if (msgrCallControlsView4 != null && (layoutParams3 = msgrCallControlsView4.getLayoutParams()) != null) {
                                dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190012);
                                layoutParams3.width = dimensionPixelSize;
                            }
                        } else if (!A09() || ((activityA00 = C0A0.A00(AbstractC93734aB.A0B(this))) != null && activityA00.isInMultiWindowMode())) {
                            layoutParams6.weight = 0.0f;
                            layoutParams7.weight = 2.0f;
                            layoutParams.width = -1;
                            MsgrCallControlsView msgrCallControlsView5 = this.A0G;
                            if (msgrCallControlsView5 != null && (layoutParams2 = msgrCallControlsView5.getLayoutParams()) != null) {
                                layoutParams2.width = -1;
                            }
                        } else {
                            layoutParams6.weight = ((C92L) C273418w.A0D(this.A0o)).A01() ? 0.0f : 1.0f;
                            layoutParams7.weight = 1.0f;
                            layoutParams.width = -1;
                            MsgrCallControlsView msgrCallControlsView6 = this.A0G;
                            if (msgrCallControlsView6 != null && (layoutParams3 = msgrCallControlsView6.getLayoutParams()) != null) {
                                layoutParams3.width = dimensionPixelSize;
                            }
                        }
                        LinearLayout linearLayout2 = this.A09;
                        if (linearLayout2 != null) {
                            linearLayout2.setLayoutParams(layoutParams);
                        }
                        MsgrCallControlsView msgrCallControlsView7 = this.A0G;
                        if (msgrCallControlsView7 != null) {
                            msgrCallControlsView7.setLayoutParams(layoutParams7);
                        }
                        Space space2 = this.A0e;
                        if (space2 != null) {
                            space2.setLayoutParams(layoutParams6);
                        }
                        LinearLayout linearLayout3 = this.A09;
                        if (linearLayout3 != null) {
                            linearLayout3.setOrientation(!A09() ? 1 : 0);
                        }
                        LinearLayout linearLayout4 = this.A0A;
                        if (linearLayout4 != null) {
                            linearLayout4.requestLayout();
                            return;
                        }
                        return;
                    }
                    C24750yX.A0K(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                }
            } else {
                layoutParams = null;
            }
            C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        throw C0RU.createAndThrow();
    }

    private final boolean A09() {
        return ((C8GR) ((InterfaceC22289Aj9) this.A0n.A00.get())).A02 == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:538:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:897:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:900:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:965:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        int dimensionPixelSize;
        ViewGroup.LayoutParams layoutParams;
        FbTextView fbTextView;
        C176178Kg c176178Kg;
        AGS ags;
        FbImageButton fbImageButton;
        FbImageButton fbImageButton2;
        FbImageButton fbImageButton3;
        Integer numAlw;
        LithoView lithoView;
        Drawable drawableA09;
        int iMax;
        int i;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        View viewA01;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        View viewA012;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorAnimate4;
        ViewPropertyAnimator viewPropertyAnimatorAnimate5;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator viewPropertyAnimatorAnimate6;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate7;
        ViewPropertyAnimator viewPropertyAnimatorAnimate8;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate9;
        ViewPropertyAnimator viewPropertyAnimatorAnimate10;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX4;
        ViewPropertyAnimator viewPropertyAnimatorAnimate11;
        View viewA013;
        C8KO c8ko;
        C8KW c8kw = (C8KW) interfaceC21880Abz;
        C24750yX.A0G(c8kw, 0);
        Integer numA04 = c8kw.A04();
        int iIntValue = numA04.intValue();
        if (iIntValue != 3) {
            if (iIntValue == 1) {
                A05(0.0f);
            } else if (iIntValue == 0) {
                InCallActionBar inCallActionBar = this.A0F;
                if (inCallActionBar != null) {
                    inCallActionBar.setVisibility(0);
                }
                ViewGroup viewGroup = this.A08;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                A05(1.0f);
                boolean z = c8kw.A0M;
                C1918191y c1918191y = (C1918191y) this.A0r.A00.get();
                FbUserSession fbUserSession = (FbUserSession) this.A11.getValue();
                if (z) {
                    c1918191y.A03(fbUserSession, true);
                    c8ko = this.A0D;
                } else {
                    C24750yX.A0G(fbUserSession, 0);
                    if (!((C40531pn) ((C49W) C1C7.A02(null, fbUserSession, 65713))).A0N) {
                        C273418w.A0C(c1918191y.A01).markerEnd(51970051, (short) 2);
                    }
                    c8ko = this.A0C;
                }
                A06(c8ko);
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                C8KP c8kp = this.A0H;
                if (c8kp != null) {
                    C43961wV c43961wV = c8kp.A07;
                    c43961wV.A04();
                    ((LithoView) c43961wV.A01()).A10(C8KP.A00(c8kp, true, ((C189728wg) C273418w.A0D(c8kp.A06)).A01(c8kp.A00)));
                    c43961wV.A01().requestFocus();
                }
            }
            C8KP c8kp2 = this.A0H;
            if (c8kp2 != null) {
                ((LithoView) c8kp2.A07.A01()).A10(C8KP.A00(c8kp2, false, ((C189728wg) c8kp2.A06.A00.get()).A01(c8kp2.A00)));
            }
        } else if (c8kw.A0M) {
            C273418w.A0G(this.A0s);
            C0K4 c0k4 = this.A11;
            if (C175538Hh.A02(c0k4)) {
                AbstractC165627oS.A0d(this.A0n).DAQ(34);
                A05(1.0f);
            } else {
                if (this.A0J == null) {
                    A03();
                }
                A05(1.0f);
                A06(this.A0D);
            }
            ((C1918191y) C273418w.A0D(this.A0r)).A03(AbstractC165607oQ.A0C(c0k4), true);
        }
        if (!c8kw.A0R || this.A09 == null) {
            LithoView lithoView2 = this.A0E;
            if (lithoView2 != null) {
                lithoView2.setVisibility(8);
            }
        } else {
            if (this.A0E == null) {
                this.A0E = new LithoView(getContext(), (AttributeSet) null);
                ViewGroup.MarginLayoutParams marginLayoutParamsA0I = AbstractC165647oU.A0I(this);
                LinearLayout linearLayout = this.A09;
                if (linearLayout != null) {
                    linearLayout.addView(this.A0E, 0, marginLayoutParamsA0I);
                }
            }
            LithoView lithoView3 = this.A0E;
            if (lithoView3 != null) {
                lithoView3.setVisibility(0);
            }
            LithoView lithoView4 = this.A0E;
            if (lithoView4 != null) {
                C9JX c9jxA05 = C9PZ.A05(lithoView4.A0A);
                c9jxA05.A01.A01 = AbstractC165607oQ.A0C(this.A11);
                c9jxA05.A02.set(1);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0q);
                C9PZ c9pz = c9jxA05.A01;
                c9pz.A02 = migColorSchemeA0o;
                c9jxA05.A02.set(0);
                c9pz.A00 = C8r4.A00(this, 28);
                lithoView4.A11(c9jxA05.A2N());
            }
        }
        C43961wV c43961wV2 = this.A0V;
        if (c43961wV2 != null) {
            c43961wV2.A01();
        }
        C43961wV c43961wV3 = this.A0U;
        if (c43961wV3 != null && (viewA013 = c43961wV3.A01()) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewA013.getLayoutParams();
            C24750yX.A0K(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            int i2 = marginLayoutParams.leftMargin;
            int i3 = -c8kw.A0B;
            if (i2 != i3) {
                marginLayoutParams.leftMargin = i3;
                viewA013.setLayoutParams(marginLayoutParams);
            }
        }
        C43961wV c43961wV4 = this.A0Q;
        if (c43961wV4 != null) {
            if (c43961wV4.A05()) {
                if (this.A06 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (this.A03 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (this.A0M == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean z2 = c8kw.A0N;
                if (z2) {
                    InCallActionBar inCallActionBar2 = this.A0F;
                    if (C24750yX.A0R(inCallActionBar2 != null ? Float.valueOf(inCallActionBar2.getAlpha()) : null, 1.0f) || this.A0a) {
                    }
                } else {
                    InCallActionBar inCallActionBar3 = this.A0F;
                    if (z2) {
                        if (C24750yX.A0R(inCallActionBar3 != null ? Float.valueOf(inCallActionBar3.getAlpha()) : null, 1.0f) && this.A0Z) {
                            float f = z2 ? 1.0f : 0.0f;
                            View view = this.A06;
                            if (view != null && (viewPropertyAnimatorAnimate11 = view.animate()) != null) {
                                viewPropertyAnimatorAnimate11.cancel();
                            }
                            View view2 = this.A06;
                            if (view2 != null && (viewPropertyAnimatorAnimate10 = view2.animate()) != null && (viewPropertyAnimatorTranslationX4 = viewPropertyAnimatorAnimate10.translationX(getResources().getDimension(C01882._name_removed__res_0x7f190009) * ((-1.0f) + f))) != null) {
                                viewPropertyAnimatorTranslationX4.setInterpolator(this.A0k);
                            }
                            View view3 = this.A03;
                            if (view3 != null && (viewPropertyAnimatorAnimate9 = view3.animate()) != null) {
                                viewPropertyAnimatorAnimate9.cancel();
                            }
                            View view4 = this.A03;
                            if (view4 != null && (viewPropertyAnimatorAnimate8 = view4.animate()) != null && (viewPropertyAnimatorTranslationX3 = viewPropertyAnimatorAnimate8.translationX(getResources().getDimension(C01882._name_removed__res_0x7f190009) * ((-1.0f) + f))) != null) {
                                viewPropertyAnimatorTranslationX3.setInterpolator(this.A0k);
                            }
                            FbImageButton fbImageButton4 = this.A0M;
                            if (fbImageButton4 != null && (viewPropertyAnimatorAnimate7 = fbImageButton4.animate()) != null) {
                                viewPropertyAnimatorAnimate7.cancel();
                            }
                            FbImageButton fbImageButton5 = this.A0M;
                            if (fbImageButton5 != null && (viewPropertyAnimatorAnimate6 = fbImageButton5.animate()) != null && (viewPropertyAnimatorTranslationX2 = viewPropertyAnimatorAnimate6.translationX((-getResources().getDimension(C01882._name_removed__res_0x7f190009)) * ((-1.0f) + f))) != null) {
                                viewPropertyAnimatorTranslationX2.setInterpolator(this.A0k);
                            }
                            FbImageButton fbImageButton6 = this.A0L;
                            if (fbImageButton6 != null) {
                                ViewPropertyAnimator viewPropertyAnimatorAnimate12 = fbImageButton6.animate();
                                if (viewPropertyAnimatorAnimate12 != null) {
                                    viewPropertyAnimatorAnimate12.cancel();
                                }
                                FbImageButton fbImageButton7 = this.A0L;
                                if (fbImageButton7 != null && (viewPropertyAnimatorAnimate5 = fbImageButton7.animate()) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate5.translationX((-getResources().getDimension(C01882._name_removed__res_0x7f190009)) * ((-1.0f) + f))) != null) {
                                    viewPropertyAnimatorTranslationX.setInterpolator(this.A0k);
                                }
                            }
                            int height = c8kw.A02().top;
                            InCallActionBar inCallActionBar4 = this.A0F;
                            if (inCallActionBar4 != null) {
                                height = inCallActionBar4.getHeight();
                            }
                            int i4 = (int) (height * ((-1.0f) + f));
                            InCallActionBar inCallActionBar5 = this.A0F;
                            if (inCallActionBar5 != null && (viewPropertyAnimatorAnimate4 = inCallActionBar5.animate()) != null) {
                                viewPropertyAnimatorAnimate4.cancel();
                            }
                            this.A0Z = f == 0.0f;
                            this.A0a = f == 1.0f;
                            InCallActionBar inCallActionBar6 = this.A0F;
                            if (inCallActionBar6 != null && (viewPropertyAnimatorAnimate3 = inCallActionBar6.animate()) != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorAnimate3.translationY(i4)) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorTranslationY2.alpha(f)) != null && (interpolator = viewPropertyAnimatorAlpha2.setInterpolator(this.A0k)) != null) {
                                interpolator.setListener(this.A0i);
                            }
                            C43961wV c43961wV5 = this.A0W;
                            if (c43961wV5 != null && (viewA012 = c43961wV5.A01()) != null && (viewPropertyAnimatorAnimate2 = viewA012.animate()) != null) {
                                viewPropertyAnimatorAnimate2.cancel();
                            }
                            C43961wV c43961wV6 = this.A0W;
                            if (c43961wV6 != null && (viewA01 = c43961wV6.A01()) != null && (viewPropertyAnimatorAnimate = viewA01.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(f)) != null) {
                                viewPropertyAnimatorAlpha.setInterpolator(this.A0k);
                            }
                        }
                    } else {
                        if (!C24750yX.A0R(inCallActionBar3 != null ? Float.valueOf(inCallActionBar3.getAlpha()) : null, 1.0f) || this.A0Z) {
                            InCallActionBar inCallActionBar7 = this.A0F;
                            if (!C24750yX.A0R(inCallActionBar7 != null ? Float.valueOf(inCallActionBar7.getAlpha()) : null, 1.0f) && this.A0a) {
                            }
                        }
                    }
                }
            }
        }
        View view5 = this.A07;
        float f2 = this.A01;
        boolean z3 = c8kw.A0N;
        float f3 = z3 ? 1.0f : 0.0f;
        Animator.AnimatorListener animatorListener = this.A0j;
        if (f2 != f3) {
            float height2 = (this.A0F != null ? r0.getHeight() : 0) * ((-1.0f) + f3);
            if (view5 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate13 = view5.animate();
                if (viewPropertyAnimatorAnimate13 != null) {
                    viewPropertyAnimatorAnimate13.cancel();
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate14 = view5.animate();
                if (viewPropertyAnimatorAnimate14 != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate14.translationY(height2)) != null) {
                    viewPropertyAnimatorTranslationY.setListener(animatorListener);
                }
            }
            f2 = f3;
        }
        this.A01 = f2;
        int i5 = c8kw.A02;
        boolean z4 = i5 > 0;
        ViewGroup viewGroup2 = this.A08;
        Object tag = viewGroup2 != null ? viewGroup2.getTag(R.id._name_removed__res_0x7f0b0387) : null;
        if (!(tag instanceof Boolean) || tag == null || !tag.equals(Boolean.valueOf(z4)) || c8kw.A01 != this.A02) {
            int i6 = this.A02;
            int i7 = c8kw.A01;
            if (i6 != i7) {
                this.A02 = i7;
            }
        }
        boolean z5 = c8kw.A0M;
        if (!z5 || this.A0J == null) {
            C8J7 c8j7 = (C8J7) this.A0m.A00.get();
            if (c8j7.A02 != 0) {
                c8j7.A07(0);
            }
        }
        if (A09()) {
            dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190021);
            View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0079);
            if (viewFindViewById != null) {
                int measuredHeight = viewFindViewById.getMeasuredHeight();
                int i8 = AbstractC165617oR.A0N(this.A0m).A00;
                if (A09() && (i = measuredHeight - i8) < dimensionPixelSize && dimensionPixelSize > i8) {
                    dimensionPixelSize = i;
                }
            }
        } else {
            dimensionPixelSize = c8kw.A09;
        }
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0388);
        ViewGroup.LayoutParams layoutParams3 = viewA02.getLayoutParams();
        if (layoutParams3 != null && layoutParams3.height != dimensionPixelSize) {
            layoutParams3.height = dimensionPixelSize;
            viewA02.setLayoutParams(layoutParams3);
        }
        ViewGroup viewGroup3 = this.A08;
        if (viewGroup3 == null || (layoutParams = viewGroup3.getLayoutParams()) == null) {
            throw AnonymousClass001.A0O();
        }
        int i9 = c8kw.A00 + i5;
        int i10 = c8kw.A06;
        layoutParams.height = i9 + i10;
        ViewGroup viewGroup4 = this.A08;
        if (viewGroup4 != null) {
            viewGroup4.setLayoutParams(layoutParams);
        }
        ViewGroup viewGroup5 = this.A08;
        if (viewGroup5 != null) {
            viewGroup5.setTag(R.id._name_removed__res_0x7f0b0387, Boolean.valueOf(z4));
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        if (z3) {
            rect.top += ((C8J7) this.A0m.A00.get()).A00;
        }
        if (numA04 != C0RG.A01) {
            rect.right += c8kw.A04;
            int i11 = rect.bottom;
            if (z5) {
                rect.bottom = i11 + i10 + getResources().getDimensionPixelSize(2132345011);
                if (((C8GR) ((InterfaceC22289Aj9) this.A0n.A00.get())).A02 != 2) {
                    i11 = rect.bottom;
                    iMax = c8kw.A05;
                }
            } else {
                iMax = Math.max(((C8J7) this.A0m.A00.get()).A06(), c8kw.A03);
            }
            rect.bottom = i11 + iMax;
        }
        rect.bottom += i5;
        C8J7 c8j7A08 = C8GI.A08((C8GI) this.A12.getValue());
        if (!rect.equals(c8j7A08.A03)) {
            c8j7A08.A03 = rect;
            C8J7.A02(c8j7A08);
            Iterator it = c8j7A08.A0S.iterator();
            while (it.hasNext()) {
                ((AbstractC190188xX) it.next()).A00();
            }
            C8J7.A01(c8j7A08);
        }
        View view6 = this.A05;
        if ((view6 != null ? view6.getLayoutParams() : null) instanceof FrameLayout.LayoutParams) {
            View view7 = this.A05;
            ViewGroup.LayoutParams layoutParams4 = view7 != null ? view7.getLayoutParams() : null;
            C24750yX.A0K(layoutParams4, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) layoutParams4;
            if (c8kw.A0U) {
                layoutParams5.gravity = 8388629;
                C273418w.A0G(this.A0z);
                Rect rectA02 = c8kw.A02();
                C24750yX.A0C(rectA02);
                Point pointA01 = c8kw.A01();
                C24750yX.A0C(pointA01);
                Tg6 tg6A00 = TNq.A00(pointA01, rectA02);
                ((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin = ((AbstractC58313T9a.A02 + tg6A00.B4l()) - tg6A00.A04.right) + tg6A00.B4g();
                ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin = 0;
            } else {
                layoutParams5.gravity = 81;
                ((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin = 0;
                Rect rectA022 = c8kw.A02();
                ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin = (rectA022.left + rectA022.right) / 2;
            }
        }
        C43961wV c43961wV7 = this.A0Q;
        if (c43961wV7 != null) {
            c43961wV7.A01();
        }
        ThreadNameView threadNameView = this.A0K;
        if (threadNameView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C53062Yh c53062Yh = c8kw.A0G;
        threadNameView.A09(c53062Yh);
        ThreadNameView threadNameView2 = this.A0K;
        if (threadNameView2 != null) {
            threadNameView2.setVisibility(c53062Yh != null ? 0 : 8);
        }
        if (this.A03 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A04 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A0O == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A0M == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A0N == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i12 = c8kw.A07;
        if (i12 != 0) {
            String string = getResources().getString(i12);
            C24750yX.A0C(string);
            FbImageButton fbImageButton8 = this.A0L;
            if (fbImageButton8 != null) {
                fbImageButton8.setContentDescription(string);
            }
        }
        String str = c8kw.A0I;
        if (str == null || str.length() == 0) {
            FbTextView fbTextView2 = this.A0O;
            if (fbTextView2 != null) {
                fbTextView2.setVisibility(8);
            }
        } else {
            FbTextView fbTextView3 = this.A0O;
            if (fbTextView3 != null) {
                fbTextView3.setText(str);
            }
            FbTextView fbTextView4 = this.A0O;
            if (fbTextView4 != null) {
                EnumC34131dQ enumC34131dQ = c8kw.A0E;
                if (enumC34131dQ == null) {
                    drawableA09 = null;
                } else {
                    drawableA09 = AbstractC165617oR.A0D(this.A0v).A09(enumC34131dQ);
                    Resources resourcesA08 = AbstractC165607oQ.A08(this);
                    drawableA09.setBounds(0, 0, AbstractC81593qX.A03(resourcesA08), AbstractC81593qX.A03(resourcesA08));
                }
                fbTextView4.setCompoundDrawables(drawableA09, null, null, null);
            }
            FbTextView fbTextView5 = this.A0O;
            if (fbTextView5 != null) {
                fbTextView5.setVisibility(0);
            }
            float f4 = AbstractC165617oR.A0A(getContext()).fontScale;
            C273418w.A0G(this.A0y);
            FbTextView fbTextView6 = this.A0O;
            C24750yX.A0K(fbTextView6, "null cannot be cast to non-null type com.facebook.resources.ui.FbTextView");
            C24750yX.A0G(fbTextView6, 0);
            fbTextView6.setTextSize(12.0f / ((float) Math.pow(f4, 0.800000011920929d)));
        }
        String str2 = c8kw.A0J;
        if (str2 == null || str2.length() == 0) {
            FbTextView fbTextView7 = this.A0N;
            if (fbTextView7 != null) {
                fbTextView7.setVisibility(8);
            }
        } else {
            FbTextView fbTextView8 = this.A0N;
            if (fbTextView8 != null) {
                fbTextView8.setText(str2);
            }
            FbTextView fbTextView9 = this.A0N;
            if (fbTextView9 != null) {
                fbTextView9.setVisibility(0);
            }
        }
        FbTextView fbTextView10 = this.A0O;
        if ((fbTextView10 == null || fbTextView10.getVisibility() != 0) && ((fbTextView = this.A0N) == null || fbTextView.getVisibility() != 0)) {
            View view8 = this.A04;
            if (view8 != null) {
                view8.setVisibility(8);
            }
        } else {
            View view9 = this.A04;
            if (view9 != null) {
                view9.setVisibility(0);
            }
        }
        A08(c8kw);
        boolean z6 = c8kw.A0P;
        if (z6 != this.A0b) {
            this.A0b = z6;
            if (z6) {
                C0K4 c0k42 = this.A10;
                removeCallbacks((Runnable) c0k42.getValue());
                postDelayed((Runnable) c0k42.getValue(), 2000L);
            } else if (this.A0Y) {
                this.A0Y = false;
                C78343kV.A03.A05("ActiveCallControls", "MESSENGER AUDIO RE-ENABLED BY SYSTEM", new Object[0]);
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = this.A0B;
                if (dialogInterfaceC37358Hog != null) {
                    dialogInterfaceC37358Hog.dismiss();
                }
                if (!isShown()) {
                    Context context = getContext();
                    AbstractC165607oQ.A1G(context, C18O.A0f(context, getResources().getString(2132026101), 2132031984), 1);
                }
            }
        }
        boolean z7 = c8kw.A0Y;
        C43961wV c43961wV8 = this.A0S;
        if (z7) {
            if (c43961wV8 != null) {
                c43961wV8.A04();
            }
        } else if (c43961wV8 != null && c43961wV8.A05()) {
            c43961wV8.A00.setVisibility(4);
            InterfaceC76263er interfaceC76263er = c43961wV8.A03;
            if (interfaceC76263er != null) {
                interfaceC76263er.C8L();
            }
        }
        C43961wV c43961wV9 = this.A0R;
        if (c43961wV9 != null) {
            if (c8kw.A0Z) {
                c43961wV9.A04();
            } else {
                c43961wV9.A03();
            }
        }
        boolean z8 = c8kw.A0a;
        String string2 = null;
        C43961wV c43961wV10 = this.A0T;
        if (z8) {
            if (c43961wV10 != null) {
                c43961wV10.A04();
            }
            C43961wV c43961wV11 = this.A0T;
            if (c43961wV11 != null && (lithoView = (LithoView) c43961wV11.A01()) != null) {
                C9JX c9jxA052 = C9PZ.A05(lithoView.A0A);
                c9jxA052.A01.A01 = AbstractC165607oQ.A0C(this.A11);
                c9jxA052.A02.set(1);
                MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(this.A0q);
                C9PZ c9pz2 = c9jxA052.A01;
                c9pz2.A02 = migColorSchemeA0o2;
                c9jxA052.A02.set(0);
                c9pz2.A00 = C8r4.A00(this, 27);
                lithoView.A11(c9jxA052.A2N());
            }
        } else if (c43961wV10 != null) {
            c43961wV10.A03();
        }
        boolean z9 = c8kw.A0S;
        FbImageButton fbImageButton9 = this.A0M;
        if (fbImageButton9 != null) {
            fbImageButton9.setVisibility(z9 ? 0 : 8);
        }
        if (!z9) {
            return;
        }
        MsgrCallControlsView msgrCallControlsView = this.A0G;
        if (msgrCallControlsView != null) {
            c176178Kg = (C176178Kg) msgrCallControlsView.A07.getValue();
            if (c176178Kg != null) {
                InterfaceC22125Ag9 interfaceC22125Ag9A00 = ((C189978xB) c176178Kg.A0c.getValue()).A00();
                BTS bts = (C176178Kg.A03(c176178Kg) ? interfaceC22125Ag9A00.BN7() : interfaceC22125Ag9A00.AZw()).A01;
                ags = null;
                if ((bts != null ? bts.A01 : null) != C0RG.A0C && bts != null) {
                    ags = (AGS) bts.A00;
                }
            }
            fbImageButton = this.A0M;
            if (fbImageButton != null) {
                fbImageButton.setImageDrawable(ags != null ? ags.Alx() : null);
            }
            if (ags != null && (numAlw = ags.Alw()) != null) {
                string2 = getResources().getString(numAlw.intValue());
            }
            fbImageButton2 = this.A0M;
            if (fbImageButton2 != null) {
                fbImageButton2.setContentDescription(string2);
            }
            fbImageButton3 = this.A0M;
            if (fbImageButton3 == null) {
                fbImageButton3.setOnClickListener(new A7j(c176178Kg, ags, 10));
                return;
            }
            return;
        }
        c176178Kg = null;
        ags = null;
        fbImageButton = this.A0M;
        if (fbImageButton != null) {
        }
        if (ags != null) {
            string2 = getResources().getString(numAlw.intValue());
        }
        fbImageButton2 = this.A0M;
        if (fbImageButton2 != null) {
        }
        fbImageButton3 = this.A0M;
        if (fbImageButton3 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0179 A[Catch: all -> 0x01d8, TRY_LEAVE, TryCatch #5 {all -> 0x01d8, blocks: (B:93:0x0065, B:95:0x006b, B:108:0x00fa, B:112:0x0101, B:149:0x01d1, B:150:0x01d7, B:119:0x0129, B:121:0x012f, B:123:0x013a, B:147:0x01c9, B:136:0x0173, B:138:0x0179, B:140:0x01b9, B:144:0x01c0, B:122:0x0132, B:125:0x013f, B:96:0x006e, B:98:0x0080, B:100:0x009e, B:101:0x00a8, B:103:0x00d8, B:104:0x00dd, B:106:0x00e5, B:107:0x00ee, B:110:0x00ff, B:139:0x017c, B:142:0x01be), top: B:163:0x0065, inners: #0, #1, #6 }] */
    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        C51176Olb c51176OlbA01;
        C51176Olb c51176OlbA012;
        C1918792e c1918792e;
        C1YE c1ye;
        long j;
        C51176Olb c51176OlbA013;
        boolean zA0F;
        int iA06 = C0DX.A06(-852129655);
        super.onAttachedToWindow();
        A04();
        ((C40601pw) this.A0x.A00.get()).A02(this.A16);
        ((C8r3) this.A12.getValue()).A0Z(this);
        C51176Olb c51176OlbA014 = A01();
        if (c51176OlbA014 == null || !c51176OlbA014.A05()) {
            c51176OlbA01 = A01();
            if (c51176OlbA01 != null && c51176OlbA01.A04() && (c51176OlbA012 = A01()) != null) {
                ViewStub viewStub = (ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09d6);
                c1918792e = c51176OlbA012.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                c1ye = c1918792e.A04;
                c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "onDebugViewAttachedToWindow");
                if (C1918792e.A00(c1918792e)) {
                    AbstractC165617oR.A1Q(c1ye, "onDebugViewAttachedToWindow", atomicIntegerA15);
                    try {
                        try {
                            HeraMessengerPluginImplementation heraMessengerPluginImplementation = c1918792e.A05;
                            C24750yX.A0G(viewStub, 0);
                            C207459sy c207459sy = new C207459sy();
                            c207459sy.A01 = new C50876OgD(heraMessengerPluginImplementation, 2);
                            viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e027e);
                            c207459sy.A00 = (TextView) viewStub.inflate().findViewById(R.id._name_removed__res_0x7f0b066f);
                            c207459sy.A02 = AbstractC42681u7.A02(null, null, new C22689App(c207459sy, null, 2), AbstractC43061un.A01(AbstractC43031uk.A05(false)), 3);
                            heraMessengerPluginImplementation.A01 = c207459sy;
                            C18P.A18(c1ye);
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
            }
            C0DX.A0C(-915843219, iA06);
            return;
        }
        C78343kV.A03.A05("ActiveCallControls", "Attaching WARP Plugin CameraToggle", new Object[0]);
        C51176Olb c51176OlbA015 = A01();
        if (c51176OlbA015 != null) {
            ViewStub viewStub2 = (ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09d7);
            Context context = getContext();
            C1918792e c1918792e2 = c51176OlbA015.A00.A00;
            AtomicInteger atomicIntegerA152 = C18N.A15();
            c1ye = c1918792e2.A04;
            c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "onToggleButtonAttachedToWindow");
            try {
                if (C1918792e.A00(c1918792e2)) {
                    AbstractC165617oR.A1Q(c1ye, "onToggleButtonAttachedToWindow", atomicIntegerA152);
                    try {
                        try {
                            HeraMessengerPluginImplementation heraMessengerPluginImplementation2 = c1918792e2.A05;
                            C24750yX.A0G(viewStub2, 0);
                            C24750yX.A0G(context, 1);
                            C0K4 c0k4 = heraMessengerPluginImplementation2.A0a;
                            C51240OoF c51240OoF = (C51240OoF) c0k4.getValue();
                            if (c51240OoF != null) {
                                WarpLog.Companion.m478d(AbstractC50862Ofx.A00(13), "Inflating SupToggleView");
                                QZV qzv = c51240OoF.A08;
                                QPJ qpj = new QPJ(context, c51240OoF);
                                viewStub2.setLayoutResource(C01932._name_removed__res_0x7f1e0773);
                                SupToggle supToggle = qzv.A02;
                                if (supToggle != null) {
                                    supToggle.A04.setOnClickListener(null);
                                    supToggle.A03.setOnClickListener(null);
                                }
                                View viewInflate = viewStub2.inflate();
                                C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.wearable.mediastream.layouts.SupToggle");
                                SupToggle supToggle2 = (SupToggle) viewInflate;
                                qzv.A02 = supToggle2;
                                supToggle2.A0C.setVisibility(8);
                                qzv.A01 = qpj;
                                supToggle2.A04.setOnClickListener(C8r4.A00(qpj, 34));
                                supToggle2.A03.setOnClickListener(C8r4.A00(qpj, 35));
                                if (!SUPToggleState.viewVisible) {
                                    SUPToggleState.viewVisible = true;
                                    C51240OoF.A01(c51240OoF);
                                }
                            }
                            C51240OoF c51240OoF2 = (C51240OoF) c0k4.getValue();
                            if (c51240OoF2 != null) {
                                c51240OoF2.A03 = new C30379EKm(heraMessengerPluginImplementation2, 12);
                            }
                            AbstractC42681u7.A02(null, null, new C22556Anb(viewStub2, heraMessengerPluginImplementation2, (InterfaceC09350Kg) null, 38), heraMessengerPluginImplementation2.A0c, 3);
                            C18P.A18(c1ye);
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                    }
                }
                c1ye.A00();
                c51176OlbA013 = A01();
                if (c51176OlbA013 == null) {
                    Context context2 = getContext();
                    C1918792e c1918792e3 = c51176OlbA013.A00.A00;
                    AtomicInteger atomicIntegerA153 = C18N.A15();
                    c1ye = c1918792e3.A04;
                    c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "onActivityContextAvailable");
                    if (C1918792e.A00(c1918792e3)) {
                        AbstractC165617oR.A1Q(c1ye, "onActivityContextAvailable", atomicIntegerA153);
                        try {
                            try {
                                HeraMessengerPluginImplementation heraMessengerPluginImplementation3 = c1918792e3.A05;
                                C24750yX.A0G(context2, 0);
                                HeraMessengerPluginImplementation.A04(context2, heraMessengerPluginImplementation3);
                                C18P.A18(c1ye);
                            } catch (Exception e3) {
                                throw e3;
                            }
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                        }
                    }
                    c1ye.A00();
                    c51176OlbA01 = A01();
                    if (c51176OlbA01 != null) {
                        ViewStub viewStub3 = (ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09d6);
                        c1918792e = c51176OlbA012.A00.A00;
                        AtomicInteger atomicIntegerA154 = C18N.A15();
                        c1ye = c1918792e.A04;
                        c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "onDebugViewAttachedToWindow");
                        if (C1918792e.A00(c1918792e)) {
                        }
                    }
                    C0DX.A0C(-915843219, iA06);
                    return;
                }
            } finally {
                c1ye.A00();
            }
        } else {
            c51176OlbA013 = A01();
            if (c51176OlbA013 == null) {
            }
        }
        C0CT.A00(j, 820237276);
        throw th;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        post(new RunnableC36500HVu(this, true));
        C8GI c8gi = (C8GI) this.A12.getValue();
        if (((C8GR) C8GI.A07(c8gi)).A05 == 4 && AbstractC165617oR.A0A(c8gi.A06).orientation == 1) {
            C8GI.A08(c8gi).A0A(C0RG.A01);
        }
        C8KV c8kvA06 = C8GI.A06(c8gi);
        c8kvA06.A03 = C8GI.A01(c8gi);
        c8kvA06.A04 = C8GI.A02(c8gi);
        c8kvA06.A0U = ((C8HQ) ((InterfaceC22287Aj7) c8gi.A0T.A00.get())).A02 == 4 && AbstractC165617oR.A0A(c8gi.A06).orientation == 2;
        C8KW.A00(c8kvA06, c8gi);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C51176Olb c51176OlbA01;
        C1YE c1ye;
        int iA06 = C0DX.A06(-1437740898);
        setOnSystemUiVisibilityChangeListener(null);
        C8r3.A0R(this.A12);
        try {
            C56343S1r.A02(this.A08);
        } catch (NullPointerException e) {
            C78343kV.A03.A03("ActiveCallControls", "TransitionManager error", e, C18N.A1Z());
        }
        C0M4 c0m4 = this.A0x.A00;
        ((C40601pw) c0m4.get()).A03(this.A16);
        this.A11.getValue();
        if (!C18N.A1X(C1CO.A08(), 36320949286552556L)) {
            C95544dg c95544dg = this.A18.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            c1ye = c95544dg.A01;
            c1ye.A05("messaging.sup.videocalling.SUPVideoCallingSpec", "onDetachedFromWindow");
            try {
                if (C95544dg.A00(c95544dg)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04(AbstractC93724aA.A00(176), "onDetachedFromWindow");
                    try {
                        try {
                            Context context = SUPVideoCallingImpl.A00;
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } finally {
                    }
                }
                c1ye.A00();
                ((C40601pw) c0m4.get()).A03(this.A17);
            } finally {
                c1ye.A00();
            }
        }
        C51176Olb c51176OlbA012 = A01();
        if (c51176OlbA012 != null && c51176OlbA012.A05()) {
            C51176Olb c51176OlbA013 = A01();
            if (c51176OlbA013 != null) {
                C1918792e c1918792e = c51176OlbA013.A00.A00;
                AtomicInteger atomicIntegerA152 = C18N.A15();
                c1ye = c1918792e.A04;
                c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "onToggleButtonDetachedFromWindow");
                if (C1918792e.A00(c1918792e)) {
                    AbstractC165617oR.A1Q(c1ye, "onToggleButtonDetachedFromWindow", atomicIntegerA152);
                    try {
                        try {
                            C51240OoF c51240OoF = (C51240OoF) c1918792e.A05.A0a.getValue();
                            if (c51240OoF != null) {
                                c51240OoF.A08.A00();
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    } catch (Exception e3) {
                        throw e3;
                    }
                }
                c1ye.A00();
            }
            C51176Olb c51176OlbA014 = A01();
            if (c51176OlbA014 != null) {
                C1918792e c1918792e2 = c51176OlbA014.A00.A00;
                AtomicInteger atomicIntegerA153 = C18N.A15();
                c1ye = c1918792e2.A04;
                c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "onActivityContextUnavailable");
                if (C1918792e.A00(c1918792e2)) {
                    AbstractC165617oR.A1Q(c1ye, "onActivityContextUnavailable", atomicIntegerA153);
                    try {
                        try {
                            HeraMessengerPluginImplementation.A04(null, c1918792e2.A05);
                        } finally {
                        }
                    } catch (Exception e4) {
                        throw e4;
                    }
                }
                c1ye.A00();
            }
        }
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = this.A0B;
        if (dialogInterfaceC37358Hog != null) {
            dialogInterfaceC37358Hog.dismiss();
        }
        this.A0B = null;
        C51176Olb c51176OlbA015 = A01();
        if (c51176OlbA015 != null && c51176OlbA015.A04() && (c51176OlbA01 = A01()) != null) {
            C1918792e c1918792e3 = c51176OlbA01.A00.A00;
            AtomicInteger atomicIntegerA154 = C18N.A15();
            c1ye = c1918792e3.A04;
            c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "onDebugViewDetachedFromWindow");
            if (C1918792e.A00(c1918792e3)) {
                AbstractC165617oR.A1Q(c1ye, "onDebugViewDetachedFromWindow", atomicIntegerA154);
                try {
                    try {
                        C207459sy c207459sy = c1918792e3.A05.A01;
                        if (c207459sy != null) {
                            InterfaceC880948m interfaceC880948m = c207459sy.A02;
                            if (interfaceC880948m != null) {
                                interfaceC880948m.ADv(null);
                            }
                            c207459sy.A02 = null;
                            c207459sy.A00 = null;
                            c207459sy.A01 = null;
                        }
                    } catch (Exception e5) {
                        throw e5;
                    }
                } finally {
                }
            }
        }
        super.onDetachedFromWindow();
        C0DX.A0C(1741944768, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveCallControls(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A11 = AnonymousClass016.A01(new C186648qN(this, 48));
        this.A0r = C273518x.A00(66440);
        this.A0z = C273318u.A00(164034);
        this.A0q = C273318u.A01(AbstractC93734aB.A0B(this), 66204);
        this.A0y = C273318u.A00(147967);
        this.A0v = AbstractC165607oQ.A0M();
        this.A0l = C273318u.A00(68186);
        this.A0o = AbstractC165647oU.A0M(this, 66858);
        this.A0p = AbstractC165647oU.A0M(this, 67894);
        this.A0s = C273318u.A00(66851);
        this.A0m = AbstractC165647oU.A0M(this, 66071);
        this.A0w = AbstractC165647oU.A0M(this, 66850);
        this.A0n = AbstractC165647oU.A0M(this, 68165);
        this.A0x = AbstractC165647oU.A0M(this, 68132);
        Integer num = C0RG.A0C;
        this.A12 = C186548qD.A00(num, this, 1);
        this.A0t = C273518x.A00(98308);
        this.A18 = C95364dN.A00(AbstractC165607oQ.A0C(this.A11));
        this.A0u = C273318u.A00(68401);
        this.A10 = AnonymousClass016.A00(num, new C186648qN(this, 47));
        this.A0k = new DecelerateInterpolator();
        this.A16 = new C188508ub(this, 0);
        this.A17 = new C188508ub(this, 1);
        this.A19 = new AbstractC36501HVv() { // from class: X.8KJ
            @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ViewGroup viewGroup;
                ActiveCallControls activeCallControls = this.A00;
                if ((!((C8IE) C273418w.A0D(activeCallControls.A0p)).A0K || activeCallControls.A00 == 0.0f) && (viewGroup = activeCallControls.A08) != null) {
                    viewGroup.setVisibility(8);
                }
            }
        };
        this.A13 = new C189828wt(this, 1);
        this.A0j = new C189828wt(this, 3);
        this.A14 = new AnimatorListenerAdapter() { // from class: X.8KK
            public boolean A00;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.A00 = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C43961wV c43961wV;
                View viewA01;
                if (this.A00 || (c43961wV = this.A01.A0X) == null || (viewA01 = c43961wV.A01()) == null) {
                    return;
                }
                viewA01.setVisibility(8);
            }
        };
        this.A15 = new View.OnSystemUiVisibilityChangeListener() { // from class: X.8KL
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i2) {
                boolean zA1O = AnonymousClass001.A1O(i2 & 4);
                C8GI c8gi = (C8GI) this.A00.A12.getValue();
                Integer num2 = (AbstractC165627oS.A0f(c8gi.A0B).A07 || zA1O) ? C0RG.A00 : C0RG.A01;
                if (C8GI.A08(c8gi).A07 != num2) {
                    C8GI.A08(c8gi).A0A(num2);
                    C8GI.A0F(c8gi);
                }
            }
        };
        this.A0i = new C189828wt(this, 2);
        A02();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveCallControls(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A11 = AnonymousClass016.A01(new C186648qN(this, 48));
        this.A0r = C273518x.A00(66440);
        this.A0z = C273318u.A00(164034);
        Context context2 = getContext();
        C24750yX.A0C(context2);
        this.A0q = C273318u.A01(context2, 66204);
        this.A0y = C273318u.A00(147967);
        this.A0v = C273518x.A00(16710);
        this.A0l = C273318u.A00(68186);
        this.A0o = AbstractC29061Hl.A02((AnonymousClass473) this.A11.getValue(), 66858);
        this.A0p = AbstractC29061Hl.A02((AnonymousClass473) this.A11.getValue(), 67894);
        this.A0s = C273318u.A00(66851);
        this.A0m = AbstractC29061Hl.A02((AnonymousClass473) this.A11.getValue(), 66071);
        this.A0w = AbstractC29061Hl.A02((AnonymousClass473) this.A11.getValue(), 66850);
        this.A0n = AbstractC29061Hl.A02((AnonymousClass473) this.A11.getValue(), 68165);
        this.A0x = AbstractC29061Hl.A02((AnonymousClass473) this.A11.getValue(), 68132);
        Integer num = C0RG.A0C;
        this.A12 = AnonymousClass016.A00(num, new C186548qD(this, 1));
        this.A0t = C273518x.A00(98308);
        this.A18 = C95364dN.A00((FbUserSession) this.A11.getValue());
        this.A0u = C273318u.A00(68401);
        this.A10 = AnonymousClass016.A00(num, new C186648qN(this, 47));
        this.A0k = new DecelerateInterpolator();
        this.A16 = new C188508ub(this, 0);
        this.A17 = new C188508ub(this, 1);
        this.A19 = new AbstractC36501HVv() { // from class: X.8KJ
            @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ViewGroup viewGroup;
                ActiveCallControls activeCallControls = this.A00;
                if ((!((C8IE) C273418w.A0D(activeCallControls.A0p)).A0K || activeCallControls.A00 == 0.0f) && (viewGroup = activeCallControls.A08) != null) {
                    viewGroup.setVisibility(8);
                }
            }
        };
        this.A13 = new C189828wt(this, 1);
        this.A0j = new C189828wt(this, 3);
        this.A14 = new AnimatorListenerAdapter() { // from class: X.8KK
            public boolean A00;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.A00 = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C43961wV c43961wV;
                View viewA01;
                if (this.A00 || (c43961wV = this.A01.A0X) == null || (viewA01 = c43961wV.A01()) == null) {
                    return;
                }
                viewA01.setVisibility(8);
            }
        };
        this.A15 = new View.OnSystemUiVisibilityChangeListener() { // from class: X.8KL
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i2) {
                boolean zA1O = AnonymousClass001.A1O(i2 & 4);
                C8GI c8gi = (C8GI) this.A00.A12.getValue();
                Integer num2 = (AbstractC165627oS.A0f(c8gi.A0B).A07 || zA1O) ? C0RG.A00 : C0RG.A01;
                if (C8GI.A08(c8gi).A07 != num2) {
                    C8GI.A08(c8gi).A0A(num2);
                    C8GI.A0F(c8gi);
                }
            }
        };
        this.A0i = new C189828wt(this, 2);
        A02();
    }
}
