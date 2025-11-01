package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Biz */
/* loaded from: classes6.dex */
public final class C24636Biz extends C1H4 {
    public FbUserSession A00;
    public C23923BRa A01;
    public C26995Cmx A02;
    public CSj A03;
    public MigColorScheme A04;
    public Function1 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A00, zA1b ? 1 : 0)), 16.0d, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s62);
        c53402ZqA05.A2P(this.A00);
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        C23904BQh c23904BQh = this.A01.A01;
        String str = c23904BQh.A03;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c53402ZqA05.A2S(new UserKey(enumC27841Bf, str));
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        C53382Zo c53382Zo = c53402ZqA05.A01;
        c53382Zo.A06 = enumC53302Zg;
        MigColorScheme migColorScheme = this.A04;
        c53402ZqA05.A2R(migColorScheme);
        c53402ZqA05.A2Q(AbstractC53282Ze.A04);
        c53402ZqA05.A0t(8.0f);
        c53382Zo.A03 = AbstractC165607oQ.A0b(new C29707Dx0(18, c2h4A0V, this));
        C53382Zo c53382ZoA2N = c53402ZqA05.A2N();
        String str2 = c23904BQh.A04;
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0G;
        C29W c29w = C29W.A08;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29707Dx0(17, c2h4A0V, this));
        AbstractC22359AkK.A1J(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, c49332FjA0b, null, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, AbstractC22360AkL.A0O(c53382ZoA2N, c41681s62), c2h4A0V, AbstractC22362AkN.A0G(null, 8.0d, zA1b ? 1 : 0));
        FbUserSession fbUserSession = this.A00;
        String str3 = this.A01.A01.A05;
        MigColorScheme migColorScheme2 = this.A04;
        Function1 function1 = this.A05;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC93754aD.A1M(migColorScheme2, function1);
        C25171Brc c25171Brc = new C25171Brc();
        c25171Brc.A02 = fbUserSession;
        c25171Brc.A04 = str3;
        c25171Brc.A00 = 1;
        c25171Brc.A01 = 12;
        c25171Brc.A03 = migColorScheme2;
        c25171Brc.A05 = function1;
        return AbstractC22358AkJ.A0S(c25171Brc, c41681s6, c2h4A0V, c29xA0Q);
    }
}
