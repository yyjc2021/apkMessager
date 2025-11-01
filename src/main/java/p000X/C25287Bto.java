package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bto, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25287Bto extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    public C25287Bto() {
        super("CoplayWebViewCrashRetryComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        View.OnClickListener onClickListener = this.A00;
        C24750yX.A0G(c41681s6, 0);
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66204);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0J();
        AbstractC165617oR.A1A(c26uA00);
        c26uA00.A2V();
        c26uA00.A15(-16777216);
        C28u c28u = C28u.CENTER;
        c26uA00.A2Q(c28u);
        c26uA00.A1o(c28u);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0d, 0);
        AbstractC165607oQ.A1P(c41681s6, c2heA0n, 2132023212);
        c2heA0n.A2U();
        c2heA0n.A2c();
        c2heA0n.A2Q();
        c2heA0n.A0x(16.0f);
        AbstractC165607oQ.A1L(c26uA00, c2heA0n);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
        c24067BZoA05.A2P(2132021041);
        c24067BZoA05.A2R(migColorSchemeA0d);
        c26uA00.A2P(C24067BZo.A06(onClickListener, c24067BZoA05));
        c26uA00.A0y(32.0f);
        c26uA00.A0P();
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
