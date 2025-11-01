package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bk1 */
/* loaded from: classes6.dex */
public final class C24700Bk1 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Map A02;
    public Set A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22443Alj(this, 40));
        ED7 ed7 = new ED7(31, c2jgA00, this);
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Iterator itA12 = AnonymousClass001.A12(this.A02);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String str = (String) entryA13.getKey();
            String str2 = (String) entryA13.getValue();
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A01;
            boolean zContains = ((Set) c2jgA00.A00()).contains(str);
            AbstractC22363AkO.A1U(fbUserSession, migColorScheme, str, str2);
            C24644Bj7 c24644Bj7 = new C24644Bj7();
            c24644Bj7.A00 = fbUserSession;
            c24644Bj7.A01 = migColorScheme;
            c24644Bj7.A03 = str;
            c24644Bj7.A02 = str2;
            c24644Bj7.A05 = zContains;
            c24644Bj7.A04 = ed7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c24644Bj7);
        }
        AnonymousClass271 anonymousClass271A0g = C2H5.A0g(c41681s6, c2h4A0V, null, null, null, c28u, null, enumC25949CKv, false);
        if (!this.A05) {
            return anonymousClass271A0g;
        }
        int iA05 = AbstractC165637oT.A05(c479229a, AbstractC22354AkF.A00());
        return new BtZ(anonymousClass271A0g, null, null, null, null, 1, AbstractC22352AkD.A05(iA05), Double.doubleToRawLongBits(-1.0d), true, false);
    }
}
