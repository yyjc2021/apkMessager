package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ewz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31995Ewz extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A03;

    public C31995Ewz() {
        super("ProfileCardBottomButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A03;
        MigColorScheme migColorScheme = this.A02;
        C89744Gn c89744Gn = this.A01;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A10(8.0f);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
        c22765ArHA05.A2R(migColorScheme);
        c22765ArHA05.A0s(8.0f);
        c22765ArHA05.A0T();
        c22765ArHA05.A2T(str);
        c22765ArHA05.A1a(c89744Gn);
        anonymousClass273A01.A2P(c22765ArHA05.A2N());
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A00, this.A03};
    }
}
