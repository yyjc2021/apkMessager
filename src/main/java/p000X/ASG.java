package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.avatar.AvatarImplementation;

/* loaded from: classes5.dex */
public final class ASG implements Runnable {
    public static final String __redex_internal_original_name = "AvatarImplementation$showAvatarErrorNotification$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ AvatarImplementation A01;

    public ASG(AvatarImplementation avatarImplementation, int i) {
        this.A01 = avatarImplementation;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AvatarImplementation avatarImplementation = this.A01;
        C8KB c8kb = ((AbstractC199529br) avatarImplementation).A00;
        if (c8kb != null) {
            c8kb.A03(C194939Hi.A00(AnonymousClass701.A00().migIconName, C9Z8.A06, C18N.A0t(avatarImplementation.A00, this.A00)));
        }
    }
}
