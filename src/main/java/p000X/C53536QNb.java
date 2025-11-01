package p000X;

import android.util.SparseArray;

/* renamed from: X.QNb */
/* loaded from: classes10.dex */
public final class C53536QNb {
    public final float A00;
    public final SparseArray A01 = AbstractC36435HSq.A0f();
    public final QFP A02;

    public C53536QNb(QFP qfp, float f) {
        this.A00 = f;
        this.A02 = qfp;
    }

    public final Float A00(int i) {
        Integer num;
        float fA00;
        SparseArray sparseArray = this.A01;
        if (sparseArray.size() == 0) {
            return null;
        }
        int size = sparseArray.size();
        int i2 = -1;
        for (int i3 = 0; i3 < size && i > sparseArray.keyAt(i3); i3++) {
            i2 = i3;
        }
        if (i2 != -1) {
            int iKeyAt = sparseArray.keyAt(i2);
            float f = ((C52452Pnc) sparseArray.valueAt(i2)).A00;
            QQX qqx = ((C52452Pnc) sparseArray.valueAt(i2)).A01;
            int i4 = i2 + 1;
            if (i4 < sparseArray.size()) {
                int iKeyAt2 = sparseArray.keyAt(i4);
                float f2 = ((C52452Pnc) sparseArray.valueAt(i4)).A00;
                float f3 = this.A00;
                if (f3 > 0.0f) {
                    f2 = f + (((((2.5f * f3) + f2) - f) % f3) - (f3 * 0.5f));
                }
                if (iKeyAt != iKeyAt2) {
                    float f4 = iKeyAt;
                    float f5 = (i - f4) / (iKeyAt2 - f4);
                    QFP qfp = this.A02;
                    C24750yX.A0G(qqx, 0);
                    try {
                        String strA00 = Q8N.A00(qqx.A00);
                        if (strA00.equals("EASE_IN_SINE")) {
                            num = C0RG.A00;
                        } else if (strA00.equals("EASE_IN_QUAD")) {
                            num = C0RG.A01;
                        } else if (strA00.equals("EASE_IN_CUBIC")) {
                            num = C0RG.A0C;
                        } else if (strA00.equals("EASE_IN_QUART")) {
                            num = C0RG.A0N;
                        } else if (strA00.equals("EASE_IN_QUINT")) {
                            num = C0RG.A0Y;
                        } else if (strA00.equals("EASE_IN_EXPO")) {
                            num = C0RG.A0j;
                        } else if (strA00.equals("EASE_IN_CIRC")) {
                            num = C0RG.A0u;
                        } else if (strA00.equals("EASE_IN_BOUNCE")) {
                            num = C0RG.A15;
                        } else if (strA00.equals("EASE_OUT_SINE")) {
                            num = C0RG.A1G;
                        } else if (strA00.equals("EASE_OUT_QUAD")) {
                            num = C0RG.A1O;
                        } else if (strA00.equals("EASE_OUT_CUBIC")) {
                            num = C0RG.A02;
                        } else if (strA00.equals("EASE_OUT_QUART")) {
                            num = C0RG.A03;
                        } else if (strA00.equals("EASE_OUT_QUINT")) {
                            num = C0RG.A04;
                        } else if (strA00.equals("EASE_OUT_EXPO")) {
                            num = C0RG.A05;
                        } else if (strA00.equals("EASE_OUT_CIRC")) {
                            num = C0RG.A06;
                        } else if (strA00.equals("EASE_OUT_BOUNCE")) {
                            num = C0RG.A07;
                        } else if (strA00.equals("EASE_IN_OUT_SINE")) {
                            num = C0RG.A08;
                        } else if (strA00.equals("EASE_IN_OUT_QUAD")) {
                            num = C0RG.A09;
                        } else if (strA00.equals("EASE_IN_OUT_CUBIC")) {
                            num = C0RG.A0A;
                        } else if (strA00.equals("EASE_IN_OUT_QUART")) {
                            num = C0RG.A0B;
                        } else if (strA00.equals("EASE_IN_OUT_QUINT")) {
                            num = C0RG.A0D;
                        } else if (strA00.equals("EASE_IN_OUT_EXPO")) {
                            num = C0RG.A0E;
                        } else if (strA00.equals("EASE_IN_OUT_CIRC")) {
                            num = C0RG.A0F;
                        } else if (strA00.equals("EASE_IN_OUT_BOUNCE")) {
                            num = C0RG.A0G;
                        } else if (strA00.equals("LINEAR")) {
                            num = C0RG.A0H;
                        } else if (strA00.equals("CONSTANT")) {
                            num = C0RG.A0I;
                        } else if (strA00.equals("TRIANGLE")) {
                            num = C0RG.A0J;
                        } else if (strA00.equals("STEP")) {
                            num = C0RG.A0K;
                        } else if (strA00.equals("EASE_IN")) {
                            num = C0RG.A0L;
                        } else if (strA00.equals("EASE_OUT")) {
                            num = C0RG.A0M;
                        } else if (strA00.equals("EASE_IN_OUT")) {
                            num = C0RG.A0O;
                        } else {
                            if (!strA00.equals("INVALID")) {
                                throw AnonymousClass001.A0L(strA00);
                            }
                            num = C0RG.A0P;
                        }
                        fA00 = AbstractC36435HSq.A00(f2, f, qfp.A00.A03(num, f5));
                    } catch (IllegalArgumentException e) {
                        throw new UnsupportedOperationException(AnonymousClass001.A0Z(qqx, "InterpolationCurve not supported: ", AnonymousClass001.A0k()), e);
                    }
                }
            }
            return Float.valueOf(f);
        }
        fA00 = ((C52452Pnc) sparseArray.valueAt(0)).A00;
        return Float.valueOf(fA00);
    }
}
