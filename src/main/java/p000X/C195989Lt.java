package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.9Lt */
/* loaded from: classes5.dex */
public final class C195989Lt extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public C44101wk A02;
    public MigColorScheme A03;
    public List A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA00;
        EnumC44251wz enumC44251wz;
        C24750yX.A0G(c479229a, 0);
        List list = this.A04;
        if ((list instanceof Collection) && list.isEmpty()) {
            C29Y c29y = C29X.A02;
            c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190008));
            enumC44251wz = EnumC44251wz.A02;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C9HW) it.next()).A02 == C0RG.A00) {
                    C29Y c29y2 = C29X.A02;
                    c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f1900e2)), C0RG.A0A, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190008));
                    enumC44251wz = EnumC44251wz.A04;
                    break;
                }
            }
            C29Y c29y3 = C29X.A02;
            c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190008));
            enumC44251wz = EnumC44251wz.A02;
        }
        long j = this.A00;
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, new C2H6(AbstractC480029j.A02(c479229a)), new C2H6(j), new C2H6(AbstractC480029j.A02(c479229a)));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655 = new AnonymousClass655(c41681s6);
        AnonymousClass655.A02(anonymousClass655, list, C21839AbE.A00, new C36628Had(this, 0));
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA00, null, AnonymousClass657.A0A(c41681s6, c77983jn, enumC44251wz, 0, AbstractC165617oR.A02(c479229a, jA04), false, z), anonymousClass655.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
