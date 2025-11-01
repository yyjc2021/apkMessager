package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9NY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NY extends C1H4 {
    public final C147406uB A00;
    public final MigColorScheme A01;
    public final Function0 A02;
    public final Function0 A03;
    public final FbUserSession A04;
    public final C29X A05;
    public final String A06;

    public C9NY(FbUserSession fbUserSession, C29X c29x, C147406uB c147406uB, MigColorScheme migColorScheme, String str, Function0 function0, Function0 function02) {
        C18O.A1N(migColorScheme, 3, c147406uB);
        this.A04 = fbUserSession;
        this.A05 = c29x;
        this.A01 = migColorScheme;
        this.A06 = str;
        this.A00 = c147406uB;
        this.A02 = function0;
        this.A03 = function02;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A01;
        Object objA00 = C2J4.A00(c479229a, new C22371AkX(33, c479229a, this), new Object[]{migColorScheme});
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, AYT.A00, new Object[0]);
        GestureDetector gestureDetector = new GestureDetector(AbstractC480329m.A00(c479229a), new AnonymousClass962(this, 2));
        C29X c29xA01 = AbstractC210199zU.A01(c479229a, 36.0f);
        Integer num = C0RG.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num, objA00, 2);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(c29xA01, c61692qyA0t);
        String str = this.A06;
        if (str != null) {
            c29xA0d = AbstractC165637oT.A0U(c29xA0d, str, 0);
        }
        C29X c29xA00 = c29xA0d.A00(this.A05);
        C28u c28u = C28u.CENTER;
        C61692qy c61692qyA0t2 = AbstractC165607oQ.A0t(num, c28u, 1);
        if (c29xA00 == c29y) {
            c29xA00 = null;
        }
        C29X c29xA012 = C61692qy.A01(C61692qy.A01(AbstractC165607oQ.A0d(c29xA00, c61692qyA0t2), C0RG.A1G, new C22439Ald(this, 34), 2), C0RG.A04, new C22439Ald(gestureDetector, 35), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A2T(ImageView.ScaleType.CENTER);
        c49312FhA05.A2S(c41681s62.A0C.getDrawable(c45761zk.A04(EnumC34131dQ.A40)));
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        String str2 = this.A00.A00;
        C29T c29t = C29T.A0E;
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(C61692qy.A01(null, num, c28u, 1), C0RG.A0G, 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, C29V.A09, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        return C2H5.A0c(c41681s6, c2h4A0V, c29xA012);
    }
}
