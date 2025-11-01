package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Preconditions;

/* renamed from: X.6cP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137516cP {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C137416cF A01;

    public C137516cP(FbUserSession fbUserSession, C137416cF c137416cF) {
        this.A01 = c137416cF;
        this.A00 = fbUserSession;
    }

    public void A00(final boolean z) {
        final C137416cF c137416cF = this.A01;
        if (c137416cF.A07) {
            return;
        }
        ((QuickPerformanceLogger) c137416cF.A0D.A00.get()).markerStart(508629498);
        final FbUserSession fbUserSession = this.A00;
        Runnable runnable = new Runnable() { // from class: X.97a
            public static final String __redex_internal_original_name = "ComposerPlatformQuickReply$onQuickReplyReceivedCriticalPathAware$showQuickReplyRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C137416cF c137416cF2 = c137416cF;
                boolean z2 = z;
                C137416cF.A01(c137416cF2, null, false);
                C137426cG c137426cG = c137416cF2.A00;
                if (c137426cG != null) {
                    if (z2) {
                        c137426cG.A00.A1d();
                    }
                    C136916bJ c136916bJ = c137426cG.A00.A0L;
                    Preconditions.checkNotNull(c136916bJ);
                    C1BN.A0G(AbstractC272018e.A09(c136916bJ.A03, 65552));
                    C136916bJ.A02(c136916bJ, C0RG.A00);
                }
            }
        };
        C1I7 c1i7 = (C1I7) C273318u.A05(c137416cF.A0B, 67032);
        c1i7.A01 = runnable;
        c1i7.A03("OnQuickReplyReceived");
        c1i7.A02("ForUiThread");
        ((C1IT) c137416cF.A0C.A00.get()).A03(c1i7.A01(), "KeepExisting");
    }
}
