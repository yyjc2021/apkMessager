package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ews, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31988Ews extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C31988Ews() {
        super("FirstActiveAdminShareLinkButton");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        View.OnClickListener onClickListener = this.A00;
        MigColorScheme migColorScheme = this.A02;
        AbstractC93764aE.A0j(0, c41681s6, onClickListener, migColorScheme);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
        c22765ArHA05.A2P(2132024823);
        c22765ArHA05.A2L("");
        c22765ArHA05.A2R(migColorScheme);
        c22765ArHA05.A2Q(onClickListener);
        return c22765ArHA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01};
    }
}
