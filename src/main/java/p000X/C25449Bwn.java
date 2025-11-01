package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25449Bwn extends AbstractC63432tz {
    public static final MigColorScheme A05 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25449Bwn() {
        super("FrxPillButton");
        this.A01 = A05;
        this.A03 = true;
    }

    public static BXU A05(C41681s6 c41681s6) {
        C25449Bwn c25449Bwn = new C25449Bwn();
        BXU bxu = new BXU(c25449Bwn, c41681s6, 0, 0);
        bxu.A03 = new String[]{"fbUserSession", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bxu.A02 = bitSetA1D;
        bxu.A01 = c25449Bwn;
        bxu.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bxu;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int iAk8;
        FbUserSession fbUserSession = this.A00;
        CharSequence charSequence = this.A02;
        MigColorScheme migColorScheme = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(fbUserSession, charSequence);
        C24750yX.A0G(migColorScheme, 3);
        C94074al c94074alA05 = C94064ak.A05(c41681s6);
        c94074alA05.A2Y(fbUserSession);
        C94064ak c94064ak = c94074alA05.A01;
        C41731sB c41731sB = ((AbstractC88894Cm) c94074alA05).A02;
        c94064ak.A00 = c41731sB.A05(C01882._name_removed__res_0x7f19000a);
        c94074alA05.A2V(C01882._name_removed__res_0x7f190015);
        AbstractC22355AkG.A1R(c94074alA05, EnumC45451zD.A04);
        c94064ak.A0A = c41731sB.A01(AbstractC165607oQ.A02(EnumC45451zD.A07));
        c94074alA05.A2d(false);
        c94074alA05.A2J(z2);
        c94074alA05.A2b(charSequence);
        c94074alA05.A2Z(C2IH.A07);
        c94064ak.A05 = 3;
        c94074alA05.A2a(C2I4.A04);
        c94074alA05.A2M(z);
        if (z) {
            c94074alA05.A2X(AbstractC26429CdK.A00(c41681s6, migColorScheme, z2));
            iAk8 = z2 ? migColorScheme.BOd() : migColorScheme.B7S();
        } else {
            c94074alA05.A2X(AbstractC26429CdK.A00(c41681s6, migColorScheme, false));
            iAk8 = migColorScheme.Ak8();
        }
        c94074alA05.A2W(iAk8);
        return c94074alA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, Boolean.valueOf(this.A03), Boolean.valueOf(this.A04), this.A02};
    }
}
