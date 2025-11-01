package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bqm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25119Bqm extends C1H4 {
    public int A00;
    public View A01;
    public FbUserSession A02;
    public C3L1 A03;
    public ThreadSummary A04;
    public InterfaceC141096ir A05;
    public MigColorScheme A06;
    public MigColorScheme A07;
    public C4H5 A08;
    public String A09;
    public String A0A;
    public boolean A0B;

    public static final void A05(Context context, C25119Bqm c25119Bqm) {
        C3L1 c3l1 = c25119Bqm.A03;
        FbUserSession fbUserSession = c25119Bqm.A02;
        AbstractC22356AkH.A1A(EnumC26010CNk.TOAST, CNZ.CLICK, fbUserSession, c3l1);
        AbstractC18000lS.A02(context, C169447vx.A03.A05(c25119Bqm.A00, c25119Bqm.A0A), null);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA09;
        int i;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29316Dqf.A00);
        C24068BZp c24068BZpA05 = C25458Bww.A05(c479229a.A06);
        c24068BZpA05.A2Q(this.A02);
        c24068BZpA05.A0a(48.0f);
        c24068BZpA05.A2R(this.A06);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        if (!C18N.A1X(C1CO.A0B(this.A02, 0), 36320429595050326L)) {
            if (!C18N.A1X(C1CO.A08(), 36320429594984789L)) {
                strA09 = "";
            } else if (zA1Y) {
                String str = this.A09;
                if (str != null) {
                    strA09 = AbstractC480029j.A09(c479229a, str, 2132022071);
                } else {
                    i = 2132022072;
                }
            } else {
                i = 2132022065;
            }
            c24068BZpA05.A2T(strA09);
            c24068BZpA05.A2M(AbstractC165627oS.A1Y(c2jgA00));
            c24068BZpA05.A01.A03 = DFJ.A01(c2jgA00, c479229a, this, 21);
            C25458Bww c25458BwwA2N = c24068BZpA05.A2N();
            C24750yX.A0C(c25458BwwA2N);
            return c25458BwwA2N;
        }
        i = 2132022055;
        strA09 = AbstractC480029j.A08(c479229a, i);
        c24068BZpA05.A2T(strA09);
        c24068BZpA05.A2M(AbstractC165627oS.A1Y(c2jgA00));
        c24068BZpA05.A01.A03 = DFJ.A01(c2jgA00, c479229a, this, 21);
        C25458Bww c25458BwwA2N2 = c24068BZpA05.A2N();
        C24750yX.A0C(c25458BwwA2N2);
        return c25458BwwA2N2;
    }
}
