package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0JE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0JE extends C0Kd {
    public static final C0JE A02 = new C0JE();
    public boolean A00;
    public volatile C14630dv A01;

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0DQ();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C0DQ c0dq;
        C0DQ c0dq2 = (C0DQ) abstractC14600ds;
        synchronized (this) {
            C24750yX.A0G(c0dq2, 0);
            if (!this.A00 || this.A01 == null) {
                return false;
            }
            C14630dv c14630dv = this.A01;
            C24750yX.A0F(c14630dv);
            C0DO c0do = c14630dv.A00;
            synchronized (c0do) {
                c0dq = new C0DQ();
                if (c0do.A00 != 0) {
                    long jNow = C0DO.A04.now();
                    c0do.A01.connectedDuration += jNow - c0do.A00;
                    c0do.A00 = jNow;
                }
                C0DQ c0dq3 = c0do.A01;
                AtomicLong atomicLong = C0DO.A03.A02;
                c0dq3.chatdActiveRadioTimeS = (int) ((atomicLong.get() & 4294901760L) >> 16);
                c0dq3.chatdTailRadioTimeS = (int) (atomicLong.get() & QplEventsProvider.ACTION_ID_MASK);
                c0dq3.chatdRadioWakeupCount = r4.A01.get();
                c0dq.A0A(c0dq3);
            }
            c0dq2.A0A(c0dq);
            return true;
        }
    }
}
