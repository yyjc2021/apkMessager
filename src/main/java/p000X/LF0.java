package p000X;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Scroller;
import com.bloks.foa.components.bottomsheet.ViewDragHelper$Callback;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class LF0 {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public VelocityTracker A07;
    public View A08;
    public ViewGroup A09;
    public Scroller A0A;
    public Scroller A0B;
    public ViewDragHelper$Callback A0C;
    public Runnable A0D;
    public boolean A0E;
    public float[] A0F;
    public float[] A0G;
    public float[] A0H;
    public float[] A0I;

    public static View A00(LF0 lf0, int i, int i2) {
        ViewGroup viewGroup = lf0.A09;
        int childCount = viewGroup.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return null;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
    }

    public static void A01(MotionEvent motionEvent, LF0 lf0) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (((1 << pointerId) & lf0.A05) != 0) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                lf0.A0H[pointerId] = x;
                lf0.A0I[pointerId] = y;
            }
        }
    }

    public static void A02(LF0 lf0, float f) {
        lf0.A0E = true;
        lf0.A0C.A01(lf0.A08, f);
        lf0.A0E = false;
        if (lf0.A03 == 1) {
            lf0.A09(0);
        }
    }

    public static void A03(LF0 lf0, float f, float f2, int i) {
        float[] fArr = lf0.A0F;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = lf0.A0G;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = lf0.A0H;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = lf0.A0I;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
            }
            lf0.A0F = fArr2;
            fArr = fArr2;
            lf0.A0G = fArr3;
            lf0.A0H = fArr4;
            lf0.A0I = fArr5;
        }
        lf0.A0H[i] = f;
        fArr[i] = f;
        float[] fArr9 = lf0.A0G;
        lf0.A0I[i] = f2;
        fArr9[i] = f2;
        lf0.A05 |= 1 << i;
    }

    public static void A04(LF0 lf0, int i) {
        float[] fArr = lf0.A0F;
        if (fArr == null || fArr.length <= i) {
            return;
        }
        fArr[i] = 0.0f;
        lf0.A0G[i] = 0.0f;
        lf0.A0H[i] = 0.0f;
        lf0.A0I[i] = 0.0f;
        lf0.A05 = ((1 << i) ^ (-1)) & lf0.A05;
    }

    public static void A05(LF0 lf0, int i, int i2) {
        int left = lf0.A08.getLeft();
        int top = lf0.A08.getTop();
        ViewDragHelper$Callback viewDragHelper$Callback = lf0.A0C;
        View view = lf0.A08;
        if (((LN4) viewDragHelper$Callback).A00.A05 != null) {
            i2 = (int) (i2 * 0.15f);
        }
        int iMax = top + i2;
        if (i != 0) {
            view.offsetLeftAndRight(-left);
        }
        if (i2 != 0) {
            View view2 = lf0.A08;
            LEH leh = ((LN4) viewDragHelper$Callback).A00;
            if (leh.A0J != null) {
                int height = leh.getHeight();
                InterfaceC50439OSs interfaceC50439OSs = null;
                InterfaceC50439OSs interfaceC50439OSs2 = null;
                for (InterfaceC50439OSs interfaceC50439OSs3 : leh.A0J) {
                    if (interfaceC50439OSs == null) {
                        interfaceC50439OSs = interfaceC50439OSs3;
                    } else {
                        int iB6c = interfaceC50439OSs3.B6c(view2, height);
                        if (iB6c >= interfaceC50439OSs2.B6c(view2, height)) {
                            if (iB6c > interfaceC50439OSs.B6c(view2, height)) {
                                interfaceC50439OSs = interfaceC50439OSs3;
                            }
                        }
                    }
                    interfaceC50439OSs2 = interfaceC50439OSs3;
                }
                iMax = height - Math.max(interfaceC50439OSs2 == null ? iMax : interfaceC50439OSs2.B6c(view2, height), Math.min(interfaceC50439OSs == null ? iMax : interfaceC50439OSs.B6c(view2, height), height - iMax));
            }
            lf0.A08.offsetTopAndBottom(iMax - top);
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        viewDragHelper$Callback.A00(lf0.A08);
    }

    public static boolean A06(View view, LF0 lf0, int i) {
        if (view == lf0.A08 && lf0.A02 == i) {
            return true;
        }
        if (view == null) {
            return false;
        }
        lf0.A02 = i;
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = lf0.A09;
        if (parent == viewGroup) {
            lf0.A08 = view;
            lf0.A02 = i;
            lf0.A09(1);
            return true;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC36434HSp.A00(289));
        sbA0k.append(viewGroup);
        throw AnonymousClass001.A0M(")", sbA0k);
    }

    public static boolean A07(LF0 lf0, int i, int i2, int i3) {
        int iMin;
        int i4 = i3;
        int left = lf0.A08.getLeft();
        int top = lf0.A08.getTop();
        int i5 = -left;
        int i6 = i - top;
        if (i5 == 0 && i6 == 0) {
            lf0.A0B.abortAnimation();
            lf0.A09(0);
            return false;
        }
        if (i3 < 0) {
            int i7 = (int) lf0.A01;
            int i8 = (int) lf0.A00;
            int iAbs = Math.abs(i2);
            if (iAbs < i7) {
                i2 = 0;
            } else if (iAbs > i8) {
                if (i2 <= 0) {
                    i8 = -i8;
                }
                i2 = i8;
            }
            int iAbs2 = Math.abs(i5);
            int iAbs3 = Math.abs(i6);
            float f = i2 != 0 ? 1.0f : iAbs3 / (iAbs2 + iAbs3);
            int height = ((LN4) lf0.A0C).A00.getHeight();
            int width = lf0.A09.getWidth();
            if (i6 == 0) {
                iMin = 0;
            } else {
                float f2 = iAbs3;
                float f3 = width / 2;
                float fSin = f3 + (f3 * ((float) Math.sin((float) ((Math.min(1.0f, f2 / width) - 0.5f) * 0.4712389167638204d))));
                int iAbs4 = Math.abs(i2);
                iMin = Math.min(iAbs4 > 0 ? Math.round(Math.abs(fSin / iAbs4) * 1000.0f) * 4 : (int) (((f2 / height) + 1.0f) * 256.0f), 600);
            }
            i4 = (int) (iMin * f);
        }
        lf0.A0B.startScroll(left, top, i5, i6, i4);
        lf0.A04 = top + i6;
        lf0.A09(2);
        return true;
    }

    public void A08() {
        this.A02 = -1;
        float[] fArr = this.A0F;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.A0G, 0.0f);
            Arrays.fill(this.A0H, 0.0f);
            Arrays.fill(this.A0I, 0.0f);
            this.A05 = 0;
        }
        VelocityTracker velocityTracker = this.A07;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.A07 = null;
        }
    }

    public void A09(int i) {
        InterfaceC50439OSs interfaceC50439OSsA00;
        if (this.A03 != i) {
            this.A03 = i;
            LEH leh = ((LN4) this.A0C).A00;
            View view = leh.A01;
            if (view != null && view.isLaidOut()) {
                List list = leh.A0A;
                if (!list.isEmpty()) {
                    if (i == 0) {
                        List listEmptyList = Collections.emptyList();
                        View view2 = leh.A01;
                        if (view2 == null || !view2.isLaidOut()) {
                            interfaceC50439OSsA00 = null;
                        } else {
                            int height = leh.getHeight();
                            interfaceC50439OSsA00 = LEH.A00(view2, leh, listEmptyList, height - view2.getTop(), height);
                        }
                        leh.A04 = interfaceC50439OSsA00;
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((OXU) it.next()).CLH(view, interfaceC50439OSsA00);
                        }
                        leh.requestLayout();
                    }
                    if (!list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((OXU) it2.next()).C20(i);
                        }
                    }
                }
            }
            if (i == 0) {
                this.A08 = null;
            }
        }
    }

    public void A0A(Scroller scroller) {
        Scroller scroller2 = this.A0B;
        if (scroller != null) {
            if (scroller2 == scroller) {
                return;
            }
        } else if (scroller2 == this.A0A) {
            return;
        }
        A08();
        if (this.A03 == 2) {
            this.A0B.getCurrX();
            this.A0B.getCurrY();
            this.A0B.abortAnimation();
            this.A0B.getCurrX();
            this.A0B.getCurrY();
            this.A0C.A00(this.A08);
        }
        A09(0);
        if (scroller == null) {
            scroller = this.A0A;
        }
        this.A0B = scroller;
    }
}
