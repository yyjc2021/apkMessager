package p000X;

import android.os.RemoteException;
import com.facebook.mqtt.service.ipc.IMqttXplatService;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9CK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9CK extends LAU {

    /* renamed from: $t */
    public final int f662$t;
    public final Object A00;

    @NeverInline
    public C9CK(Object obj, int i) {
        this.f662$t = i;
        this.A00 = obj;
    }

    @Override // p000X.LAU
    public /* bridge */ /* synthetic */ Object A02(Object[] objArr) {
        if (this.f662$t == 0) {
            ((C41717JmN) this.A00).A01("end_arcade_session", "quit_game_button");
            return null;
        }
        C8BD c8bd = (C8BD) this.A00;
        C81243pv c81243pvCfH = ((HOL) C273418w.A0D(c8bd.A04)).CfH();
        try {
            try {
                IMqttXplatService iMqttXplatService = c81243pvCfH.A00;
                if (iMqttXplatService != null) {
                    try {
                    } catch (RuntimeException e) {
                        C81243pv.A02(e);
                    }
                    if (!iMqttXplatService.isConnectedOrConnecting()) {
                        C78343kV.A03.A08("RtcSignalingHelper", "mqtt is not connected", new Object[0]);
                        C8BD.A00(c8bd);
                    }
                } else {
                    C78343kV.A03.A08("RtcSignalingHelper", "mqtt is not connected", new Object[0]);
                    C8BD.A00(c8bd);
                }
            } catch (RemoteException e2) {
                C78343kV.A03.A02("RtcSignalingHelper", "Could not connect to mqtt", e2, new Object[0]);
            }
            return null;
        } finally {
            c81243pvCfH.A07();
        }
    }
}
