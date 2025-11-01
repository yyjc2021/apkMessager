package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bw0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25400Bw0 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C25400Bw0() {
        super("MigRadioButton");
        this.A04 = true;
        this.A05 = true;
        this.A07 = true;
    }

    public static C24059BZg A05(C41681s6 c41681s6) {
        C25400Bw0 c25400Bw0 = new C25400Bw0();
        C24059BZg c24059BZg = new C24059BZg(c25400Bw0, c41681s6, 0, 0);
        c24059BZg.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24059BZg.A02 = bitSetA1D;
        c24059BZg.A01 = c25400Bw0;
        c24059BZg.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24059BZg;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        boolean z = this.A07;
        boolean z2 = this.A08;
        Boolean bool = this.A03;
        boolean z3 = this.A05;
        boolean z4 = this.A04;
        boolean z5 = this.A06;
        C18O.A1K(c41681s6, 0, fbUserSession);
        C24750yX.A0G(migColorScheme, 2);
        EnumC45781zm enumC45781zm = EnumC45781zm.A02;
        BZK bzkA05 = C25467Bx5.A05(c41681s6);
        C25467Bx5 c25467Bx5 = bzkA05.A01;
        c25467Bx5.A03 = fbUserSession;
        BitSet bitSet = bzkA05.A02;
        bitSet.set(3);
        c25467Bx5.A07 = migColorScheme;
        bitSet.set(2);
        bzkA05.A2M(z);
        C25467Bx5 c25467Bx52 = bzkA05.A01;
        c25467Bx52.A0B = z2;
        C1GB c1gb = c41681s6.A02;
        c25467Bx52.A04 = c1gb == null ? null : ((C25400Bw0) c1gb).A01;
        bzkA05.A2O(C01892.mig_radio_btn_on);
        bzkA05.A2P(C01892.mig_radio_btn_off);
        C25467Bx5 c25467Bx53 = bzkA05.A01;
        c25467Bx53.A05 = enumC45781zm;
        bzkA05.A02.set(0);
        c25467Bx53.A0C = !z3;
        bzkA05.A01.A00 = AbstractC22352AkD.A01(bzkA05, 24.0f);
        bzkA05.A02.set(4);
        bzkA05.A2E(z5);
        C25467Bx5 c25467Bx54 = bzkA05.A01;
        c25467Bx54.A09 = z4;
        if (bool != null) {
            c25467Bx54.A08 = bool;
        }
        AbstractC165617oR.A1K(bzkA05, bzkA05.A02, bzkA05.A03);
        C25467Bx5 c25467Bx55 = bzkA05.A01;
        C24750yX.A0C(c25467Bx55);
        return c25467Bx55;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A04), Boolean.valueOf(this.A05), this.A03, Boolean.valueOf(this.A06), null, this.A02, Boolean.valueOf(this.A07), this.A00, Boolean.valueOf(this.A08)};
    }
}
