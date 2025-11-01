package p000X;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: X.8mN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184678mN {
    public long A00;
    public final long A01;

    public C184678mN(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C184678mN) {
                C184678mN c184678mN = (C184678mN) obj;
                if (this.A01 != c184678mN.A01 || this.A00 != c184678mN.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        long j = this.A01;
        if (j != -1) {
            String str = new SimpleDateFormat("mm:ss.SSS", Locale.US).format(Long.valueOf(j));
            C24750yX.A0C(str);
            AbstractC93764aE.A17("Enter: ", str, sbA0k);
        }
        long j2 = this.A00;
        if (j2 != -1) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append(", Exit: ");
            String str2 = new SimpleDateFormat("mm:ss.SSS", Locale.US).format(Long.valueOf(j2));
            C24750yX.A0C(str2);
            sbA0k2.append(str2);
            sbA0k2.append(", Duration: ");
            sbA0k2.append((this.A00 - j) / 1000.0d);
            sbA0k2.append(" secs");
            AnonymousClass001.A1H(sbA0k, sbA0k2);
        }
        return C24750yX.A03(sbA0k);
    }
}
