package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bvo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25388Bvo extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A03;

    public C25388Bvo() {
        super("SharedContentEmptyStateComponent");
    }

    public static BZU A05(C41681s6 c41681s6) {
        C25388Bvo c25388Bvo = new C25388Bvo();
        BZU bzu = new BZU(c25388Bvo, c41681s6, 0, 0);
        bzu.A03 = new String[]{"colorScheme", "emptyText", "fbUserSession", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        bzu.A02 = bitSetA1D;
        bzu.A01 = c25388Bvo;
        bzu.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzu;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2H1 c2h1;
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        String str2 = this.A02;
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC165637oT.A11(1, fbUserSession, str, migColorScheme);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2V();
        c26uA01.A0Y(1.0f);
        C29T c29t = C29T.A09;
        C29V c29v = C29V.A0B;
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        long jA07 = AbstractC22358AkJ.A07();
        Integer num2 = C0RG.A0G;
        C29X c29xA00 = C61682qx.A00(c29xA01, num2, 0, jA07);
        Integer num3 = C0RG.A0C;
        C29X c29xA0U = AbstractC22360AkL.A0U(c29xA00, num3, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c26uA01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0U, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c26uA01.A2E(true);
        if (str2 != null) {
            c2h1 = new C2H1(Layout.Alignment.ALIGN_CENTER, truncateAt, interfaceC90634Ku, null, AbstractC22361AkM.A0M(C61682qx.A00(C61692qy.A01(null, num, c28u, 1), num2, 0, jA07), AbstractC22353AkE.A0m(0, AbstractC165627oS.A0B()), num3, 1.0f, 1), null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        } else {
            c2h1 = null;
        }
        return AbstractC165607oQ.A0X(c26uA01, c2h1);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A00, this.A03};
    }
}
