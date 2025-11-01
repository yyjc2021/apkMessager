package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IKU extends C1H4 {
    public FbUserSession A00;
    public Function2 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43421KfC.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43422KfD.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C43420KfB.A00);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C37964I2j.class, null, "BugReporterGuidedDescriptionPromptQuery", null, "fbandroid", null, -1408401591, 0, 1305302722L, 1305302722L, false, true));
        C41681s6 c41681s6 = c479229a.A06;
        C95214d3 c95214d3A00 = C1O9.A00(c41681s6.A0C);
        C24750yX.A0C(c95214d3A00);
        c95214d3A00.A09(this.A00, C42439K7p.A00, new C28018DIp(c2jgA003, 3), c84793wtA0F, "ClientRageshakeGuidedDescriptionPrompts", C4aJ.A00);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = 0;
        for (Object obj : (Iterable) c2jgA003.A00()) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            HT4 ht4 = (HT4) obj;
            String strA13 = AbstractC36437HSs.A13(ht4, -979805852);
            if (C24750yX.areEqual(c2jgA00.A00(), "") || C24750yX.areEqual(strA13, c2jgA00.A00())) {
                boolean zAreEqual = C24750yX.areEqual(strA13, c2jgA00.A00());
                C43395Keh c43395Keh = new C43395Keh(ht4, this, c2jgA002, c2jgA00, strA13, 0, zAreEqual);
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A01;
                C29X c29xA00 = C61672qw.A00(null, num, 0.0f, 1);
                C28u c28u = C28u.FLEX_START;
                Integer num2 = C0RG.A00;
                C29X c29xA01 = C61692qy.A01(c29xA00, num2, c28u, 1);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                long j = IP0.A03;
                C24750yX.A0G(strA13, 1);
                IP0 ip0 = new IP0();
                ip0.A00 = strA13;
                ip0.A02 = zAreEqual;
                ip0.A01 = c43395Keh;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC165627oS.A1I(ip0, c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
                if (strA13.equals(c2jgA00.A00())) {
                    Iterator<E> it = AbstractC93764aE.A0R(ht4, 839486799).iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        boolean zAreEqual2 = C24750yX.areEqual(str, c2jgA002.A00());
                        C43391Ked c43391Ked = new C43391Ked(this, c2jgA002, c2jgA00, str, 0, zAreEqual2);
                        C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num, 0.0f, 1), num2, c28u, 1);
                        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                        C24750yX.A0G(str, 1);
                        IP0 ip02 = new IP0();
                        ip02.A00 = str;
                        ip02.A02 = zAreEqual2;
                        ip02.A01 = c43391Ked;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC165627oS.A1I(ip02, c41681s62, c2h4A0V3, c2h4A0V, c29xA0N);
                    }
                }
            }
            i = i2;
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
