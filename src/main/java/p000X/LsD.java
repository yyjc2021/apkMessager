package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LsD extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A03;

    public LsD() {
        super("TitleComponent");
    }

    public static C46134Lro A05(C41681s6 c41681s6) {
        LsD lsD = new LsD();
        C46134Lro c46134Lro = new C46134Lro(lsD, c41681s6, 0, 0);
        c46134Lro.A03 = new String[]{"fbUserSession", "loginStyle", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c46134Lro.A02 = bitSetA1D;
        c46134Lro.A01 = lsD;
        c46134Lro.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46134Lro;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C29T c29t;
        Integer num;
        C47922MqX c47922MqX;
        Integer num2;
        C29T c29t2;
        AbstractC48665NFq abstractC48665NFq = this.A01;
        CharSequence charSequence = this.A03;
        MigColorScheme migColorScheme = this.A02;
        MigColorScheme migColorScheme2 = (MigColorScheme) AbstractC272018e.A07(c41681s6.A0C, 66205);
        if (migColorScheme == null) {
            migColorScheme = migColorScheme2;
        }
        C2HE c2heA0d = AbstractC44812L6r.A0d(c41681s6, migColorScheme);
        if (abstractC48665NFq instanceof C46213Ltq) {
            c29t = C29T.A08;
            num = C0RG.A0C;
            c29t2 = C29T.A0D;
            c47922MqX = new C47922MqX(num, c29t2);
            num2 = C0RG.A01;
        } else {
            c29t = C29T.A06;
            num = C0RG.A0C;
            c47922MqX = new C47922MqX(num, C29T.A07);
            num2 = C0RG.A01;
            c29t2 = C29T.A0D;
        }
        c2heA0d.A2o((C29T) abstractC48665NFq.A01(c29t, c47922MqX, new C47922MqX(num2, c29t2)));
        c2heA0d.A2U();
        c2heA0d.A2q(charSequence);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        C47922MqX c47922MqX2 = new C47922MqX(num, enumC45451zD2);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A07;
        c2heA0d.A0s(AbstractC165607oQ.A02((EnumC45451zD) abstractC48665NFq.A01(enumC45451zD, c47922MqX2, new C47922MqX(num2, enumC45451zD3))));
        c2heA0d.A0r(AbstractC165607oQ.A02((EnumC45451zD) abstractC48665NFq.A01(enumC45451zD2, new C47922MqX(num, enumC45451zD3), new C47922MqX(num2, EnumC45451zD.A09))));
        c2heA0d.A0u(AbstractC165607oQ.A02(enumC45451zD3));
        c2heA0d.A2Q();
        return c2heA0d.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01, this.A03};
    }
}
