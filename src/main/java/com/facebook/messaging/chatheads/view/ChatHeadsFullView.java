package com.facebook.messaging.chatheads.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.chatheads.view.ChatHeadCloseTargetView;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.common.p010ui.keyboard.CustomKeyboardLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.OverlayLayout;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC56224RyX;
import p000X.AbstractC76793hO;
import p000X.AbstractC93754aD;
import p000X.C0CO;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C131596Hk;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1c5;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C27801Bb;
import p000X.C4MP;
import p000X.C56319S0n;
import p000X.C56320S0o;
import p000X.C58326TAa;
import p000X.C58327TAb;
import p000X.C58328TAc;
import p000X.C58332TAg;
import p000X.C58764TcI;
import p000X.EGS;
import p000X.InterfaceC880348f;
import p000X.SLh;
import p000X.TF2;
import p000X.TXt;
import p000X.UB0;
import p000X.ViewTreeObserverOnDrawListenerC56278RzU;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class ChatHeadsFullView extends OverlayLayout implements InterfaceC880348f {
    public int A00;
    public int A01;
    public int A02;
    public View A03;
    public ChatHeadCloseTargetView A04;
    public C0M4 A05;
    public C58326TAa A06;
    public C58327TAb A07;
    public C58328TAc A08;
    public TF2 A09;
    public Integer A0A;
    public boolean A0B;
    public boolean A0C;
    public int A0D;
    public C1c5 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public ViewTreeObserverOnDrawListenerC56278RzU A0H;
    public final Rect A0I;
    public final ViewStub A0J;
    public final FrameLayout A0K;
    public final LifecycleRegistry A0L;
    public final BubbleView A0M;
    public final CustomKeyboardLayout A0N;
    public final Rect A0O;
    public final View A0P;
    public final LifecycleOwner A0Q;

    /* JADX WARN: Finally extract failed */
    public ChatHeadsFullView(Context context) {
        super(context);
        this.A0I = AbstractC36435HSq.A0Y();
        this.A0O = AbstractC36435HSq.A0Y();
        C58764TcI c58764TcI = new C58764TcI(this);
        this.A0Q = c58764TcI;
        this.A0F = C271918d.A00(714);
        this.A05 = C271818c.A00(16398);
        this.A0G = new C27801Bb(context, 67679);
        C1c5 c1c5 = (C1c5) C272118f.A01(66025);
        this.A0E = c1c5;
        c1c5.A00();
        if (C1CO.A06().Ac4(18310721188157547L)) {
            this.A0L = new LifecycleRegistry(c58764TcI, true);
            setTag(R.id._name_removed__res_0x7f0b1872, c58764TcI);
        } else {
            this.A0L = null;
        }
        setContentView(C01932._name_removed__res_0x7f1e055c);
        setId(R.id._name_removed__res_0x7f0b020c);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b01e5);
        this.A03 = viewA02;
        viewA02.setOnClickListener(new TXt(this, 7));
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        C4MP c4mp = (C4MP) this.A0F.get();
        View view = this.A03;
        AbstractC272018e.A0F(c4mp);
        try {
            TF2 tf2 = new TF2();
            tf2.A01 = fbUserSessionA0N;
            C113465Tw c113465Tw = (C113465Tw) C272118f.A01(67306);
            tf2.A00 = view;
            view.setAlpha(0.0f);
            C113475Ty c113475Ty = new C113475Ty(c113465Tw);
            c113475Ty.A09(TF2.A04);
            c113475Ty.A05 = true;
            c113475Ty.A00 = 0.005d;
            c113475Ty.A02 = 0.005d;
            c113475Ty.A0A(new SLh(tf2));
            tf2.A02 = c113475Ty;
            SettableFuture settableFutureA0f = C18N.A0f();
            tf2.A03 = settableFutureA0f;
            settableFutureA0f.set(null);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A09 = tf2;
            this.A0P = AbstractC07540Bh.A02(this, android.R.id.content);
            BubbleView bubbleView = (BubbleView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b032f);
            this.A0M = bubbleView;
            this.A0K = (FrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b043e);
            this.A0J = (ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0485);
            this.A0N = (CustomKeyboardLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b061b);
            bubbleView.A0E = new C58332TAg(this);
            Resources resources = getResources();
            this.A00 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f07000a);
            this.A0D = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
            this.A01 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19008f) + resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190002);
            this.A02 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190090) + resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190002);
            bubbleView.setVisibility(8);
            if (Build.VERSION.SDK_INT >= 29) {
                this.A0H = new ViewTreeObserverOnDrawListenerC56278RzU(this);
            }
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static void A00(ChatHeadsFullView chatHeadsFullView) {
        BubbleView bubbleView = chatHeadsFullView.A0M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bubbleView.A05.getLayoutParams();
        marginLayoutParams.topMargin = 0;
        bubbleView.A05.setLayoutParams(marginLayoutParams);
        bubbleView.A06.setVisibility(8);
        chatHeadsFullView.A0K.setVisibility(8);
    }

    public static void A01(ChatHeadsFullView chatHeadsFullView) {
        BubbleView bubbleView = chatHeadsFullView.A0M;
        bubbleView.A06.setVisibility(8);
        int i = chatHeadsFullView.A0D;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bubbleView.A05.getLayoutParams();
        marginLayoutParams.topMargin = i;
        bubbleView.A05.setLayoutParams(marginLayoutParams);
        chatHeadsFullView.A0C = true;
        chatHeadsFullView.setChildrenDrawingOrderEnabled(true);
        chatHeadsFullView.A0K.setForeground(new ColorDrawable(chatHeadsFullView.getContext().getColor(C01872._name_removed__res_0x7f180007)));
    }

    public static void A02(ChatHeadsFullView chatHeadsFullView) {
        BubbleView bubbleView = chatHeadsFullView.A0M;
        int i = chatHeadsFullView.A00;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bubbleView.A05.getLayoutParams();
        marginLayoutParams.topMargin = i;
        bubbleView.A05.setLayoutParams(marginLayoutParams);
        bubbleView.A06.setVisibility(0);
        FrameLayout frameLayout = chatHeadsFullView.A0K;
        frameLayout.setVisibility(0);
        chatHeadsFullView.A0C = false;
        chatHeadsFullView.setChildrenDrawingOrderEnabled(false);
        frameLayout.setForeground(null);
    }

    public static void A03(ChatHeadsFullView chatHeadsFullView) {
        Rect rect = chatHeadsFullView.A0I;
        int i = rect.left;
        Rect rect2 = chatHeadsFullView.A0O;
        int iMax = Math.max(i, rect2.left);
        int iMax2 = Math.max(rect.top, rect2.top);
        int iMax3 = Math.max(rect.right, rect2.right);
        View rootView = chatHeadsFullView.getRootView();
        WindowManager.LayoutParams layoutParams = rootView != null ? (WindowManager.LayoutParams) rootView.getLayoutParams() : null;
        boolean z = false;
        if (layoutParams != null && (layoutParams.softInputMode & 240) == 48) {
            z = true;
        }
        int iMax4 = rect.bottom;
        if (!z) {
            iMax4 = Math.max(iMax4, rect2.bottom);
        }
        chatHeadsFullView.A0M.setPadding(iMax, iMax2, iMax3, iMax4);
        chatHeadsFullView.A0P.setPadding(iMax, iMax2, iMax3, iMax4);
    }

    @Override // p000X.InterfaceC880348f
    public CustomKeyboardLayout AiH() {
        return this.A0N;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(this, getKeyDispatcherState(), this);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        this.A0O.set(rect);
        A03(this);
        return true;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.A0C) {
            View childAt = getChildAt(i2);
            BubbleView bubbleView = this.A0M;
            if (childAt == bubbleView) {
                return indexOfChild(this.A0K);
            }
            if (getChildAt(i2) == this.A0K) {
                return indexOfChild(bubbleView);
            }
        }
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(972105666);
        super.onAttachedToWindow();
        this.A0B = true;
        ViewTreeObserverOnDrawListenerC56278RzU viewTreeObserverOnDrawListenerC56278RzU = this.A0H;
        if (viewTreeObserverOnDrawListenerC56278RzU != null) {
            getViewTreeObserver().addOnDrawListener(viewTreeObserverOnDrawListenerC56278RzU);
        }
        C0DX.A0C(-1358231923, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1317579951);
        super.onDetachedFromWindow();
        this.A0B = false;
        ViewTreeObserverOnDrawListenerC56278RzU viewTreeObserverOnDrawListenerC56278RzU = this.A0H;
        if (viewTreeObserverOnDrawListenerC56278RzU != null) {
            getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC56278RzU);
        }
        C0DX.A0C(-63091898, iA06);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 && i != 82) {
            return false;
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        UB0 ub0A0T;
        if (!keyEvent.isTracking() || keyEvent.isCanceled()) {
            return false;
        }
        if (i != 4) {
            return i == 82 && (ub0A0T = AbstractC56224RyX.A0T(this.A0M)) != null && ub0A0T.CEr();
        }
        AbstractC36439HSu.A1A(this);
        UB0 ub0A0T2 = AbstractC56224RyX.A0T(this.A0M);
        if (ub0A0T2 != null && ub0A0T2.Bqr()) {
            return true;
        }
        C58326TAa c58326TAa = this.A06;
        String strA00 = AbstractC76793hO.A00(6);
        if (c58326TAa != null) {
            C56319S0n.A0Z(c58326TAa.A00);
            return true;
        }
        C58327TAb c58327TAb = this.A07;
        if (c58327TAb == null) {
            return false;
        }
        c58327TAb.A00.A17(strA00);
        return true;
    }

    @Override // com.facebook.widget.OverlayLayout, p000X.HTS, android.view.View
    public void onMeasure(int i, int i2) {
        Integer num;
        int size = View.MeasureSpec.getSize(i2);
        View view = this.A0P;
        int paddingTop = size - (view.getPaddingTop() + view.getPaddingBottom());
        ((C131596Hk) this.A0G.get()).A02(this, View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE), false);
        int iMax = 0;
        int iMax2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt != this.A0M && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                iMax = Math.max(iMax, childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
            }
            CustomKeyboardLayout customKeyboardLayout = this.A0N;
            if (childAt == customKeyboardLayout && getResources().getConfiguration().orientation == 1) {
                int measuredHeight = customKeyboardLayout.getVisibility() != 8 ? paddingTop - customKeyboardLayout.getMeasuredHeight() : paddingTop;
                if (hasWindowFocus()) {
                    int i4 = measuredHeight - this.A00;
                    boolean z = i4 <= this.A01;
                    boolean z2 = i4 <= this.A02;
                    num = C0RG.A00;
                    if (z) {
                        num = C0RG.A0C;
                    } else if (z2) {
                        num = C0RG.A01;
                    }
                    if (num != this.A0A) {
                        int iIntValue = num.intValue();
                        if (iIntValue == 0) {
                            A02(this);
                        } else if (iIntValue != 1) {
                            A00(this);
                        } else {
                            A01(this);
                        }
                    }
                } else {
                    Integer num2 = this.A0A;
                    num = C0RG.A00;
                    if (num2 == num) {
                    }
                    A02(this);
                }
                this.A0A = num;
            }
        }
        BubbleView bubbleView = this.A0M;
        if (bubbleView.getVisibility() != 8) {
            CustomKeyboardLayout customKeyboardLayout2 = this.A0N;
            measureChildWithMargins(bubbleView, i, 0, i2, customKeyboardLayout2.getVisibility() != 8 ? customKeyboardLayout2.getMeasuredHeight() : 0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) bubbleView.getLayoutParams();
            iMax = Math.max(iMax, bubbleView.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin);
            iMax2 = Math.max(iMax2, bubbleView.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin);
        }
        setMeasuredDimension(View.resolveSize(Math.max(iMax + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(iMax2 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        EGS egsA03;
        int iA06 = C0DX.A06(1652748177);
        C58328TAc c58328TAc = this.A08;
        if (c58328TAc != null) {
            C56319S0n c56319S0n = c58328TAc.A00;
            c56319S0n.A0F = null;
            C56319S0n.A0T(c56319S0n);
            loop0: while (C56319S0n.A03(c56319S0n) > c56319S0n.A07) {
                C56320S0o c56320S0o = c56319S0n.A19;
                int size = c56320S0o.A04.size();
                do {
                    size--;
                    if (size < 0) {
                        break loop0;
                    }
                    egsA03 = c56320S0o.A03(size);
                    C0CO.A02(egsA03);
                } while (C56319S0n.A13(c56319S0n, egsA03.A03));
                C56319S0n.A0o(c56319S0n, ImmutableList.m411of((Object) egsA03), "max_chathead_limit");
            }
            C56319S0n.A09(c56319S0n);
        }
        C0DX.A0C(-607079599, iA06);
    }
}
