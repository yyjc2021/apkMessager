package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195969Lr extends C1H4 {
    public C273418w A00;
    public MigColorScheme A01;
    public InterfaceC875945w A02;
    public C113955Wf A03;
    public C7pR A04;
    public InterfaceC22078AfE A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C7pR c7pR = this.A04;
        C186418px c186418px = c7pR.A01;
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C113955Wf c113955Wf = this.A03;
        Object objA00 = C2J4.A00(c479229a, new HU8(13, fbUserSessionA0G, c186418px, this), new Object[]{c186418px, c113955Wf});
        String str = (String) C188018sx.A01(c479229a, this, new Object[]{c113955Wf}, 32);
        String str2 = (String) C188018sx.A01(c479229a, this, new Object[]{c113955Wf}, 31);
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s6);
        anonymousClass837A05.A2R(this.A01);
        boolean z = c7pR.A02;
        String strA08 = AbstractC480029j.A08(c479229a, z ? 2132024758 : 2132024760);
        AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
        anonymousClass835.A0P = strA08;
        anonymousClass835.A0D = C29V.A09;
        anonymousClass835.A04 = 1;
        anonymousClass835.A0E = C29T.A03;
        if (z) {
            str = str2;
        }
        anonymousClass835.A0O = str;
        anonymousClass835.A0C = C29V.A0B;
        anonymousClass835.A03 = 1;
        anonymousClass835.A0S = z ? null : AbstractC93724aA.A00(390);
        anonymousClass835.A0V = z ? C17700kr.A00 : C24750yX.A07(objA00);
        anonymousClass835.A0Y = true;
        anonymousClass837A05.A0e(240.0f);
        return anonymousClass837A05.A2N();
    }
}
