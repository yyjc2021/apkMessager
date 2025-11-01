package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.9xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209639xz {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public boolean A06;
    public boolean A07;
    public final AtomicReference A08;
    public final AtomicReference A09;
    public final C0Js A0A;

    public C209639xz(C0Js c0Js) {
        C24750yX.A0G(c0Js, 1);
        this.A0A = c0Js;
        this.A09 = new AtomicReference(null);
        this.A08 = new AtomicReference(null);
    }

    public final void A00(int i) {
        C6IC c6ic;
        if (i < 0) {
            i = 0;
        }
        long j = this.A03;
        long j2 = i + j;
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Init: %.2f s, Total: %.2f s, Count: %d, Rate: %.4f", Double.valueOf(this.A04 * 0.001d), Double.valueOf(j * 0.001d), Long.valueOf(this.A01), Double.valueOf(j2 == 0 ? 0.0d : j / j2));
        AtomicReference atomicReference = this.A08;
        if (atomicReference.get() != null) {
            C89L c89l = (C89L) atomicReference.get();
            if (c89l != null) {
                c89l.Cdu("Stalls", strLocaleSafe);
                return;
            }
            return;
        }
        AtomicReference atomicReference2 = this.A09;
        if (atomicReference2.get() == null || (c6ic = (C6IC) atomicReference2.get()) == null) {
            return;
        }
        c6ic.A0A(new C197789Va("Stalls", strLocaleSafe));
    }

    public final void A01(boolean z, int i) {
        if (z) {
            this.A03 = 0L;
            this.A00 = i;
            this.A01 = 0L;
            this.A02 = 0L;
            this.A04 = 0L;
        } else if (this.A07) {
            return;
        }
        this.A05 = this.A0A.now();
        this.A07 = true;
        this.A06 = z;
    }

    public final void A02(boolean z, int i) {
        if (this.A07 && this.A06 == z) {
            if (this.A05 > 0) {
                long jNow = this.A0A.now() - this.A05;
                this.A03 += jNow;
                if (jNow > 200) {
                    this.A02++;
                }
                if (z) {
                    this.A04 = jNow;
                }
                this.A01++;
                A00(i);
            }
            this.A07 = false;
            this.A05 = 0L;
            this.A06 = false;
        }
    }
}
