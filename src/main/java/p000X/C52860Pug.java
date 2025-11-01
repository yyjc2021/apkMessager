package p000X;

import java.util.Locale;

/* renamed from: X.Pug, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52860Pug {
    public int A00;
    public long A01;
    public long A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C52860Pug c52860Pug = (C52860Pug) obj;
                if (this.A02 != c52860Pug.A02 || this.A01 != c52860Pug.A01 || this.A00 != c52860Pug.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(Long.valueOf(this.A02), Long.valueOf(this.A01), Integer.valueOf(this.A00));
    }

    public String toString() {
        return String.format(Locale.US, "Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", C18O.A1a(Long.valueOf(this.A02), Long.valueOf(this.A01), this.A00));
    }
}
