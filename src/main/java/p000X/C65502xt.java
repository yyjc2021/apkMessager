package p000X;

import com.facebook.mqtt.service.ipc.IMqttPublishExtListener;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65502xt extends C0RQ implements Function0 {
    public final /* synthetic */ int $enqueueTimestampMs;
    public final /* synthetic */ boolean $isSuccess;
    public final /* synthetic */ IMqttPublishExtListener $listener;
    public final /* synthetic */ int $outBytesWritten;
    public final /* synthetic */ int $publishId;
    public final /* synthetic */ int $publishTimes;
    public final /* synthetic */ int $publishTimestampMs;
    public final /* synthetic */ int $rtErrorCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C65502xt(IMqttPublishExtListener iMqttPublishExtListener, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(0);
        this.$listener = iMqttPublishExtListener;
        this.$publishId = i;
        this.$enqueueTimestampMs = i2;
        this.$publishTimestampMs = i3;
        this.$publishTimes = i4;
        this.$outBytesWritten = i5;
        this.$isSuccess = z;
        this.$rtErrorCode = i6;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        this.$listener.onPublishCompleted(this.$publishId, this.$enqueueTimestampMs, this.$publishTimestampMs, this.$publishTimes, this.$outBytesWritten, this.$isSuccess, this.$rtErrorCode);
        return C0Es.A00;
    }
}
