package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* loaded from: classes6.dex */
public final class Bu9 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A03;

    public Bu9() {
        super("MigNuxSecondaryActionButton");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A02;
        CharSequence charSequence = this.A03;
        View.OnClickListener onClickListener = this.A00;
        int iA00 = C0CS.A00(c41681s6.A0C, 16.0f);
        C94074al c94074alA05 = C94064ak.A05(c41681s6);
        c94074alA05.A2Y(fbUserSession);
        c94074alA05.A2b(charSequence);
        c94074alA05.A2W(migColorScheme.AwF());
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A0E = onClickListener;
        c94074alA05.A2M(true);
        c94074alA05.A2X(AbstractC50172Iv.A02(migColorScheme, iA00));
        c94064ak.A00 = iA00;
        c94074alA05.A2R(48.0f);
        return c94074alA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01, this.A03};
    }
}
