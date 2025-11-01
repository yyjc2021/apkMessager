package p000X;

import com.facebook.fbservice.service.OperationResult;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GKF {
    public long A00;
    public C4SB A01;
    public Exception A02;
    public Object A03;
    public boolean A04;

    public static GKF A00(C4SB c4sb, long j) {
        GKF gkf = new GKF();
        gkf.A04 = false;
        gkf.A03 = null;
        gkf.A01 = c4sb;
        gkf.A02 = null;
        gkf.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gkf;
    }

    public static GKF A01(Exception exc, long j) {
        C4SB c4sb = C4SB.MQTT_EXCEPTION;
        GKF gkf = new GKF();
        gkf.A04 = false;
        gkf.A03 = null;
        gkf.A01 = c4sb;
        gkf.A02 = exc;
        gkf.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gkf;
    }

    public OperationResult A02() {
        if (this.A04) {
            return OperationResult.A00;
        }
        C4SB c4sb = this.A01;
        C4SB c4sb2 = C4SB.MQTT_EXCEPTION;
        EnumC37701k2 enumC37701k2 = EnumC37701k2.MQTT_SEND_FAILURE;
        if (c4sb != c4sb2) {
            return OperationResult.A03(enumC37701k2, c4sb.name());
        }
        Exception exc = this.A02;
        return OperationResult.A00(C3K8.A00(exc), enumC37701k2, exc);
    }
}
