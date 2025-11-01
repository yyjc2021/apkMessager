package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* loaded from: classes6.dex */
public final class BuD extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC34131dQ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public BuD() {
        super("MigSegmentedControlIconTabComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        EnumC45781zm enumC45781zm;
        Integer num;
        FbUserSession fbUserSession = this.A00;
        EnumC34131dQ enumC34131dQ = this.A01;
        MigColorScheme migColorScheme = this.A02;
        boolean z = this.A04;
        CharSequence charSequence = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, enumC34131dQ, migColorScheme);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A0C, 0, Double.doubleToRawLongBits(28.0d));
        if (charSequence != null) {
            c29xA0Q = AbstractC165637oT.A0U(c29xA0Q, charSequence, 0);
        }
        if (z) {
            enumC45781zm = EnumC45781zm.A0L;
            num = C0RG.A01;
        } else {
            enumC45781zm = EnumC45781zm.A0M;
            num = C0RG.A00;
        }
        return new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, EnumC45771zl.SIZE_32, c29xA0Q, enumC45781zm, migColorScheme, num);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, this.A01, Boolean.valueOf(this.A04)};
    }
}
