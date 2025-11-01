package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class QO0 {
    public float A00;
    public final int A01;
    public final QXA A02;
    public final Map A03;

    public QO0(QXA qxa, int i, int i2) {
        C24750yX.A0G(qxa, 3);
        this.A02 = qxa;
        this.A03 = AnonymousClass001.A0w();
        this.A01 = i2 < 1 ? 1 : i2;
        float f = i / i2;
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 0.99f) {
            f = 0.99f;
        }
        this.A00 = f;
    }

    public final void A00(C53769Qah c53769Qah, float f) {
        PfG pfG = c53769Qah.A04;
        PfG pfG2 = PfG.A04;
        if (pfG == pfG2) {
            Map map = this.A03;
            Number numberA0m = C18N.A0m(c53769Qah, map);
            float fFloatValue = f - (numberA0m != null ? numberA0m.floatValue() : 0.0f);
            if (fFloatValue < 0.0f) {
                fFloatValue = 0.0f;
            } else if (fFloatValue > 1.0f) {
                fFloatValue = 1.0f;
            }
            float f2 = this.A00 + (fFloatValue / this.A01);
            this.A00 = f2;
            map.put(c53769Qah, Float.valueOf(f));
            f = f2;
        }
        QXA qxa = this.A02;
        if (PfG.A02 == pfG) {
            qxa.A00 = f;
        } else {
            if (pfG2 != pfG) {
                qxa.A00 = f;
            }
            qxa.A02 = f;
        }
        QXA.A00(qxa);
    }
}
