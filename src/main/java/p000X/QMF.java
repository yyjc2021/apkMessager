package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public abstract class QMF {
    public static final QMF A00 = new C51972PQh();
    public static final QMF A01 = new C51971PQg();

    public List A01(Object msg, long offset) {
        if (!(this instanceof C51971PQg)) {
            return C51972PQh.A00(msg, 10, offset);
        }
        Ry8 ry8 = (Ry8) AbstractC53787QbF.A00(msg, offset);
        if (((AbstractC55217Rch) ry8).A00) {
            return ry8;
        }
        Ry8 ry8Bkn = ry8.Bkn(AbstractC50864Ofz.A0E(ry8));
        C54078Qo3.A05(msg, offset, ry8Bkn);
        return ry8Bkn;
    }
}
