package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate.UserStateUpdateImplementation;

/* renamed from: X.ATw, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21624ATw implements Runnable {
    public static final String __redex_internal_original_name = "UserStateUpdateImplementation$showNewDeviceNotification$1";
    public final /* synthetic */ UserStateUpdateImplementation A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public RunnableC21624ATw(UserStateUpdateImplementation userStateUpdateImplementation, String str, String str2) {
        this.A00 = userStateUpdateImplementation;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UserStateUpdateImplementation userStateUpdateImplementation = this.A00;
        C8KB c8kb = ((AbstractC199529br) userStateUpdateImplementation).A00;
        if (c8kb != null) {
            C8KB.A02(c8kb, C9Z8.A0i, AbstractC165627oS.A14(userStateUpdateImplementation.A01, this.A01, 2132032461), this.A02);
        }
        userStateUpdateImplementation.A00 = null;
    }
}
