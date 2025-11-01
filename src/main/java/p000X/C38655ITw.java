package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ITw */
/* loaded from: classes8.dex */
public final class C38655ITw extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C38655ITw() {
        super("PollSubmitButton");
    }

    public static IHP A05(C41681s6 c41681s6) {
        C38655ITw c38655ITw = new C38655ITw();
        IHP ihp = new IHP(c38655ITw, c41681s6, 0, 0);
        ihp.A03 = new String[]{"fbUserSession", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        ihp.A02 = bitSetA1D;
        ihp.A01 = c38655ITw;
        ihp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ihp;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        CharSequence charSequence = this.A03;
        boolean z = this.A04;
        MigColorScheme migColorScheme = this.A02;
        S2B s2b = this.A01;
        AbstractC93764aE.A13(c41681s6, fbUserSession, charSequence);
        C24750yX.A0G(migColorScheme, 5);
        C2GO c2goA0e = AbstractC165607oQ.A0e(new C25098BqR(null, C29V.A0B, s2b, EnumC94054aj.A02, migColorScheme, charSequence, null, null, null, z), c41681s6);
        c2goA0e.A15(migColorScheme.AlR());
        c2goA0e.A0l(4.0f);
        AbstractC1283062i.A00(c2goA0e);
        C2GM c2gmA2N = c2goA0e.A2N();
        C24750yX.A0F(c2gmA2N);
        return c2gmA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A00, null, Boolean.valueOf(this.A04), this.A03};
    }
}
