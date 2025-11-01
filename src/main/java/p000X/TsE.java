package p000X;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.Map;

/* loaded from: classes11.dex */
public class TsE implements Closeable {
    public static final Map A06 = AnonymousClass001.A0w();
    public double A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this instanceof C56694SRx) {
            return;
        }
        long j = this.A02;
        if (j == 0) {
            throw AnonymousClass001.A0P("Did you forget to call start()?");
        }
        long jA07 = AbstractC93734aB.A07(SystemClock.elapsedRealtimeNanos()) - j;
        long jA072 = AbstractC93734aB.A07(SystemClock.elapsedRealtimeNanos());
        long j2 = this.A03;
        if (j2 != 0 && jA072 - j2 >= 1000000) {
            this.A01 = 0;
            this.A00 = 0.0d;
            this.A02 = 0L;
            AbstractC56226RyZ.A1A(this);
        }
        this.A03 = jA072;
        int i = this.A01 + 1;
        this.A01 = i;
        this.A00 += jA07;
        this.A04 = Math.min(this.A04, jA07);
        this.A05 = Math.max(this.A05, jA07);
        if (i % 50 == 0) {
            TKB.A00();
        }
        if (this.A01 % 500 == 0) {
            this.A01 = 0;
            this.A00 = 0.0d;
            this.A02 = 0L;
            AbstractC56226RyZ.A1A(this);
        }
    }
}
