package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ING extends C1H4 {
    public int A00;
    public NG9 A01;
    public Boolean A02;
    public List A03;
    public Function1 A04;
    public Function1 A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        NG9 ng9 = this.A01;
        List list = this.A03;
        C43985Koc c43985Koc = new C43985Koc(this, 47);
        int i = this.A00;
        Function1 function1 = this.A05;
        boolean z = this.A06;
        Function1 function12 = this.A04;
        C08540Fu c08540FuA0E = C05A.A0E();
        C18P.A1I(ng9, list);
        AbstractC22361AkM.A0z(5, function1, function12, c08540FuA0E);
        C38488INh c38488INh = new C38488INh();
        c38488INh.A01 = ng9;
        c38488INh.A03 = list;
        c38488INh.A05 = c43985Koc;
        c38488INh.A00 = i;
        c38488INh.A07 = function1;
        c38488INh.A08 = z;
        c38488INh.A06 = function12;
        c38488INh.A04 = c08540FuA0E;
        c38488INh.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38488INh;
    }
}
