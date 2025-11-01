package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BeF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24342BeF extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public C29X A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C62O c62oA0T = AbstractC22353AkE.A0T();
        c62oA0T.setShape(1);
        MigColorScheme migColorScheme = this.A03;
        c62oA0T.setColor(migColorScheme.BHB());
        C29Y c29y = C29X.A02;
        C29X c29xA00 = AbstractC22362AkN.A0P(AbstractC165637oT.A0T(null, C0RG.A00, c62oA0T), 6.0d, 0).A00(this.A02);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C79063lu c79063luA05 = C79053lt.A05(c2h4A0V.A00);
        c79063luA05.A2R(this.A00);
        c79063luA05.A2Y(migColorScheme);
        AbstractC22353AkE.A1P(c79063luA05, c2h4A0V, 2132020511);
        c79063luA05.A2S(EnumC34141dR.A2n);
        c79063luA05.A2M(true);
        AbstractC165607oQ.A1M(c79063luA05);
        c79063luA05.A1a(this.A01);
        c79063luA05.A2E(true);
        c79063luA05.A2X(EnumC79033lr.A03);
        c79063luA05.A2P();
        AbstractC22353AkE.A1L(c2h4A0V, c79063luA05);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA00);
    }
}
