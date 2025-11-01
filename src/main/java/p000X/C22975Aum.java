package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* renamed from: X.Aum */
/* loaded from: classes6.dex */
public final class C22975Aum extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C57C A01;

    public C22975Aum() {
        super("MigIconTileLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C57C c57c = this.A01;
        C24750yX.A0G(c57c, 2);
        MigColorScheme migColorScheme = c57c.A04;
        EnumC34131dQ enumC34131dQ = c57c.A01;
        EnumC45771zl enumC45771zl = c57c.A02;
        U9Q u9q = c57c.A03;
        Integer num = C0RG.A01;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        CharSequence charSequence = c57c.A05;
        C29Y c29y = C29X.A02;
        C29X c29xA01 = c29y;
        if (charSequence != null) {
            c29xA01 = C61692qy.A01(null, C0RG.A0N, charSequence, 0);
        }
        EnumC49692Gu enumC49692Gu = (EnumC49692Gu) AbstractC93744aC.A0h(EnumC49692Gu.A00, c57c.A00);
        if (enumC49692Gu == null) {
            enumC49692Gu = EnumC49692Gu.A03;
        }
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A0j, Integer.valueOf(enumC49692Gu.asInt), 0);
        if (c29xA01 == c29y) {
            c29xA01 = null;
        }
        return new C4A4(scaleType, enumC34131dQ, enumC45771zl, AbstractC165607oQ.A0d(c29xA01, c61692qyA0t), u9q, migColorScheme, num);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
