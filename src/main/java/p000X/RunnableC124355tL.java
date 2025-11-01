package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5tL */
/* loaded from: classes4.dex */
public final class RunnableC124355tL implements Runnable {
    public static final String __redex_internal_original_name = "ProfileBadgeController$scheduleBadging$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C124215t5 A01;

    public RunnableC124355tL(FbUserSession fbUserSession, C124215t5 c124215t5) {
        this.A01 = c124215t5;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final C124215t5 c124215t5 = this.A01;
        FbUserSession fbUserSession = this.A00;
        C114155Xi c114155Xi = c124215t5.A00;
        if (c114155Xi != null) {
            final int iA00 = c114155Xi.A00(fbUserSession);
            C272118f.A01(100111);
            final String str = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313995732656134L) ? "RED_DOT" : "RED_WITH_TEXT";
            if (((C4C0) c124215t5).A00.A00 != iA00) {
                AbstractC272018e.A05(49742);
                long j = iA00;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(2023));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A6X("badge_count", Long.valueOf(j));
                    c62112rgA0A.Beo();
                }
            }
            ((C1CI) c124215t5.A01.A00.get()).A06(new Runnable() { // from class: X.6h1
                public static final String __redex_internal_original_name = "ProfileBadgeController$updateBadge$1";

                @Override // java.lang.Runnable
                public final void run() {
                    c124215t5.A05(new C42271tO(iA00, str));
                }
            });
        }
    }
}
