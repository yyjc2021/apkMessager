package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ewy */
/* loaded from: classes7.dex */
public final class C31994Ewy extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public G0p A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    public C31994Ewy() {
        super("MessengerMediaDownloadControlLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A02;
        String str = this.A03;
        G0p g0p = this.A01;
        AbstractC165637oT.A11(0, c41681s6, migColorScheme, g0p);
        DBB dbbA00 = ((C27464CvY) AbstractC272018e.A05(82246)).A00(c41681s6, migColorScheme);
        Context contextA00 = C41681s6.A00(c41681s6);
        C27808D5i c27808D5i = new C27808D5i();
        C35431Grv.A00(c27808D5i, g0p, 8);
        c27808D5i.A06(AbstractC93744aC.A0k(contextA00.getResources(), 2132018832), AbstractC93744aC.A0k(contextA00.getResources(), 2132018832));
        c27808D5i.A06(AbstractC93744aC.A0k(contextA00.getResources(), 2132018833), AbstractC93744aC.A0k(contextA00.getResources(), 2132018833));
        c27808D5i.A06(AbstractC93744aC.A0k(contextA00.getResources(), 2132018834), AbstractC93744aC.A0k(contextA00.getResources(), 2132018834));
        c27808D5i.A01 = str;
        DBB.A04(c27808D5i, dbbA00);
        return dbbA00.A0A();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01, this.A03};
    }
}
