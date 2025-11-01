package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.206, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass206 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34711eb A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C4D7 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public AnonymousClass206() {
        super("MessengerTabTitleComponent");
    }

    public static AnonymousClass207 A05(C41681s6 c41681s6) {
        return new AnonymousClass207(c41681s6, new AnonymousClass206());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        MigColorScheme migColorScheme = this.A03;
        EnumC34711eb enumC34711eb = this.A01;
        C4D7 c4d7 = this.A02;
        boolean z = this.A05;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(str, 2);
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(c4d7, 5);
        if (!z) {
            C33331bj c33331bj = C29P.A09;
            C4CU c64372vr = (enumC34711eb == null || enumC34711eb != EnumC34711eb.A0A) ? new C64372vr(str) : new C29U();
            C29V c29v = C29V.A09;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            C29W c29w = C29W.A04;
            C29Y c29y = C29X.A02;
            return new C29P(truncateAt, fbUserSession, new C29X(new C29X(new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1)), new C61672qw(C0RG.A0C, 1.0f, 1)), new C61692qy(C0RG.A03, new C61882rI(6, c4d7, c41681s6), 2)), c29w, c64372vr, c29v, migColorScheme, 1);
        }
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2g(1);
        c2heA05.A0Y(1.0f);
        c2heA05.A0Z(1.0f);
        c2heA05.A2q(str);
        c2heA05.A2a();
        c2heA05.A2U();
        c2heA05.A2D(true);
        c2heA05.A1g(c41681s6.A0E(AnonymousClass206.class, "MessengerTabTitleComponent", -261757268));
        C2H9 c2h9A2N = c2heA05.A2N();
        C24750yX.A0F(c2h9A2N);
        return c2h9A2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A02, Boolean.valueOf(this.A05), this.A01, this.A04};
    }
}
