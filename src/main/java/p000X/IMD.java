package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes8.dex */
public final class IMD extends C1H4 {
    public Context A00;
    public J8Z A01;
    public C273418w A02;
    public Integer A03;

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        SY2 sy2;
        EnumC41571rt enumC41571rt;
        C24750yX.A0G(c479229a, 0);
        C272118f.A01(65933);
        String strA00 = AnonymousClass000.A00(50);
        String str = this.A01.A01;
        if (str != null) {
            z = str.compareTo(strA00) <= 0;
        }
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C40602JKt c40602JKt = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        I1F i1fA00 = JCK.A00(c41681s62);
        i1fA00.A0u("Mobile App");
        CallerContext callerContext = JIK.A00;
        AbstractC42040JuP.A0C(callerContext, i1fA00, c2h4A0V);
        I1F i1fA002 = JCK.A00(c41681s62);
        i1fA002.A0t(StringFormatUtil.formatStrLocaleSafe("Current: %s", strA00));
        if (str == null || str.length() == 0) {
            str = "None";
        }
        i1fA002.A0v(StringFormatUtil.formatStrLocaleSafe("Minimum: %s", str));
        C41550JjS c41550JjS = C41550JjS.A00;
        if (z) {
            sy2 = SY2.A5E;
            enumC41571rt = EnumC41571rt.A1G;
        } else {
            sy2 = SY2.A6c;
            enumC41571rt = EnumC41571rt.A0z;
        }
        C24750yX.A0G(c41550JjS, 1);
        AbstractC42040JuP.A0F(sy2, i1fA002, enumC41571rt, c41681s62);
        if (!z) {
            I0O i0oA04 = AbstractC42040JuP.A04(c41681s62);
            i0oA04.A0t("Update");
            AbstractC42040JuP.A0H(i0oA04, new C29972E3n(14, c2h4A0V, fbUserSessionA0G, this));
            c40602JKt = new C40602JKt(i0oA04);
        }
        i1fA002.A05 = c40602JKt;
        AbstractC42040JuP.A0C(callerContext, i1fA002, c2h4A0V);
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
