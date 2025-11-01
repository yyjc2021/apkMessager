package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePromptResponse;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bk4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24703Bk4 extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public MigColorScheme A03;
    public NotePromptResponse A04;
    public C81433qH A05;
    public Function0 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, jA06);
        Integer num = C0RG.A1G;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA06);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A03;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1h;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031643);
        int iAjk = migColorScheme.Ajk();
        return AbstractC165607oQ.A0Y(new C25051Bpg(fbUserSession, enumC34131dQ, AbstractC165637oT.A0T(null, num, C29978E3t.A00(c2h4A0V, this, 32)), C29V.A06, migColorScheme, strA08, iAjk), c41681s6, c2h4A0V, c29xA002);
    }
}
