package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* renamed from: X.AtH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22885AtH extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A04;

    public C22885AtH() {
        super("MigTitleBarTitle");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A00;
        CharSequence charSequence = this.A04;
        C29T c29t = this.A01;
        C29T c29t2 = this.A02;
        MigColorScheme migColorScheme = this.A03;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A0u(3, fbUserSession, charSequence, c29t, c29t2);
        C24750yX.A0G(migColorScheme, 7);
        C22887AtJ c22887AtJ = new C22887AtJ(c41681s6, new C22886AtI());
        c22887AtJ.A2P(fbUserSession);
        c22887AtJ.A2S(migColorScheme);
        c22887AtJ.A2T(charSequence);
        c22887AtJ.A2R(c29t);
        C29V c29v = C29V.A09;
        c22887AtJ.A2Q(c29v);
        c22887AtJ.A01.A00 = 1;
        c22887AtJ.A2A("mig_title_bar_title");
        C22886AtI c22886AtIA2N = c22887AtJ.A2N();
        C44301x5 c44301x5 = new C44301x5();
        c22886AtIA2N.measure(c41681s6, View.MeasureSpec.makeMeasureSpec(0, 0), i2, c44301x5);
        int i3 = c44301x5.A01;
        AbstractC53732aN.A05(c44301x5, i, i2, i3, c44301x5.A00);
        if (i3 <= c44301x5.A01) {
            return c22886AtIA2N;
        }
        C22887AtJ c22887AtJ2 = new C22887AtJ(c41681s6, new C22886AtI());
        c22887AtJ2.A2P(fbUserSession);
        c22887AtJ2.A2S(migColorScheme);
        c22887AtJ2.A2T(charSequence);
        c22887AtJ2.A2R(c29t2);
        c22887AtJ2.A2Q(c29v);
        c22887AtJ2.A01.A00 = 2;
        c22887AtJ2.A2A("mig_title_bar_title");
        return c22887AtJ2.A2N();
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A01, this.A02, this.A04};
    }
}
