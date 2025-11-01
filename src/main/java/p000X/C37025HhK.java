package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.proxygen.TraceFieldType;
import java.net.InetAddress;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HhK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37025HhK extends BroadcastReceiver {
    public Context A00;
    public Handler A01;
    public HandlerThread A02;
    public Object A03;
    public Function1 A04;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int i2;
        int iA01 = C0DX.A01(1003821822);
        if (intent == null) {
            i2 = 1198941755;
        } else {
            int intExtra = intent.getIntExtra(TraceFieldType.Port, -1);
            int intExtra2 = intent.getIntExtra("device-type", 3);
            C39705ItX.A00.mo3i("WiredPortBroadcastReceiver", AbstractC10760Rg.A0C(intExtra, intExtra2, "Received broadcast with port=", " device_type="));
            if (intExtra < 0) {
                i2 = -615435631;
            } else {
                if (intExtra2 == 3) {
                    i = 258;
                } else if (intExtra2 == 5) {
                    i = 259;
                } else if (intExtra2 != 6) {
                    i = 264;
                    if (intExtra2 != 7) {
                        i = 0;
                    }
                } else {
                    i = 770;
                }
                Map map = JJU.A00;
                Integer numValueOf = Integer.valueOf(i);
                Object objA00 = map.get(numValueOf);
                if (objA00 == null) {
                    objA00 = AbstractC07270Ab.A00(null);
                    map.put(numValueOf, objA00);
                }
                ((C0WC) objA00).D60(C18O.A0y(InetAddress.getLocalHost(), intExtra));
                i2 = -766054640;
            }
        }
        C0DX.A0D(i2, iA01, intent);
    }
}
