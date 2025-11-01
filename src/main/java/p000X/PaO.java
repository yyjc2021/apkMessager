package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class PaO extends QQ6 {
    public float A00;
    public PointF A01;
    public DisplayMetrics A02;
    public final HashMap A03;
    public final List A04;
    public final float A05;

    public PaO(Context context, C54021QmJ c54021QmJ) {
        this.A07 = true;
        super.A01 = context;
        super.A04 = AbstractC50864Ofz.A0X(context);
        super.A05 = c54021QmJ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = AnonymousClass001.A0t();
        this.A03 = AnonymousClass001.A0w();
        this.A01 = new PointF();
        this.A05 = ViewConfiguration.get(context).getScaledEdgeSlop();
        A02();
    }

    public static float A00(MotionEvent motionEvent, int i) {
        return motionEvent.getX(motionEvent.findPointerIndex(i));
    }

    public static float A01(MotionEvent motionEvent, int i) {
        return motionEvent.getY(motionEvent.findPointerIndex(i));
    }

    private void A02() {
        WindowManager windowManager = super.A04;
        if (windowManager == null) {
            this.A02 = C18O.A08(super.A01);
        } else {
            this.A02 = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(this.A02);
        }
    }

    @Override // p000X.QQ6
    public boolean A04(int i) {
        return super.A04(i) && !A07();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0258  */
    @Override // p000X.QQ6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A05(MotionEvent motionEvent) {
        long j;
        long j2;
        long j3;
        boolean zOnRotateBegin;
        PaI paI;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            A02();
        }
        int pointerCount = motionEvent.getPointerCount();
        List list = this.A04;
        int size = list.size();
        if (size == 0) {
            j = 0 << 8;
        } else if (AbstractC36435HSq.A0D(pointerCount, size) > 1) {
            j = 255;
        } else {
            if (pointerCount > size) {
                j2 = 0 << 8;
                j3 = 5;
            } else {
                if (pointerCount >= size) {
                    j2 = ((0 << 8) + (pointerCount == 1 ? 1L : 6L)) << 8;
                    j3 = 2;
                }
                j = 255;
            }
            j = j2 + j3;
        }
        long j4 = actionMasked;
        boolean z = false;
        if (j4 != j) {
            while (true) {
                if (j == 0) {
                    z = true;
                    break;
                }
                if (j4 == (255 & j)) {
                    break;
                }
                j >>= 8;
            }
        }
        if (z) {
            if (this instanceof PaN) {
                PaN paN = (PaN) this;
                if (paN.A03) {
                    paN.A09();
                }
            }
            list.clear();
            this.A03.clear();
            if (actionMasked == 0) {
            }
        } else {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 0 || actionMasked2 == 5) {
                C18N.A1S(list, motionEvent.getPointerId(motionEvent.getActionIndex()));
            } else if (actionMasked2 == 1 || actionMasked2 == 6) {
                list.remove(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
            }
        }
        if (z) {
            Log.w("MultiFingerGesture", "Some MotionEvents were not passed to the library.");
        } else if (actionMasked == 2) {
            boolean z2 = this instanceof PaL;
            if (list.size() >= (z2 ? 1 : 2) && super.A02.getPressure() / super.A03.getPressure() > 0.67f) {
                HashMap map = this.A03;
                map.clear();
                for (int i = 0; i < AnonymousClass001.A05(list); i++) {
                    for (int i2 = i + 1; i2 < list.size(); i2++) {
                        Number number = (Number) list.get(i);
                        int iIntValue = number.intValue();
                        Number number2 = (Number) list.get(i2);
                        int iIntValue2 = number2.intValue();
                        float fA00 = A00(super.A03, iIntValue);
                        float fA01 = A01(super.A03, iIntValue);
                        float fA002 = A00(super.A03, iIntValue2) - fA00;
                        float fA012 = A01(super.A03, iIntValue2) - fA01;
                        float fA003 = A00(super.A02, iIntValue);
                        float fA013 = A01(super.A02, iIntValue);
                        float fA004 = A00(super.A02, iIntValue2) - fA003;
                        float fA014 = A01(super.A02, iIntValue2) - fA013;
                        C51372Ors c51372Ors = new C51372Ors(number, number2);
                        C52659Pr7 c52659Pr7 = new C52659Pr7();
                        c52659Pr7.A03 = fA002;
                        c52659Pr7.A04 = fA012;
                        c52659Pr7.A00 = fA004;
                        c52659Pr7.A02 = fA014;
                        c52659Pr7.A01 = (float) Math.sqrt((fA004 * fA004) + (fA014 * fA014));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        map.put(c51372Ors, c52659Pr7);
                    }
                }
                if (!A07()) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    float x = 0.0f;
                    float y = 0.0f;
                    for (int i3 = 0; i3 < pointerCount2; i3++) {
                        x += motionEvent.getX(i3);
                        y += motionEvent.getY(i3);
                    }
                    float f = pointerCount2;
                    this.A01 = new PointF(x / f, y / f);
                    if (this instanceof PaK) {
                        PaK paK = (PaK) this;
                        MotionEvent motionEvent2 = ((QQ6) paK).A03;
                        List list2 = ((PaO) paK).A04;
                        float fA005 = ((A00(((QQ6) paK).A02, AbstractC93754aD.A06(list2, 0)) + A00(((QQ6) paK).A02, AbstractC93754aD.A06(list2, 1))) / 2.0f) - ((A00(motionEvent2, AbstractC93754aD.A06(list2, 0)) + A00(((QQ6) paK).A03, AbstractC93754aD.A06(list2, 1))) / 2.0f);
                        paK.A00 += fA005;
                        if (((PaN) paK).A03 && fA005 != 0.0f) {
                            throw AnonymousClass001.A0R("onSidewaysShove");
                        }
                        if (paK.A04(14)) {
                            throw AnonymousClass001.A0R("onSidewaysShoveBegin");
                        }
                    } else if (this instanceof PaJ) {
                        PaJ paJ = (PaJ) this;
                        MotionEvent motionEvent3 = ((QQ6) paJ).A03;
                        List list3 = ((PaO) paJ).A04;
                        float fA015 = ((A01(((QQ6) paJ).A02, AbstractC93754aD.A06(list3, 0)) + A01(((QQ6) paJ).A02, AbstractC93754aD.A06(list3, 1))) / 2.0f) - ((A01(motionEvent3, AbstractC93754aD.A06(list3, 0)) + A01(((QQ6) paJ).A03, AbstractC93754aD.A06(list3, 1))) / 2.0f);
                        float f2 = paJ.A00 + fA015;
                        paJ.A00 = f2;
                        if (((PaN) paJ).A03 && fA015 != 0.0f) {
                            ((InterfaceC55888Rrj) paJ.A06).onShove(paJ, fA015, f2);
                            return true;
                        }
                        if (paJ.A04(3)) {
                            zOnRotateBegin = ((InterfaceC55888Rrj) paJ.A06).onShoveBegin(paJ);
                            paI = paJ;
                            if (zOnRotateBegin) {
                                paI.A08();
                                return true;
                            }
                        }
                    } else if (this instanceof PaI) {
                        PaI paI2 = (PaI) this;
                        HashMap map2 = ((PaO) paI2).A03;
                        List list4 = ((PaO) paI2).A04;
                        C52659Pr7 c52659Pr72 = (C52659Pr7) map2.get(new C51372Ors(list4.get(0), list4.get(1)));
                        float degrees = (float) Math.toDegrees(Math.atan2(c52659Pr72.A04, c52659Pr72.A03) - Math.atan2(c52659Pr72.A02, c52659Pr72.A00));
                        paI2.A01 = degrees;
                        float f3 = paI2.A02 + degrees;
                        paI2.A02 = f3;
                        if (((PaN) paI2).A03 && degrees != 0.0f) {
                            ((InterfaceC55887Rri) paI2.A06).onRotate(paI2, degrees, f3);
                            return true;
                        }
                        if (paI2.A04(2)) {
                            zOnRotateBegin = ((InterfaceC55887Rri) paI2.A06).onRotateBegin(paI2);
                            paI = paI2;
                            if (zOnRotateBegin) {
                            }
                        }
                    } else if (z2) {
                        PaL paL = (PaL) this;
                        for (Number number3 : ((PaO) paL).A04) {
                            int iIntValue3 = number3.intValue();
                            C52616PqN c52616PqN = (C52616PqN) paL.A02.get(number3);
                            float fA006 = A00(((QQ6) paL).A02, iIntValue3);
                            float fA016 = A01(((QQ6) paL).A02, iIntValue3);
                            c52616PqN.A00 = c52616PqN.A02 - fA006;
                            c52616PqN.A01 = c52616PqN.A03 - fA016;
                        }
                        if (((PaN) paL).A03) {
                            PointF pointF = ((PaO) paL).A01;
                            PointF pointF2 = paL.A01;
                            float f4 = pointF2.x - pointF.x;
                            float f5 = pointF2.y - pointF.y;
                            paL.A01 = pointF;
                            if (!paL.A03) {
                                ((InterfaceC55886Rrh) paL.A06).onMove(paL, f4, f5);
                                return true;
                            }
                        } else if (paL.A04(13) && ((InterfaceC55886Rrh) paL.A06).onMoveBegin(paL)) {
                            paL.A08();
                            paL.A01 = ((PaO) paL).A01;
                        }
                        paL.A03 = false;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void A06() {
        if (this instanceof PaK) {
            ((PaK) this).A00 = 0.0f;
            return;
        }
        if (this instanceof PaJ) {
            ((PaJ) this).A00 = 0.0f;
            return;
        }
        if (this instanceof PaI) {
            ((PaI) this).A02 = 0.0f;
        } else if (this instanceof PaH) {
            PaH paH = (PaH) this;
            paH.A01 = 0;
            paH.A03 = false;
            paH.A04 = false;
        }
    }

    public boolean A07() {
        float f = this.A02.widthPixels;
        float f2 = this.A05;
        float f3 = f - f2;
        float f4 = r1.heightPixels - f2;
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            int iFindPointerIndex = super.A02.findPointerIndex(C18P.A08(it));
            MotionEvent motionEvent = super.A02;
            float x = iFindPointerIndex < motionEvent.getPointerCount() ? motionEvent.getX(iFindPointerIndex) + (motionEvent.getRawX() - motionEvent.getX()) : 0.0f;
            MotionEvent motionEvent2 = super.A02;
            float y = iFindPointerIndex < motionEvent2.getPointerCount() ? motionEvent2.getY(iFindPointerIndex) + (motionEvent2.getRawY() - motionEvent2.getY()) : 0.0f;
            if (x < f2 || y < f2 || x > f3 || y > f4) {
                return true;
            }
        }
        Iterator itA11 = AnonymousClass001.A11(this.A03);
        while (itA11.hasNext()) {
            if (((C52659Pr7) itA11.next()).A01 < this.A00) {
                return true;
            }
        }
        return false;
    }
}
