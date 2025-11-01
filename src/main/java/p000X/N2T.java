package p000X;

import java.util.Queue;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N2T {
    public static final C47122Mci A06 = new C47122Mci();
    public static final InterfaceC17960lN A07 = new C49276NlA();
    public int A00;
    public int A01;
    public int A02;
    public C47122Mci A03;
    public InterfaceC17960lN A04;
    public Queue A05;

    public void A00(String str) {
        synchronized (this) {
            int i = this.A01;
            if (i > 0) {
                while (this.A05.size() + 1 > i) {
                    this.A00 -= ((MX9) this.A05.remove()).A02.length();
                }
            }
            int i2 = this.A02;
            if (i2 > 0) {
                if (str.length() > i2) {
                    str = "overly large log entry skipped";
                }
                while (this.A00 + str.length() > i2) {
                    this.A00 -= ((MX9) this.A05.remove()).A02.length();
                }
            }
            long jNow = this.A04.now();
            C47122Mci c47122Mci = this.A03;
            MX9 mx9 = new MX9();
            mx9.A02 = str;
            mx9.A00 = jNow;
            mx9.A01 = c47122Mci;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A05.offer(mx9);
            this.A00 += mx9.A02.length();
        }
    }

    public synchronized String toString() {
        StringBuilder sbA0k;
        sbA0k = AbstractC44813L6s.A0k(this.A00, this.A05.size() * 30);
        boolean z = true;
        for (MX9 mx9 : this.A05) {
            if (z) {
                z = false;
            } else {
                sbA0k.append('\n');
            }
            sbA0k.append(mx9);
        }
        return sbA0k.toString();
    }
}
