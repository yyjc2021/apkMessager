package p000X;

import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.1Eo */
/* loaded from: classes2.dex */
public final class C28401Eo extends C4L1 {
    public final C0M4 A01 = new C271818c(65648);
    public final InterfaceC12750aj A03 = new C62302s0(this, 0);
    public final C0M4 A02 = new C271818c(16652);
    public boolean A00 = false;

    @Override // p000X.C4L1
    public C1PK A00() {
        String str;
        ViewerContext viewerContext;
        ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) this.A01.get()).Ax1();
        if (viewerContextAx1 == ViewerContext.A01) {
            str = null;
        } else {
            str = viewerContextAx1.A00;
            if (str == null) {
                C18960nH.A0G("Analytics2SessionManager", "analyticsClaim from VC from LoggedInUserSessionManager is null.");
            }
        }
        this.A02.get();
        String str2 = (String) this.A03.get();
        boolean z = this.A00;
        String str3 = (String) AbstractC272018e.A05(66266);
        if ((str3 != null && str2 != null && !str3.equals(str2)) || ((viewerContext = (ViewerContext) AbstractC272018e.A05(98345)) != null && (str3 = viewerContext.mUserId) != null)) {
            return new C30N(str3, str2, str, z);
        }
        if (str2 == null) {
            return null;
        }
        return new C1PK(str2, str2, str, z);
    }
}
