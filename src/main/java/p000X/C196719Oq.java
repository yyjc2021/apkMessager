package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Oq */
/* loaded from: classes5.dex */
public final class C196719Oq extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A02;

    public C196719Oq() {
        super("SecondarySheetDisclaimer");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A01;
        String str = this.A02;
        AbstractC93764aE.A0j(0, c41681s6, migColorScheme, str);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A2Z();
        c2heA0n.A2V();
        c2heA0n.A2Q();
        c2heA0n.A0P();
        c2heA0n.A11(16.0f);
        c2heA0n.A2q(str);
        c2heA0n.A1Q(AbstractC50172Iv.A05(C0CS.A00(C41681s6.A00(c41681s6), 16.0f), migColorScheme.AeB()));
        return c2heA0n.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }
}
