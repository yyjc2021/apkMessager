package p000X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import kotlin.jvm.functions.Function1;

/* renamed from: X.SAd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56489SAd extends AbstractC1932299r {

    /* renamed from: $t */
    public final int f3318$t;
    public final Object A00;

    public C56489SAd(Object obj, int i) {
        this.f3318$t = i;
        this.A00 = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        double dA00;
        double dA002;
        double d;
        if (this.f3318$t != 0) {
            return super.onDoubleTap(motionEvent);
        }
        C24750yX.A0G(motionEvent, 0);
        C59143Tj7 c59143Tj7 = (C59143Tj7) this.A00;
        if (c59143Tj7.A0Z) {
            return false;
        }
        if (c59143Tj7.A0R != C0RG.A00) {
            return true;
        }
        float f = c59143Tj7.A02;
        if (f - 1.0f < c59143Tj7.A03 - f) {
            View view = c59143Tj7.A0H;
            c59143Tj7.A04 = ((view.getWidth() / 2) - motionEvent.getX()) * (c59143Tj7.A03 - 1.0f);
            float height = (view.getHeight() / 2) - motionEvent.getY();
            float f2 = c59143Tj7.A03;
            c59143Tj7.A05 = height * (f2 - 1.0f);
            C03R c03rA00 = C59143Tj7.A00(c59143Tj7, f2);
            float fA00 = C18N.A00(c03rA00.first);
            float fA002 = C18N.A00(c03rA00.second);
            d = c59143Tj7.A03;
            dA00 = fA00;
            dA002 = fA002;
        } else {
            C03R c03rA002 = C59143Tj7.A00(c59143Tj7, 1.0f);
            dA00 = C18N.A00(c03rA002.first);
            dA002 = C18N.A00(c03rA002.second);
            d = 1.0d;
        }
        C59143Tj7.A03(c59143Tj7, d, dA00, dA002, false);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r3 >= r1.A0A) goto L16;
     */
    @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        int iA01;
        if (this.f3318$t != 0) {
            if (f2 > 0.0f) {
                ((HQB) this.A00).BwA();
            }
            return true;
        }
        C24750yX.A0G(motionEvent2, 1);
        C59143Tj7 c59143Tj7 = (C59143Tj7) this.A00;
        int iA012 = 0;
        if (!c59143Tj7.A0Z && motionEvent != null) {
            float x = motionEvent.getX() - motionEvent2.getX();
            float y = motionEvent.getY() - motionEvent2.getY();
            float fAbs = Math.abs(f);
            float fAbs2 = Math.abs(f2);
            if (fAbs <= fAbs2) {
                z = true;
            } else {
                z = false;
                if (fAbs < c59143Tj7.A0A) {
                    return false;
                }
            }
            SKU sku = c59143Tj7.A0L;
            if (sku == null) {
                throw AnonymousClass001.A0O();
            }
            float f3 = c59143Tj7.A02;
            View view = c59143Tj7.A0H;
            int iA013 = C09670Ly.A01(((f3 * AbstractC36435HSq.A04(view)) - AbstractC36435HSq.A04(view)) / 2.0f);
            int iA014 = C09670Ly.A01(((c59143Tj7.A02 * AbstractC36435HSq.A05(view)) - AbstractC36435HSq.A05(view)) / 2.0f);
            if (z) {
                if (!C59143Tj7.A05(c59143Tj7, y)) {
                    return true;
                }
            } else if (!C59143Tj7.A04(c59143Tj7, x)) {
                return true;
            }
            c59143Tj7.A07(C0RG.A0u);
            OverScroller overScroller = c59143Tj7.A0K;
            int iA015 = C09670Ly.A01(c59143Tj7.A04);
            int iA016 = C09670Ly.A01(c59143Tj7.A05);
            if (z) {
                iA01 = 0;
                iA012 = C09670Ly.A01(f2);
            } else {
                iA01 = C09670Ly.A01(f);
            }
            overScroller.fling(iA015, iA016, iA01, iA012, -iA013, iA013, -iA014, iA014);
            sku.postOnAnimation(new RunnableC59635TuQ(sku, c59143Tj7));
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        Function1 function1;
        if (this.f3318$t != 0) {
            super.onLongPress(motionEvent);
            return;
        }
        C24750yX.A0G(motionEvent, 0);
        C59143Tj7 c59143Tj7 = (C59143Tj7) this.A00;
        FrameLayout.LayoutParams layoutParams = C59143Tj7.A0b;
        if (c59143Tj7.A02 - 1.0f > 0.05f || !c59143Tj7.A0a || (function1 = c59143Tj7.A0W) == null) {
            return;
        }
        function1.invoke(motionEvent);
    }

    @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Integer num;
        if (this.f3318$t != 0) {
            return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
        C24750yX.A0G(motionEvent2, 1);
        C59143Tj7 c59143Tj7 = (C59143Tj7) this.A00;
        if (c59143Tj7.A0Z || motionEvent == null) {
            return false;
        }
        c59143Tj7.A00 -= motionEvent.getX() - motionEvent2.getX();
        c59143Tj7.A01 -= motionEvent.getY() - motionEvent2.getY();
        Integer num2 = c59143Tj7.A0R;
        Integer num3 = C0RG.A0j;
        if (num2 == num3 || !(num2 == (num = C0RG.A0Y) || C59143Tj7.A04(c59143Tj7, f) || C59143Tj7.A05(c59143Tj7, f2))) {
            c59143Tj7.A07(num3);
            return true;
        }
        c59143Tj7.A07(num);
        float f3 = c59143Tj7.A04 - f;
        c59143Tj7.A04 = f3;
        c59143Tj7.A05 -= f2;
        c59143Tj7.A0N.A01(f3);
        c59143Tj7.A0O.A01(c59143Tj7.A05);
        float f4 = c59143Tj7.A04;
        float f5 = c59143Tj7.A05;
        View view = c59143Tj7.A0H;
        view.setTranslationX(f4);
        view.setTranslationY(f5);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        if (this.f3318$t != 0) {
            return super.onSingleTapConfirmed(motionEvent);
        }
        C24750yX.A0G(motionEvent, 0);
        Function1 function1 = ((C59143Tj7) this.A00).A0X;
        if (function1 == null) {
            return false;
        }
        function1.invoke(motionEvent);
        return true;
    }
}
