package p000X;

import androidx.media3.common.Timeline;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ota */
/* loaded from: classes10.dex */
public final class C51453Ota extends AbstractC51022Oig {
    public C52132Pcg A00;
    public long A01;
    public long A02;
    public C51452OtZ A03;
    public final long A04;
    public final long A05;
    public final C6LW A06;
    public final ArrayList A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51453Ota(InterfaceC56006RuA interfaceC56006RuA, long j, long j2) {
        super(interfaceC56006RuA);
        AbstractC116205dI.A01(interfaceC56006RuA);
        AbstractC116205dI.A05(C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1))));
        this.A05 = j;
        this.A04 = j2;
        this.A07 = AnonymousClass001.A0t();
        this.A06 = new C6LW();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Timeline timeline, C51453Ota c51453Ota) throws C52132Pcg {
        long j;
        ArrayList arrayList;
        C52132Pcg c52132Pcg;
        C6LW c6lw = c51453Ota.A06;
        timeline.A0F(c6lw, 0, 0L);
        long j2 = c6lw.A05;
        if (c51453Ota.A03 != null) {
            arrayList = c51453Ota.A07;
            if (arrayList.isEmpty()) {
                j = c51453Ota.A05;
                long j3 = c51453Ota.A04;
                long j4 = j2 + j;
                c51453Ota.A02 = j4;
                j = j3 != Long.MIN_VALUE ? j2 + j3 : Long.MIN_VALUE;
                c51453Ota.A01 = j;
                arrayList = c51453Ota.A07;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    C133666Pr c133666Pr = (C133666Pr) arrayList.get(i);
                    c133666Pr.A01 = j4;
                    c133666Pr.A00 = j;
                }
                j = j3;
            } else {
                j = c51453Ota.A02 - j2;
                if (c51453Ota.A04 != Long.MIN_VALUE) {
                    j = c51453Ota.A01 - j2;
                }
            }
        }
        try {
            C51452OtZ c51452OtZ = new C51452OtZ(timeline);
            int iA01 = timeline.A01();
            boolean z = false;
            int i2 = 1;
            if (iA01 == 1) {
                C6LW c6lwA0F = timeline.A0F(new C6LW(), 0, 0L);
                long jMax = Math.max(0L, j);
                if (c6lwA0F.A0E || jMax == 0 || c6lwA0F.A0F) {
                    long jMax2 = j == Long.MIN_VALUE ? c6lwA0F.A03 : Math.max(0L, j);
                    long j5 = c6lwA0F.A03;
                    if (j5 != -9223372036854775807L) {
                        if (jMax2 > j5) {
                            jMax2 = j5;
                        }
                        if (jMax > jMax2) {
                            i2 = 2;
                            c52132Pcg = new C52132Pcg(AbstractC10760Rg.A0Z("Illegal clipping: ", "start exceeds end"));
                        }
                    }
                    c51452OtZ.A02 = jMax;
                    c51452OtZ.A01 = jMax2;
                    c51452OtZ.A00 = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
                    if (c6lwA0F.A0D && (jMax2 == -9223372036854775807L || (j5 != -9223372036854775807L && jMax2 == j5))) {
                        z = true;
                    }
                    c51452OtZ.A03 = z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c51453Ota.A03 = c51452OtZ;
                    c51453Ota.A0A(c51452OtZ);
                    return;
                }
                c52132Pcg = new C52132Pcg(AbstractC10760Rg.A0Z("Illegal clipping: ", "not seekable to start"));
                c52132Pcg.reason = i2;
            } else {
                c52132Pcg = new C52132Pcg(AbstractC10760Rg.A0Z("Illegal clipping: ", "invalid period count"));
                c52132Pcg.reason = 0;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw c52132Pcg;
        } catch (C52132Pcg e) {
            c51453Ota.A00 = e;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((C133666Pr) arrayList.get(i3)).A02 = e;
            }
        }
    }

    @Override // p000X.AbstractC51021Oif, p000X.AbstractC51019Oid
    public void A0B() {
        super.A0B();
        this.A00 = null;
        this.A03 = null;
    }

    @Override // p000X.InterfaceC56006RuA
    public InterfaceC165217nY ALM(C132726Lz c132726Lz, InterfaceC163387kN interfaceC163387kN, long j) {
        C133666Pr c133666Pr = new C133666Pr(((AbstractC51022Oig) this).A00.ALM(c132726Lz, interfaceC163387kN, j), this.A02, this.A01);
        this.A07.add(c133666Pr);
        return c133666Pr;
    }

    @Override // p000X.AbstractC51021Oif, p000X.InterfaceC56006RuA
    public void Bjk() throws C52132Pcg {
        C52132Pcg c52132Pcg = this.A00;
        if (c52132Pcg != null) {
            throw c52132Pcg;
        }
        super.Bjk();
    }

    @Override // p000X.InterfaceC56006RuA
    public void Cmz(InterfaceC165217nY interfaceC165217nY) throws C52132Pcg {
        ArrayList arrayList = this.A07;
        AbstractC116205dI.A06(arrayList.remove(interfaceC165217nY));
        ((AbstractC51022Oig) this).A00.Cmz(((C133666Pr) interfaceC165217nY).A06);
        if (arrayList.isEmpty()) {
            C51452OtZ c51452OtZ = this.A03;
            AbstractC116205dI.A01(c51452OtZ);
            A00(((C7AS) c51452OtZ).A00, this);
        }
    }
}
