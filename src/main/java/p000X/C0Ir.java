package p000X;

import android.util.SparseIntArray;

/* renamed from: X.0Ir, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Ir extends C0Kd {
    public C10080Oe[] A00;

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C10080Oe c10080Oe;
        boolean z;
        C0Iq c0Iq = (C0Iq) abstractC14600ds;
        AbstractC14690e1.A00(c0Iq);
        int i = AbstractC14710e3.A00;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            SparseIntArray sparseIntArray = c0Iq.timeInStateS[i2];
            synchronized (this) {
                C10080Oe[] c10080OeArr = this.A00;
                if (c10080OeArr == null) {
                    c10080OeArr = new C10080Oe[i];
                    this.A00 = c10080OeArr;
                }
                C10080Oe c10080Oe2 = c10080OeArr[i2];
                if (c10080Oe2 == null) {
                    C10080Oe c10080Oe3 = new C10080Oe(AbstractC10760Rg.A0i("/sys/devices/system/cpu/cpu", "/cpufreq/stats/time_in_state", i2));
                    c10080Oe3.A04();
                    c10080OeArr[i2] = c10080Oe3;
                } else {
                    c10080Oe2.A04();
                }
                c10080Oe = this.A00[i2];
            }
            synchronized (this) {
                sparseIntArray.clear();
                if (c10080Oe.A02) {
                    while (c10080Oe.A06()) {
                        try {
                            long jA03 = c10080Oe.A03();
                            c10080Oe.A05();
                            long jA032 = c10080Oe.A03() / AbstractC10090Of.A00;
                            boolean z3 = false;
                            while (true) {
                                if (c10080Oe.A06()) {
                                    C10080Oe.A01(c10080Oe);
                                    if (c10080Oe.A00 != '\n') {
                                        if (z3) {
                                            C10080Oe.A02(c10080Oe);
                                            break;
                                        }
                                    } else {
                                        z3 = true;
                                    }
                                }
                            }
                            sparseIntArray.put((int) jA03, (int) jA032);
                        } catch (C14670dz unused) {
                            z = false;
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
            }
            z2 |= z;
        }
        return z2;
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0Iq();
    }
}
