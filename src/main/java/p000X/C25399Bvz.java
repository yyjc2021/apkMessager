package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.BitSet;

/* renamed from: X.Bvz */
/* loaded from: classes6.dex */
public final class C25399Bvz extends AbstractC63432tz {
    public static final MigColorScheme A07 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34121G7x A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33788Fvj A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25399Bvz() {
        super("FRXSearchTitleBar");
        this.A03 = A07;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C33788Fvj c33788Fvj = this.A02;
        C34121G7x c34121G7x = this.A01;
        boolean z = this.A06;
        String str = this.A05;
        String str2 = this.A04;
        MigColorScheme migColorScheme = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C18O.A1L(fbUserSession, 1, c34121G7x);
        C24750yX.A0G(migColorScheme, 7);
        GwS gwS = new GwS(c34121G7x, 0, z);
        C24048BYv c24048BYvA05 = C25401Bw1.A05(c41681s6);
        C25401Bw1 c25401Bw1 = c24048BYvA05.A01;
        c25401Bw1.A00 = fbUserSession;
        BitSet bitSet = c24048BYvA05.A02;
        bitSet.set(1);
        c25401Bw1.A02 = migColorScheme;
        bitSet.set(0);
        c25401Bw1.A06 = str;
        c25401Bw1.A05 = str2;
        c25401Bw1.A03 = z ? EnumC34121dP.A02 : EnumC34121dP.A03;
        c25401Bw1.A04 = gwS;
        c25401Bw1.A01 = c33788Fvj;
        c25401Bw1.A08 = true;
        C25401Bw1 c25401Bw1A2N = c24048BYvA05.A2N();
        C24750yX.A0C(c25401Bw1A2N);
        return c25401Bw1A2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A06), this.A03, this.A00, this.A04, this.A01, this.A05, this.A02};
    }
}
