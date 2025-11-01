package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.push.mqtt.service.MqttPushHelperService;

/* loaded from: classes7.dex */
public final class EDG implements InterfaceC09450Kv {
    @Override // p000X.InterfaceC09450Kv
    public final void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00 = C0D8.A00(-46399397);
        Intent intent2 = new Intent(intent);
        intent2.setClass(context, MqttPushHelperService.class);
        AbstractServiceC21140rA.A01(context, intent2, MqttPushHelperService.class);
        C0D8.A01(136668972, iA00);
    }
}
