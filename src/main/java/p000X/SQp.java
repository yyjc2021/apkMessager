package p000X;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* loaded from: classes11.dex */
public final class SQp extends S3Q {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public long A05;
    public Matrix A06;
    public Matrix A07;
    public SR2 A08;
    public SR2 A09;
    public SR2 A0A;
    public SR2 A0B;
    public VelocityTracker A0C;
    public InterfaceC60133U9x A0D;

    private void A00(MotionEvent motionEvent) {
        this.A07.set(this.A06);
        SR2 sr2 = this.A0B;
        sr2.A00 = motionEvent.getX();
        sr2.A01 = motionEvent.getY();
        AbstractC56362S3g abstractC56362S3g = super.A02;
        C57272Sk5 c57272Sk5A01 = abstractC56362S3g.A01(motionEvent.getX(), motionEvent.getY());
        this.A0D = c57272Sk5A01 != null ? abstractC56362S3g.A09.A01(c57272Sk5A01.A06) : null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        AbstractC56362S3g abstractC56362S3g = super.A02;
        SQe sQe = (SQe) abstractC56362S3g;
        if (abstractC56362S3g.A09.A00() > 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            TH2 th2 = super.A02.A0F;
            SR2 sr2A00 = SR2.A00(x - th2.A04.left, -((r1.getMeasuredHeight() - y) - (th2.A00 - th2.A04.bottom)));
            float f = sr2A00.A00;
            float f2 = sr2A00.A01;
            TH2 th22 = ((AbstractC56362S3g) sQe).A0F;
            Matrix matrix = sQe.A01;
            matrix.reset();
            matrix.set(th22.A06);
            matrix.postScale(1.4f, 1.4f, f, -f2);
            th22.A00(matrix, sQe, false);
            sQe.A02();
            sQe.postInvalidate();
            SR2.A02.A03(sr2A00);
        }
        return super.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return super.onFling(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        AbstractC56362S3g abstractC56362S3g;
        C57272Sk5 c57272Sk5;
        AbstractC56362S3g abstractC56362S3g2 = super.A02;
        if (!abstractC56362S3g2.A0K) {
            return false;
        }
        C57272Sk5 c57272Sk5A01 = abstractC56362S3g2.A01(motionEvent.getX(), motionEvent.getY());
        if (c57272Sk5A01 == null || ((c57272Sk5 = super.A03) != null && c57272Sk5A01.A06 == c57272Sk5.A06 && c57272Sk5A01.A02 == c57272Sk5.A02)) {
            abstractC56362S3g = super.A02;
            c57272Sk5A01 = null;
        } else {
            abstractC56362S3g = super.A02;
        }
        abstractC56362S3g.A04(c57272Sk5A01);
        super.A03 = c57272Sk5A01;
        return super.onSingleTapUp(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0255 A[PHI: r3
      0x0255: PHI (r3v6 boolean) = (r3v5 boolean), (r3v7 boolean) binds: [B:98:0x0252, B:94:0x022a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022c  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zA1S;
        C57272Sk5 c57272Sk5;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTrackerObtain = this.A0C;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.A0C = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        if (motionEvent.getActionMasked() == 3 && (velocityTracker = this.A0C) != null) {
            velocityTracker.recycle();
            this.A0C = null;
        }
        if (super.A00 == 0) {
            super.A01.onTouchEvent(motionEvent);
        }
        AbstractC56362S3g abstractC56362S3g = super.A02;
        SQe sQe = (SQe) abstractC56362S3g;
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            SR2 sr2 = this.A09;
            sr2.A00 = 0.0f;
            sr2.A01 = 0.0f;
            A00(motionEvent);
        } else if (action == 1) {
            VelocityTracker velocityTracker2 = this.A0C;
            int pointerId = motionEvent.getPointerId(0);
            velocityTracker2.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, TUO.A01);
            float yVelocity = velocityTracker2.getYVelocity(pointerId);
            float xVelocity = velocityTracker2.getXVelocity(pointerId);
            float fAbs = Math.abs(xVelocity);
            float f = TUO.A00;
            if ((fAbs > f || Math.abs(yVelocity) > f) && super.A00 == 1 && abstractC56362S3g.A0I) {
                SR2 sr22 = this.A09;
                sr22.A00 = 0.0f;
                sr22.A01 = 0.0f;
                this.A05 = AnimationUtils.currentAnimationTimeMillis();
                SR2 sr23 = this.A08;
                sr23.A00 = motionEvent.getX();
                sr23.A01 = motionEvent.getY();
                SR2 sr24 = this.A09;
                sr24.A00 = xVelocity;
                sr24.A01 = yVelocity;
                abstractC56362S3g.postInvalidateOnAnimation();
            }
            int i = super.A00;
            if (i == 2 || i == 3 || i == 4 || i == 5) {
                sQe.A02();
                abstractC56362S3g.postInvalidate();
            }
            super.A00 = 0;
            AbstractC36438HSt.A1D(abstractC56362S3g, false);
            VelocityTracker velocityTracker3 = this.A0C;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.A0C = null;
            }
        } else if (action == 2) {
            int i2 = super.A00;
            if (i2 == 1) {
                AbstractC36438HSt.A1D(abstractC56362S3g, true);
                float x = sQe.A0E ? motionEvent.getX() - this.A0B.A00 : 0.0f;
                float y = sQe.A0F ? motionEvent.getY() - this.A0B.A01 : 0.0f;
                this.A06.set(this.A07);
                this.A06.postTranslate(x, y);
            } else if (i2 == 2 || i2 == 3 || i2 == 4) {
                AbstractC36438HSt.A1D(abstractC56362S3g, true);
                if (motionEvent.getPointerCount() >= 2) {
                    float fA00 = (float) AbstractC56224RyX.A00(motionEvent.getX(0) - motionEvent.getX(1), motionEvent.getY(0) - motionEvent.getY(1));
                    if (fA00 > this.A01) {
                        SR2 sr25 = this.A0A;
                        float f2 = sr25.A00;
                        float f3 = sr25.A01;
                        TH2 th2 = super.A02.A0F;
                        SR2 sr2A00 = SR2.A00(f2 - th2.A04.left, -((r2.getMeasuredHeight() - f3) - (th2.A00 - th2.A04.bottom)));
                        TH2 th22 = super.A02.A0F;
                        int i3 = super.A00;
                        if (i3 == 4) {
                            float f4 = fA00 / this.A02;
                            if (f4 < 1.0f) {
                                zA1S = C18O.A1T((th22.A02 > 1.0f ? 1 : (th22.A02 == 1.0f ? 0 : -1)));
                                if (th22.A03 > 1.0f) {
                                    this.A06.set(this.A07);
                                    this.A06.postScale(f4, f4, sr2A00.A00, sr2A00.A01);
                                } else if (zA1S) {
                                }
                            } else {
                                zA1S = AbstractC93754aD.A1S((th22.A02 > Float.MAX_VALUE ? 1 : (th22.A02 == Float.MAX_VALUE ? 0 : -1)));
                                if (th22.A03 < Float.MAX_VALUE) {
                                }
                            }
                        } else if (i3 == 2) {
                            float fA01 = AbstractC165607oQ.A01(motionEvent.getX(0), motionEvent.getX(1)) / this.A03;
                            if (fA01 >= 1.0f ? th22.A02 < Float.MAX_VALUE : th22.A02 > 1.0f) {
                                this.A06.set(this.A07);
                                this.A06.postScale(fA01, 1.0f, sr2A00.A00, sr2A00.A01);
                            }
                        } else if (i3 == 3) {
                            float fA012 = AbstractC165607oQ.A01(motionEvent.getY(0), motionEvent.getY(1)) / this.A04;
                            if (fA012 >= 1.0f ? th22.A03 < Float.MAX_VALUE : th22.A03 > 1.0f) {
                                this.A06.set(this.A07);
                                this.A06.postScale(1.0f, fA012, sr2A00.A00, sr2A00.A01);
                            }
                        }
                        SR2.A02.A03(sr2A00);
                    }
                }
            } else if (i2 == 0) {
                float x2 = motionEvent.getX();
                SR2 sr26 = this.A0B;
                if (Math.abs((float) AbstractC56224RyX.A00(x2 - sr26.A00, motionEvent.getY() - sr26.A01)) > this.A00 && (sQe.A0E || sQe.A0F)) {
                    TH2 th23 = ((AbstractC56362S3g) sQe).A0F;
                    if (th23.A02 > 1.0f || th23.A03 > 1.0f) {
                        float fA013 = AbstractC165607oQ.A01(motionEvent.getX(), sr26.A00);
                        float fA014 = AbstractC165607oQ.A01(motionEvent.getY(), sr26.A01);
                        if ((sQe.A0E || fA014 >= fA013) && (sQe.A0F || fA014 <= fA013)) {
                            super.A00 = 1;
                        }
                    } else {
                        AbstractC56362S3g abstractC56362S3g2 = super.A02;
                        C57272Sk5 c57272Sk5A01 = abstractC56362S3g2.A01(motionEvent.getX(), motionEvent.getY());
                        if (c57272Sk5A01 != null && ((c57272Sk5 = super.A03) == null || c57272Sk5A01.A06 != c57272Sk5.A06 || c57272Sk5A01.A02 != c57272Sk5.A02)) {
                            super.A03 = c57272Sk5A01;
                            abstractC56362S3g2.A04(c57272Sk5A01);
                        }
                    }
                }
            }
        } else if (action == 3) {
            super.A00 = 0;
        } else if (action != 5) {
            if (action == 6) {
                VelocityTracker velocityTracker4 = this.A0C;
                velocityTracker4.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, TUO.A01);
                int actionIndex = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float xVelocity2 = velocityTracker4.getXVelocity(pointerId2);
                float yVelocity2 = velocityTracker4.getYVelocity(pointerId2);
                int pointerCount = motionEvent.getPointerCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= pointerCount) {
                        break;
                    }
                    if (i4 != actionIndex) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((velocityTracker4.getXVelocity(pointerId3) * xVelocity2) + (velocityTracker4.getYVelocity(pointerId3) * yVelocity2) < 0.0f) {
                            velocityTracker4.clear();
                            break;
                        }
                    }
                    i4++;
                }
                super.A00 = 5;
            }
        } else if (motionEvent.getPointerCount() >= 2) {
            AbstractC36438HSt.A1D(abstractC56362S3g, true);
            A00(motionEvent);
            this.A03 = AbstractC165607oQ.A01(motionEvent.getX(0), motionEvent.getX(1));
            this.A04 = AbstractC165607oQ.A01(motionEvent.getY(0), motionEvent.getY(1));
            float fA002 = (float) AbstractC56224RyX.A00(motionEvent.getX(0) - motionEvent.getX(1), motionEvent.getY(0) - motionEvent.getY(1));
            this.A02 = fA002;
            if (fA002 > 10.0f) {
                super.A00 = this.A03 > this.A04 ? 2 : 3;
            }
            SR2 sr27 = this.A0A;
            float x3 = motionEvent.getX(0) + motionEvent.getX(1);
            float y2 = motionEvent.getY(0) + motionEvent.getY(1);
            sr27.A00 = x3 / 2.0f;
            sr27.A01 = y2 / 2.0f;
        }
        TH2 th24 = abstractC56362S3g.A0F;
        Matrix matrix = this.A06;
        th24.A00(matrix, abstractC56362S3g, true);
        this.A06 = matrix;
        return true;
    }
}
