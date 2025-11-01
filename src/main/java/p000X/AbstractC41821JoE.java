package p000X;

import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;

/* renamed from: X.JoE */
/* loaded from: classes8.dex */
public abstract class AbstractC41821JoE {
    public static void releaseBlocking(IRawVideoSource iRawVideoSource) {
        C36563HYq.A01(iRawVideoSource, 6);
    }

    public static void startBlocking(IRawVideoSource iRawVideoSource) {
        C36563HYq.A01(iRawVideoSource, 7);
    }

    public static void stopBlocking(IRawVideoSource iRawVideoSource) {
        C36563HYq.A01(iRawVideoSource, 8);
    }
}
