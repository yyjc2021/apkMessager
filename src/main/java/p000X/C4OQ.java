package p000X;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.4OQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4OQ extends C4CK implements InterfaceC88834Ce {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public ValueAnimator A0H;
    public Drawable A0I;
    public Drawable A0J;
    public StateListDrawable A0K;
    public StateListDrawable A0L;
    public AbstractC89334Eq A0M;
    public RecyclerView A0N;
    public Runnable A0O;
    public boolean A0P;
    public boolean A0Q;
    public int[] A0R;
    public int[] A0S;
    public static final int[] A0U = {R.attr.state_pressed};
    public static final int[] A0T = new int[0];

    private void A00() {
        int i = this.A02;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.A0H.cancel();
            }
        }
        this.A02 = 1;
        ValueAnimator valueAnimator = this.A0H;
        valueAnimator.setFloatValues(((Number) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        C0ID.A00(valueAnimator);
    }

    private boolean A01(float f, float f2) {
        if (this.A0N.getLayoutDirection() == 1) {
            if (f > this.A0F) {
                return false;
            }
        } else if (f < this.A0A - this.A0F) {
            return false;
        }
        int i = this.A0D;
        int i2 = this.A0E / 2;
        return f2 >= ((float) (i - i2)) && f2 <= ((float) (i + i2));
    }

    @Override // p000X.C4CK
    public void A05(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        int i;
        if (this.A0A != this.A0N.getWidth() || this.A09 != this.A0N.getHeight()) {
            this.A0A = this.A0N.getWidth();
            this.A09 = this.A0N.getHeight();
            A07(0);
            return;
        }
        if (this.A02 != 0) {
            if (this.A0Q) {
                int i2 = this.A0A;
                int i3 = this.A0F;
                int i4 = i2 - i3;
                int i5 = this.A0D;
                int i6 = this.A0E;
                int i7 = i5 - (i6 / 2);
                StateListDrawable stateListDrawable = this.A0L;
                stateListDrawable.setBounds(0, 0, i3, i6);
                Drawable drawable = this.A0J;
                drawable.setBounds(0, 0, this.A0G, this.A09);
                if (this.A0N.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i3, i7);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    i = -i3;
                } else {
                    canvas.translate(i4, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i7);
                    stateListDrawable.draw(canvas);
                    i = -i4;
                }
                canvas.translate(i, -i7);
            }
            if (this.A0P) {
                int i8 = this.A09;
                int i9 = this.A05;
                int i10 = i8 - i9;
                int i11 = this.A04;
                int i12 = this.A06;
                StateListDrawable stateListDrawable2 = this.A0K;
                stateListDrawable2.setBounds(0, 0, i12, i9);
                Drawable drawable2 = this.A0I;
                drawable2.setBounds(0, 0, this.A0A, this.A07);
                canvas.translate(0.0f, i10);
                drawable2.draw(canvas);
                canvas.translate(i11 - (i12 / 2), 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-r5, -i10);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(int i) {
        int i2;
        if (i != 2) {
            if (i == 0) {
                this.A0N.invalidate();
            }
            if (this.A0C != 2) {
                if (i != 2) {
                    this.A0L.setState(A0T);
                    i2 = 1200;
                    this.A0N.removeCallbacks(this.A0O);
                    this.A0N.postDelayed(this.A0O, i2);
                }
            } else if (i == 1) {
                i2 = 1500;
                this.A0N.removeCallbacks(this.A0O);
                this.A0N.postDelayed(this.A0O, i2);
            }
            this.A0C = i;
        }
        if (this.A0C != 2) {
            this.A0L.setState(A0U);
            this.A0N.removeCallbacks(this.A0O);
        }
        A00();
        if (this.A0C != 2) {
        }
        this.A0C = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (r1 != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    @Override // p000X.InterfaceC88834Ce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
        int i = this.A0C;
        if (i == 1) {
            boolean zA01 = A01(motionEvent.getX(), motionEvent.getY());
            float x = motionEvent.getX();
            if (motionEvent.getY() >= this.A09 - this.A05) {
                int i2 = this.A04;
                int i3 = this.A06 / 2;
                if (x >= i2 - i3) {
                    boolean z = x <= ((float) (i2 + i3));
                    if (motionEvent.getAction() == 0) {
                        if (zA01) {
                            if (!z) {
                                this.A03 = 2;
                                this.A01 = (int) motionEvent.getY();
                            }
                            A07(2);
                            return true;
                        }
                        this.A03 = 1;
                        this.A00 = (int) motionEvent.getX();
                        A07(2);
                        return true;
                    }
                }
            }
        } else if (i == 2) {
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC88834Ce
    public void CPg(boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    @Override // p000X.InterfaceC88834Ce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
        boolean z;
        if (this.A0C != 0) {
            if (motionEvent.getAction() == 0) {
                boolean zA01 = A01(motionEvent.getX(), motionEvent.getY());
                float x = motionEvent.getX();
                if (motionEvent.getY() >= this.A09 - this.A05) {
                    int i = this.A04;
                    int i2 = this.A06 / 2;
                    if (x >= i - i2) {
                        z = x <= ((float) (i + i2));
                    }
                }
                if (zA01) {
                    if (!z) {
                        this.A03 = 2;
                        this.A01 = (int) motionEvent.getY();
                    }
                    A07(2);
                    return;
                }
                if (!z) {
                    return;
                }
                this.A03 = 1;
                this.A00 = (int) motionEvent.getX();
                A07(2);
                return;
            }
            if (motionEvent.getAction() == 1 && this.A0C == 2) {
                this.A01 = 0.0f;
                this.A00 = 0.0f;
                A07(1);
                this.A03 = 0;
                return;
            }
            if (motionEvent.getAction() == 2 && this.A0C == 2) {
                A00();
                if (this.A03 == 1) {
                    float x2 = motionEvent.getX();
                    int[] iArr = this.A0R;
                    int i3 = this.A08;
                    iArr[0] = i3;
                    int i4 = this.A0A - i3;
                    iArr[1] = i4;
                    float fMax = Math.max(iArr[0], Math.min(i4, x2));
                    if (Math.abs(this.A04 - fMax) >= 2.0f) {
                        float f = this.A00;
                        int iComputeHorizontalScrollRange = this.A0N.computeHorizontalScrollRange();
                        int iComputeHorizontalScrollOffset = this.A0N.computeHorizontalScrollOffset();
                        int i5 = this.A0A;
                        int i6 = iArr[1] - iArr[0];
                        if (i6 != 0) {
                            int i7 = iComputeHorizontalScrollRange - i5;
                            int i8 = (int) (((fMax - f) / i6) * i7);
                            int i9 = iComputeHorizontalScrollOffset + i8;
                            if (i9 < i7 && i9 >= 0 && i8 != 0) {
                                this.A0N.scrollBy(i8, 0);
                            }
                        }
                        this.A00 = fMax;
                    }
                }
                if (this.A03 == 2) {
                    float y = motionEvent.getY();
                    int[] iArr2 = this.A0S;
                    int i10 = this.A08;
                    iArr2[0] = i10;
                    int i11 = this.A09 - i10;
                    iArr2[1] = i11;
                    float fMax2 = Math.max(iArr2[0], Math.min(i11, y));
                    if (Math.abs(this.A0D - fMax2) >= 2.0f) {
                        float f2 = this.A01;
                        int iComputeVerticalScrollRange = this.A0N.computeVerticalScrollRange();
                        int iComputeVerticalScrollOffset = this.A0N.computeVerticalScrollOffset();
                        int i12 = this.A09;
                        int i13 = iArr2[1] - iArr2[0];
                        if (i13 != 0) {
                            int i14 = iComputeVerticalScrollRange - i12;
                            int i15 = (int) (((fMax2 - f2) / i13) * i14);
                            int i16 = iComputeVerticalScrollOffset + i15;
                            if (i16 < i14 && i16 >= 0 && i15 != 0) {
                                this.A0N.scrollBy(0, i15);
                            }
                        }
                        this.A01 = fMax2;
                    }
                }
            }
        }
    }
}
