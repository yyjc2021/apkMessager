package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.PuP */
/* loaded from: classes10.dex */
public final class C52845PuP {
    public long A00;

    public boolean equals(Object obj) {
        return (obj instanceof C52845PuP) && this.A00 == ((C52845PuP) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        long j = this.A00;
        if (j < 1000) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(j);
            str = " ns";
        } else {
            sbA0k = AnonymousClass001.A0k();
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (j < 10000000) {
                sbA0k.append(timeUnit.toMicros(j));
                str = " \u00b5s";
            } else {
                sbA0k.append(timeUnit.toMillis(j));
                str = " ms";
            }
        }
        return AnonymousClass001.A0e(str, sbA0k);
    }
}
