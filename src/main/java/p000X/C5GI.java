package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

@Deprecated
/* renamed from: X.5GI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5GI extends AbstractC63432tz {
    public static final EnumC53632aD A08 = EnumC53632aD.BOTTOM_RIGHT;

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC53342Zk A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53632aD A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A07;

    public C5GI() {
        super("MigProfileImageBadge");
        this.A06 = A08;
    }

    public static C5GJ A05(C41681s6 c41681s6) {
        return new C5GJ(c41681s6, new C5GI());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        EnumC53342Zk enumC53342Zk = this.A04;
        int i = this.A02;
        int i2 = this.A01;
        float f = this.A00;
        MigColorScheme migColorScheme = this.A05;
        String str = this.A07;
        EnumC53632aD enumC53632aD = this.A06;
        if (enumC53632aD == EnumC53632aD.TOP_RIGHT && enumC53342Zk != EnumC53342Zk.A0L) {
            throw AnonymousClass001.A0L("top right badge only supports UNREAD_RED_DOT.");
        }
        C5GK c5gk = (C5GK) AbstractC272018e.A05(131243);
        C5GM c5gm = new C5GM(c41681s6, new C5GL());
        float f2 = i;
        c5gm.A0p(f2);
        c5gm.A0a(f2);
        EnumC51172Oe enumC51172Oe = enumC53342Zk.tileBadge;
        C5GL c5gl = c5gm.A01;
        c5gl.A00 = enumC51172Oe;
        c5gl.A01 = new C53612aB(c5gk.A00(c41681s6.A0C, enumC53342Zk, migColorScheme, enumC53632aD, str, f, i2));
        BitSet bitSet = c5gm.A02;
        bitSet.set(0);
        c5gm.A25(C2GD.ABSOLUTE);
        c5gm.A22(AnonymousClass277.TOP, 0);
        c5gm.A22(AnonymousClass277.LEFT, 0);
        AbstractC88894Cm.A05(bitSet, c5gm.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c5gm.A0D();
        }
        return c5gl;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Float.valueOf(this.A00), this.A06, Integer.valueOf(this.A01), this.A04, null, this.A05, Integer.valueOf(this.A02), this.A03, this.A07};
    }
}
