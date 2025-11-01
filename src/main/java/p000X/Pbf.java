package p000X;

import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Pbf extends QMm {
    public final long A00;
    public final List A01;
    public final List A02;

    public Pbf(int i, long j) {
        super.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = j;
        this.A02 = AnonymousClass001.A0t();
        this.A01 = AnonymousClass001.A0t();
    }

    public Pbf A00(int i) {
        List list = this.A01;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Pbf pbf = (Pbf) list.get(i2);
            if (((QMm) pbf).A00 == i) {
                return pbf;
            }
        }
        return null;
    }

    public Pbe A01(int i) {
        List list = this.A02;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Pbe pbe = (Pbe) list.get(i2);
            if (((QMm) pbe).A00 == i) {
                return pbe;
            }
        }
        return null;
    }

    @Override // p000X.QMm
    public String toString() {
        return AbstractC10760Rg.A12(QMm.A00(super.A00), " leaves: ", Arrays.toString(this.A02.toArray()), " containers: ", Arrays.toString(this.A01.toArray()));
    }
}
