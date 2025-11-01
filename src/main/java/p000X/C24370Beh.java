package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Beh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24370Beh extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public List A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, zA1b ? 1 : 0, AbstractC165627oS.A0G());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023592);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A01;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c2h4A0V);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0M);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V2.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        List<BQH> list = this.A03;
        if (list != null) {
            for (BQH bqh : list) {
                Object obj = bqh.A03;
                FbUserSession fbUserSession = this.A00;
                MigColorScheme migColorScheme2 = this.A01;
                String str = this.A02;
                AbstractC93764aE.A0k(1, fbUserSession, migColorScheme2, str);
                C25161BrS c25161BrS = new C25161BrS();
                c25161BrS.A00 = fbUserSession;
                c25161BrS.A01 = bqh;
                c25161BrS.A02 = migColorScheme2;
                c25161BrS.A03 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c120905mt.A02(c25161BrS, obj);
            }
        }
        AbstractC22359AkK.A1H(new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A02(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V2, jA04), z), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b), c41681s6A0M, c2h4A0V2, c2h4A0V);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
