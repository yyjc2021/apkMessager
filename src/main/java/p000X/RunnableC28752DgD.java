package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DgD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28752DgD implements Runnable {
    public static final String __redex_internal_original_name = "ActiveStatusUnpauseScheduleHelper$scheduleTurningOffPause$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C27594CyF A01;

    public RunnableC28752DgD(FbUserSession fbUserSession, C27594CyF c27594CyF) {
        this.A01 = c27594CyF;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0M4 c0m4 = this.A01.A02.A00;
        ((C31951Xi) c0m4.get()).A06(true);
        ((C31951Xi) c0m4.get()).A03(this.A00, 0L);
    }
}
