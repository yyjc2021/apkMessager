package p000X;

import com.facebook.mqtt.service.ipc.IMqttPublishExtListener;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65562xz extends C0RQ implements Function0 {
    public final /* synthetic */ int $channelState;
    public final /* synthetic */ IMqttPublishExtListener $listener;
    public final /* synthetic */ int $outBytesWritten;
    public final /* synthetic */ int $publishAttemptTimes;
    public final /* synthetic */ int $publishId;
    public final /* synthetic */ int $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C65562xz(IMqttPublishExtListener iMqttPublishExtListener, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$listener = iMqttPublishExtListener;
        this.$publishId = i;
        this.$publishAttemptTimes = i2;
        this.$outBytesWritten = i3;
        this.$result = i4;
        this.$channelState = i5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        this.$listener.onPublishAttempt(this.$publishId, this.$publishAttemptTimes, this.$outBytesWritten, this.$result, this.$channelState);
        return C0Es.A00;
    }
}
