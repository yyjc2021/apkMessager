package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes8.dex */
public final class JYP {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public int A06;
    public int A07;
    public int A08;
    public GestureDetector A09;
    public boolean A0A;
    public boolean A0B;
    public float A0C;
    public boolean A0D;
    public boolean A0E;
    public final Context A0F;
    public final InterfaceC44539KyL A0G;

    public JYP(Context context, InterfaceC44539KyL interfaceC44539KyL) {
        this.A0F = context;
        this.A0G = interfaceC44539KyL;
        this.A08 = AbstractC36437HSs.A08(context) * 2;
        this.A07 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009e);
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i > 18) {
            this.A0B = true;
            if (this.A09 == null) {
                this.A09 = new GestureDetector(this.A0F, new C37216HkY(this, 14), null);
            }
            if (i > 22) {
                this.A0E = true;
            }
        }
    }

    public final float A00() {
        if (!AnonymousClass001.A1N(this.A06)) {
            float f = this.A05;
            if (f > 0.0f) {
                return this.A02 / f;
            }
            return 1.0f;
        }
        boolean z = this.A0D;
        float f2 = this.A02;
        float f3 = this.A05;
        boolean z2 = !z ? f2 <= f3 : f2 >= f3;
        float fA01 = AbstractC165607oQ.A01(1.0f, f2 / f3) * 0.5f;
        if (f3 > this.A08) {
            return z2 ? 1.0f + fA01 : 1.0f - fA01;
        }
        return 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058 A[PHI: r9
      0x0058: PHI (r9v3 int) = (r9v0 int), (r9v1 int), (r9v0 int) binds: [B:25:0x004f, B:22:0x004a, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fc A[PHI: r2
      0x00fc: PHI (r2v3 boolean) = (r2v2 boolean), (r2v2 boolean), (r2v7 boolean) binds: [B:64:0x00e5, B:65:0x00e7, B:69:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        int actionIndex;
        int i;
        float f;
        float f2;
        int i2;
        boolean z4;
        boolean zCRU;
        motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (this.A0B) {
            GestureDetector gestureDetector = this.A09;
            C24750yX.A0F(gestureDetector);
            gestureDetector.onTouchEvent(motionEvent);
        }
        int pointerCount = motionEvent.getPointerCount();
        boolean zA1N = AnonymousClass001.A1N(motionEvent.getButtonState() & 32);
        int i3 = this.A06;
        if (i3 == 2) {
            z = zA1N ? false : true;
        }
        if (actionMasked == 1 || actionMasked == 3) {
            z2 = true;
        } else {
            z2 = false;
            if (z) {
            }
        }
        float fA01 = 0.0f;
        if (actionMasked == 0 || z2) {
            if (this.A0A) {
                this.A0G.CRW();
                this.A0A = false;
                this.A0C = 0.0f;
                this.A06 = 0;
                i3 = 0;
            } else {
                if (i3 != 0) {
                    if (z2) {
                        this.A0A = false;
                        this.A0C = 0.0f;
                        this.A06 = 0;
                        return true;
                    }
                }
                if (!this.A0A && this.A0E && i3 == 0 && zA1N) {
                    this.A00 = motionEvent.getX();
                    this.A01 = motionEvent.getY();
                    this.A06 = 2;
                    this.A0C = 0.0f;
                }
                if (actionMasked != 0 || actionMasked == 6 || actionMasked == 5) {
                    z3 = true;
                    if (actionMasked == 6) {
                        actionIndex = motionEvent.getActionIndex();
                        i = pointerCount - 1;
                    } else {
                        actionIndex = -1;
                        i = pointerCount;
                    }
                    if (this.A06 != 0) {
                        f = this.A00;
                        f2 = this.A01;
                        this.A0D = AbstractC93754aD.A1S((motionEvent.getY() > f2 ? 1 : (motionEvent.getY() == f2 ? 0 : -1)));
                    } else {
                        float x = 0.0f;
                        float y = 0.0f;
                        for (int i4 = 0; i4 < pointerCount; i4++) {
                            if (actionIndex != i4) {
                                x += motionEvent.getX(i4);
                                y += motionEvent.getY(i4);
                            }
                        }
                        float f3 = i;
                        f = x / f3;
                        f2 = y / f3;
                    }
                    float fA012 = 0.0f;
                    for (i2 = 0; i2 < pointerCount; i2++) {
                        if (actionIndex != i2) {
                            fA01 += AbstractC165607oQ.A01(motionEvent.getX(i2), f);
                            fA012 += AbstractC165607oQ.A01(motionEvent.getY(i2), f2);
                        }
                    }
                    float f4 = i;
                    float f5 = (fA01 / f4) * 2.0f;
                    float fHypot = (fA012 / f4) * 2.0f;
                    if (this.A06 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                        fHypot = (float) Math.hypot(f5, fHypot);
                    }
                    boolean z5 = this.A0A;
                    zCRU = z5;
                    this.A03 = f;
                    this.A04 = f2;
                    if (z4 || !z5) {
                        if (z3) {
                            this.A02 = fHypot;
                            this.A05 = fHypot;
                            this.A0C = fHypot;
                        }
                        int i5 = this.A06 != 0 ? this.A08 : this.A07;
                        if (!zCRU && fHypot >= i5 && (z5 || AbstractC165607oQ.A01(fHypot, this.A0C) > this.A08)) {
                            this.A02 = fHypot;
                            this.A05 = fHypot;
                            zCRU = this.A0G.CRU(this);
                            this.A0A = zCRU;
                        }
                        if (actionMasked == 2) {
                            this.A02 = fHypot;
                            if (!zCRU || this.A0G.CRS(this)) {
                                this.A05 = this.A02;
                                return true;
                            }
                        }
                    } else {
                        if (fHypot < this.A07 || z3) {
                            this.A0G.CRW();
                            this.A0A = false;
                            zCRU = false;
                            this.A0C = fHypot;
                            if (z3) {
                            }
                        }
                        if (this.A06 != 0) {
                        }
                        if (!zCRU) {
                            this.A02 = fHypot;
                            this.A05 = fHypot;
                            zCRU = this.A0G.CRU(this);
                            this.A0A = zCRU;
                        }
                        if (actionMasked == 2) {
                        }
                    }
                } else {
                    z3 = false;
                    if (z) {
                    }
                    if (actionMasked == 6) {
                    }
                    if (this.A06 != 0) {
                    }
                    float fA0122 = 0.0f;
                    while (i2 < pointerCount) {
                    }
                    float f42 = i;
                    float f52 = (fA01 / f42) * 2.0f;
                    float fHypot2 = (fA0122 / f42) * 2.0f;
                    if (this.A06 != 0) {
                    }
                    boolean z52 = this.A0A;
                    zCRU = z52;
                    this.A03 = f;
                    this.A04 = f2;
                    if (z4) {
                        if (z3) {
                        }
                        if (this.A06 != 0) {
                        }
                        if (!zCRU) {
                        }
                        if (actionMasked == 2) {
                        }
                    }
                }
            }
            if (!z2) {
                if (!this.A0A) {
                    this.A00 = motionEvent.getX();
                    this.A01 = motionEvent.getY();
                    this.A06 = 2;
                    this.A0C = 0.0f;
                }
                if (actionMasked != 0) {
                    z3 = true;
                    if (actionMasked == 6) {
                    }
                    if (this.A06 != 0) {
                    }
                    float fA01222 = 0.0f;
                    while (i2 < pointerCount) {
                    }
                    float f422 = i;
                    float f522 = (fA01 / f422) * 2.0f;
                    float fHypot22 = (fA01222 / f422) * 2.0f;
                    if (this.A06 != 0) {
                    }
                    boolean z522 = this.A0A;
                    zCRU = z522;
                    this.A03 = f;
                    this.A04 = f2;
                    if (z4) {
                    }
                }
            }
        }
        return true;
    }
}
