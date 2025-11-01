package p000X;

/* loaded from: classes11.dex */
public final class TlX implements U8W {
    @Override // p000X.U8W
    public /* bridge */ /* synthetic */ Object Clm(Object obj, Object obj2) {
        C1O1 c1o1;
        boolean z;
        String str;
        C58414TDz c58414TDz;
        C59351Tmn c59351Tmn;
        C30441Nv c30441Nv;
        C30441Nv c30441Nv2;
        TLF tlf = (TLF) obj;
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj2;
        if (abstractC57240SjS instanceof SOM) {
            SOM som = (SOM) abstractC57240SjS;
            C1O1 c1o12 = tlf.A03;
            z = tlf.A06;
            str = tlf.A05;
            c58414TDz = tlf.A00;
            c59351Tmn = tlf.A04;
            c30441Nv = tlf.A02;
            c30441Nv2 = tlf.A01;
            String str2 = som.A01;
            long j = som.A00 + ((AbstractC57240SjS) som).A00;
            c1o1 = new C1O1(c1o12);
            AbstractC56224RyX.A1F(c1o1, str2, new C58380TCg(som, tlf, j));
        } else if (abstractC57240SjS instanceof SNE) {
            C1O1 c1o13 = tlf.A03;
            z = tlf.A06;
            str = tlf.A05;
            c58414TDz = tlf.A00;
            c59351Tmn = tlf.A04;
            c30441Nv = tlf.A02;
            c30441Nv2 = tlf.A01;
            String str3 = ((SNE) abstractC57240SjS).A00;
            c1o1 = new C1O1(c1o13);
            c1o1.A00.remove(str3);
        } else {
            if (abstractC57240SjS instanceof C5Ha) {
                str = ((C5Ha) abstractC57240SjS).A01;
                if (!str.equals(tlf.A05)) {
                    c1o1 = tlf.A03;
                    z = tlf.A06;
                    c58414TDz = tlf.A00;
                    c59351Tmn = tlf.A04;
                    c30441Nv = tlf.A02;
                    c30441Nv2 = tlf.A01;
                }
                return tlf;
            }
            if (abstractC57240SjS instanceof C56645SNc) {
                if (tlf.A06) {
                    c1o1 = tlf.A03;
                    str = tlf.A05;
                    c58414TDz = tlf.A00;
                    c59351Tmn = tlf.A04;
                    c30441Nv = tlf.A02;
                    c30441Nv2 = tlf.A01;
                    z = false;
                }
                return tlf;
            }
            if (abstractC57240SjS instanceof C56646SNd) {
                if (!tlf.A06) {
                    c1o1 = tlf.A03;
                    str = tlf.A05;
                    c58414TDz = tlf.A00;
                    c59351Tmn = tlf.A04;
                    c30441Nv = tlf.A02;
                    c30441Nv2 = tlf.A01;
                    z = true;
                }
                return tlf;
            }
            if (abstractC57240SjS instanceof SND) {
                c1o1 = tlf.A03;
                z = tlf.A06;
                str = tlf.A05;
                c59351Tmn = tlf.A04;
                c30441Nv = tlf.A02;
                c30441Nv2 = tlf.A01;
                c58414TDz = ((SND) abstractC57240SjS).A00;
            } else {
                if (!(abstractC57240SjS instanceof SO0)) {
                    if (abstractC57240SjS instanceof SO1) {
                        SO1 so1 = (SO1) abstractC57240SjS;
                        c1o1 = tlf.A03;
                        z = tlf.A06;
                        str = tlf.A05;
                        c58414TDz = tlf.A00;
                        c59351Tmn = so1.A02;
                        c30441Nv = so1.A01;
                        c30441Nv2 = so1.A00;
                    }
                    return tlf;
                }
                SO0 so0 = (SO0) abstractC57240SjS;
                c1o1 = tlf.A03;
                z = tlf.A06;
                str = tlf.A05;
                c58414TDz = tlf.A00;
                c59351Tmn = so0.A02;
                c30441Nv = so0.A01;
                c30441Nv2 = so0.A00;
            }
        }
        return new TLF(c58414TDz, c30441Nv, c30441Nv2, c1o1, c59351Tmn, str, z);
    }
}
