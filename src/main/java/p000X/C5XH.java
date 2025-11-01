package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.5XH */
/* loaded from: classes4.dex */
public final class C5XH {
    public int A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;

    public synchronized void A00(FbUserSession fbUserSession) {
        if (!((C2AO) this.A04.get()).A08()) {
            C0M4 c0m4 = this.A05;
            ((C1080755n) c0m4.get()).A04();
            ((C1080755n) c0m4.get()).A03();
        } else if (this.A00 != 0) {
            this.A00 = 2;
        } else {
            C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C5XI.class, null, "PageBadgeQuery", null, "fbandroid", null, -970356690, 0, 553931197L, 553931197L, false, true));
            ViewerContext viewerContextA01 = C1CL.A01(fbUserSession);
            FbUserSession fbUserSessionA06 = ((C19p) this.A03.get()).A06(viewerContextA01);
            this.A01.get();
            C1OB c1obA02 = C1O9.A02(fbUserSessionA06);
            c84793wtA0F.A00 = viewerContextA01;
            AbstractC93734aB.A1N(c84793wtA0F, 367103207806489L);
            C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
            this.A00 = 1;
            C1E6.A0C(this.A02, new C30202ECv(fbUserSession, this, 4), c85303yDA03);
        }
    }
}
