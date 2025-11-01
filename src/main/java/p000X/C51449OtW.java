package p000X;

import androidx.media3.common.Timeline;
import com.google.common.base.Supplier;
import redex.C$StoreFenceHelper;

/* renamed from: X.OtW */
/* loaded from: classes10.dex */
public final class C51449OtW extends AbstractC51019Oid {
    public long A00;
    public C132756Mc A01;
    public C6LV A02;
    public Timeline A03;
    public InterfaceC55596RlJ A04;
    public C6OB A05;
    public InterfaceC55610RlX A06;
    public Supplier A07;
    public boolean A08;
    public InterfaceC55897Rrz A09;

    @Override // p000X.AbstractC51019Oid
    public void A0B() {
    }

    @Override // p000X.AbstractC51019Oid
    public void A0C(InterfaceC55897Rrz interfaceC55897Rrz) {
        this.A09 = interfaceC55897Rrz;
        A0A(this.A03);
    }

    @Override // p000X.InterfaceC56006RuA
    public InterfaceC165217nY ALM(C132726Lz c132726Lz, InterfaceC163387kN interfaceC163387kN, long j) {
        C6OB c6ob = this.A05;
        InterfaceC55596RlJ interfaceC55596RlJ = this.A04;
        InterfaceC55897Rrz interfaceC55897Rrz = this.A09;
        C132756Mc c132756Mc = this.A01;
        long j2 = this.A00;
        InterfaceC55610RlX interfaceC55610RlX = this.A06;
        C6N1 c6n1 = new C6N1(c132726Lz, super.A04.A02, 0, 0L);
        boolean z = this.A08;
        Supplier supplier = this.A07;
        InterfaceExecutorC165587oO interfaceExecutorC165587oO = supplier != null ? (InterfaceExecutorC165587oO) supplier.get() : null;
        C54288Qzi c54288Qzi = new C54288Qzi();
        c54288Qzi.A04 = c6ob;
        c54288Qzi.A03 = interfaceC55596RlJ;
        c54288Qzi.A05 = interfaceC55897Rrz;
        c54288Qzi.A02 = c132756Mc;
        c54288Qzi.A01 = j2;
        c54288Qzi.A08 = interfaceC55610RlX;
        c54288Qzi.A06 = c6n1;
        c54288Qzi.A0C = z;
        C6M2 c6m2 = C6M2.A03;
        c54288Qzi.A07 = new C6M2(new C6M3("", c132756Mc));
        c54288Qzi.A0A = AnonymousClass001.A0t();
        c54288Qzi.A09 = interfaceExecutorC165587oO != null ? new C133166Nr(interfaceExecutorC165587oO) : new C133166Nr("SingleSampleMediaPeriod");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54288Qzi;
    }

    @Override // p000X.InterfaceC56006RuA
    public C6LV AyV() {
        return this.A02;
    }

    @Override // p000X.InterfaceC56006RuA
    public void Bjk() {
    }

    @Override // p000X.InterfaceC56006RuA
    public void Cmz(InterfaceC165217nY interfaceC165217nY) {
        ((C54288Qzi) interfaceC165217nY).A09.A02(null);
    }
}
