package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BfH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24406BfH extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        long jA05 = C18O.A05(EnumC45451zD.A09);
        Integer num2 = C0RG.A03;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, zA1b ? 1 : 0, jA05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA052 = C18O.A05(enumC45451zD);
        long jA053 = C18O.A05(enumC45451zD);
        long jA054 = AbstractC165617oR.A05();
        Integer num3 = C0RG.A06;
        C29X c29xA0R = AbstractC165637oT.A0R(C61682qx.A00(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(num3, zA1b ? 1 : 0, jA053), zA1b ? 1 : 0, jA052), num2, zA1b ? 1 : 0, jA054), C0RG.A08, zA1b ? 1 : 0, true);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MigColorScheme migColorScheme = this.A01;
        String strA08 = AbstractC480029j.A08(c2h4A0V2, this.A02.isEmpty() ? 2132029524 : 2132029527);
        C29T c29t = C29T.A03;
        AbstractC165627oS.A1H(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, true, zA1b), c41681s62, c2h4A0V2, c2h4A0V, c29xA0R);
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0c(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), EnumC45451zD.A05, num3, zA1b ? 1 : 0), C0RG.A01, "android.widget.AbsListView", zA1b ? 1 : 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme2 = this.A01;
            Function1 function1 = this.A03;
            C18Q.A0J(1, fbUserSession, migColorScheme2, userA0Z, function1);
            C24405BfG c24405BfG = new C24405BfG();
            c24405BfG.A00 = fbUserSession;
            c24405BfG.A01 = migColorScheme2;
            c24405BfG.A02 = userA0Z;
            c24405BfG.A03 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V3.A00(c24405BfG);
        }
        AnonymousClass271 anonymousClass271A0Y = C2H5.A0Y(c41681s62, c2h4A0V3, c29xA01);
        BZA bzaA05 = C25406Bw6.A05(c41681s62);
        bzaA05.A2Q(anonymousClass271A0Y);
        C25406Bw6 c25406Bw6A2N = bzaA05.A2N();
        C24750yX.A0C(c25406Bw6A2N);
        return AbstractC165607oQ.A0Y(c25406Bw6A2N, c41681s6, c2h4A0V, c29xA00);
    }
}
