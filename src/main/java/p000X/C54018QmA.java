package p000X;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* renamed from: X.QmA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54018QmA {
    public static HandlerC51351OrU A0K;
    public float A00;
    public float A01;
    public int A03;
    public long A06;
    public long A09;
    public static final Object A0L = AnonymousClass001.A0S();
    public static final ArrayList A0M = AnonymousClass001.A0t();
    public static final ArrayList A0P = AnonymousClass001.A0t();
    public static final ArrayList A0N = AnonymousClass001.A0t();
    public static final ArrayList A0O = AnonymousClass001.A0t();
    public static final ArrayList A0Q = AnonymousClass001.A0t();
    public static final Interpolator A0R = new AccelerateDecelerateInterpolator();
    public static final C53742Qa8 A0S = new C53742Qa8(64);
    public long A08 = -1;
    public int A02 = 0;
    public boolean A0H = false;
    public int A04 = 0;
    public boolean A0F = false;
    public boolean A0G = false;
    public boolean A0E = false;
    public long A07 = 300;
    public int A05 = 0;
    public ArrayList A0C = null;
    public Interpolator A0A = A0R;
    public ArrayList A0B = null;
    public float[] A0I = new float[2];
    public float[] A0J = new float[2];
    public boolean A0D = true;

    public static C54018QmA A00(float f, float f2) {
        C54018QmA c54018QmA = (C54018QmA) A0S.A00();
        if (c54018QmA == null) {
            c54018QmA = new C54018QmA();
        }
        c54018QmA.A03 = 2;
        float[] fArr = c54018QmA.A0I;
        fArr[0] = 0.0f;
        float[] fArr2 = c54018QmA.A0J;
        fArr2[0] = f;
        fArr[1] = 1.0f;
        fArr2[1] = f2;
        c54018QmA.A0E = false;
        return c54018QmA;
    }

    public static void A01(C54018QmA c54018QmA) {
        A0M.remove(c54018QmA);
        A0P.remove(c54018QmA);
        A0N.remove(c54018QmA);
        c54018QmA.A04 = 0;
        c54018QmA.A0G = false;
        if (c54018QmA.A0F) {
            c54018QmA.A0F = false;
            ArrayList arrayList = c54018QmA.A0B;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    R1V r1v = (R1V) c54018QmA.A0B.get(i);
                    if (c54018QmA == r1v.A0N) {
                        r1v.A0N = null;
                    } else if (c54018QmA == r1v.A0O) {
                        r1v.A0O = null;
                    } else if (c54018QmA == r1v.A0P) {
                        r1v.A0P = null;
                    } else if (c54018QmA == r1v.A0M) {
                        r1v.A0M = null;
                    }
                    c54018QmA.A04();
                    if (r1v.A0W && r1v.A0N == null && r1v.A0O == null && r1v.A0P == null && r1v.A0M == null) {
                        r1v.A0W = false;
                        InterfaceC55618Rlf interfaceC55618Rlf = r1v.A0B;
                        if (interfaceC55618Rlf != null) {
                            r1v.A0B = null;
                            interfaceC55618Rlf.onFinish();
                        }
                        r1v.A04();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C54018QmA c54018QmA, long j) {
        float fMin;
        int i;
        float interpolation;
        ArrayList arrayList;
        int i2 = c54018QmA.A04;
        boolean z = true;
        if (i2 == 0) {
            c54018QmA.A04 = 1;
            i2 = 1;
            long j2 = c54018QmA.A08;
            if (j2 < 0) {
                c54018QmA.A09 = j;
            } else {
                c54018QmA.A09 = j - j2;
                c54018QmA.A08 = -1L;
            }
        }
        if (i2 != 1 && i2 != 2) {
            return false;
        }
        long j3 = c54018QmA.A07;
        if (j3 > 0) {
            fMin = (j - c54018QmA.A09) / j3;
            if (fMin < 1.0f) {
                z = false;
            }
            i = c54018QmA.A03;
            if (i == 2) {
                if (c54018QmA.A0D) {
                    c54018QmA.A0D = false;
                    float[] fArr = c54018QmA.A0J;
                    c54018QmA.A01 = fArr[1] - fArr[0];
                }
                interpolation = c54018QmA.A0J[0] + (c54018QmA.A0A.getInterpolation(fMin) * c54018QmA.A01);
            } else if (fMin <= 0.0f) {
                float interpolation2 = c54018QmA.A0A.getInterpolation(fMin);
                float[] fArr2 = c54018QmA.A0I;
                float f = fArr2[0];
                float f2 = (interpolation2 - f) / (fArr2[1] - f);
                float[] fArr3 = c54018QmA.A0J;
                float f3 = fArr3[0];
                interpolation = f3 + (f2 * (fArr3[1] - f3));
            } else if (fMin >= 1.0f) {
                float interpolation3 = c54018QmA.A0A.getInterpolation(fMin);
                float[] fArr4 = c54018QmA.A0I;
                int i3 = c54018QmA.A03;
                int i4 = i3 - 2;
                float f4 = fArr4[i4];
                int i5 = i3 - 1;
                float f5 = (interpolation3 - f4) / (fArr4[i5] - f4);
                float[] fArr5 = c54018QmA.A0J;
                interpolation = fArr5[i4] + (f5 * (fArr5[i5] - fArr5[i3 - 2]));
            } else {
                interpolation = c54018QmA.A0J[i - 1];
            }
            c54018QmA.A00 = interpolation;
            arrayList = c54018QmA.A0C;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((InterfaceC55620Rlh) c54018QmA.A0C.get(i6)).BpD(c54018QmA);
                }
            }
            return z;
        }
        fMin = 1.0f;
        int i7 = c54018QmA.A02;
        int i8 = c54018QmA.A05;
        if (i7 >= i8 && i8 != -1) {
            fMin = Math.min(fMin, 1.0f);
            i = c54018QmA.A03;
            if (i == 2) {
            }
            c54018QmA.A00 = interpolation;
            arrayList = c54018QmA.A0C;
            if (arrayList != null) {
            }
            return z;
        }
        ArrayList arrayList2 = c54018QmA.A0B;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                arrayList2.get(i9);
            }
        }
        c54018QmA.A02 = i7 + ((int) fMin);
        fMin %= 1.0f;
        c54018QmA.A09 += j3;
        z = false;
        i = c54018QmA.A03;
        if (i == 2) {
        }
        c54018QmA.A00 = interpolation;
        arrayList = c54018QmA.A0C;
        if (arrayList != null) {
        }
        return z;
    }

    private void A04() {
        ArrayList arrayList = this.A0B;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList arrayList2 = this.A0C;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        this.A09 = 0L;
        this.A08 = -1L;
        this.A02 = 0;
        this.A0H = false;
        this.A06 = 0L;
        this.A04 = 0;
        this.A0F = false;
        this.A0G = false;
        this.A0E = false;
        this.A07 = 300L;
        this.A05 = 0;
        this.A0A = A0R;
        this.A00 = 0.0f;
        this.A0D = true;
        A0S.A02(this);
    }

    public void A03() {
        ArrayList arrayList;
        if (this.A04 != 0 || A0P.contains(this) || A0N.contains(this)) {
            if (this.A0F && (arrayList = this.A0B) != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    R1V r1v = (R1V) this.A0B.get(i);
                    if (this == r1v.A0N) {
                        r1v.A0N = null;
                    } else if (this == r1v.A0O) {
                        r1v.A0O = null;
                    } else if (this == r1v.A0P) {
                        r1v.A0P = null;
                    } else if (this == r1v.A0M) {
                        r1v.A0M = null;
                    }
                    A04();
                    if (r1v.A0N == null && r1v.A0O == null && r1v.A0P == null && r1v.A0M == null) {
                        r1v.A0W = false;
                        if (r1v.A0B != null) {
                            r1v.A0B = null;
                        }
                        r1v.A04();
                    }
                }
            }
            A01(this);
        }
    }

    public void A05() {
        HandlerC51351OrU handlerC51351OrU;
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.A02 = 0;
        this.A04 = 0;
        this.A0G = true;
        this.A0H = false;
        A0P.add(this);
        long jCurrentAnimationTimeMillis = (!this.A0E || this.A04 == 0) ? 0L : AnimationUtils.currentAnimationTimeMillis() - this.A09;
        long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
        if (this.A04 != 1) {
            this.A08 = jCurrentAnimationTimeMillis;
            this.A04 = AbstractC36437HSs.A02(this.A0E ? 1 : 0);
        }
        this.A09 = jCurrentAnimationTimeMillis2 - jCurrentAnimationTimeMillis;
        this.A0E = true;
        A02(this, jCurrentAnimationTimeMillis2);
        this.A0F = true;
        ArrayList arrayList = this.A0B;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList.get(i);
            }
        }
        synchronized (A0L) {
            handlerC51351OrU = A0K;
            if (handlerC51351OrU == null) {
                handlerC51351OrU = new HandlerC51351OrU();
                A0K = handlerC51351OrU;
            }
        }
        handlerC51351OrU.sendEmptyMessage(0);
    }

    public void A06(long j) {
        if (j < 0) {
            throw AbstractC93754aD.A0k("Animators cannot have negative duration: ", j);
        }
        this.A07 = j;
    }

    public void A07(R1V r1v) {
        ArrayList arrayListA0t = this.A0B;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            this.A0B = arrayListA0t;
        }
        arrayListA0t.add(r1v);
    }

    public void A08(InterfaceC55620Rlh interfaceC55620Rlh) {
        ArrayList arrayListA0t = this.A0C;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            this.A0C = arrayListA0t;
        }
        arrayListA0t.add(interfaceC55620Rlh);
    }
}
