package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BjZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24672BjZ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public ImmutableList A02;
    public Function0 A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        C1GB c1gbA0A;
        C22789Arg c22789Arg;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (this.A06) {
            C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
            c41681s6 = c2h4A0V.A00;
            AbstractC22358AkJ.A1E(new C24936Bnp(null, EnumC45781zm.A02, this.A01, null), c41681s6, AbstractC165627oS.A0V(c41681s6), c2h4A0V, c29xA00);
        } else {
            ImmutableList immutableList = this.A02;
            if (immutableList.isEmpty()) {
                C29X c29xA002 = C61672qw.A00(null, num, 1.0f, 1);
                c41681s6 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132034023);
                C29T c29t = C29T.A08;
                C29V c29v = C29V.A0B;
                MigColorScheme migColorScheme = this.A01;
                C29X c29xA0L = AbstractC22363AkO.A0L(null, EnumC45451zD.A05, zA1b ? 1 : 0);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0L, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                c1gbA0A = AbstractC165607oQ.A0a(new C2H1(Layout.Alignment.ALIGN_CENTER, truncateAt, interfaceC90634Ku, null, AbstractC22361AkM.A0J(null, 262.0d, zA1b ? 1 : 0), null, enumC49722Gy, c29v, null, C29T.A04, migColorScheme, null, AbstractC480029j.A08(c2h4A0V2, 2132034022), null, null, 1.2f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V2, c29xA002);
            } else {
                C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
                c41681s6 = c2h4A0V.A00;
                MigColorScheme migColorScheme2 = this.A01;
                DBB dbbA00 = c27464CvYA0k.A00(c41681s6, migColorScheme2);
                int i = D9Y.A00;
                int iA03 = AbstractC22355AkG.A03(migColorScheme2, zA1b ? 1 : 0);
                DBB.A08(dbbA00, D9Y.A02(migColorScheme2, AbstractC480029j.A08(c2h4A0V, 2132034021), iA03, i, iA03));
                dbbA00.A0K(immutableList);
                c1gbA0A = dbbA00.A0A();
            }
            c2h4A0V.A00(c1gbA0A);
        }
        boolean z = this.A05;
        if (z || !(this.A02.isEmpty() || this.A06)) {
            C25080Bq9 c25080Bq9 = new C25080Bq9(AbstractC165607oQ.A0b(C29963E3e.A00(this, z ? 22 : 23)), null, EnumC112645Ps.A03, EnumC94054aj.A02, this.A01, AbstractC480029j.A08(c2h4A0V, z ? 2132034034 : 2132034042), null, true);
            C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s6);
            c22790ArhA05.A2Q(c25080Bq9);
            AbstractC93744aC.A1D(c22790ArhA05, EnumC45451zD.A03);
            AbstractC165617oR.A1C(c22790ArhA05, EnumC45451zD.A05);
            c22790ArhA05.A0D();
            c22789Arg = c22790ArhA05.A01;
        } else {
            c22789Arg = null;
        }
        return AbstractC165607oQ.A0Y(c22789Arg, c41681s62, c2h4A0V, c29xA0d);
    }
}
