package p000X;

import com.google.protobuf.UnsafeUtil;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class QMG {
    public static final QMG A00 = new PTF();
    public static final QMG A01 = new PTE();

    public List A01(Object msg, long offset) {
        if (!(this instanceof PTE)) {
            return PTF.A00(msg, 10, offset);
        }
        Ry9 ry9 = (Ry9) AbstractC53788QbG.A00(msg, offset);
        if (((AbstractC55219Rcj) ry9).A00) {
            return ry9;
        }
        Ry9 ry9Bko = ry9.Bko(AbstractC50864Ofz.A0E(ry9));
        UnsafeUtil.A05(msg, offset, ry9Bko);
        return ry9Bko;
    }
}
