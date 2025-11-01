package p000X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.INs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38499INs extends C1H4 {
    public int A00;
    public NG9 A01;
    public Integer A02;
    public List A03;
    public Map A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        NG9 ng9 = this.A01;
        List list = this.A03;
        C43985Koc c43985Koc = new C43985Koc(this, 39);
        int i = this.A00;
        Function1 function1 = this.A08;
        boolean z = this.A09;
        Function1 function12 = this.A07;
        Map map = this.A04;
        boolean z2 = this.A0B;
        boolean z3 = this.A0A;
        Function0 function0 = this.A06;
        Function0 function02 = this.A05;
        AbstractC22360AkL.A1N(ng9, function0);
        C24750yX.A0G(function02, 5);
        C38457IMc c38457IMc = new C38457IMc();
        c38457IMc.A00 = ng9;
        c38457IMc.A04 = z2;
        c38457IMc.A03 = z3;
        c38457IMc.A02 = function0;
        c38457IMc.A01 = function02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!z2 && !z3) {
            c38457IMc = null;
        }
        C24750yX.A0G(list, 2);
        AbstractC22361AkM.A0z(5, function1, function12, map);
        C38488INh c38488INh = new C38488INh();
        c38488INh.A01 = ng9;
        c38488INh.A03 = list;
        c38488INh.A05 = c43985Koc;
        c38488INh.A00 = i;
        c38488INh.A07 = function1;
        c38488INh.A08 = z;
        c38488INh.A06 = function12;
        c38488INh.A04 = map;
        c38488INh.A02 = c38457IMc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38488INh;
    }
}
