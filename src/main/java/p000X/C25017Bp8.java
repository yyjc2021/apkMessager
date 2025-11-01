package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bp8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25017Bp8 extends C1H4 {
    public FbUserSession A00;
    public CJN A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function1 A04;
    public boolean A05;

    private final InterfaceC163557ke A05(InterfaceC881248q interfaceC881248q) {
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(migColorScheme, 0);
        return D9Y.A02(migColorScheme, AbstractC22362AkN.A0x(interfaceC881248q.AgU().A0C, interfaceC881248q, this.A05 ? 2132034030 : 2132034029), i2, i, i2);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        String strA08;
        String strA0x;
        EnumC34131dQ enumC34131dQ;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C41681s6 c41681s62 = c2h4A0V.A00;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s62, this.A02);
        CJN cjn = CJN.A02;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) cjn, (Object) CJN.A04);
        C24750yX.A0C(immutableListM412of);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator<E> it = immutableListM412of.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C24750yX.A0F(next);
            boolean zA1W = C18O.A1W(next, this.A01);
            if (next == cjn) {
                strA08 = AbstractC480029j.A08(c2h4A0V, 2132034027);
                strA0x = AbstractC22362AkN.A0x(c41681s62.A0C, c2h4A0V, 2132034026);
                enumC34131dQ = EnumC34131dQ.A50;
            } else {
                strA08 = AbstractC480029j.A08(c2h4A0V, 2132034033);
                strA0x = AbstractC22362AkN.A0x(c41681s62.A0C, c2h4A0V, 2132034032);
                enumC34131dQ = EnumC34131dQ.A3V;
            }
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            MigColorScheme migColorScheme = this.A02;
            c1083656wA0c.A05(migColorScheme);
            c1083656wA0c.A03 = AbstractC27822D5y.A02(enumC34131dQ, migColorScheme, "", zA1b ? 1 : 0);
            c1083656wA0c.A08(strA08);
            AbstractC22743Aqr.A02(c1083656wA0c, strA0x);
            c1083656wA0c.A06(AbstractC93734aB.A0y(AbstractC156247Uk.A00(DFG.A00(C29677DwW.A00(this, next, 6), 76), migColorScheme, "", zA1W)));
            c1083656wA0c.A02(C5Z0.A00(new DRR(next, this, 10), null, migColorScheme, null, null, "android.widget.RadioButton", true, zA1W));
            AbstractC22358AkJ.A1N(c1083656wA0c, builderA0x);
        }
        if (this.A05) {
            DBB.A08(dbbA00, A05(c2h4A0V));
            dbbA00.A0K(C1C4.A01(builderA0x));
        } else {
            dbbA00.A0K(C1C4.A01(builderA0x));
            DBB.A08(dbbA00, A05(c2h4A0V));
        }
        c2h4A0V.A00(dbbA00.A0A());
        if (this.A05) {
            C25080Bq9 c25080Bq9 = new C25080Bq9(AbstractC165607oQ.A0b(C29963E3e.A00(this, 24)), null, EnumC112645Ps.A03, EnumC94054aj.A02, this.A02, AbstractC480029j.A08(c2h4A0V, 2132034034), null, AbstractC93744aC.A1X(this.A01, CJN.A03));
            C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s62);
            c22790ArhA05.A2Q(c25080Bq9);
            AbstractC93744aC.A1D(c22790ArhA05, EnumC45451zD.A03);
            AbstractC165617oR.A1C(c22790ArhA05, EnumC45451zD.A05);
            c22790ArhA05.A0D();
            C22789Arg c22789Arg = c22790ArhA05.A01;
            C24750yX.A0C(c22789Arg);
            c2h4A0V.A00(c22789Arg);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
