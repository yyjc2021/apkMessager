package p000X;

import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.1GL */
/* loaded from: classes2.dex */
public final class C1GL {
    public final /* synthetic */ C0M4 A00;

    public C1GL(C0M4 c0m4) {
        this.A00 = c0m4;
    }

    public String A00() {
        ViewerContext viewerContextBLm;
        ViewerContext viewerContextB4H;
        String str;
        C4BJ c4bj = (C4BJ) this.A00.get();
        String str2 = null;
        if (c4bj != null && (viewerContextBLm = c4bj.BLm()) != null) {
            str2 = viewerContextBLm.mUserId;
            String str3 = c4bj.Ax1().mUserId;
            if ((str2 == null || str2.equals(str3)) && (viewerContextB4H = ((AnonymousClass497) C272118f.A01(65648)).B4H()) != null && (str = viewerContextB4H.mUserId) != null) {
                return str;
            }
        }
        return str2;
    }
}
