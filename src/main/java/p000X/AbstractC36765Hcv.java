package p000X;

import com.facebook.orca.R;
import java.util.List;
import java.util.Map;

/* renamed from: X.Hcv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36765Hcv {
    public static final C36624HaZ A00(C118825ig c118825ig, InterfaceC44543KyP interfaceC44543KyP, List list) {
        C24750yX.A0G(c118825ig, 0);
        LBM lbmA03 = HYL.A03(c118825ig);
        String str = (String) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0247);
        return new C36624HaZ(null, c118825ig, null, null, null, null, C44871L9k.A01, lbmA03, interfaceC44543KyP, C0RG.A01, str, null, list, null, null, false);
    }

    public static final C36624HaZ A01(C36624HaZ c36624HaZ, List list) {
        C24750yX.A0G(c36624HaZ, 0);
        if (list == c36624HaZ.A0D) {
            return c36624HaZ;
        }
        C118825ig c118825ig = c36624HaZ.A03;
        InterfaceC44543KyP interfaceC44543KyP = c36624HaZ.A09;
        Map map = c36624HaZ.A0E;
        HYN hyn = c36624HaZ.A04;
        InterfaceC44483KxP interfaceC44483KxP = c36624HaZ.A06;
        Map map2 = c36624HaZ.A0F;
        InterfaceC44380Kvi interfaceC44380Kvi = c36624HaZ.A08;
        String str = c36624HaZ.A0B;
        InterfaceC44570Kyq interfaceC44570Kyq = c36624HaZ.A02;
        String str2 = c36624HaZ.A01;
        if (str2 == null) {
            throw C18N.A0j();
        }
        Integer num = c36624HaZ.A0A;
        return new C36624HaZ(interfaceC44570Kyq, c118825ig, (C118825ig) c36624HaZ.A0C.get(), hyn, c36624HaZ.A05, interfaceC44483KxP, c36624HaZ.A07, interfaceC44380Kvi, interfaceC44543KyP, num, str, str2, list, map, map2, c36624HaZ.A0G);
    }
}
