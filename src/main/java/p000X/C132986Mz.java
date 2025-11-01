package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.FileNotFoundException;

/* renamed from: X.6Mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C132986Mz implements InterfaceC55610RlX {
    public final int A00;

    public C132986Mz(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC55610RlX
    public long BAx(QJS qjs) {
        Throwable cause = qjs.A03;
        if ((cause instanceof C152217Ae) || (cause instanceof FileNotFoundException) || (cause instanceof C7C8) || (cause instanceof C52139Pcn)) {
            return -9223372036854775807L;
        }
        while (cause != null) {
            if ((cause instanceof OlK) && ((OlK) cause).reason == 2008) {
                return -9223372036854775807L;
            }
            cause = cause.getCause();
        }
        return Math.min((qjs.A00 - 1) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 5000);
    }

    public C132986Mz() {
        this(-1);
    }
}
