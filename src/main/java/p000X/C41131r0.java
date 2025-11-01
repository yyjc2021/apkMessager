package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.1r0 */
/* loaded from: classes2.dex */
public final class C41131r0 implements C4L8 {
    public final C273418w A00 = C273518x.A00(66011);

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
    
        if (r0 != false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C4L8 A00(C41131r0 c41131r0) {
        int i;
        Object objA01;
        if (!((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((C19p) c41131r0.A00.A00.get()).A02();
            if (!fbUserSessionImpl.A04) {
                String str = fbUserSessionImpl.A00;
                if (AbstractC272018e.A05(66266) != null && (!C24750yX.areEqual(str, r0))) {
                    ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(69406);
                    if (viewerContext != null && viewerContext.mUserId != null) {
                        DPA dpa = (DPA) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A06(viewerContext), 83025);
                        boolean z = ((C23912BQp) dpa.A01.getValue()).A02;
                        objA01 = dpa;
                    }
                    i = 83026;
                }
                objA01 = C272118f.A01(i);
            }
            i = 83027;
            objA01 = C272118f.A01(i);
        }
        return (C4L8) objA01;
    }

    @Override // p000X.C4L8
    public boolean AQP() {
        return A00(this).AQP();
    }

    @Override // p000X.C4L8
    public boolean AQU() {
        return A00(this).AQU();
    }

    @Override // p000X.C4L8
    public boolean Bkd() {
        return A00(this).Bkd();
    }

    @Override // p000X.C4L8
    public boolean Bkf() {
        return A00(this).Bkf();
    }

    @Override // p000X.C4L8
    public boolean Bkg() {
        return A00(this).Bkg();
    }

    @Override // p000X.C4L8
    public boolean D7s() {
        return A00(this).D7s();
    }

    @Override // p000X.C4L8
    public boolean D8l() {
        return A00(this).D8l();
    }
}
