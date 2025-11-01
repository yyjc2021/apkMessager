package p000X;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.129, reason: invalid class name */
/* loaded from: classes.dex */
public enum AnonymousClass129 implements InterfaceC256211y {
    MqttDurationMs(0),
    MqttTotalDurationMs(1),
    NetworkDurationMs(2),
    NetworkTotalDurationMs(3),
    ServiceDurationMs(4),
    MessageSendAttempt(5),
    MessageSendSuccess(6),
    ForegroundPing(7),
    BackgroundPing(8),
    PublishReceived(9),
    FbnsNotificationReceived(10),
    FbnsLiteNotificationReceived(11),
    FbnsNotificationDeliveryRetried(12),
    FbnsLiteNotificationDeliveryRetried(13);

    public final String mJsonKey;
    public final Class mType = AtomicLong.class;

    AnonymousClass129(int i) {
        this.mJsonKey = str;
    }

    @Override // p000X.InterfaceC256211y
    public String Av1() {
        return this.mJsonKey;
    }

    @Override // p000X.InterfaceC256211y
    public Class BMp() {
        return this.mType;
    }
}
