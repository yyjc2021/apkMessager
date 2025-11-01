package com.facebook.chatheads.view.bubble;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.view.ChatHeadsFullView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56630SMn;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1FJ;
import p000X.C1GO;
import p000X.C1II;
import p000X.C1IT;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C36748Hcc;
import p000X.C44B;
import p000X.C58332TAg;
import p000X.C58814Td8;
import p000X.C865641e;
import p000X.C97074gd;
import p000X.ECG;
import p000X.Ff9;
import p000X.HTL;
import p000X.InterfaceC60144UAm;
import p000X.JXW;
import p000X.LWD;
import p000X.SLi;
import p000X.SUL;
import p000X.T9u;
import p000X.T9v;
import p000X.UB0;

/* loaded from: classes11.dex */
public class BubbleView extends CustomFrameLayout implements C44B {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public ViewGroup A05;
    public ImageView A06;
    public SUL A07;
    public InterfaceC60144UAm A08;
    public C36748Hcc A09;
    public T9v A0A;
    public C1II A0B;
    public HTL A0C;
    public Ff9 A0D;
    public C58332TAg A0E;
    public C113475Ty A0F;
    public SettableFuture A0G;
    public boolean A0H;
    public boolean A0I;
    public C113465Tw A0J;
    public boolean A0K;
    public final C1IT A0L;
    public final Map A0M;
    public final T9u A0N;
    public final C0M4 A0O;
    public final C0M4 A0P;
    public static final C865641e A0R = C865641e.A03(150.0d, 12.0d);
    public static final C865641e A0Q = C865641e.A03(65.0d, 8.5d);

