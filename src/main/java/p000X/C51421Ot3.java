package p000X;

import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ot3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51421Ot3 extends QMJ {
    public final long A00;
    public final List A01;
    public final List A02;

    public C51421Ot3(int i, long j) {
        super.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = j;
        this.A02 = AnonymousClass001.A0t();
        this.A01 = AnonymousClass001.A0t();
    }

    public C51421Ot3 A00(int i) {
        List list = this.A01;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            C51421Ot3 c51421Ot3 = (C51421Ot3) list.get(i2);
            if (((QMJ) c51421Ot3).A00 == i) {
                return c51421Ot3;
            }
        }
        return null;
    }

    public C51420Ot2 A01(int i) {
        List list = this.A02;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            C51420Ot2 c51420Ot2 = (C51420Ot2) list.get(i2);
            if (((QMJ) c51420Ot2).A00 == i) {
                return c51420Ot2;
            }
        }
        return null;
    }

    @Override // p000X.QMJ
    public String toString() {
        return AbstractC10760Rg.A12(QMJ.A00(super.A00), " leaves: ", Arrays.toString(this.A02.toArray()), " containers: ", Arrays.toString(this.A01.toArray()));
    }
}
