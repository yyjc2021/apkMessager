package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.6Z1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Z1 {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public C44C A04;
    public boolean A06;
    public boolean A07;
    public final InterfaceC164827mp A09;
    public Integer A05 = C0RG.A01;
    public final C6Z2 A0A = new C4CK() { // from class: X.6Z2
        @Override // p000X.C4CK
        public void A04(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
            C6Z1 c6z1 = this.A00;
            C44C c44c = c6z1.A04;
            if (c44c != null) {
                c6z1.A09.C23(canvas, c44c, c6z1.A05, c6z1.A00);
            }
        }
    };
    public final InterfaceC88834Ce A08 = new AbstractC42318K2x() { // from class: X.6Z3
        /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
        @Override // p000X.InterfaceC88834Ce
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
            View viewA0j;
            C44C c44cA0n;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                C6Z1 c6z1 = this.A00;
                c6z1.A01 = rawX;
                c6z1.A02 = rawY;
                if (c6z1.A06) {
                    c6z1.A04 = null;
                }
            } else if (actionMasked == 1) {
                C6Z1 c6z12 = this.A00;
                c6z12.A04 = null;
                c6z12.A05 = C0RG.A01;
            } else if (actionMasked == 2) {
                C6Z1 c6z13 = this.A00;
                if (c6z13.A04 == null) {
                    float f = rawX - c6z13.A01;
                    float f2 = rawY - c6z13.A02;
                    float fAbs = Math.abs(f);
                    float fAbs2 = Math.abs(f2);
                    float f3 = c6z13.A03;
                    if ((fAbs >= f3 || fAbs2 >= f3) && fAbs >= fAbs2 && recyclerView.A0g() != 1 && (viewA0j = recyclerView.A0j(motionEvent.getX(), motionEvent.getY())) != null && (c44cA0n = recyclerView.A0n(viewA0j)) != null && c44cA0n.A03() >= 0) {
                        InterfaceC164827mp interfaceC164827mp = c6z13.A09;
                        View view = c44cA0n.A0I;
                        if (interfaceC164827mp.ADm(view, c6z13.A02, c44cA0n.A03())) {
                            c6z13.A05 = interfaceC164827mp.BHw(view, c44cA0n.A03());
                            if (C6Z1.A00(c6z13, rawX, c6z13.A01)) {
                                c6z13.A04 = c44cA0n;
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
            }
            return this.A00.A04 != null;
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x0123  */
        @Override // p000X.AbstractC42318K2x, p000X.InterfaceC88834Ce
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
            boolean z;
            C44C c44c;
            C6Z1 c6z1 = this.A00;
            if (c6z1.A04 != null) {
                float rawX = motionEvent.getRawX();
                int action = motionEvent.getAction();
                if (action != 1) {
                    if (action == 2) {
                        if (c6z1.A04 != null) {
                            float f = c6z1.A01;
                            if (C6Z1.A00(c6z1, rawX, f)) {
                                InterfaceC164827mp interfaceC164827mp = c6z1.A09;
                                float fBIK = (rawX - f) * interfaceC164827mp.BIK();
                                recyclerView.requestDisallowInterceptTouchEvent(true);
                                float fMin = c6z1.A05 == C0RG.A00 ? Math.min(fBIK, 0.0f) : Math.max(fBIK, 0.0f);
                                Iterator it = interfaceC164827mp.BOD(c6z1.A04).iterator();
                                while (it.hasNext()) {
                                    ((View) it.next()).setTranslationX(fMin);
                                }
                                c6z1.A00 = Math.abs(fBIK);
                                float f2 = c6z1.A01;
                                float f3 = rawX - f2;
                                if (C6Z1.A00(c6z1, rawX, f2)) {
                                    float fAbs = Math.abs(f3);
                                    recyclerView.getWidth();
                                    if (fAbs > interfaceC164827mp.BHP()) {
                                        if (!c6z1.A07 && (c44c = c6z1.A04) != null) {
                                            c44c.A0I.performHapticFeedback(3);
                                        }
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                }
                                c6z1.A07 = z;
                                recyclerView.invalidate();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (action != 3) {
                        return;
                    }
                }
                C44C c44c2 = c6z1.A04;
                if (c44c2 == null || c44c2.A03() < 0) {
                    return;
                }
                float f4 = c6z1.A01;
                float f5 = rawX - f4;
                if (C6Z1.A00(c6z1, rawX, f4)) {
                    float fAbs2 = Math.abs(f5);
                    InterfaceC164827mp interfaceC164827mp2 = c6z1.A09;
                    recyclerView.getWidth();
                    if (fAbs2 > interfaceC164827mp2.BHP()) {
                        C44C c44c3 = c6z1.A04;
                        interfaceC164827mp2.CZ0(c44c3.A0I, c44c3.A03());
                    }
                }
                C44C c44c4 = c6z1.A04;
                if (c44c4 != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it2 = c6z1.A09.BOD(c44c4).iterator();
                    boolean z2 = false;
                    while (it2.hasNext()) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(it2.next(), "translationX", 0.0f);
                        if (!z2) {
                            objectAnimatorOfFloat.addUpdateListener(new C42059Juk(recyclerView, c6z1, 0));
                            z2 = true;
                        }
                        arrayListA0t.add(objectAnimatorOfFloat);
                    }
                    if (arrayListA0t.isEmpty()) {
                        return;
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(arrayListA0t);
                    animatorSet.setDuration(300L);
                    animatorSet.setInterpolator(new DecelerateInterpolator());
                    animatorSet.addListener(new HVz(recyclerView, c6z1, 2));
                    C0ID.A00(animatorSet);
                }
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [X.6Z2] */
    public C6Z1(Context context, InterfaceC164827mp interfaceC164827mp) {
        this.A09 = interfaceC164827mp;
        this.A03 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public static boolean A00(C6Z1 c6z1, float f, float f2) {
        float f3 = f - f2;
        Integer num = c6z1.A05;
        if (num != C0RG.A01 || f3 >= 0.0f) {
            return num != C0RG.A00 || f3 <= 0.0f;
        }
        return false;
    }
}
