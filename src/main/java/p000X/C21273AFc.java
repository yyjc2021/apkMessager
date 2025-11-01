package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.AFc */
/* loaded from: classes5.dex */
public final class C21273AFc implements InterfaceC22202Aha {
    public final /* synthetic */ InterfaceC22013AeB A00;
    public final /* synthetic */ C8E7 A01;
    public final /* synthetic */ AtomicInteger A02;
    public final /* synthetic */ C10700Qz A03;
    public final /* synthetic */ C10700Qz A04;
    public final /* synthetic */ C10700Qz A05;
    public final /* synthetic */ C10700Qz A06;

    public C21273AFc(InterfaceC22013AeB interfaceC22013AeB, C8E7 c8e7, AtomicInteger atomicInteger, C10700Qz c10700Qz, C10700Qz c10700Qz2, C10700Qz c10700Qz3, C10700Qz c10700Qz4) {
        this.A04 = c10700Qz;
        this.A05 = c10700Qz2;
        this.A06 = c10700Qz3;
        this.A03 = c10700Qz4;
        this.A02 = atomicInteger;
        this.A01 = c8e7;
        this.A00 = interfaceC22013AeB;
    }

    @Override // p000X.InterfaceC22202Aha
    public boolean ADq(C8EM c8em, long j, long j2) {
        C24750yX.A0G(c8em, 0);
        if (c8em == C8EM.VIDEO) {
            this.A04.element = j;
            this.A05.element = j2;
            this.A06.element = (System.nanoTime() - j) / 1000000;
        }
        if (c8em != C8EM.AUDIO) {
            return true;
        }
        this.A03.element = j;
        return true;
    }

    @Override // p000X.InterfaceC22202Aha
    public void Cax(C8EM c8em) {
        C24750yX.A0G(c8em, 0);
        if (c8em == C8EM.VIDEO && this.A02.decrementAndGet() == 0) {
            C8E7 c8e7 = this.A01;
            C8EC c8ec = c8e7.A01;
            if (c8ec != null) {
                c8ec.A03();
            }
            C8E7.A00(c8e7);
        }
    }

    @Override // p000X.InterfaceC22202Aha
    public void Cay(C8EM c8em) {
        C24750yX.A0G(c8em, 0);
        if (c8em == C8EM.VIDEO) {
            C10700Qz c10700Qz = this.A04;
            InterfaceC22229Ai7 interfaceC22229Ai7 = this.A01.A03;
            interfaceC22229Ai7.A8h("first_encoded_video_norm_ts_us", String.valueOf(c10700Qz.element / 1000));
            interfaceC22229Ai7.A8h("first_encoded_video_raw_ts_us", String.valueOf(this.A05.element / 1000));
            interfaceC22229Ai7.A8h("first_encoded_video_on_data_flowing_lag_ms", String.valueOf(this.A06.element));
            return;
        }
        if (this.A02.decrementAndGet() == 0) {
            C8E7 c8e7 = this.A01;
            C8EC c8ec = c8e7.A01;
            if (c8ec != null) {
                c8ec.A03();
            }
            C8E7.A00(c8e7);
        }
    }

    @Override // p000X.InterfaceC22202Aha
    public void Caz(C9TU c9tu) {
        C8E7 c8e7 = this.A01;
        C8E6 c8e6 = c8e7.A00;
        if (c8e6 != null) {
            c8e6.A00.A06(c9tu);
        }
        C8E6 c8e62 = c8e7.A00;
        if (c8e62 != null) {
            c8e62.A00(this.A00);
            throw C0RU.createAndThrow();
        }
    }
}
