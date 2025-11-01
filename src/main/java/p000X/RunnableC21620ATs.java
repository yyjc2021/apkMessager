package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.moderatorcontrols.ModeratorControlsImplementation;

/* renamed from: X.ATs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21620ATs implements Runnable {
    public static final String __redex_internal_original_name = "ModeratorControlsImplementation$moderatorControlsStateListener$1$onModeratorToggledScreenshare$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C9Z8 A01;
    public final /* synthetic */ ModeratorControlsImplementation A02;

    public RunnableC21620ATs(C9Z8 c9z8, ModeratorControlsImplementation moderatorControlsImplementation, int i) {
        this.A02 = moderatorControlsImplementation;
        this.A01 = c9z8;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ModeratorControlsImplementation moderatorControlsImplementation = this.A02;
        C8KB c8kb = ((AbstractC199529br) moderatorControlsImplementation).A00;
        if (c8kb != null) {
            C8KB.A01(c8kb, this.A01, moderatorControlsImplementation.A00.getString(this.A00));
        }
    }
}
