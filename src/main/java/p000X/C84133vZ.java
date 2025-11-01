package p000X;

import com.facebook.mqtt.service.ipc.IMqttPublishListener;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3vZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84133vZ extends C0RQ implements Function0 {
    public final /* synthetic */ int $id;
    public final /* synthetic */ IMqttPublishListener $listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C84133vZ(IMqttPublishListener iMqttPublishListener, int i) {
        super(0);
        this.$listener = iMqttPublishListener;
        this.$id = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        IMqttPublishListener iMqttPublishListener = this.$listener;
        if (iMqttPublishListener != null) {
            iMqttPublishListener.onSuccess(this.$id);
        }
        return C0Es.A00;
    }
}