    public BubbleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0M = AnonymousClass001.A0w();
        this.A0O = C271818c.A00(114840);
        this.A0P = C271818c.A00(49159);
        this.A0L = (C1IT) C272118f.A01(67028);
        this.A07 = SUL.UNSET;
        this.A0N = new T9u(this);
        this.A0H = ECG.A1a(C1CO.A08(), 36315146783565359L);
        this.A0B = (C1II) AbstractC272018e.A05(66940);
        this.A0J = (C113465Tw) C272118f.A01(67306);
        this.A0C = AbstractC36435HSq.A0s(458);
        A04(AbstractC93754aD.A0N(context), this);
        this.A0I = false;
        this.A0A = new T9v(this);
    }

    public static PointF A00(BubbleView bubbleView, int i) {
        int dimensionPixelOffset = bubbleView.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190085) / 2;
        InterfaceC60144UAm interfaceC60144UAm = bubbleView.A08;
        PointF pointFB37 = interfaceC60144UAm != null ? interfaceC60144UAm.B37(i) : new PointF(0.0f, 0.0f);
        float f = dimensionPixelOffset;
        pointFB37.x += f;
        pointFB37.y += f;
        return pointFB37;
    }

    public static ListenableFuture A01(BubbleView bubbleView, boolean z) {
        if (!bubbleView.A0I) {
            SettableFuture settableFuture = bubbleView.A0G;
            return settableFuture == null ? C1FJ.A01 : settableFuture;
        }
        bubbleView.A03(AbstractC36439HSu.A0I(bubbleView));
        SettableFuture settableFuture2 = bubbleView.A0G;
        if (settableFuture2 != null) {
            settableFuture2.cancel(false);
        }
        C58332TAg c58332TAg = bubbleView.A0E;
        if (c58332TAg != null) {
            ChatHeadsFullView chatHeadsFullView = c58332TAg.A00;
            if (chatHeadsFullView.A0A != C0RG.A00) {
                ChatHeadsFullView.A02(chatHeadsFullView);
            }
            LifecycleRegistry lifecycleRegistry = chatHeadsFullView.A0L;
            if (lifecycleRegistry != null) {
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            }
        }
        UB0 ub0A0T = AbstractC56224RyX.A0T(bubbleView);
        if (ub0A0T != null) {
            ub0A0T.BrP();
        }
        C1GO c1go = bubbleView.A0B.A00;
        C28051Cd c28051Cd = C1GO.A0q;
        c1go.A0m = true;
        bubbleView.A0G = C18N.A0f();
        C113475Ty c113475Ty = bubbleView.A0F;
        if (c113475Ty != null) {
            c113475Ty.A09(A0Q);
            c113475Ty.A05 = true;
            c113475Ty.A07(0.0d);
            if (z || !bubbleView.A0K || !bubbleView.A0H) {
                C113475Ty c113475Ty2 = bubbleView.A0F;
                c113475Ty2.A06(0.0d);
                c113475Ty2.A02();
            }
            if (bubbleView.A0F.A0C()) {
                bubbleView.A0G.set(null);
                A08(bubbleView);
            }
        }
        bubbleView.A0I = false;
        return bubbleView.A0G;
    }

    private void A02() {
        Resources resources = getResources();
        this.A01 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f070010);
        this.A00 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f07000f);
        this.A06 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0e24);
    }

    private void A03(FbUserSession fbUserSession) {
        if (this.A0F == null) {
            C113475Ty c113475Ty = new C113475Ty(this.A0J);
            c113475Ty.A09(A0R);
            c113475Ty.A02 = 0.004999999888241291d;
            c113475Ty.A00 = 0.004999999888241291d;
            c113475Ty.A0A(new SLi(fbUserSession, this));
            this.A0F = c113475Ty;
        }
    }

    public static void A04(FbUserSession fbUserSession, BubbleView bubbleView) {
        bubbleView.removeAllViewsInLayout();
        ViewGroup viewGroup = bubbleView.A05;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        bubbleView.A0T(R.layout._name_removed__res_0x7f0e000e);
        bubbleView.A05 = (ViewGroup) AbstractC07540Bh.A02(bubbleView, R.id._name_removed__res_0x7f0b058b);
        bubbleView.A03(fbUserSession);
        Resources resources = bubbleView.getResources();
        bubbleView.A03 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f070011);
        bubbleView.A04 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f070012);
        bubbleView.A09 = bubbleView.A0C.A04(bubbleView);
        if (bubbleView.A0H) {
            bubbleView.setScaleX(0.0f);
            bubbleView.setScaleY(0.0f);
            bubbleView.setAlpha(0.0f);
            bubbleView.A09.A01 = new C58814Td8(bubbleView);
        }
        bubbleView.A02();
        bubbleView.A02();
        bubbleView.A03 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f070011);
        bubbleView.A04 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f070012);
        bubbleView.A01 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f070010);
        bubbleView.A00 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f07000f);
    }

    public static void A05(FbUserSession fbUserSession, BubbleView bubbleView, boolean z) {
        if (bubbleView.A0I) {
            return;
        }
        SettableFuture settableFuture = bubbleView.A0G;
        if (settableFuture != null) {
            settableFuture.cancel(false);
        }
        bubbleView.A0I = true;
        bubbleView.A0G = C18N.A0f();
        bubbleView.A03(fbUserSession);
        UB0 ub0A0T = AbstractC56224RyX.A0T(bubbleView);
        if (ub0A0T != null) {
            ub0A0T.BrQ();
        }
        C113475Ty c113475Ty = bubbleView.A0F;
        if (c113475Ty != null) {
            c113475Ty.A09(A0R);
            c113475Ty.A05 = false;
            c113475Ty.A07(1.0d);
            if (z || !bubbleView.A0K || !bubbleView.A0H) {
                C113475Ty c113475Ty2 = bubbleView.A0F;
                c113475Ty2.A06(1.0d);
                c113475Ty2.A02();
            }
            if (bubbleView.A0F.A0C()) {
                A09(bubbleView);
                bubbleView.A0G.set(null);
            }
        }
    }

    public static void A06(SUL sul, BubbleView bubbleView) {
        Ff9 ff9;
        Map map = bubbleView.A0M;
        if (map.get(sul) != null || (ff9 = bubbleView.A0D) == null) {
            return;
        }
        UB0 ub0A00 = ff9.A00(bubbleView.getContext(), sul);
        if (ub0A00 == null) {
            throw C18P.A0d(sul, "Unknown content in position ", AnonymousClass001.A0k());
        }
        AbstractC56630SMn abstractC56630SMn = (AbstractC56630SMn) ub0A00;
        AbstractC22355AkG.A15(abstractC56630SMn, -1);
        abstractC56630SMn.A01 = bubbleView.A0A;
        bubbleView.A05.addView(abstractC56630SMn);
        map.put(sul, ub0A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A07(UB0 ub0, BubbleView bubbleView) {
        if (ub0 != 0) {
            bubbleView.A06.setColorFilter(((MigColorScheme) AbstractC272018e.A07(((View) ub0).getContext(), 66203)).BHB());
        }
    }

    public static void A08(BubbleView bubbleView) {
        UB0 ub0A0T = AbstractC56224RyX.A0T(bubbleView);
        if (ub0A0T != null) {
            ub0A0T.Bxw();
        }
        C1GO c1go = bubbleView.A0B.A00;
        C28051Cd c28051Cd = C1GO.A0q;
        if (!c1go.A0l && c1go.A0n) {
            c1go.A02 = ((ScheduledExecutorService) C273418w.A0D(c1go.A0J)).schedule(c1go.A0M, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
        }
        synchronized (c1go) {
            int i = c1go.A00;
            if (i > 0) {
                c1go.A00 = i - 1;
            }
        }
        c1go.A0m = false;
        c1go.A0n = false;
        c1go.A0i = C1GO.A00(c1go).now();
    }

    public static void A09(BubbleView bubbleView) {
        boolean zA0L;
        C58332TAg c58332TAg = bubbleView.A0E;
        if (c58332TAg != null) {
            ChatHeadsFullView chatHeadsFullView = c58332TAg.A00;
            LifecycleRegistry lifecycleRegistry = chatHeadsFullView.A0L;
            if (lifecycleRegistry != null) {
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            }
            Integer num = chatHeadsFullView.A0A;
            if (num == C0RG.A0C) {
                ChatHeadsFullView.A00(chatHeadsFullView);
            } else if (num == C0RG.A01) {
                ChatHeadsFullView.A01(chatHeadsFullView);
            }
        }
        UB0 ub0A0T = AbstractC56224RyX.A0T(bubbleView);
        if (ub0A0T != null) {
            ub0A0T.By4();
        }
        C1II c1ii = bubbleView.A0B;
        C1BN.A0A();
        C1GO c1go = c1ii.A00;
        C28051Cd c28051Cd = C1GO.A0q;
        synchronized (c1go) {
            zA0L = c1go.A0L();
            c1go.A00++;
        }
        ScheduledFuture scheduledFuture = c1go.A02;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            c1go.A02 = null;
        } else if (!zA0L) {
            C1GO.A01(c1go);
            c1go.A0d = C1GO.A00(c1go).now();
            c1go.A0e = C273418w.A00(c1go.A09);
        }
        c1go.A0m = false;
        c1go.A0n = true;
        c1go.A0j = C1GO.A00(c1go).now();
    }

    public static void A0A(BubbleView bubbleView) {
        C113475Ty c113475Ty = bubbleView.A0F;
        float f = c113475Ty != null ? (float) c113475Ty.A09.A00 : 0.0f;
        if (!bubbleView.A0H) {
            bubbleView.setTranslationX(f <= 0.0f ? 10000.0f : 0.0f);
            return;
        }
        bubbleView.setScaleX(f);
        bubbleView.setScaleY(f);
        bubbleView.setAlpha(Math.max(0.0f, Math.min(f, 1.0f)));
    }

    public static void A0B(BubbleView bubbleView) {
        C113475Ty c113475Ty;
        if (((C97074gd) bubbleView.A0P.get()).A03()) {
            C36748Hcc c36748Hcc = bubbleView.A09;
            if (!c36748Hcc.A03.A0C() || !c36748Hcc.A04.A0C() || ((c113475Ty = bubbleView.A0F) != null && !c113475Ty.A0C())) {
                ((JXW) bubbleView.A0O.get()).A01(bubbleView);
                return;
            }
        }
        ((JXW) bubbleView.A0O.get()).A00(bubbleView);
    }

    public static void A0C(BubbleView bubbleView, float f, float f2) {
        float fSignum = Math.signum(bubbleView.A01) * f;
        float fSignum2 = Math.signum(bubbleView.A00) * f2;
        bubbleView.A06.setTranslationX(fSignum - (r4 / 2));
        bubbleView.A06.setTranslationY(fSignum2 - (bubbleView.A00 / 2));
        bubbleView.setPivotX(f + bubbleView.A03);
        bubbleView.setPivotY(f2 + bubbleView.A04);
    }

    @Override // p000X.C44B
    public Map Ail() {
        UB0 ub0A0T = AbstractC56224RyX.A0T(this);
        if (ub0A0T instanceof C44B) {
            return ((C44B) ub0A0T).Ail();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C113475Ty c113475Ty = this.A0F;
        if (c113475Ty != null && c113475Ty.A0C() && c113475Ty.A01 == 1.0d) {
            try {
                return super.dispatchTouchEvent(motionEvent);
            } catch (NullPointerException unused) {
            }
        }
        return true;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1418793535);
        super.onAttachedToWindow();
        this.A0K = true;
        C0DX.A0C(-899786653, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1941520769);
        super.onDetachedFromWindow();
        this.A0K = false;
        AbstractC36439HSu.A1A(this);
        C113475Ty c113475Ty = this.A0F;
        if (c113475Ty != null) {
            c113475Ty.A01();
            this.A0F = null;
        }
        SettableFuture settableFuture = this.A0G;
        if (settableFuture != null) {
            settableFuture.cancel(false);
            this.A0G = null;
        }
        Map map = this.A0M;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            LWD lwd = (LWD) ((UB0) itA0u.next());
            if (lwd.A00 != null) {
                LWD.A08(lwd);
            }
        }
        map.clear();
        C0DX.A0C(-17929140, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            A0A(this);
        }
    }

    public BubbleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleView(Context context) {
        this(context, null);
    }
}
