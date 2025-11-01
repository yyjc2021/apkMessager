package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.join.JoinVideoChatActivity;

/* renamed from: X.HEg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36090HEg implements Runnable {
    public static final String __redex_internal_original_name = "WakeupInfraDelegate$handleInfraWakeUpFailure$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ GL7 A03;

    public RunnableC36090HEg(FbUserSession fbUserSession, GL7 gl7, int i, int i2) {
        this.A03 = gl7;
        this.A02 = fbUserSession;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GL7 gl7 = this.A03;
        if (((JoinVideoChatActivity) gl7.A08).A06) {
            return;
        }
        gl7.A03(this.A02, this.A01 + 1, this.A00 * 2);
    }
}
