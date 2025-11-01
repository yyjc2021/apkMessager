package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0J9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0J9 extends C0Kd {
    public static C0J9 A03;
    public static final C14840eG A04 = new C14840eG();
    public C0DP A00;
    public boolean A01;
    public final AtomicLong A02 = new AtomicLong();

    public static final synchronized C0J9 A00() {
        C0J9 c0j9;
        synchronized (A04) {
            c0j9 = A03;
            if (c0j9 == null) {
                c0j9 = new C0J9();
                A03 = c0j9;
            }
            C24750yX.A0F(c0j9);
        }
        return c0j9;
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0J8();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C0J8 c0j8 = (C0J8) abstractC14600ds;
        synchronized (this) {
            C24750yX.A0G(c0j8, 0);
            if (!this.A01) {
                return false;
            }
            if (this.A00 == null) {
                throw AnonymousClass001.A0O();
            }
            c0j8.acraActiveRadioTimeS = (int) ((r0.A02.get() & 4294901760L) >> 16);
            C24750yX.A0F(this.A00);
            c0j8.acraTailRadioTimeS = (int) (r0.A02.get() & QplEventsProvider.ACTION_ID_MASK);
            C24750yX.A0F(this.A00);
            c0j8.acraRadioWakeupCount = r0.A01.get();
            c0j8.acraTxBytes = this.A02.get();
            return true;
        }
    }
}
