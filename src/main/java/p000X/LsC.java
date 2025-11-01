package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LsC extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A02;

    public LsC() {
        super("MessageComponent");
    }

    public static C46132Lrm A05(C41681s6 c41681s6) {
        LsC lsC = new LsC();
        C46132Lrm c46132Lrm = new C46132Lrm(lsC, c41681s6, 0, 0);
        c46132Lrm.A03 = new String[]{"fbUserSession", "loginStyle", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c46132Lrm.A02 = bitSetA1D;
        c46132Lrm.A01 = lsC;
        c46132Lrm.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46132Lrm;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A02;
        C2HE c2heA0d = AbstractC44812L6r.A0d(c41681s6, (MigColorScheme) AbstractC272018e.A07(c41681s6.A0C, 66205));
        c2heA0d.A2c();
        c2heA0d.A2V();
        c2heA0d.A2q(charSequence);
        c2heA0d.A0r(AbstractC165607oQ.A02(EnumC45451zD.A06));
        c2heA0d.A2Q();
        return c2heA0d.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A00, this.A01, this.A02};
    }
}
