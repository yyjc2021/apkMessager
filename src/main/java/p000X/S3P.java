package p000X;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import java.util.Map;

/* loaded from: classes11.dex */
public final class S3P extends GestureDetector.SimpleOnGestureListener implements ScaleGestureDetector.OnScaleGestureListener {
    public PointF A00;
    public View A01;
    public C118825ig A02;
    public HTZ A03;
    public HTZ A04;
    public Map A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public static C36443HSz A00(S3P s3p) {
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A04(s3p.A03, 0);
        return c36443HSz;
    }

    public static Float A01(MotionEvent motionEvent, S3P s3p, C36443HSz c36443HSz, int i) {
        c36443HSz.A04(Float.valueOf(motionEvent.getX() - s3p.A01.getX()), i);
        return Float.valueOf(motionEvent.getY() - s3p.A01.getY());
    }

    public static Float A02(S3P s3p, float f) {
        return Float.valueOf((f * 100.0f) / s3p.A01.getHeight());
    }

    public static Float A03(S3P s3p, float f) {
        return Float.valueOf((f * 100.0f) / s3p.A01.getWidth());
    }

    public static void A04(MotionEvent motionEvent, S3P s3p, C36443HSz c36443HSz, Object obj) {
        c36443HSz.A04(obj, 3);
        c36443HSz.A04(Float.valueOf(motionEvent.getX() - s3p.A01.getX()), 4);
        c36443HSz.A04(Float.valueOf(motionEvent.getY() - s3p.A01.getY()), 5);
    }

