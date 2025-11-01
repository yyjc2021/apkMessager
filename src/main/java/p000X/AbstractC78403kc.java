package p000X;

import com.facebook.rsys.logringbuffer.gen.LogRingBufferProxy;

/* renamed from: X.3kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC78403kc {
    public static LogRingBufferProxy A00;

    public static final void A00(int i, String str) {
        LogRingBufferProxy logRingBufferProxy = A00;
        if (logRingBufferProxy == null) {
            AbstractC056702i.A00();
            logRingBufferProxy = (LogRingBufferProxy) C272118f.A01(68436);
            A00 = logRingBufferProxy;
            if (logRingBufferProxy == null) {
                return;
            }
        }
        logRingBufferProxy.log(i, AbstractC10760Rg.A0Z("[P] ", str), null);
    }
}
