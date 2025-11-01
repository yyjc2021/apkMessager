package p000X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IMT extends C1H4 {
    public C41691Jls A00;
    public C41780JnQ A01;
    public List A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            c2h4A0V.A00(this.A00.A01(AbstractC22353AkE.A09(c2h4A0V), ((C41901JrM) it.next()).A00, this.A03, 0, false, false, true));
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(null, AbstractC42038JuL.A01(c2h4A0V, EnumC40029Iyt.A1E), 0);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3J;
        C41780JnQ c41780JnQ = this.A01;
        AbstractC22355AkG.A1J(c2h4A0V.A00, null, c2h4A0V, C61682qx.A00(C61682qx.A00(C61692qy.A01(AbstractC22362AkN.A0f(c29xA0J, C0RG.A00, AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx, c41780JnQ != null ? c41780JnQ.A04 : null)), C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A1G, 1, c41780JnQ != null ? AbstractC22352AkD.A04(AbstractC42038JuL.A02(c2h4A0V, EnumC40030Iyu.A11) * (-1.0f)) : AbstractC165617oR.A04()), C0RG.A0N, 1, AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A0q)));
        return C2H5.A0T(c41681s6A0N, c2h4A0V);
    }
}
