package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.4VH */
/* loaded from: classes3.dex */
public final class C4VH {
    public static int A03;
    public AbstractC92694Vo A00;
    public AbstractC92694Vo A01;
    public ArrayList A02;

    public static long A00(C4Vn c4Vn, C4VH c4vh, long j) {
        AbstractC92694Vo abstractC92694Vo = c4Vn.A05;
        if (abstractC92694Vo instanceof C4OI) {
            return j;
        }
        List list = c4Vn.A07;
        int size = list.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            InterfaceC93224Yi interfaceC93224Yi = (InterfaceC93224Yi) list.get(i);
            if (interfaceC93224Yi instanceof C4Vn) {
                C4Vn c4Vn2 = (C4Vn) interfaceC93224Yi;
                if (c4Vn2.A05 != abstractC92694Vo) {
                    jMin = Math.min(jMin, A00(c4Vn2, c4vh, c4Vn2.A00 + j));
                }
            }
        }
        if (c4Vn != abstractC92694Vo.A03) {
            return jMin;
        }
        long jA0A = abstractC92694Vo.A0A();
        long j2 = j - jA0A;
        return Math.min(Math.min(jMin, A00(abstractC92694Vo.A04, c4vh, j2)), j2 - r4.A00);
    }

    public static long A01(C4Vn c4Vn, C4VH c4vh, long j) {
        AbstractC92694Vo abstractC92694Vo = c4Vn.A05;
        if (abstractC92694Vo instanceof C4OI) {
            return j;
        }
        List list = c4Vn.A07;
        int size = list.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            InterfaceC93224Yi interfaceC93224Yi = (InterfaceC93224Yi) list.get(i);
            if (interfaceC93224Yi instanceof C4Vn) {
                C4Vn c4Vn2 = (C4Vn) interfaceC93224Yi;
                if (c4Vn2.A05 != abstractC92694Vo) {
                    jMax = Math.max(jMax, A01(c4Vn2, c4vh, c4Vn2.A00 + j));
                }
            }
        }
        if (c4Vn != abstractC92694Vo.A04) {
            return jMax;
        }
        long jA0A = abstractC92694Vo.A0A();
        long j2 = j + jA0A;
        return Math.max(Math.max(jMax, A01(abstractC92694Vo.A03, c4vh, j2)), j2 - r4.A00);
    }
}
