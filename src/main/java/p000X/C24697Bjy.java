package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bjy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24697Bjy extends C1H4 {
    public AbstractC89334Eq A00;
    public FbUserSession A01;
    public AbstractC26194CXw A02;
    public BQU A03;
    public MigColorScheme A04;
    public Set A05;
    public Function2 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        BQU bqu = this.A03;
        List<C23902BQf> list = bqu.A07;
        if (list.isEmpty() && bqu.A05 == C0RG.A0N) {
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A01;
            C29X c29xA00 = C61682qx.A00(C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1)), num, 100.0f, 0), C0RG.A03, 0, Double.doubleToRawLongBits(65.0d));
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132033036);
            C29T c29t = C29T.A02;
            C29V c29v = C29V.A0B;
            MigColorScheme migColorScheme = this.A04;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
            Integer num2 = C0RG.A00;
            C29X c29xA003 = C61672qw.A00(c29xA002, num2, 100.0f, 0);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
            C2H4 c2h4A0P = AbstractC22360AkL.A0P(AbstractC22355AkG.A0K(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA003, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V2), c41681s62, c2h4A0V);
            String strA082 = AbstractC480029j.A08(c2h4A0P, 2132033035);
            AbstractC22359AkK.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0N(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), 8.0d, 0), null, enumC49722Gy, c29v, null, C29T.A04, this.A04, null, strA082, null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false), c41681s62, c2h4A0P, c2h4A0V);
            return C2H5.A0C(c41681s6, c2h4A0V, c29xA00);
        }
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (C23902BQf c23902BQf : list) {
            String str = c23902BQf.A0D;
            Uri uri = c23902BQf.A05;
            if (uri == null) {
                uri = c23902BQf.A04;
            }
            int i = c23902BQf.A01;
            int i2 = c23902BQf.A00;
            Integer numA0t = AbstractC22354AkF.A0t(c23902BQf.A0J ? 1 : 0);
            boolean zContains = this.A05.contains(c23902BQf);
            long j = c23902BQf.A03;
            C18O.A1N(str, 1, numA0t);
            BQP bqp = new BQP();
            bqp.A05 = str;
            bqp.A03 = uri;
            bqp.A01 = i;
            bqp.A00 = i2;
            bqp.A04 = numA0t;
            bqp.A07 = zContains;
            bqp.A02 = j;
            bqp.A06 = AbstractC22357AkI.A1W(i, i2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(bqp);
        }
        BQO bqo = new BQO();
        bqo.A01 = 12;
        bqo.A02 = 4;
        bqo.A03 = 8;
        bqo.A05 = 12;
        bqo.A04 = 162;
        bqo.A06 = 18;
        bqo.A07 = 2;
        bqo.A00 = 0.75f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        BTS bts = new BTS(21, 42, arrayListA1R, bqo);
        InterfaceC44277Kty interfaceC44277Kty = (InterfaceC44277Kty) C2J4.A00(c479229a, C22605AoO.A01(this, 22), new Object[]{this.A06, list, this.A02});
        C29Y c29y2 = C29X.A02;
        C29X c29xA004 = C61682qx.A00(null, C0RG.A0D, 0, Double.doubleToRawLongBits(65.0d));
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme2 = this.A04;
        boolean zA1W = C18O.A1W(bqu.A05, C0RG.A00);
        AbstractC89334Eq abstractC89334Eq = this.A00;
        AbstractC22357AkI.A1T(fbUserSession, migColorScheme2, 4);
        C24844BmL c24844BmL = new C24844BmL();
        c24844BmL.A01 = fbUserSession;
        c24844BmL.A02 = bts;
        c24844BmL.A0B = null;
        c24844BmL.A05 = migColorScheme2;
        c24844BmL.A0D = zA1W;
        c24844BmL.A04 = interfaceC44277Kty;
        c24844BmL.A03 = c120855moA00;
        c24844BmL.A00 = abstractC89334Eq;
        c24844BmL.A0C = false;
        c24844BmL.A06 = null;
        c24844BmL.A08 = null;
        c24844BmL.A07 = null;
        c24844BmL.A09 = null;
        c24844BmL.A0A = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(c24844BmL, c41681s63, c2h4A0V3, c29xA004);
    }
}
