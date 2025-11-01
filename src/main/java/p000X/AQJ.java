package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.avatar.AvatarImplementation;

/* loaded from: classes5.dex */
public final class AQJ implements Runnable {
    public static final String __redex_internal_original_name = "AvatarImplementation$showAvatarCameraSwitchNotification$1";
    public final /* synthetic */ AvatarImplementation A00;

    public AQJ(AvatarImplementation avatarImplementation) {
        this.A00 = avatarImplementation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AvatarImplementation avatarImplementation = this.A00;
        C8KB c8kb = ((AbstractC199529br) avatarImplementation).A00;
        if (c8kb != null) {
            c8kb.A03(C194939Hi.A00(AnonymousClass701.A00().migIconName, C9Z8.A05, C18N.A0t(avatarImplementation.A00, 2132018944)));
        }
    }
}
