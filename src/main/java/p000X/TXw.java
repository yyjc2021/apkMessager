package p000X;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;

/* loaded from: classes11.dex */
public final class TXw implements View.OnTouchListener {
    public float A00;
    public float A01;
    public GestureDetector A02;
    public ScaleGestureDetector A03;
    public S3P A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:155:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x012c  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        boolean z;
        int i;
        Matrix matrix = TKP.A00;
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.transform(view.getMatrix());
        motionEventObtain.offsetLocation(view.getLeft(), view.getTop());
        try {
            ScaleGestureDetector scaleGestureDetector = this.A03;
            scaleGestureDetector.onTouchEvent(motionEventObtain);
            ViewParent parent = view.getParent();
            boolean z2 = true;
            if (!scaleGestureDetector.isInProgress() || this.A04.A06(44) == null) {
                zOnTouchEvent = this.A02.onTouchEvent(motionEventObtain);
            } else {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    this.A06 = true;
                }
                zOnTouchEvent = true;
            }
            int actionMasked = motionEventObtain.getActionMasked();
            if (parent == null) {
                z2 = zOnTouchEvent;
            } else {
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        S3P s3p = this.A04;
                        s3p.A08 = false;
                        if (s3p.A06) {
                            if (s3p.A01 != null) {
                                InterfaceC44543KyP interfaceC44543KyPA06 = s3p.A06(53);
                                InterfaceC44543KyP interfaceC44543KyPA062 = s3p.A06(61);
                                if (interfaceC44543KyPA06 != null) {
                                    HTZ htz = s3p.A04;
                                    C36443HSz c36443HSzA00 = S3P.A00(s3p);
                                    C118825ig c118825ig = s3p.A02;
                                    c36443HSzA00.A04(c118825ig, 1);
                                    c36443HSzA00.A04(S3P.A01(motionEventObtain, s3p, c36443HSzA00, 2), 3);
                                    AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA00, interfaceC44543KyPA06);
                                }
                                if (interfaceC44543KyPA062 != null) {
                                    HTZ htz2 = s3p.A04;
                                    C36443HSz c36443HSzA002 = S3P.A00(s3p);
                                    C118825ig c118825ig2 = s3p.A02;
                                    c36443HSzA002.A04(c118825ig2, 1);
                                    c36443HSzA002.A04(htz2, 2);
                                    S3P.A04(motionEventObtain, s3p, c36443HSzA002, "released");
                                    AbstractC22353AkE.A1S(htz2, c118825ig2, c36443HSzA002, interfaceC44543KyPA062);
                                }
                            }
                            s3p.A06 = false;
                        }
                        InterfaceC44543KyP interfaceC44543KyPA063 = s3p.A06(50);
                        if (interfaceC44543KyPA063 != null && s3p.A01 != null) {
                            PointF pointFA00 = TKP.A00(AbstractC36438HSt.A0P(motionEventObtain), s3p.A01);
                            HTZ htz3 = s3p.A04;
                            C36443HSz c36443HSzA003 = S3P.A00(s3p);
                            C118825ig c118825ig3 = s3p.A02;
                            c36443HSzA003.A04(c118825ig3, 1);
                            c36443HSzA003.A04(S3P.A03(s3p, pointFA00.x), 2);
                            c36443HSzA003.A04(S3P.A02(s3p, pointFA00.y), 3);
                            AbstractC22353AkE.A1S(htz3, c118825ig3, c36443HSzA003, interfaceC44543KyPA063);
                        }
                    } else if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            S3P s3p2 = this.A04;
                            InterfaceC44543KyP interfaceC44543KyPA064 = s3p2.A06(61);
                            if (s3p2.A06 && interfaceC44543KyPA064 != null && s3p2.A01 != null) {
                                HTZ htz4 = s3p2.A04;
                                C36443HSz c36443HSzA004 = S3P.A00(s3p2);
                                C118825ig c118825ig4 = s3p2.A02;
                                c36443HSzA004.A04(c118825ig4, 1);
                                c36443HSzA004.A04(htz4, 2);
                                S3P.A04(motionEventObtain, s3p2, c36443HSzA004, "cancelled");
                                AbstractC22353AkE.A1S(htz4, c118825ig4, c36443HSzA004, interfaceC44543KyPA064);
                            }
                            InterfaceC44543KyP interfaceC44543KyPA065 = s3p2.A06(66);
                            if (interfaceC44543KyPA065 != null && s3p2.A01 != null) {
                                PointF pointFA002 = TKP.A00(AbstractC36438HSt.A0P(motionEventObtain), s3p2.A01);
                                HTZ htz5 = s3p2.A04;
                                C36443HSz c36443HSzA005 = S3P.A00(s3p2);
                                C118825ig c118825ig5 = s3p2.A02;
                                c36443HSzA005.A04(c118825ig5, 1);
                                c36443HSzA005.A04(S3P.A03(s3p2, pointFA002.x), 2);
                                c36443HSzA005.A04(S3P.A02(s3p2, pointFA002.y), 3);
                                AbstractC22353AkE.A1S(htz5, c118825ig5, c36443HSzA005, interfaceC44543KyPA065);
                            }
                            s3p2.A06 = false;
                        }
                    } else if (this.A00 == Float.MAX_VALUE || this.A01 == Float.MAX_VALUE) {
                        z = false;
                        if (this.A06) {
                            if (z) {
                                parent.requestDisallowInterceptTouchEvent(true);
                                this.A06 = true;
                            }
                        } else if (!z) {
                            parent.requestDisallowInterceptTouchEvent(false);
                            this.A06 = false;
                        }
                    } else {
                        if (motionEventObtain.getPointerCount() <= 1 || this.A04.A06(44) == null) {
                            S3P s3p3 = this.A04;
                            if ((!s3p3.A08 && s3p3.A07) || s3p3.A06(48) == null) {
                                if (AbstractC165607oQ.A01(motionEventObtain.getY(), this.A01) > Math.abs(motionEventObtain.getX() - this.A00)) {
                                    if (s3p3.A06(38) == null) {
                                        i = 42;
                                        if (s3p3.A06(i) == null) {
                                        }
                                        if (this.A06) {
                                        }
                                    }
                                } else if (s3p3.A06(40) == null) {
                                    i = 41;
                                    if (s3p3.A06(i) == null) {
                                    }
                                    if (this.A06) {
                                    }
                                }
                            }
                        }
                        z = true;
                        if (this.A06) {
                        }
                    }
                    if (this.A06) {
                        parent.requestDisallowInterceptTouchEvent(false);
                        this.A06 = false;
                    }
                    this.A01 = Float.MAX_VALUE;
                    this.A00 = Float.MAX_VALUE;
                    this.A08 = false;
                } else {
                    this.A00 = motionEventObtain.getX();
                    this.A01 = motionEventObtain.getY();
                    parent.requestDisallowInterceptTouchEvent(true);
                    this.A06 = true;
                    this.A08 = true;
                }
                z2 = zOnTouchEvent;
            }
            this.A04.A07 = false;
            return z2;
        } finally {
            motionEventObtain.recycle();
        }
    }
}
