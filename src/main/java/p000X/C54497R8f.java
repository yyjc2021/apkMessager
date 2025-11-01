package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.quicklog.healthcounters.data.MarkerHealthCounter;
import com.facebook.quicklog.healthcounters.data.MarkerHealthCounterReport;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.R8f */
/* loaded from: classes10.dex */
public final class C54497R8f implements InterfaceC89454Ff {
    public static final C54497R8f A03;
    public InterfaceC55700Rn1 A00 = null;
    public MarkerHealthCounterReport A01 = new MarkerHealthCounterReport(C17700kr.A00, 0);
    public C53538QNd A02;

    static {
        C54497R8f c54497R8f = new C54497R8f();
        c54497R8f.A00 = null;
        c54497R8f.A01 = new MarkerHealthCounterReport(C17700kr.A00, 0L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c54497R8f;
    }

    public C54497R8f() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC89454Ff
    public MarkerHealthCounterReport ArM() {
        C53538QNd c53538QNd = this.A02;
        if (c53538QNd == null) {
            return this.A01;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AtomicLongArray atomicLongArray = c53538QNd.A02;
        int i = c53538QNd.A00;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 6;
            long j = atomicLongArray.get(i3);
            if (j != 0 && atomicLongArray.compareAndSet(i3, j, 0L)) {
                int i4 = (int) (j & KeyPairVersion.UINT32MAX);
                arrayListA0t.add(new MarkerHealthCounter(i4, C53538QNd.A00(c53538QNd, i4, i3, 0), C53538QNd.A00(c53538QNd, i4, i3, 1), C53538QNd.A00(c53538QNd, i4, i3, 2), C53538QNd.A00(c53538QNd, i4, i3, 3), C53538QNd.A00(c53538QNd, i4, i3, 4)));
            }
        }
        return new MarkerHealthCounterReport(arrayListA0t, c53538QNd.A01.getAndSet(0L));
    }

    @Override // p000X.InterfaceC89454Ff
    public void BT0(int i) {
        C53538QNd c53538QNd = this.A02;
        if (c53538QNd != null) {
            c53538QNd.A01(3, i);
        }
        InterfaceC55700Rn1 interfaceC55700Rn1 = this.A00;
        if (interfaceC55700Rn1 != null) {
            interfaceC55700Rn1.DJi();
        }
    }

    @Override // p000X.InterfaceC89454Ff
    public void BT1(int i) {
        C53538QNd c53538QNd = this.A02;
        if (c53538QNd != null) {
            c53538QNd.A01(2, i);
        }
        InterfaceC55700Rn1 interfaceC55700Rn1 = this.A00;
        if (interfaceC55700Rn1 != null) {
            interfaceC55700Rn1.DJi();
        }
    }

    @Override // p000X.InterfaceC89454Ff
    public void BT2(int i) {
        C53538QNd c53538QNd = this.A02;
        if (c53538QNd != null) {
            c53538QNd.A01(4, i);
        }
        InterfaceC55700Rn1 interfaceC55700Rn1 = this.A00;
        if (interfaceC55700Rn1 != null) {
            interfaceC55700Rn1.DJi();
        }
    }

    @Override // p000X.InterfaceC89454Ff
    public void BT4(int i) {
        C53538QNd c53538QNd = this.A02;
        if (c53538QNd != null) {
            c53538QNd.A01(1, i);
        }
        InterfaceC55700Rn1 interfaceC55700Rn1 = this.A00;
        if (interfaceC55700Rn1 != null) {
            interfaceC55700Rn1.DJi();
        }
    }

    @Override // p000X.InterfaceC89454Ff
    public void BT5(int i) {
        C53538QNd c53538QNd = this.A02;
        if (c53538QNd != null) {
            c53538QNd.A01(0, i);
        }
        InterfaceC55700Rn1 interfaceC55700Rn1 = this.A00;
        if (interfaceC55700Rn1 != null) {
            interfaceC55700Rn1.DJi();
        }
    }

    @Override // p000X.InterfaceC89454Ff
    public void BTC(int i) {
        C53538QNd c53538QNd = new C53538QNd();
        c53538QNd.A00 = i;
        c53538QNd.A02 = new AtomicLongArray(i * 6);
        c53538QNd.A01 = new AtomicLong(0L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c53538QNd;
    }

    @Override // p000X.InterfaceC89454Ff
    public void D5x(InterfaceC55700Rn1 interfaceC55700Rn1) {
        this.A00 = interfaceC55700Rn1;
    }
}
