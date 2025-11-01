package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ewq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31986Ewq extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    public C31986Ewq() {
        super("LobbyLegalDisclaimerText");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        MigColorScheme migColorScheme = this.A01;
        C18O.A1L(c41681s6, 0, migColorScheme);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2h(i);
        c2heA0o.A2Z();
        c2heA0o.A2U();
        c2heA0o.A2Q();
        c2heA0o.A2p(migColorScheme);
        return c2heA0o.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return C18O.A1a(this.A01, null, this.A00);
    }
}
