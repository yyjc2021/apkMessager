package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RZI implements InterfaceC56218RyM {
    public String A00;

    @Override // p000X.InterfaceC55845Rqs
    public Rl4 AVZ() {
        C24750yX.A0G(this.A00, 1);
        return new RZQ();
    }

    @Override // p000X.InterfaceC55845Rqs
    public QNR Cga() {
        List listA1P;
        Object c43264Kbt;
        String str = this.A00;
        if (str.length() == 0) {
            listA1P = C17700kr.A00;
        } else {
            C09H c09hA1O = AbstractC16950jO.A1O();
            String strA05 = "";
            String strA18 = str;
            if (JI6.A00(str.charAt(0))) {
                int length = str.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (!JI6.A00(str.charAt(i))) {
                        strA18 = C24750yX.A05(str, 0, i);
                        break;
                    }
                    i++;
                }
                c09hA1O.add(new C43265Kbu(C24750yX.A07(new C55408RhO(strA18))));
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        strA18 = "";
                        break;
                    }
                    if (!JI6.A00(str.charAt(i2))) {
                        strA18 = AbstractC93734aB.A18(str, i2);
                        break;
                    }
                    i2++;
                }
            }
            int length2 = strA18.length();
            if (length2 > 0) {
                int i3 = length2 - 1;
                if (JI6.A00(strA18.charAt(i3))) {
                    int i4 = i3;
                    while (true) {
                        if (-1 >= i4) {
                            break;
                        }
                        if (!JI6.A00(strA18.charAt(i4))) {
                            strA05 = C24750yX.A05(strA18, 0, i4 + 1);
                            break;
                        }
                        i4--;
                    }
                    c09hA1O.add(new C43264Kbt(strA05));
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        if (!JI6.A00(strA18.charAt(i3))) {
                            strA18 = AbstractC93734aB.A18(strA18, i3 + 1);
                            break;
                        }
                        i3--;
                    }
                    c43264Kbt = new C43265Kbu(C24750yX.A07(new C55408RhO(strA18)));
                } else {
                    c43264Kbt = new C43264Kbt(strA18);
                }
                c09hA1O.add(c43264Kbt);
            }
            listA1P = AbstractC16950jO.A1P(c09hA1O);
        }
        return new QNR(listA1P, C17700kr.A00);
    }

    public boolean equals(Object obj) {
        return (obj instanceof RZI) && C24750yX.areEqual(this.A00, ((RZI) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("ConstantFormatStructure(", this.A00);
    }
}
