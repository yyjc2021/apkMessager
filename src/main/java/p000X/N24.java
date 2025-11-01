package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class N24 {
    public final C273418w A00 = AbstractC44810L6p.A0I();
    public final C273418w A02 = AbstractC22354AkF.A0M();
    public final C273418w A01 = C273318u.A00(101381);

    public final C2AC A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C48311Mz4 c48311Mz4 = (C48311Mz4) C273418w.A0D(this.A01);
        C56Y c56y = C56Y.A07;
        Context context = c48311Mz4.A00;
        context.getPackageName();
        return C2AA.A00(new LGA(C43833Km5.A00, 4), AbstractC33121bL.A03(context, "", AbstractC1082156d.A00("content_provider", C18N.A13(AbstractC1081856a.A02(c56y)), C18N.A13(EnumC1082056c.A03))), C1E5.A01);
    }

    @NeverInline
    public final String A01() {
        String strA04 = ((C30841Pv) C273418w.A0D(this.A00)).A04(C1QL.A1B);
        return strA04 == null ? AbstractC44813L6s.A0d(this.A02) : strA04;
    }
}
