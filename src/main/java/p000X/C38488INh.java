package p000X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.INh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38488INh extends C1H4 {
    public int A00;
    public NG9 A01;
    public C1H4 A02;
    public List A03;
    public Map A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1H4 c38515IOi;
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        List list = this.A03;
        int size = list.size();
        Map map = this.A04;
        if (size + map.size() == 1) {
            c38515IOi = new C38515IOi(this.A01, null, new HTR(2, c2h4A0V, this));
        } else {
            NG9 ng9 = this.A01;
            Function1 function1 = this.A05;
            Integer numValueOf = Integer.valueOf(this.A00);
            C43985Koc c43985Koc = new C43985Koc(this, 42);
            boolean z = this.A08;
            Function1 function12 = this.A06;
            C1H4 c1h4 = this.A02;
            C18O.A1L(ng9, 1, function1);
            C18O.A1Q(c43985Koc, 5, function12);
            C38495INo c38495INo = new C38495INo();
            c38495INo.A00 = ng9;
            c38495INo.A05 = list;
            c38495INo.A07 = function1;
            c38495INo.A02 = numValueOf;
            c38495INo.A09 = c43985Koc;
            c38495INo.A04 = null;
            c38495INo.A03 = null;
            c38495INo.A0A = z;
            c38495INo.A08 = function12;
            c38495INo.A06 = map;
            c38495INo.A01 = c1h4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38515IOi = c38495INo;
        }
        return AbstractC165617oR.A0H(c38515IOi, c41681s6A0I, c2h4A0V);
    }
}
