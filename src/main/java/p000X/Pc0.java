package p000X;

import androidx.media3.common.Timeline;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Pc0 extends Pbx {
    public long A00;
    public long A01;
    public C6LW A02;
    public C52135Pcj A03;
    public InterfaceC55962RtK A04;
    public ArrayList A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public long A09;
    public long A0A;
    public Pc1 A0B;

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Timeline timeline, Pc0 pc0) {
        long j;
        ArrayList arrayList;
        int i;
        C52135Pcj c52135Pcj;
        C6LW c6lw = pc0.A02;
        timeline.A0F(c6lw, 0, 0L);
        long j2 = c6lw.A05;
        if (pc0.A0B != null) {
            arrayList = pc0.A05;
            if (arrayList.isEmpty() || pc0.A06) {
                j = pc0.A01;
                long j3 = pc0.A00;
                if (pc0.A08) {
                    long j4 = c6lw.A02;
                    j += j4;
                    j3 += j4;
                }
                pc0.A0A = j2 + j;
                j = j3 != Long.MIN_VALUE ? j2 + j3 : Long.MIN_VALUE;
                pc0.A09 = j;
                arrayList = pc0.A05;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((RHN) arrayList.get(i2)).A00 = j;
                }
                j = j3;
            } else {
                j = pc0.A0A - j2;
                if (pc0.A00 != Long.MIN_VALUE) {
                    j = pc0.A09 - j2;
                }
            }
        }
        try {
            boolean z = pc0.A07;
            Pc1 pc1 = new Pc1();
            ((C6NF) pc1).A00 = timeline;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (j == Long.MIN_VALUE || j >= j) {
                boolean z2 = false;
                i = 1;
                if (timeline.A01() != 1) {
                    c52135Pcj = new C52135Pcj(AbstractC10760Rg.A0Z("Illegal clipping: ", "invalid period count"));
                    c52135Pcj.reason = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw c52135Pcj;
                }
                C6LW c6lwA0F = timeline.A0F(new C6LW(), 0, 0L);
                long jMax = Math.max(0L, j);
                if (z || c6lwA0F.A0E || jMax == 0 || c6lwA0F.A0F) {
                    long jMax2 = j == Long.MIN_VALUE ? c6lwA0F.A03 : Math.max(0L, j);
                    long j5 = c6lwA0F.A03;
                    if (j5 != -9223372036854775807L) {
                        if (jMax2 > j5) {
                            jMax2 = j5;
                        }
                        if (jMax > jMax2) {
                            jMax = jMax2;
                        }
                    }
                    pc1.A02 = jMax;
                    pc1.A01 = jMax2;
                    pc1.A00 = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
                    if (c6lwA0F.A0D && (jMax2 == -9223372036854775807L || (j5 != -9223372036854775807L && jMax2 == j5))) {
                        z2 = true;
                    }
                    pc1.A03 = z2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    pc0.A0B = pc1;
                    pc0.A02(pc1);
                    return;
                }
                c52135Pcj = new C52135Pcj(AbstractC10760Rg.A0Z("Illegal clipping: ", "not seekable to start"));
            } else {
                i = 2;
                boolean z3 = true;
                if (j == -9223372036854775807L || j == -9223372036854775807L) {
                    z3 = false;
                }
                AbstractC116205dI.A06(z3);
                c52135Pcj = new C52135Pcj(AbstractC10760Rg.A0Z("Illegal clipping: ", AbstractC10760Rg.A0j("start exceeds end. Start time: ", ", End time: ", j, j)));
            }
            c52135Pcj.reason = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw c52135Pcj;
        } catch (C52135Pcj e) {
            pc0.A03 = e;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((RHN) arrayList.get(i3)).A01 = e;
            }
        }
    }

    @Override // p000X.Pbx, p000X.RHS
    public final void A03() {
        super.A03();
        A05(this.A04, null);
    }

    @Override // p000X.Pbx, p000X.RHS
    public void A04() {
        super.A04();
        this.A03 = null;
        this.A0B = null;
    }

    @Override // p000X.InterfaceC55962RtK
    public InterfaceC56198Rxz ALN(C52830Pu9 c52830Pu9, C52620PqR c52620PqR, long j) {
        InterfaceC56198Rxz interfaceC56198RxzALN = this.A04.ALN(c52830Pu9, c52620PqR, j);
        long j2 = this.A09;
        RHN rhn = new RHN();
        rhn.A03 = interfaceC56198RxzALN;
        rhn.A00 = j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05.add(rhn);
        return rhn;
    }

    @Override // p000X.Pbx, p000X.InterfaceC55962RtK
    public void Bjk() throws C52135Pcj {
        C52135Pcj c52135Pcj = this.A03;
        if (c52135Pcj != null) {
            throw c52135Pcj;
        }
        super.Bjk();
    }

    @Override // p000X.InterfaceC55962RtK
    public void Cn0(InterfaceC56198Rxz interfaceC56198Rxz) {
        ArrayList arrayList = this.A05;
        AbstractC116205dI.A06(arrayList.remove(interfaceC56198Rxz));
        this.A04.Cn0(((RHN) interfaceC56198Rxz).A03);
        if (!arrayList.isEmpty() || this.A06) {
            return;
        }
        Pc1 pc1 = this.A0B;
        AbstractC116205dI.A01(pc1);
        A00(((C6NF) pc1).A00, this);
    }
}
