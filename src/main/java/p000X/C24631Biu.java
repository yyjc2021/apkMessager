package p000X;

import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.PathShape;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Biu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24631Biu extends C1H4 {
    public float A00;
    public long A01;
    public FbUserSession A02;
    public C23934BRl A03;
    public MigColorScheme A04;
    public Function0 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long j = this.A01;
        float fA01 = AbstractC22358AkJ.A01(c479229a, j);
        float fA012 = AbstractC22358AkJ.A01(c479229a, j);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new PathShape(JFU.A00(AbstractC165617oR.A02(c479229a, j)), fA01, fA012));
        shapeDrawable.setIntrinsicWidth((int) fA01);
        shapeDrawable.setIntrinsicHeight((int) fA012);
        Paint paint = shapeDrawable.getPaint();
        MigColorScheme migColorScheme = this.A04;
        paint.setColor(migColorScheme.BOd());
        shapeDrawable.setAlpha(31);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA0d, num2, 100.0f, 0), num, c28u, 1);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA012 = C61692qy.A01(C61692qy.A01(c29xA01, num3, c2gd, 1), C0RG.A1G, C22690Apq.A01(this, 17), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        AbstractC22353AkE.A1K(c2h4A0V.A00, c2h4A0V, C61672qw.A00(C61692qy.A01(C61692qy.A01(AbstractC165647oU.A0Q(C61692qy.A01(null, num, shapeDrawable, 2), num, num2, 100.0f, 0), num, c28u, 1), num3, c2gd, 1), num2, this.A00, 2));
        C23934BRl c23934BRl = this.A03;
        UserKey userKeyA0a = C18N.A0a(c23934BRl.A04);
        FbUserSession fbUserSession = this.A02;
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf);
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        c2h4A0V.A00(new C64792wc(fbUserSession, null, c53292Zf, null, enumC53342Zk, enumC53342Zk, EnumC53392Zp.A04, migColorScheme, userKeyA0a, null, 0));
        String str = c23934BRl.A03;
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A09;
        C29X c29xA0K = AbstractC22362AkN.A0K(null, 4.0d, 0);
        return AbstractC165607oQ.A0a(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0K, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V, c29xA012);
    }
}
