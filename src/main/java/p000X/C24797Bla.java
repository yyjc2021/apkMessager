package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bla, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24797Bla extends C1H4 {
    public long A00;
    public long A01;
    public Fragment A02;
    public C0X0 A03;
    public FbUserSession A04;
    public ThreadKey A05;
    public MigColorScheme A06;
    public C81433qH A07;
    public Function1 A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C25051Bpg c25051Bpg;
        C24750yX.A0G(c479229a, 0);
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, jA06);
        Integer num = C0RG.A1G;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA06);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z = this.A09;
        FbUserSession fbUserSession = this.A04;
        MigColorScheme migColorScheme = this.A06;
        if (z) {
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7h;
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132021556);
            int iAjk = migColorScheme.Ajk();
            c25051Bpg = new C25051Bpg(fbUserSession, enumC34131dQ, C61692qy.A01(null, num, C29978E3t.A00(c2h4A0V, this, 30), 2), C29V.A06, migColorScheme, strA08, iAjk);
        } else {
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A1h;
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031645);
            int iAjk2 = migColorScheme.Ajk();
            c25051Bpg = new C25051Bpg(fbUserSession, enumC34131dQ2, C61692qy.A01(null, num, C29978E3t.A00(c2h4A0V, this, 31), 2), C29V.A06, migColorScheme, strA082, iAjk2);
        }
        return AbstractC165607oQ.A0Y(c25051Bpg, c41681s6, c2h4A0V, c29xA002);
    }
}
