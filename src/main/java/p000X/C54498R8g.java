package p000X;

import com.facebook.quicklog.healthcounters.data.MarkerHealthCounterReport;
import com.facebook.quicklog.healthcounters.nativebridge.HealthCountersCollection;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.R8g */
/* loaded from: classes10.dex */
public final class C54498R8g implements InterfaceC89454Ff {
    public static final C54498R8g A03 = new C54498R8g();
    public InterfaceC55700Rn1 A00;
    public HealthCountersCollection A01;
    public final AtomicLong A02 = new AtomicLong(0);

    @Override // p000X.InterfaceC89454Ff
    public MarkerHealthCounterReport ArM() {
        HealthCountersCollection healthCountersCollection = this.A01;
        MarkerHealthCounterReport andClearCounters = healthCountersCollection != null ? healthCountersCollection.getAndClearCounters() : null;
        if (andClearCounters == null) {
            return new MarkerHealthCounterReport(C17700kr.A00, this.A02.getAndSet(0L));
        }
        AtomicLong atomicLong = this.A02;
        if (atomicLong.get() <= 0) {
            return andClearCounters;
        }
        long andSet = andClearCounters.lossCount + atomicLong.getAndSet(0L);
        List list = andClearCounters.counters;
        C24750yX.A0G(list, 0);
        return new MarkerHealthCounterReport(list, andSet);
    }

    @Override // p000X.InterfaceC89454Ff
    public void BT0(int i) {
        HealthCountersCollection healthCountersCollection = this.A01;
        AtomicLong atomicLong = this.A02;
        if (healthCountersCollection == null) {
            atomicLong.getAndIncrement();
        } else {
            healthCountersCollection.bump(3, i, 1);
        }
        InterfaceC55700Rn1 interfaceC55700Rn1 = this.A00;
        if (interfaceC55700Rn1 != null) {
            interfaceC55700Rn1.DJi();
        }
    }

    @Override // p000X.InterfaceC89454Ff
    public void BT1(int i) {
        HealthCountersCollection healthCountersCollection = this.A01;
        AtomicLong atomicLong = this.A02;
        if (healthCountersCollection == null) {
            atomicLong.getAndIncrement();
        } else {
            healthCountersCollection.bump(2, i, 1);
        }
        InterfaceC55700Rn1 interfaceC55700Rn1 = this.A00;
        if (interfaceC55700Rn1 != null) {
            interfaceC55700Rn1.DJi();
        }
    }

    @Override // p000X.InterfaceC89454Ff
    public void BT2(int i) {
        HealthCountersCollection healthCountersCollection = this.A01;
        AtomicLong atomicLong = this.A02;
        if (healthCountersCollection == null) {
            atomicLong.getAndIncrement();
        } else {
            healthCountersCollection.bump(4, i, 1);
        }
        InterfaceC55700Rn1 interfaceC55700Rn1 = this.A00;
        if (interfaceC55700Rn1 != null) {
            interfaceC55700Rn1.DJi();
        }
    }

    @Override // p000X.InterfaceC89454Ff
    public void BT4(int i) {
        HealthCountersCollection healthCountersCollection = this.A01;
        AtomicLong atomicLong = this.A02;
        if (healthCountersCollection == null) {
            atomicLong.getAndIncrement();
        } else {
            healthCountersCollection.bump(1, i, 1);
        }
        InterfaceC55700Rn1 interfaceC55700Rn1 = this.A00;
        if (interfaceC55700Rn1 != null) {
            interfaceC55700Rn1.DJi();
        }
    }

    @Override // p000X.InterfaceC89454Ff
    public void BT5(int i) {
        HealthCountersCollection healthCountersCollection = this.A01;
        AtomicLong atomicLong = this.A02;
        if (healthCountersCollection == null) {
            atomicLong.getAndIncrement();
        } else {
            healthCountersCollection.bump(0, i, 1);
        }
        InterfaceC55700Rn1 interfaceC55700Rn1 = this.A00;
        if (interfaceC55700Rn1 != null) {
            interfaceC55700Rn1.DJi();
        }
    }

    @Override // p000X.InterfaceC89454Ff
    public void BTC(int i) {
        this.A01 = new HealthCountersCollection(i);
    }

    @Override // p000X.InterfaceC89454Ff
    public void D5x(InterfaceC55700Rn1 interfaceC55700Rn1) {
        this.A00 = interfaceC55700Rn1;
    }
}
