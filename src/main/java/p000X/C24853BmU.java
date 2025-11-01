package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BmU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24853BmU extends C1H4 {
    public int A00;
    public C0X0 A01;
    public EnumC131656Hr A02;
    public EnumC56827SXp A03;
    public FbUserSession A04;
    public ThreadKey A05;
    public EnumC53342Zk A06;
    public MigColorScheme A07;
    public Note A08;
    public C81433qH A09;
    public EB2 A0A;
    public User A0B;
    public Function0 A0C;
    public boolean A0D;
    public boolean A0E;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, jA06);
        Integer num = C0RG.A1G;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA06);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A04;
        MigColorScheme migColorScheme = this.A07;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1h;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031642);
        int iAjk = migColorScheme.Ajk();
        c2h4A0V.A00(new C25051Bpg(fbUserSession, enumC34131dQ, C61692qy.A01(null, num, C29978E3t.A00(c2h4A0V, this, 28), 2), C29V.A06, migColorScheme, strA08, iAjk));
        FbUserSession fbUserSession2 = this.A04;
        MigColorScheme migColorScheme2 = this.A07;
        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A31;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132023506);
        int iB7P = migColorScheme2.B7P();
        return AbstractC165607oQ.A0Y(new C25051Bpg(fbUserSession2, enumC34131dQ2, C61692qy.A01(null, num, C29978E3t.A00(c2h4A0V, this, 27), 2), C29V.A09, migColorScheme2, strA082, iB7P), c41681s6, c2h4A0V, c29xA002);
    }
}
