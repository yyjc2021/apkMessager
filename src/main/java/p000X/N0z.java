package p000X;

import android.os.PowerManager;
import java.util.Map;

/* loaded from: classes9.dex */
public final class N0z {
    public int A01;
    public boolean A05;
    public final PowerManager.WakeLock A07;
    public final /* synthetic */ C48090MtS A09;
    public int A00 = 0;
    public long A02 = 0;
    public long A03 = 0;
    public Runnable A04 = new RunnableC49989O7j(this);
    public Map A06 = AnonymousClass001.A0w();
    public final String A08 = AbstractC10760Rg.A0V("NNA_LIB", (int) (Math.random() * 1000.0d));

    public N0z(PowerManager.WakeLock wakeLock, C48090MtS c48090MtS) {
        this.A09 = c48090MtS;
        this.A07 = wakeLock;
    }

    public synchronized void A00() {
        try {
            if (this.A01 != 0) {
                C0HT.A01(this.A07);
                int i = this.A01 - 1;
                this.A01 = i;
                if (i == 0) {
                    if (this.A05) {
                        this.A03 += this.A09.A01.now() - this.A02;
                    }
                    this.A05 = false;
                }
            }
        } finally {
        }
    }
}
