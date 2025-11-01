package p000X;

import android.graphics.RectF;
import java.util.ArrayList;

/* renamed from: X.QaM */
/* loaded from: classes10.dex */
public final class C53754QaM {
    public C52644Pqq A00;
    public ArrayList A01;
    public boolean A02;
    public final RectF A03 = AbstractC36435HSq.A0a();
    public final RectF A04 = AbstractC36435HSq.A0a();
    public final C54442R6a A05 = new C54442R6a();
    public final Object A06 = AnonymousClass001.A0S();
    public final boolean A07;

    public C53754QaM(boolean z) {
        this.A07 = z;
    }

    public static C52644Pqq A00(C53754QaM c53754QaM, double d) {
        Object obj;
        ArrayList arrayList = c53754QaM.A01;
        if (arrayList == null) {
            C52644Pqq c52644Pqq = c53754QaM.A00;
            if (c52644Pqq == null) {
                throw AnonymousClass001.A0L("Crop properties should not be null");
            }
            return c52644Pqq;
        }
        int iA06 = ECF.A06(arrayList);
        int i = 0;
        int iA062 = 0;
        while (i <= iA06) {
            int i2 = ((iA06 - i) / 2) + i;
            int iMin = Math.min(i2 + 1, iA06);
            if (i2 == iA06) {
                iA062 = iA06;
            }
            float f = (float) ((C52644Pqq) arrayList.get(i2)).A00;
            if (f != d) {
                float f2 = (float) ((C52644Pqq) arrayList.get(iMin)).A00;
                double d2 = f;
                if (d2 >= d || d >= f2) {
                    if (d2 < d) {
                        i = i2 + 1;
                    } else {
                        iA06 = i2 - 1;
                    }
                }
            }
            obj = arrayList.get(i2);
            break;
        }
        if (iA062 > ECF.A06(arrayList)) {
            iA062 = ECF.A06(arrayList);
        }
        obj = arrayList.get(iA062);
        return (C52644Pqq) obj;
    }

    public void A01() {
        if (!this.A07) {
            this.A00 = null;
            return;
        }
        synchronized (this.A06) {
            this.A00 = null;
        }
    }

    public void A02(float f, float f2, float f3, float f4) {
        if (!this.A07) {
            C52644Pqq c52644Pqq = this.A00;
            if (c52644Pqq == null) {
                c52644Pqq = new C52644Pqq();
                c52644Pqq.A01 = f;
                c52644Pqq.A04 = f2;
                c52644Pqq.A03 = f3;
                c52644Pqq.A02 = f4;
                this.A00 = c52644Pqq;
            }
            c52644Pqq.A01 = f;
            c52644Pqq.A04 = f2;
            c52644Pqq.A03 = f3;
            c52644Pqq.A02 = f4;
            return;
        }
        synchronized (this.A06) {
            C52644Pqq c52644Pqq2 = this.A00;
            if (c52644Pqq2 == null) {
                c52644Pqq2 = new C52644Pqq();
                c52644Pqq2.A01 = f;
                c52644Pqq2.A04 = f2;
                c52644Pqq2.A03 = f3;
                c52644Pqq2.A02 = f4;
                this.A00 = c52644Pqq2;
            }
            c52644Pqq2.A01 = f;
            c52644Pqq2.A04 = f2;
            c52644Pqq2.A03 = f3;
            c52644Pqq2.A02 = f4;
        }
    }

    public boolean A03() {
        boolean z;
        if (!this.A07) {
            return (this.A01 == null && this.A00 == null) ? false : true;
        }
        synchronized (this.A06) {
            z = (this.A01 == null && this.A00 == null) ? false : true;
        }
        return z;
    }
}
