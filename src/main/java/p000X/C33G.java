package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.33G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33G extends C1H4 {
    public FbUserSession A00;
    public InterfaceC881948z A01;
    public C78073jx A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC53392Zp enumC53392Zp;
        int iBB9;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 82742);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29x = new C29X(null, new C61692qy(num, new C480229l(iBHB), 2));
        Integer num2 = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(C1GB.A02(C61672qw.A00(c29x, num2, 0.0f, 1), num, new C29707Dx0(10, c273418wA02, this)), C0RG.A1G, new C29707Dx0(11, c273418wA02, this), 2);
        C28u c28u = C28u.FLEX_START;
        C28u c28u2 = C28u.FLEX_END;
        C29X c29xA00 = C61672qw.A00(null, num2, 0.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C28u c28u3 = C28u.CENTER;
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C78073jx c78073jx = this.A02;
        UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A00);
        C35791gc c35791gc = (C35791gc) AbstractC272018e.A05(68418);
        C41681s6 c41681s63 = c2h4A002.A00;
        Context contextA00 = C41681s6.A00(c41681s63);
        C53292Zf c53292ZfA02 = AbstractC480629q.A02(contextA00);
        if (c78073jx.A00.A01) {
            enumC53392Zp = EnumC53392Zp.A05;
            iBB9 = this.A03.BB9();
        } else {
            enumC53392Zp = EnumC53392Zp.A02;
            iBB9 = 0;
        }
        C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s63);
        c53402ZqA05.A2P(fbUserSession);
        c53402ZqA05.A2S(userKeyA0a);
        c53402ZqA05.A2R(this.A03);
        c53402ZqA05.A2Q(c53292ZfA02);
        c53402ZqA05.A0s(AbstractC480629q.A01(contextA00, fbUserSession, c35791gc));
        KED ked = new KED();
        ked.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53382Zo c53382Zo = c53402ZqA05.A01;
        c53382Zo.A04 = ked;
        c53382Zo.A0H = true;
        c53382Zo.A0E = AbstractC480029j.A08(c2h4A002, 2132034921);
        c53382Zo.A09 = enumC53392Zp;
        c53382Zo.A00 = iBB9;
        c2h4A002.A00(c53402ZqA05.A2N());
        C29X c29xA002 = C61672qw.A00(C61672qw.A00(C61692qy.A01(C61682qx.A00(null, C0RG.A0A, 0, Double.doubleToRawLongBits(4.0d)), num, new C480229l(migColorScheme.BHB()), 2), C0RG.A01, 1.0f, 1), num2, 0.0f, 1);
        C2H4 c2h4A003 = C1GB.A00(c41681s63);
        String strA08 = AbstractC480029j.A08(c2h4A003, 2132034920);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0A;
        C29W c29w = C29W.A02;
        c2h4A003.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(C61692qy.A01(null, num, c28u3, 1), num, 0, Double.doubleToRawLongBits(AbstractC81563qU.A00(num))), c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        c2h4A002.A00(C2H5.A0J(c41681s63, c2h4A003, c29xA002, c28u3, c28u3));
        c2h4A00.A00(C2H5.A0J(c41681s62, c2h4A002, c29xA01, c28u3, c28u3));
        return C2H5.A0k(c41681s6, c2h4A00, c29xA00, c28u, c28u2, null);
    }
}
