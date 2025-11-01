package p000X;

import com.facebook.messaging.model.threads.NotificationSetting;

/* renamed from: X.2MM, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2MM {
    public static final NotificationSetting A00(long j) {
        return j == -1 ? NotificationSetting.A05 : j == -2 ? NotificationSetting.A04 : j == 0 ? NotificationSetting.A06 : j < 0 ? new NotificationSetting(-j, true, true, false) : new NotificationSetting(j, true, false, false);
    }
}
