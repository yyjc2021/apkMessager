package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class RZJ implements InterfaceC56218RyM {
    public List A00;
    public InterfaceC55845Rqs A01;

    @Override // p000X.InterfaceC55845Rqs
    public Rl4 AVZ() {
        return this.A01.AVZ();
    }

    @Override // p000X.InterfaceC55845Rqs
    public QNR Cga() {
        C17700kr c17700kr = C17700kr.A00;
        C09H c09hA1O = AbstractC16950jO.A1O();
        c09hA1O.add(this.A01.Cga());
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            c09hA1O.add(((InterfaceC55845Rqs) it.next()).Cga());
        }
        return new QNR(c17700kr, AbstractC16950jO.A1P(c09hA1O));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RZJ)) {
            return false;
        }
        RZJ rzj = (RZJ) obj;
        return C24750yX.areEqual(this.A01, rzj.A01) && C24750yX.areEqual(this.A00, rzj.A00);
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AlternativesParsing(");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