    private boolean A05(MotionEvent motionEvent) {
        boolean z = false;
        if (this.A01 != null) {
            InterfaceC44543KyP interfaceC44543KyPA06 = A06(43);
            InterfaceC44543KyP interfaceC44543KyPA062 = A06(54);
            InterfaceC44543KyP interfaceC44543KyPA063 = A06(62);
            if (interfaceC44543KyPA06 != null) {
                HTZ htz = this.A04;
                C36443HSz c36443HSzA00 = A00(this);
                C118825ig c118825ig = this.A02;
                c36443HSzA00.A04(c118825ig, 1);
                AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA00, interfaceC44543KyPA06);
                z = true;
            } else {
                z = false;
            }
            if (interfaceC44543KyPA062 != null) {
                HTZ htz2 = this.A04;
                C36443HSz c36443HSzA002 = A00(this);
                C118825ig c118825ig2 = this.A02;
                c36443HSzA002.A04(c118825ig2, 1);
                c36443HSzA002.A04(A01(motionEvent, this, c36443HSzA002, 2), 3);
                AbstractC22353AkE.A1S(htz2, c118825ig2, c36443HSzA002, interfaceC44543KyPA062);
                z = true;
            }
            if (interfaceC44543KyPA063 != null) {
                HTZ htz3 = this.A04;
                C36443HSz c36443HSzA003 = A00(this);
                C118825ig c118825ig3 = this.A02;
                c36443HSzA003.A04(c118825ig3, 1);
                c36443HSzA003.A04(htz3, 2);
                c36443HSzA003.A04(A01(motionEvent, this, c36443HSzA003, 3), 4);
                AbstractC22353AkE.A1S(htz3, c118825ig3, c36443HSzA003, interfaceC44543KyPA063);
                return true;
            }
        }
        return z;
    }

    public InterfaceC44543KyP A06(int i) {
        Map map = this.A05;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            return (InterfaceC44543KyP) map.get(numValueOf);
        }
        InterfaceC44543KyP interfaceC44543KyPAnO = this.A04.AnO(i);
        map.put(numValueOf, interfaceC44543KyPAnO);
        return interfaceC44543KyPAnO;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z = false;
        if (this.A01 != null) {
            InterfaceC44543KyP interfaceC44543KyPA06 = A06(36);
            InterfaceC44543KyP interfaceC44543KyPA062 = A06(45);
            InterfaceC44543KyP interfaceC44543KyPA063 = A06(65);
            PointF pointFA00 = TKP.A00(AbstractC36438HSt.A0P(motionEvent), this.A01);
            if (interfaceC44543KyPA06 != null) {
                HTZ htz = this.A04;
                C36443HSz c36443HSzA00 = A00(this);
                C118825ig c118825ig = this.A02;
                c36443HSzA00.A04(c118825ig, 1);
                AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA00, interfaceC44543KyPA06);
                z = true;
            } else {
                z = false;
            }
            if (interfaceC44543KyPA062 != null) {
                HTZ htz2 = this.A04;
                C36443HSz c36443HSzA002 = A00(this);
                C118825ig c118825ig2 = this.A02;
                c36443HSzA002.A04(c118825ig2, 1);
                c36443HSzA002.A04(A03(this, pointFA00.x), 2);
                c36443HSzA002.A04(A02(this, pointFA00.y), 3);
                AbstractC22353AkE.A1S(htz2, c118825ig2, c36443HSzA002, interfaceC44543KyPA062);
                z = true;
            }
            if (interfaceC44543KyPA063 != null) {
                HTZ htz3 = this.A04;
                C36443HSz c36443HSzA003 = A00(this);
                C118825ig c118825ig3 = this.A02;
                c36443HSzA003.A04(c118825ig3, 1);
                c36443HSzA003.A04(htz3, 2);
                c36443HSzA003.A04(Float.valueOf(pointFA00.x), 3);
                c36443HSzA003.A04(Float.valueOf(pointFA00.y), 4);
                AbstractC22353AkE.A1S(htz3, c118825ig3, c36443HSzA003, interfaceC44543KyPA063);
                return true;
            }
        }
        return z;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        boolean z = false;
        if (this.A01 != null) {
            InterfaceC44543KyP interfaceC44543KyPA06 = A06(49);
            z = true;
            if (interfaceC44543KyPA06 != null) {
                PointF pointFA00 = TKP.A00(AbstractC36438HSt.A0P(motionEvent), this.A01);
                HTZ htz = this.A04;
                C36443HSz c36443HSzA00 = A00(this);
                C118825ig c118825ig = this.A02;
                c36443HSzA00.A04(c118825ig, 1);
                c36443HSzA00.A04(A03(this, pointFA00.x), 2);
                c36443HSzA00.A04(A02(this, pointFA00.y), 3);
                AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA00, interfaceC44543KyPA06);
            }
        }
        return z;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        int i;
        if (motionEvent == null || motionEvent2 == null) {
            return false;
        }
        float x = motionEvent2.getX() - motionEvent.getX();
        float y = motionEvent2.getY() - motionEvent.getY();
        if (Math.abs(y) > Math.abs(x)) {
            i = 42;
            if (y > 0.0f) {
                i = 38;
            }
        } else {
            i = 40;
            if (x > 0.0f) {
                i = 41;
            }
        }
        InterfaceC44543KyP interfaceC44543KyPA06 = A06(i);
        if (interfaceC44543KyPA06 == null) {
            return false;
        }
        HTZ htz = this.A04;
        C36443HSz c36443HSzA00 = A00(this);
        C118825ig c118825ig = this.A02;
        c36443HSzA00.A04(c118825ig, 1);
        AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA00, interfaceC44543KyPA06);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        this.A06 = true;
        InterfaceC44543KyP interfaceC44543KyPA06 = A06(35);
        InterfaceC44543KyP interfaceC44543KyPA062 = A06(61);
        if (interfaceC44543KyPA06 != null) {
            HTZ htz = this.A04;
            C36443HSz c36443HSz = new C36443HSz();
            c36443HSz.A02(this.A03);
            C118825ig c118825ig = this.A02;
            c36443HSz.A04(c118825ig, 1);
            AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyPA06);
        }
        if (this.A01 == null || interfaceC44543KyPA062 == null) {
            return;
        }
        HTZ htz2 = this.A04;
        C36443HSz c36443HSz2 = new C36443HSz();
        c36443HSz2.A02(this.A03);
        C118825ig c118825ig2 = this.A02;
        c36443HSz2.A04(c118825ig2, 1);
        c36443HSz2.A04(htz2, 2);
        A04(motionEvent, this, c36443HSz2, "detected");
        AbstractC22353AkE.A1S(htz2, c118825ig2, c36443HSz2, interfaceC44543KyPA062);
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        InterfaceC44543KyP interfaceC44543KyPA06;
        if (this.A00 == null || this.A01 == null || (interfaceC44543KyPA06 = A06(44)) == null) {
            return false;
        }
        HTZ htz = this.A04;
        C36443HSz c36443HSzA00 = A00(this);
        C118825ig c118825ig = this.A02;
        c36443HSzA00.A04(c118825ig, 1);
        c36443HSzA00.A04(Float.valueOf(scaleGestureDetector.getScaleFactor()), 2);
        c36443HSzA00.A04(A03(this, this.A00.x), 3);
        c36443HSzA00.A04(A02(this, this.A00.y), 4);
        AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA00, interfaceC44543KyPA06);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        float focusX = scaleGestureDetector.getFocusX();
        float focusY = scaleGestureDetector.getFocusY();
        if (this.A01 == null) {
            return true;
        }
        this.A00 = TKP.A00(new PointF(focusX, focusY), this.A01);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.A00 = null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        InterfaceC44543KyP interfaceC44543KyPA06;
        if (this.A01 != null && (interfaceC44543KyPA06 = A06(48)) != null) {
            HTZ htz = this.A04;
            C36443HSz c36443HSzA00 = A00(this);
            C118825ig c118825ig = this.A02;
            c36443HSzA00.A04(c118825ig, 1);
            c36443HSzA00.A04(A03(this, f), 2);
            c36443HSzA00.A04(A02(this, f2), 3);
            Object objA01 = AbstractC36766Hcw.A01(htz, c118825ig, c36443HSzA00.A01(), interfaceC44543KyPA06);
            if (objA01 instanceof Boolean) {
                boolean zA1U = AnonymousClass001.A1U(objA01);
                if (zA1U) {
                    this.A08 = true;
                }
                this.A07 = true;
                return zA1U;
            }
            AbstractC36971HgL.A02("BloksFoaExtensionsGestureListener", "onScroll return value should return boolean (true if handled)");
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return !(A06(36) == null && A06(45) == null && A06(65) == null) && A05(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return A06(36) == null && A06(45) == null && A06(65) == null && A05(motionEvent);
    }
}
