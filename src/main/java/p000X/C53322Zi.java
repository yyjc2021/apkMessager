package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

@Deprecated
/* renamed from: X.2Zi */
/* loaded from: classes2.dex */
public final class C53322Zi extends AbstractC63432tz {
    public static final EnumC53302Zg A0E;
    public static final EnumC53302Zg A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C45441zC A02;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC75843di A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53292Zf A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53302Zg A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53302Zg A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    static {
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        A0E = enumC53302Zg;
        A0F = enumC53302Zg;
    }

    public C53322Zi() {
        super("MigThreadImage");
        this.A0D = false;
        this.A06 = A0F;
        this.A00 = 0;
        this.A07 = A0E;
    }

    public static C53332Zj A05(C41681s6 c41681s6) {
        return new C53332Zj(c41681s6, new C53322Zi());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        EnumC53342Zk enumC53342Zk;
        FbUserSession fbUserSession = this.A01;
        C53292Zf c53292Zf = this.A05;
        InterfaceC78183kB interfaceC78183kB = this.A09;
        MigColorScheme migColorScheme = this.A08;
        InterfaceC75843di interfaceC75843di = this.A04;
        int i = this.A00;
        String str = this.A0C;
        C45441zC c45441zC = this.A02;
        String str2 = this.A0B;
        C89744Gn c89744Gn = this.A03;
        EnumC53302Zg enumC53302Zg = this.A07;
        EnumC53302Zg enumC53302Zg2 = this.A06;
        CharSequence charSequence = this.A0A;
        boolean z = this.A0D;
        EnumC51172Oe enumC51172OeBJY = interfaceC78183kB.BJY();
        C24750yX.A0G(enumC51172OeBJY, 0);
        EnumC53342Zk[] enumC53342ZkArr = EnumC53342Zk.A00;
        int length = enumC53342ZkArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                enumC53342Zk = EnumC53342Zk.A0G;
                break;
            }
            enumC53342Zk = enumC53342ZkArr[i2];
            if (enumC53342Zk.tileBadge == enumC51172OeBJY) {
                break;
            }
            i2++;
        }
        String strB90 = interfaceC78183kB.B90();
        if (strB90 != null) {
            str = strB90;
        }
        if (interfaceC78183kB.B2h() == 0) {
            C138096dR c138096dR = new C138096dR(c41681s6, new C138086dQ());
            C138086dQ c138086dQ = c138096dR.A01;
            c138086dQ.A00 = c53292Zf;
            BitSet bitSet = c138096dR.A02;
            bitSet.set(1);
            c138086dQ.A01 = migColorScheme;
            bitSet.set(0);
            c138096dR.A1a(c89744Gn);
            return c138096dR.A2N();
        }
        if (interfaceC78183kB.Bbr()) {
            C4GG it = interfaceC78183kB.BMX().iterator();
            while (it.hasNext()) {
                it.next();
            }
        } else if (!interfaceC78183kB.BMX().isEmpty()) {
            C53362Zm c53362ZmA06 = C53352Zl.A06(c41681s6);
            c53362ZmA06.A2P(fbUserSession);
            C53352Zl c53352Zl = c53362ZmA06.A01;
            c53352Zl.A05 = c53292Zf;
            c53362ZmA06.A2R(interfaceC78183kB.BMX());
            c53352Zl.A0D = interfaceC78183kB.AkD();
            c53352Zl.A0C = interfaceC78183kB.B7i();
            c53352Zl.A08 = enumC53342Zk;
            c53352Zl.A02 = c45441zC;
            c53352Zl.A00 = i;
            c53362ZmA06.A2Q(migColorScheme);
            c53352Zl.A04 = interfaceC75843di;
            c53352Zl.A0G = str2;
            c53352Zl.A03 = c89744Gn;
            c53352Zl.A07 = enumC53302Zg;
            c53352Zl.A06 = enumC53302Zg2;
            c53352Zl.A0B = interfaceC78183kB.B5X();
            c53352Zl.A0F = charSequence;
            c53352Zl.A0I = false;
            c53352Zl.A0H = z;
            return c53362ZmA06.A2N();
        }
        int iA00 = C0CS.A00(c41681s6.A0C, c53292Zf.A06);
        C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
        c57392hgA05.A2S(interfaceC78183kB.BMH(iA00, iA00));
        c57392hgA05.A2Q(c53292Zf);
        C56852gf c56852gf = c57392hgA05.A01;
        c56852gf.A06 = enumC53342Zk;
        c56852gf.A0C = str;
        c57392hgA05.A2R(migColorScheme);
        c56852gf.A04 = interfaceC78183kB.D9G() ? EnumC53302Zg.ROUND_RECT : EnumC53302Zg.CIRCULAR;
        c56852gf.A00 = i;
        c56852gf.A02 = c89744Gn;
        c56852gf.A0B = str2;
        c56852gf.A05 = enumC53302Zg;
        c56852gf.A09 = interfaceC78183kB.AkD();
        c56852gf.A0A = charSequence;
        c56852gf.A0E = z;
        return c57392hgA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A0B, this.A08, this.A0A, this.A04, Boolean.valueOf(this.A0D), C18N.A0g(), this.A01, this.A05, this.A03, this.A06, this.A0C, Integer.valueOf(this.A00), this.A09, this.A07};
    }
}
