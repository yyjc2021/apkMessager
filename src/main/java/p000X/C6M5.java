package p000X;

import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.Arrays;

/* renamed from: X.6M5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6M5 {
    public static final C6M5 A03 = new C6M5("");
    public final String A00;
    public final C6M6 A01;
    public final Object A02;

    public C6M5(String str) {
        this.A00 = str;
        this.A01 = Build.VERSION.SDK_INT >= 31 ? new C6M6() : null;
        this.A02 = new Object();
    }

    public synchronized LogSessionId A00() {
        C6M6 c6m6;
        c6m6 = this.A01;
        if (c6m6 == null) {
            AbstractC116205dI.A01(c6m6);
            throw C0RU.createAndThrow();
        }
        return c6m6.A00;
    }

    public synchronized void A01(LogSessionId logSessionId) {
        C6M6 c6m6 = this.A01;
        if (c6m6 == null) {
            AbstractC116205dI.A01(c6m6);
            throw C0RU.createAndThrow();
        }
        c6m6.A00(logSessionId);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6M5) {
                C6M5 c6m5 = (C6M5) obj;
                if (!AbstractC57752iI.A00(this.A00, c6m5.A00) || !AbstractC57752iI.A00(this.A01, c6m5.A01) || !AbstractC57752iI.A00(this.A02, c6m5.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A01, this.A02});
    }
}
