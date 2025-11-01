package p000X;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* renamed from: X.HaZ */
/* loaded from: classes8.dex */
public final class C36624HaZ {
    public int A00;
    public String A01;
    public final InterfaceC44570Kyq A02;
    public final C118825ig A03;
    public final HYN A04;
    public final InterfaceC50490OVc A05;
    public final InterfaceC44483KxP A06;
    public final C44871L9k A07;
    public final InterfaceC44380Kvi A08;
    public final InterfaceC44543KyP A09;
    public final Integer A0A;
    public final String A0B;
    public final WeakReference A0C;
    public final List A0D;
    public final Map A0E;
    public final Map A0F;
    public final boolean A0G;

    public C36624HaZ(InterfaceC44570Kyq interfaceC44570Kyq, C118825ig c118825ig, C118825ig c118825ig2, HYN hyn, InterfaceC50490OVc interfaceC50490OVc, InterfaceC44483KxP interfaceC44483KxP, C44871L9k c44871L9k, InterfaceC44380Kvi interfaceC44380Kvi, InterfaceC44543KyP interfaceC44543KyP, Integer num, String str, String str2, List list, Map map, Map map2, boolean z) {
        this.A0D = list == null ? Collections.emptyList() : list;
        this.A02 = interfaceC44570Kyq;
        this.A07 = c44871L9k;
        if (interfaceC44380Kvi instanceof C36625Haa) {
            this.A08 = interfaceC44380Kvi;
        } else {
            this.A08 = new C36625Haa(interfaceC44380Kvi);
        }
        this.A03 = c118825ig;
        this.A09 = interfaceC44543KyP;
        this.A0E = map;
        this.A04 = hyn;
        this.A06 = interfaceC44483KxP;
        this.A0F = map2;
        this.A0B = str;
        this.A0A = num;
        this.A0C = new WeakReference(c118825ig2);
        this.A0G = z;
        this.A05 = interfaceC50490OVc;
        if (str2 == null) {
            this.A01 = String.valueOf(new Random().nextLong());
        } else {
            this.A01 = str2;
        }
    }

    public static final C36624HaZ A00(InterfaceC44570Kyq interfaceC44570Kyq, C36624HaZ c36624HaZ, List list) {
        InterfaceC44570Kyq interfaceC44570Kyq2 = interfaceC44570Kyq;
        List list2 = list;
        C118825ig c118825ig = c36624HaZ.A03;
        InterfaceC44543KyP interfaceC44543KyP = c36624HaZ.A09;
        if (list == null) {
            list2 = c36624HaZ.A0D;
        }
        Map map = c36624HaZ.A0E;
        HYN hyn = c36624HaZ.A04;
        InterfaceC44483KxP interfaceC44483KxP = c36624HaZ.A06;
        Map map2 = c36624HaZ.A0F;
        InterfaceC44380Kvi interfaceC44380Kvi = c36624HaZ.A08;
        String str = c36624HaZ.A0B;
        if (interfaceC44570Kyq == null) {
            interfaceC44570Kyq2 = c36624HaZ.A02;
        }
        String str2 = c36624HaZ.A01;
        if (str2 == null) {
            throw C18N.A0j();
        }
        Integer num = c36624HaZ.A0A;
        return new C36624HaZ(interfaceC44570Kyq2, c118825ig, (C118825ig) c36624HaZ.A0C.get(), hyn, c36624HaZ.A05, interfaceC44483KxP, c36624HaZ.A07, interfaceC44380Kvi, interfaceC44543KyP, num, str, str2, list2, map, map2, c36624HaZ.A0G);
    }

    public C36624HaZ A01(C44871L9k c44871L9k) {
        C118825ig c118825ig = this.A03;
        InterfaceC44543KyP interfaceC44543KyP = this.A09;
        List list = this.A0D;
        Map map = this.A0E;
        HYN hyn = this.A04;
        InterfaceC44483KxP interfaceC44483KxP = this.A06;
        Map map2 = this.A0F;
        InterfaceC44380Kvi interfaceC44380Kvi = this.A08;
        String str = this.A0B;
        InterfaceC44570Kyq interfaceC44570Kyq = this.A02;
        String str2 = this.A01;
        if (str2 == null) {
            throw C18N.A0j();
        }
        Integer num = this.A0A;
        return new C36624HaZ(interfaceC44570Kyq, c118825ig, (C118825ig) this.A0C.get(), hyn, this.A05, interfaceC44483KxP, c44871L9k, interfaceC44380Kvi, interfaceC44543KyP, num, str, str2, list, map, map2, this.A0G);
    }
}
