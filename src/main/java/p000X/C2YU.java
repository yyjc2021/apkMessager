package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2YU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2YU extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    public C2YU() {
        super("ThreadProfileImageComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        InterfaceC78183kB interfaceC78183kB = this.A02;
        String str = this.A03;
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC78183kB, 2);
        C24750yX.A0G(migColorScheme, 4);
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf);
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        return new C53312Zh(fbUserSession, null, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, interfaceC78183kB, null, str, "ThreadListImage");
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A03, this.A02};
    }
}
