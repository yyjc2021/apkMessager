package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BmA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24833BmA extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public CJN A02;
    public MigColorScheme A03;
    public String A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function1 A08;
    public Function1 A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        FbUserSession fbUserSession;
        String strA0x;
        String strA08;
        Resources resourcesA0F;
        String str;
        int i;
        String strA082;
        C24750yX.A0G(c479229a, 0);
        if (this.A0B) {
            C29Y c29y = C29X.A02;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22359AkK.A0n(C0RG.A01));
            C41681s6 c41681s6 = c479229a.A06;
            return AbstractC22355AkG.A0I(new C24936Bnp(null, EnumC45781zm.A02, this.A03, null), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0d);
        }
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C41681s6 c41681s62 = c479229a.A06;
        MigColorScheme migColorScheme = this.A03;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s62, migColorScheme);
        if (this.A0A) {
            C27858DAo c27858DAoA00 = C27858DAo.A00();
            int iA04 = AbstractC93754aD.A0O().A04(EnumC34131dQ.A5w);
            Uri.Builder builderScheme = new Uri.Builder().scheme("android.resource");
            Context context = c41681s62.A0C;
            String strA03 = C24750yX.A03(AbstractC22363AkO.A0A(context.getResources(), builderScheme, iA04));
            String strA083 = AbstractC480029j.A08(c479229a, 2132034051);
            EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
            c27858DAoA00.A00 = AbstractC157497a8.A01(C0C4.A04(strA03), AbstractC53282Ze.A06, enumC53302Zg, this.A03, strA083, 4);
            String str2 = this.A04;
            if (str2 == null) {
                throw AnonymousClass001.A0O();
            }
            c27858DAoA00.A06 = str2;
            C27858DAo.A01(dbbA00, c27858DAoA00);
            dbbA00.A0L(AbstractC480029j.A08(c479229a, 2132034072));
            dbbA00.A0B();
            C27858DAo c27858DAoA002 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA002, c479229a, 2132034020);
            c27858DAoA002.A08(String.valueOf(this.A00));
            C27858DAo.A02(dbbA00, c27858DAoA002, this, 49);
            C27858DAo c27858DAoA003 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA003, c479229a, 2132019290);
            c27858DAoA003.A06(new Gv5(c479229a, 23));
            C27858DAo.A01(dbbA00, c27858DAoA003);
            C27858DAo c27858DAoA004 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA004, c479229a, 2132034028);
            int iOrdinal = this.A02.ordinal();
            if (iOrdinal == 2) {
                i = 2132034033;
            } else if (iOrdinal != 1) {
                strA082 = "";
                c27858DAoA004.A08(strA082);
                C27858DAo.A02(dbbA00, c27858DAoA004, this, 50);
                dbbA00.A0B();
                C27858DAo c27858DAoA005 = C27858DAo.A00();
                C27858DAo.A03(c27858DAoA005, c479229a, 2132034058);
                c27858DAoA005.A04 = CJ8.DESTRUCTIVE;
                C27858DAo.A02(dbbA00, c27858DAoA005, this, 51);
                fbUserSession = this.A01;
                strA0x = AbstractC22362AkN.A0x(context, c479229a, 2132034057);
                strA08 = AbstractC480029j.A08(c479229a, 2132034044);
                resourcesA0F = C18N.A0F(AbstractC480329m.A00(c479229a));
                str = "https://www.messenger.com/help/417987457356964";
            } else {
                i = 2132034027;
            }
            strA082 = AbstractC480029j.A08(c479229a, i);
            c27858DAoA004.A08(strA082);
            C27858DAo.A02(dbbA00, c27858DAoA004, this, 50);
            dbbA00.A0B();
            C27858DAo c27858DAoA0052 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA0052, c479229a, 2132034058);
            c27858DAoA0052.A04 = CJ8.DESTRUCTIVE;
            C27858DAo.A02(dbbA00, c27858DAoA0052, this, 51);
            fbUserSession = this.A01;
            strA0x = AbstractC22362AkN.A0x(context, c479229a, 2132034057);
            strA08 = AbstractC480029j.A08(c479229a, 2132034044);
            resourcesA0F = C18N.A0F(AbstractC480329m.A00(c479229a));
            str = "https://www.messenger.com/help/417987457356964";
        } else {
            C27858DAo c27858DAoA006 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA006, c479229a, 2132034059);
            C27858DAo.A02(dbbA00, c27858DAoA006, this, 52);
            fbUserSession = this.A01;
            strA0x = AbstractC22362AkN.A0x(c41681s62.A0C, c479229a, 2132034045);
            strA08 = AbstractC480029j.A08(c479229a, 2132034044);
            resourcesA0F = C18N.A0F(AbstractC480329m.A00(c479229a));
            str = "https://www.messenger.com/help/234686873022341";
        }
        dbbA00.A0L(D0I.A00(resourcesA0F, fbUserSession, migColorScheme, strA0x, str, "[[Learn more]]", strA08));
        return dbbA00.A0A();
    }
}
