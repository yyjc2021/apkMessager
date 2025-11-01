package com.facebook.messaging.threadview.overscroll.p069ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.List;
import p000X.AbstractC113385To;
import p000X.AbstractC29061Hl;
import p000X.AbstractC40721qH;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C0ID;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C113375Tn;
import p000X.C144346og;
import p000X.C144356oh;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C30359EJr;
import p000X.D29;
import p000X.E8I;
import p000X.InterfaceExecutorC879147r;
import p000X.L8H;
import p000X.LF5;
import p000X.MXJ;
import p000X.N0G;
import p000X.RunnableC50063OBb;
import p000X.Th4;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC48831Nbi;

/* loaded from: classes9.dex */
public final class OverScrollActionBehavior extends ViewOffsetBehavior implements E8I {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public Animator A0B;
    public Context A0C;
    public View A0D;
    public ViewTreeObserver.OnGlobalLayoutListener A0E;
    public Interpolator A0F;
    public C144356oh A0G;
    public OverScrollIndicator A0H;
    public MigColorScheme A0I;
    public ThreadThemeInfo A0J;
    public List A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;

    private final void A00() {
        if (this.A0H == null || this.A04 <= 0.0f) {
            return;
        }
        Animator animator = this.A0B;
        if (animator == null || !animator.isRunning()) {
            OverScrollIndicator overScrollIndicator = this.A0H;
            if (C24750yX.A0R(overScrollIndicator != null ? Float.valueOf(overScrollIndicator.getY()) : null, this.A04)) {
                return;
            }
            OverScrollIndicator overScrollIndicator2 = this.A0H;
            if (overScrollIndicator2 == null) {
                throw AnonymousClass001.A0O();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(overScrollIndicator2.getY(), this.A04);
            valueAnimatorOfFloat.setDuration(250L);
            valueAnimatorOfFloat.setInterpolator(this.A0F);
            valueAnimatorOfFloat.addUpdateListener(new LF5(this, overScrollIndicator2, 3));
            valueAnimatorOfFloat.addListener(new C30359EJr(this, 2));
            C0ID.A00(valueAnimatorOfFloat);
            this.A0B = valueAnimatorOfFloat;
        }
    }

    private final void A01(View view, CoordinatorLayout coordinatorLayout) {
        Number number;
        if (this.A0H == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.A0C);
            C24750yX.A0C(layoutInflaterFrom);
            View viewInflate = layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e05d0, (ViewGroup) coordinatorLayout, false);
            C24750yX.A0K(viewInflate, "null cannot be cast to non-null type androidx.appcompat.widget.ViewStubCompat");
            ViewStubCompat viewStubCompat = (ViewStubCompat) viewInflate;
            coordinatorLayout.addView(viewStubCompat);
            View viewA00 = viewStubCompat.A00();
            C24750yX.A0K(viewA00, "null cannot be cast to non-null type com.facebook.messaging.threadview.overscroll.ui.OverScrollIndicator");
            this.A0H = (OverScrollIndicator) viewA00;
            List list = this.A0K;
            if (list != null && (number = (Number) list.get(0)) != null) {
                A04(this, number.intValue());
            }
            OverScrollIndicator overScrollIndicator = this.A0H;
            if (overScrollIndicator != null) {
                ThreadThemeInfo threadThemeInfo = this.A0J;
                overScrollIndicator.A03 = threadThemeInfo != null ? Integer.valueOf(threadThemeInfo.A08) : null;
                OverScrollIndicator.A01(overScrollIndicator);
            }
            OverScrollIndicator overScrollIndicator2 = this.A0H;
            if (overScrollIndicator2 != null) {
                overScrollIndicator2.A01 = this.A0I;
                overScrollIndicator2.setY(this.A04);
            }
            if (this.A0E == null && this.A0D == null) {
                this.A0E = new ViewTreeObserverOnGlobalLayoutListenerC48831Nbi(this, 3);
                this.A0D = view;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.A0E);
                }
            }
        }
    }

    private final void A02(View view, CoordinatorLayout coordinatorLayout, float f) {
        float fMax = Math.max(0.0f, f);
        this.A05 = fMax;
        if (this.A0O) {
            return;
        }
        if (fMax == 0.0f) {
            A01(view, coordinatorLayout);
            A00();
            return;
        }
        Animator animator = this.A0B;
        if (animator == null || !animator.isRunning()) {
            Animator animator2 = this.A0B;
            if (animator2 != null && animator2.isStarted()) {
                Animator animator3 = this.A0B;
                if (animator3 != null) {
                    animator3.cancel();
                }
                this.A0B = null;
            }
            A03(view, coordinatorLayout, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(View view, CoordinatorLayout coordinatorLayout, OverScrollActionBehavior overScrollActionBehavior) {
        float f;
        boolean z;
        float f2;
        Number number;
        Integer numValueOf;
        int iIntValue;
        String str;
        Number number2;
        int iIntValue2;
        float f3;
        float f4;
        if (coordinatorLayout != null && view != null) {
            overScrollActionBehavior.A01(view, coordinatorLayout);
        }
        if (view == null) {
            f = 0.0f;
        } else {
            float height = view.getHeight();
            Resources system = Resources.getSystem();
            C24750yX.A0C(system);
            f = height / system.getDisplayMetrics().density;
        }
        if (overScrollActionBehavior.A07 != f) {
            overScrollActionBehavior.A07 = f;
            if (f == 0.0f) {
                f3 = overScrollActionBehavior.A01;
                overScrollActionBehavior.A06 = f3;
                f4 = overScrollActionBehavior.A03;
                overScrollActionBehavior.A08 = f4;
                overScrollActionBehavior.A09 = (f3 + f4) * 1.15f;
            } else {
                if (f > 571.4286f) {
                    f3 = overScrollActionBehavior.A00;
                    overScrollActionBehavior.A06 = f3;
                    f4 = overScrollActionBehavior.A02;
                } else if (f >= 171.42857f) {
                    float f5 = (f - 171.42857f) / (571.4286f - 171.42857f);
                    float f6 = overScrollActionBehavior.A01;
                    f3 = f6 + ((overScrollActionBehavior.A00 - f6) * f5);
                    overScrollActionBehavior.A06 = f3;
                    float f7 = overScrollActionBehavior.A03;
                    f4 = f7 + ((overScrollActionBehavior.A02 - f7) * f5);
                }
                overScrollActionBehavior.A08 = f4;
                overScrollActionBehavior.A09 = (f3 + f4) * 1.15f;
            }
        }
        OverScrollIndicator overScrollIndicator = overScrollActionBehavior.A0H;
        if (overScrollIndicator == null || overScrollActionBehavior.A04 <= 0.0f) {
            return;
        }
        overScrollIndicator.setVisibility(0);
        float f8 = overScrollActionBehavior.A05;
        float fMin = f8 * 0.0f;
        float f9 = f8 - fMin;
        if (f9 <= 0.0f) {
            fMin = Math.min(f8, overScrollActionBehavior.A06);
        }
        float f10 = overScrollActionBehavior.A09;
        double dMax = Math.max(0.0f, Math.min(f9, 2.0f * f10) / f10) / 4.0f;
        float fPow = (float) ((dMax - Math.pow(dMax, 2.0d)) * 3.200000047683716d);
        float f11 = overScrollActionBehavior.A08 + overScrollActionBehavior.A06;
        float f12 = fMin + (f11 * fPow);
        if (overScrollActionBehavior.A0L && f12 >= f11) {
            overScrollActionBehavior.A0O = true;
            overScrollActionBehavior.A0P = true;
            overScrollActionBehavior.A00();
            return;
        }
        overScrollActionBehavior.A05((int) (-f12));
        OverScrollIndicator overScrollIndicator2 = overScrollActionBehavior.A0H;
        if (overScrollIndicator2 == null) {
            throw AnonymousClass001.A0O();
        }
        overScrollIndicator2.setY(overScrollActionBehavior.A04 - f12);
        float fMin2 = Math.min(1.0f, f12 / overScrollActionBehavior.A06);
        overScrollActionBehavior.A0A = fMin2;
        OverScrollIndicator overScrollIndicator3 = overScrollActionBehavior.A0H;
        if (overScrollIndicator3 == null) {
            throw AnonymousClass001.A0O();
        }
        overScrollIndicator3.A03(fMin2);
        if (overScrollActionBehavior.A0A >= 1.0f) {
            if (!overScrollActionBehavior.A0N && view != null) {
                view.performHapticFeedback(3);
                z = true;
            }
            f2 = overScrollActionBehavior.A06;
            List list = overScrollActionBehavior.A0K;
            if (f12 >= f2) {
                if (list != null && (number = (Number) list.get(0)) != null) {
                    A04(overScrollActionBehavior, number.intValue());
                    MigColorScheme migColorScheme = overScrollActionBehavior.A0I;
                    if (migColorScheme != null) {
                        ThreadThemeInfo threadThemeInfo = overScrollActionBehavior.A0J;
                        numValueOf = threadThemeInfo != null ? Integer.valueOf(threadThemeInfo.A0M) : null;
                        int iBCT = migColorScheme.BCT();
                        if (numValueOf != null && (iIntValue = numValueOf.intValue()) != 0) {
                            iBCT = iIntValue;
                        }
                        OverScrollIndicator overScrollIndicator4 = overScrollActionBehavior.A0H;
                        if (overScrollIndicator4 != null) {
                            FbTextView fbTextView = overScrollIndicator4.A02;
                            if (fbTextView != null) {
                                fbTextView.setTextColor(iBCT);
                            }
                            str = "text";
                        }
                        OverScrollIndicator overScrollIndicator5 = overScrollActionBehavior.A0H;
                        if (overScrollIndicator5 != null) {
                            N0G n0g = overScrollIndicator5.A00;
                            if (n0g != null) {
                                n0g.A00(iBCT);
                            }
                            str = "indicatorDrawable";
                        }
                    }
                }
                overScrollActionBehavior.A0M = false;
                return;
            }
            if (list != null && (number2 = (Number) list.get(1)) != null) {
                A04(overScrollActionBehavior, number2.intValue());
                MigColorScheme migColorScheme2 = overScrollActionBehavior.A0I;
                if (migColorScheme2 != null) {
                    ThreadThemeInfo threadThemeInfo2 = overScrollActionBehavior.A0J;
                    numValueOf = threadThemeInfo2 != null ? Integer.valueOf(threadThemeInfo2.A08) : null;
                    int iAjM = migColorScheme2.AjM();
                    if (numValueOf != null && (iIntValue2 = numValueOf.intValue()) != 0) {
                        iAjM = iIntValue2;
                    }
                    OverScrollIndicator overScrollIndicator6 = overScrollActionBehavior.A0H;
                    if (overScrollIndicator6 != null) {
                        FbTextView fbTextView2 = overScrollIndicator6.A02;
                        if (fbTextView2 != null) {
                            fbTextView2.setTextColor(iAjM);
                        }
                        str = "text";
                    }
                    OverScrollIndicator overScrollIndicator7 = overScrollActionBehavior.A0H;
                    if (overScrollIndicator7 != null) {
                        N0G n0g2 = overScrollIndicator7.A00;
                        if (n0g2 != null) {
                            n0g2.A00(iAjM);
                        }
                        str = "indicatorDrawable";
                    }
                }
            }
            if (overScrollActionBehavior.A0M) {
                return;
            }
            overScrollActionBehavior.A0M = true;
            C144356oh c144356oh = overScrollActionBehavior.A0G;
            if (c144356oh != null) {
                D29.A00(c144356oh.A00.A0B, "user_event", "disappearing_message", "dm_swipe_up_release_impression");
            }
            if (view == null || overScrollActionBehavior.A0M) {
                return;
            }
            view.performHapticFeedback(3);
            return;
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        z = false;
        overScrollActionBehavior.A0N = z;
        f2 = overScrollActionBehavior.A06;
        List list2 = overScrollActionBehavior.A0K;
        if (f12 >= f2) {
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A04(OverScrollActionBehavior overScrollActionBehavior, int i) {
        OverScrollIndicator overScrollIndicator = overScrollActionBehavior.A0H;
        if (overScrollIndicator != null) {
            Resources resources = overScrollIndicator.getResources();
            String string = resources != null ? resources.getString(i) : null;
            FbTextView fbTextView = overScrollIndicator.A02;
            if (fbTextView == null) {
                C24750yX.A0O("text");
                throw C0RU.createAndThrow();
            }
            fbTextView.setText(string);
        }
    }

    public void A06() {
        A05(0);
        OverScrollIndicator overScrollIndicator = this.A0H;
        if (overScrollIndicator != null) {
            overScrollIndicator.setVisibility(8);
            overScrollIndicator.setY(this.A04);
        }
        this.A07 = -1.0f;
        this.A0A = 0.0f;
        this.A0P = false;
        this.A0O = false;
    }

    @Override // p000X.E8I
    public void Czz(ThreadThemeInfo threadThemeInfo) {
        this.A0J = threadThemeInfo;
        OverScrollIndicator overScrollIndicator = this.A0H;
        if (overScrollIndicator != null) {
            overScrollIndicator.A03 = threadThemeInfo != null ? Integer.valueOf(threadThemeInfo.A08) : null;
            OverScrollIndicator.A01(overScrollIndicator);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        C24750yX.A0G(view2, 2);
        return view2.getId() == R.id._name_removed__res_0x7f0b1046 && (view2 instanceof ViewStubCompat);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        boolean zA0V = C24750yX.A0V(coordinatorLayout, view);
        C24750yX.A0G(iArr, 5);
        if (i3 == 0) {
            float f = this.A05;
            if (f <= 0.0f || i2 >= 0) {
                return;
            }
            A02(view, coordinatorLayout, f + i2);
            iArr[zA0V ? 1 : 0] = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        boolean zA0V = C24750yX.A0V(coordinatorLayout, view);
        C24750yX.A0G(iArr, 8);
        if (i5 == 0) {
            float f = this.A05;
            if (f > 0.0f || i4 > 0) {
                A02(view, coordinatorLayout, f + i4);
                iArr[zA0V ? 1 : 0] = i4;
            } else {
                A02(view, coordinatorLayout, 0.0f);
            }
        }
        if (view.canScrollVertically(zA0V ? 1 : 0)) {
            return;
        }
        iArr[zA0V ? 1 : 0] = i4;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        C24750yX.A0G(view, 1);
        C144356oh c144356oh = this.A0G;
        if (c144356oh != null) {
            C144346og c144346og = c144356oh.A00;
            C144346og.A01(c144346og);
            C144346og.A02(c144346og);
            D29.A00(c144346og.A0B, "user_event", "disappearing_message", "dm_swipe_up_impression");
        }
        return (i != 2 || view.canScrollVertically(1) || AbstractC40721qH.A00(this.A0C)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        MXJ mxj;
        Integer numValueOf;
        long j;
        int iA08;
        boolean zA0Q = C24750yX.A0Q(0, coordinatorLayout, view);
        if (this.A0A == 1.0f && !this.A0P) {
            C144356oh c144356oh = this.A0G;
            if (c144356oh != null) {
                C144346og c144346og = c144356oh.A00;
                ThreadKey threadKey = c144346og.A01;
                if (threadKey != null) {
                    if (c144346og.A00 == 0) {
                        FbUserSession fbUserSession = c144346og.A06;
                        iA08 = C18N.A08(C1CO.A08(), 36596402718117117L);
                        c144346og.A00 = iA08;
                        C0M4 c0m4 = c144346og.A08.A00;
                        c0m4.get();
                        boolean zA02 = C113375Tn.A02(fbUserSession);
                        mxj = (MXJ) C273418w.A0D(c144346og.A07);
                        c0m4.get();
                        long jA0B = C18N.A0B(C1CO.A0B(fbUserSession, 0), 36596402720804096L);
                        int iA00 = AbstractC113385To.A00(C0RG.A01);
                        if (jA0B != iA00 || !C113375Tn.A03(fbUserSession)) {
                            iA00 = AbstractC113385To.A00(C0RG.A0C);
                            if (jA0B != iA00 || !C113375Tn.A02(fbUserSession)) {
                                iA00 = AbstractC113385To.A00(C0RG.A00);
                            }
                        }
                        numValueOf = Integer.valueOf(iA00);
                        j = 5;
                        if (zA02) {
                            if (iA08 < 0) {
                                throw AnonymousClass001.A0L("Failed requirement.");
                            }
                            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(mxj.A00, 66406);
                            long j2 = threadKey.A01;
                            L8H l8h = new L8H(mxj, 14);
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, l8h);
                            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new Th4(iA08, 9, j2, mailboxFeature, mailboxFutureImplA06, numValueOf), false);
                            if (iA08 > 0) {
                                C273418w.A0E(mxj.A01).execute(new RunnableC50063OBb(mxj, C18N.A1V(C1DO.A07, C1CO.A08(), 36314927741609052L)));
                            }
                        }
                    } else {
                        c144346og.A00 = 0;
                        mxj = (MXJ) C273418w.A0D(c144346og.A07);
                        numValueOf = null;
                        j = 5;
                        iA08 = 0;
                    }
                    mxj.A00(threadKey, numValueOf, iA08, j);
                }
                C144346og.A01(c144346og);
            }
            this.A0P = zA0Q;
        }
        this.A0O = false;
        A02(view, coordinatorLayout, 0.0f);
    }
}
