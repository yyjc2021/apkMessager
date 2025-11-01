package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* loaded from: classes10.dex */
public final class RHO implements InterfaceC56198Rxz, InterfaceC56197Rxy {
    public C53281QAi A00;
    public InterfaceC56197Rxy A01;
    public InterfaceC55839Rqm A02;
    public ArrayList A03;
    public HashMap A04;
    public IdentityHashMap A05;
    public InterfaceC56198Rxz[] A06;
    public boolean[] A07;
    public C53748QaF A08;

    @Override // p000X.InterfaceC56198Rxz, p000X.InterfaceC55839Rqm
    public boolean AID(C52822Pu1 c52822Pu1) {
        ArrayList arrayList = this.A03;
        if (arrayList.isEmpty()) {
            return this.A02.AID(c52822Pu1);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC56198Rxz) arrayList.get(i)).AID(c52822Pu1);
        }
        return false;
    }

    @Override // p000X.InterfaceC56198Rxz, p000X.InterfaceC55839Rqm
    public long B20() {
        return this.A02.B20();
    }

    @Override // p000X.InterfaceC56198Rxz
    public C53748QaF BKg() {
        C53748QaF c53748QaF = this.A08;
        AbstractC116205dI.A01(c53748QaF);
        return c53748QaF;
    }

    @Override // p000X.InterfaceC56198Rxz
    public void Bjj() {
        for (InterfaceC56198Rxz interfaceC56198Rxz : this.A06) {
            interfaceC56198Rxz.Bjj();
        }
    }

    @Override // p000X.InterfaceC55768Rp3
    public /* bridge */ /* synthetic */ void ByK() {
        InterfaceC56197Rxy interfaceC56197Rxy = this.A01;
        AbstractC116205dI.A01(interfaceC56197Rxy);
        interfaceC56197Rxy.ByK();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC56197Rxy
    public void CM3(InterfaceC56198Rxz interfaceC56198Rxz) {
        ArrayList arrayList = this.A03;
        arrayList.remove(interfaceC56198Rxz);
        if (arrayList.isEmpty()) {
            InterfaceC56198Rxz[] interfaceC56198RxzArr = this.A06;
            int length = interfaceC56198RxzArr.length;
            int i = 0;
            for (InterfaceC56198Rxz interfaceC56198Rxz2 : interfaceC56198RxzArr) {
                i += interfaceC56198Rxz2.BKg().A01;
            }
            C6M3[] c6m3Arr = new C6M3[i];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                C53748QaF c53748QaFBKg = interfaceC56198RxzArr[i3].BKg();
                int i4 = c53748QaFBKg.A01;
                int i5 = 0;
                while (i5 < i4) {
                    C6M3 c6m3 = (C6M3) c53748QaFBKg.A02.get(i5);
                    int i6 = c6m3.A01;
                    C132756Mc[] c132756McArr = new C132756Mc[i6];
                    for (int i7 = 0; i7 < i6; i7++) {
                        C132756Mc c132756Mc = c6m3.A04[i7];
                        C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
                        String str = c132756Mc.A0Y;
                        if (str == null) {
                            str = "";
                        }
                        c133136NoA0N.A0W = AbstractC10760Rg.A0E(i3, ":", str);
                        c132756McArr[i7] = AbstractC50863Ofy.A0O(c133136NoA0N);
                    }
                    C6M3 c6m32 = new C6M3(AbstractC10760Rg.A0E(i3, ":", c6m3.A03), c132756McArr);
                    this.A04.put(c6m32, c6m3);
                    c6m3Arr[i2] = c6m32;
                    i5++;
                    i2++;
                }
            }
            this.A08 = new C53748QaF(c6m3Arr);
            InterfaceC56197Rxy interfaceC56197Rxy = this.A01;
            AbstractC116205dI.A01(interfaceC56197Rxy);
            interfaceC56197Rxy.CM3(this);
        }
    }

    @Override // p000X.InterfaceC56198Rxz
    public void CiU(InterfaceC56197Rxy interfaceC56197Rxy, long j) {
        this.A01 = interfaceC56197Rxy;
        ArrayList arrayList = this.A03;
        InterfaceC56198Rxz[] interfaceC56198RxzArr = this.A06;
        Collections.addAll(arrayList, interfaceC56198RxzArr);
        for (InterfaceC56198Rxz interfaceC56198Rxz : interfaceC56198RxzArr) {
            interfaceC56198Rxz.CiU(this, j);
        }
    }
}
