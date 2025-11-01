package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bi4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24579Bi4 extends C1H4 {
    public FbUserSession A00;
    public CL4 A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function1 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvY = (C27464CvY) C2J4.A00(c479229a, C29209Dou.A00, AbstractC22355AkG.A1b(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A02;
        DBB dbbA00 = c27464CvY.A00(c41681s6, migColorScheme);
        String strA08 = AbstractC480029j.A08(c479229a, 2132026411);
        DBB.A06(dbbA00, DRS.A00(this, 15), AbstractC480029j.A08(c479229a, 2132026410), strA08, this.A05);
        dbbA00.A0M(AbstractC480029j.A08(c479229a, 2132026407));
        Iterator itA0z = AbstractC22356AkH.A0z(new C03R[]{C18N.A17(2132026406, CL4.A02), C18N.A17(2132026409, CL4.A05), C18N.A17(2132026408, CL4.A03)});
        while (itA0z.hasNext()) {
            C03R c03rA12 = AbstractC22353AkE.A12(itA0z);
            C27858DAo c27858DAoA00 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA00, c479229a, AbstractC22357AkI.A04(c03rA12));
            c27858DAoA00.A03 = AbstractC26530CfE.A00(migColorScheme, null, C18O.A1W(c03rA12.second, this.A01));
            c27858DAoA00.A07(new DRR(c03rA12, this, 3), "android.widget.Button");
            C27858DAo.A01(dbbA00, c27858DAoA00);
        }
        return dbbA00.A0A();
    }
}
