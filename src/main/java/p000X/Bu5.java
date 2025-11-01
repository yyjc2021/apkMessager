package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* loaded from: classes6.dex */
public final class Bu5 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public Bu5() {
        super("ThreadCustomizationPickerHotLikeIconComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A03;
        int i = this.A00;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22360AkL.A1N(fbUserSession, migColorScheme);
        Drawable drawableA01 = ((C45801zo) C272118f.A01(67699)).A01(C01892.sticker_m4_hot_like_large, i);
        C29Y c29y = C29X.A02;
        return new C25182Brn(drawableA01, null, AbstractC22362AkN.A0d(AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A06, Boolean.valueOf(z))), new C479229a(c41681s6), 2132022042, 0), migColorScheme, 40, 66, 20, z);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, Boolean.valueOf(this.A03), Integer.valueOf(this.A00)};
    }
}
