package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.7Kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154847Kv extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5B7 A01;

    public C154847Kv() {
        super("MigTertiaryButtonAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        View view = ((C4b5) obj).A00;
        C5B7 c5b7 = ((C154847Kv) c4aq).A01;
        C24750yX.A0G(c5b7, 2);
        S2B s2b = c5b7.A01;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        s2b.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C5B7 c5b7 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(fbUserSession, c5b7);
        C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6);
        c114035WoA06.A2Q(fbUserSession);
        c114035WoA06.A2T(c5b7.A02);
        String str = c5b7.A03;
        c114035WoA06.A2L(str);
        boolean z = c5b7.A04;
        c114035WoA06.A2M(z);
        c114035WoA06.A2R(c5b7.A00);
        c114035WoA06.A2L(str);
        c114035WoA06.A1B(0);
        c114035WoA06.A1a(z ? c41681s6.A0B(C154847Kv.class, "MigTertiaryButtonAccessoryLayout") : null);
        return c114035WoA06.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
