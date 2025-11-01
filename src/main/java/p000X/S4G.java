package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p002ui.unit.Constraints;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S4G extends T9m {
    public final long A00;
    public final InterfaceC60162UBs A01;
    public final UCJ A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ long A05;
    public final /* synthetic */ LazyListState A06;
    public final /* synthetic */ UCJ A07;
    public final /* synthetic */ InterfaceC60084U7b A08;
    public final /* synthetic */ U64 A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;

    public S4G(InterfaceC60162UBs interfaceC60162UBs, LazyListState lazyListState, UCJ ucj, InterfaceC60084U7b interfaceC60084U7b, U64 u64, int i, int i2, long j, long j2, boolean z, boolean z2) {
        int iA01;
        int iA00;
        this.A0A = z;
        this.A07 = ucj;
        this.A03 = i;
        this.A04 = i2;
        this.A08 = interfaceC60084U7b;
        this.A09 = u64;
        this.A0B = z2;
        this.A05 = j2;
        this.A06 = lazyListState;
        this.A01 = interfaceC60162UBs;
        this.A02 = ucj;
        if (z) {
            iA01 = Constraints.A01(j);
            iA00 = Integer.MAX_VALUE;
        } else {
            iA01 = Integer.MAX_VALUE;
            iA00 = Constraints.A00(j);
        }
        this.A00 = TVn.A05(0, iA01, 0, iA00);
    }

    public static final TZO A00(S4G s4g, int i, long j) {
        InterfaceC60162UBs interfaceC60162UBs = s4g.A01;
        Object objAv0 = interfaceC60162UBs.Av0(i);
        Object objAgP = interfaceC60162UBs.AgP(i);
        UCJ ucj = s4g.A02;
        C56373S3s c56373S3s = ((T9m) s4g).A00;
        List list = (List) c56373S3s.A02(i);
        List list2 = list;
        if (list == null) {
            C58710TbM c58710TbM = (C58710TbM) ucj;
            C56373S3s c56373S3s2 = c58710TbM.A00;
            List listDDk = (List) c56373S3s2.A02(i);
            if (listDDk == null) {
                UA5 ua5 = c58710TbM.A03;
                Object objAv02 = ua5.Av0(i);
                listDDk = c58710TbM.A04.DDk(objAv02, c58710TbM.A02.A01(objAv02, ua5.AgP(i), i));
                c56373S3s2.A06(i, listDDk);
            }
            int size = listDDk.size();
            ArrayList arrayListA0u = AnonymousClass001.A0u(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayListA0u.add(((UCI) listDDk.get(i2)).Bju(j));
            }
            c56373S3s.A06(i, arrayListA0u);
            list2 = arrayListA0u;
        }
        int i3 = i == s4g.A03 + (-1) ? 0 : s4g.A04;
        boolean z = s4g.A0A;
        InterfaceC60084U7b interfaceC60084U7b = s4g.A08;
        U64 u64 = s4g.A09;
        EnumC56738STv enumC56738STvAvp = s4g.A07.Avp();
        boolean z2 = s4g.A0B;
        long j2 = s4g.A05;
        TS9 ts9 = s4g.A06.A0C;
        TZO tzo = new TZO();
        tzo.A01 = i;
        tzo.A0F = list2;
        tzo.A0G = z;
        tzo.A0A = interfaceC60084U7b;
        tzo.A0B = u64;
        tzo.A0C = enumC56738STvAvp;
        tzo.A0I = z2;
        tzo.A06 = i3;
        tzo.A08 = j2;
        tzo.A0E = objAv0;
        tzo.A0D = objAgP;
        tzo.A09 = ts9;
        tzo.A07 = 1;
        tzo.A02 = Integer.MIN_VALUE;
        int size2 = list2.size();
        int i4 = 0;
        int iMax = 0;
        for (int i5 = 0; i5 < size2; i5++) {
            TUX tux = (TUX) list2.get(i5);
            boolean z3 = tzo.A0G;
            i4 += z3 ? tux.A00 : tux.A01;
            iMax = Math.max(iMax, !z3 ? tux.A00 : tux.A01);
        }
        tzo.A05 = i4;
        int i6 = i4 + tzo.A06;
        if (i6 < 0) {
            i6 = 0;
        }
        tzo.A03 = i6;
        tzo.A00 = iMax;
        tzo.A0J = new int[tzo.A0F.size() * 2];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tzo;
    }
}
