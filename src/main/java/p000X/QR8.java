package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QR8 {
    public AbstractC26054CPx A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public String A04;
    public List A05;
    public Map A06;

    public /* synthetic */ QR8(AbstractC26054CPx abstractC26054CPx, Integer num, Integer num2, Integer num3, String str, List list, Map map, int i) {
        abstractC26054CPx = (i & 16) != 0 ? C51806P3n.A00 : abstractC26054CPx;
        list = (i & 32) != 0 ? AbstractC16250gj.A1H(PeC.A02, PeC.A03) : list;
        map = (i & 64) != 0 ? C05A.A0E() : map;
        this.A04 = str;
        this.A02 = num;
        this.A03 = num2;
        this.A01 = num3;
        this.A00 = abstractC26054CPx;
        this.A05 = list;
        this.A06 = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final P13 A00(C34415GQg c34415GQg, AbstractC26202CYj abstractC26202CYj, InterfaceC30055E6s interfaceC30055E6s) {
        Integer num = this.A02;
        Integer num2 = this.A03;
        Integer numA01 = A01();
        String str = this.A04;
        AbstractC26054CPx abstractC26054CPx = this.A00;
        List list = this.A05;
        C08O c08oA1G = interfaceC30055E6s != null ? AbstractC93734aB.A1G(interfaceC30055E6s.getClass()) : null;
        Map mapA02 = A02();
        C24750yX.A0G(num, 1);
        C18O.A1L(num2, 2, numA01);
        AbstractC93754aD.A1M(abstractC26054CPx, list);
        C24750yX.A0G(mapA02, 10);
        P13 p13 = new P13();
        p13.A04 = num;
        p13.A05 = num2;
        p13.A03 = numA01;
        p13.A06 = str;
        p13.A00 = abstractC26054CPx;
        p13.A07 = list;
        p13.A09 = c08oA1G;
        p13.A02 = abstractC26202CYj;
        p13.A01 = c34415GQg;
        p13.A08 = mapA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return p13;
    }

    public Integer A01() {
        return this instanceof P3l ? ((P3l) this).A00 : this.A01;
    }

    public Map A02() {
        return this instanceof P3l ? ((P3l) this).A01 : this instanceof C51805P3m ? ((C51805P3m) this).A00 : this.A06;
    }
}
