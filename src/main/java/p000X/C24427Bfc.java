package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bfc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24427Bfc extends C1H4 {
    public FbUserSession A00;
    public C27013CnP A01;
    public CXp A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0I = AbstractC22361AkM.A0I(C61692qy.A01(AbstractC165637oT.A0V(num, c28u, 1), num, AbstractC22357AkI.A0M(this.A03), 2));
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        c93934aXA0h.A2S(2132033551);
        MigColorScheme migColorScheme = this.A03;
        c93934aXA0h.A2T(migColorScheme);
        c93934aXA0h.A2a(zA1b);
        C28260DSg.A01(c93934aXA0h, this, 48);
        c93934aXA0h.A2P();
        AbstractC22361AkM.A1G(c2h4A0V, migColorScheme, c93934aXA0h);
        C27013CnP c27013CnP = this.A01;
        MigColorScheme migColorScheme2 = this.A03;
        CXp cXp = this.A02;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC93764aE.A0k(2, c27013CnP, migColorScheme2, cXp);
        C24428Bfd c24428Bfd = new C24428Bfd();
        c24428Bfd.A00 = fbUserSession;
        c24428Bfd.A01 = c27013CnP;
        c24428Bfd.A03 = migColorScheme2;
        c24428Bfd.A02 = cXp;
        return AbstractC22358AkJ.A0S(c24428Bfd, c41681s6, c2h4A0V, c29xA0I);
    }
}
