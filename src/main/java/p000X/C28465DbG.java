package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.DbG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28465DbG implements C2YB {
    public final int A00;

    public C28465DbG(int i) {
        this.A00 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C24143Bb2 c24143Bb2;
        C3d3 c3d3 = (C3d3) obj;
        C24750yX.A0G(c3d3, 1);
        C52992Xz c52992Xz = (C52992Xz) c3d3;
        C672832z c672832z = (C672832z) c52992Xz.A01.A00(C672832z.A01);
        if (!c52992Xz.A04 || c672832z == null) {
            return null;
        }
        List list = c672832z.A00;
        if (list.isEmpty()) {
            return null;
        }
        int size = list.size();
        if (size != 1) {
            C194999Ho c194999Ho = (C194999Ho) list.get(0);
            int i = this.A00;
            if (size != 2) {
                C24750yX.A0G(c194999Ho, 1);
                C24144Bb3 c24144Bb3 = new C24144Bb3();
                c24144Bb3.A01 = c194999Ho;
                c24144Bb3.A00 = i;
                c24143Bb2 = c24144Bb3;
            } else {
                C24750yX.A0G(c194999Ho, 1);
                C24142Bb1 c24142Bb1 = new C24142Bb1();
                c24142Bb1.A01 = c194999Ho;
                c24142Bb1.A00 = i;
                c24143Bb2 = c24142Bb1;
            }
        } else {
            C194999Ho c194999Ho2 = (C194999Ho) list.get(0);
            int i2 = this.A00;
            C24750yX.A0G(c194999Ho2, 1);
            C24143Bb2 c24143Bb22 = new C24143Bb2();
            c24143Bb22.A01 = c194999Ho2;
            c24143Bb22.A00 = i2;
            c24143Bb2 = c24143Bb22;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24143Bb2;
    }
}
