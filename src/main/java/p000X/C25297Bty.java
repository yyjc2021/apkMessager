package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bty, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25297Bty extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public C25297Bty() {
        super("EmptyMSGRSupportInbox");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A01;
        String str = this.A02;
        AbstractC93764aE.A0j(0, c41681s6, migColorScheme, str);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2V();
        anonymousClass273A00.A1t(AnonymousClass277.START, 16.0f);
        anonymousClass273A00.A1t(AnonymousClass277.END, 16.0f);
        anonymousClass273A00.A0b(90.0f);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A0G();
        c2heA05.A2Q();
        c2heA05.A2q(str);
        c2heA05.A2U();
        c2heA05.A2p(migColorScheme);
        c2heA05.A2d();
        AbstractC22355AkG.A1O(anonymousClass273A00, c2heA05);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }
}
