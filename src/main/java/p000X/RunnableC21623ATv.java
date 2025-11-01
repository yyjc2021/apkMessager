package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate.UserStateUpdateImplementation;
import java.util.concurrent.TimeUnit;

/* renamed from: X.ATv, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21623ATv implements Runnable {
    public static final String __redex_internal_original_name = "UserStateUpdateImplementation$handleUserStateUpdate$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ UserStateUpdateImplementation A01;
    public final /* synthetic */ C8MC A02;

    public RunnableC21623ATv(UserStateUpdateImplementation userStateUpdateImplementation, C8MC c8mc, int i) {
        this.A01 = userStateUpdateImplementation;
        this.A02 = c8mc;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UserStateUpdateImplementation userStateUpdateImplementation = this.A01;
        String str = this.A02.A03.A03;
        C24750yX.A0C(str);
        int i = this.A00;
        C8MC c8mcA0p = AbstractC165637oT.A0p(userStateUpdateImplementation.A07, str);
        if (c8mcA0p != null) {
            userStateUpdateImplementation.A00 = AbstractC93754aD.A0z(userStateUpdateImplementation.A0A).schedule(new RunnableC21624ATw(userStateUpdateImplementation, C8MF.A00(c8mcA0p), str), i * 3000, TimeUnit.MILLISECONDS);
        }
    }
}
