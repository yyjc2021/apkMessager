package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* renamed from: X.9P3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9P3 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C9P3() {
        super("PageRTCDisableCallingWarningComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1446261331) {
            C4AQ c4aq = c89744Gn.A00.A01;
            ((C9P3) c4aq).A00.onClick(((C4b5) obj).A00);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A02;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A11(30.0f);
        c26uA01.A0P();
        String strA0P = c41681s6.A0P(2132030715);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A2q(strA0P);
        c2heA0n.A2S();
        c2heA0n.A2Y();
        c2heA0n.A2U();
        c2heA0n.A0r(12.0f);
        AbstractC165607oQ.A1L(c26uA01, c2heA0n);
        String strA0Q = c41681s6.A0Q(2132030714, ((User) AbstractC272018e.A05(66265)).A0a.A00(), c41681s6.A0C.getResources().getString(2132026101));
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n2.A2q(strA0Q);
        c2heA0n2.A2S();
        c2heA0n2.A2Z();
        c2heA0n2.A2V();
        AbstractC165607oQ.A1L(c26uA01, c2heA0n2);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A0s(30.0f);
        c22824AsIA05.A2T(c41681s6.A0P(2132030713));
        c22824AsIA05.A1a(c41681s6.A0E(C9P3.class, "PageRTCDisableCallingWarningComponent", 1446261331));
        c22824AsIA05.A2R(migColorScheme);
        return AbstractC165607oQ.A0X(c26uA01, c22824AsIA05.A2N());
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A00};
    }
}
