package p000X;

import androidx.media3.common.Timeline;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Pbz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52125Pbz extends Pbx {
    public static final C6LV A0A;
    public int A00;
    public C4G6 A01;
    public C53281QAi A02;
    public C52136Pck A03;
    public ArrayList A04;
    public List A05;
    public Map A06;
    public Timeline[] A07;
    public InterfaceC55962RtK[] A08;
    public long[][] A09;

    static {
        C6LX c6lx = new C6LX();
        c6lx.A01("MergingMediaSource");
        A0A = c6lx.A00();
    }

    @Override // p000X.Pbx, p000X.RHS
    public void A03() {
        super.A03();
        int i = 0;
        while (true) {
            InterfaceC55962RtK[] interfaceC55962RtKArr = this.A08;
            if (i >= interfaceC55962RtKArr.length) {
                return;
            }
            A05(interfaceC55962RtKArr[i], Integer.valueOf(i));
            i++;
        }
    }

    @Override // p000X.Pbx, p000X.RHS
    public void A04() {
        super.A04();
        Arrays.fill(this.A07, (Object) null);
        this.A00 = -1;
        this.A03 = null;
        ArrayList arrayList = this.A04;
        arrayList.clear();
        Collections.addAll(arrayList, this.A08);
    }

    @Override // p000X.InterfaceC55962RtK
    public InterfaceC56198Rxz ALN(C52830Pu9 c52830Pu9, C52620PqR c52620PqR, long j) {
        C52830Pu9 c52830Pu92;
        InterfaceC55962RtK[] interfaceC55962RtKArr = this.A08;
        int length = interfaceC55962RtKArr.length;
        InterfaceC56198Rxz[] interfaceC56198RxzArr = new InterfaceC56198Rxz[length];
        Timeline[] timelineArr = this.A07;
        int iA06 = timelineArr[0].A06(c52830Pu9.A04);
        for (int i = 0; i < length; i++) {
            Object objA0C = timelineArr[i].A0C(iA06);
            if (c52830Pu9.A04.equals(objA0C)) {
                c52830Pu92 = c52830Pu9;
            } else {
                int i2 = c52830Pu9.A00;
                int i3 = c52830Pu9.A01;
                long j2 = c52830Pu9.A03;
                int i4 = c52830Pu9.A02;
                c52830Pu92 = new C52830Pu9();
                c52830Pu92.A04 = objA0C;
                c52830Pu92.A00 = i2;
                c52830Pu92.A01 = i3;
                c52830Pu92.A03 = j2;
                c52830Pu92.A02 = i4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            interfaceC56198RxzArr[i] = interfaceC55962RtKArr[i].ALN(c52830Pu92, c52620PqR, j - this.A09[iA06][i]);
            List list = (List) this.A05.get(i);
            InterfaceC56198Rxz interfaceC56198Rxz = interfaceC56198RxzArr[i];
            C52499PoR c52499PoR = new C52499PoR();
            c52499PoR.A01 = c52830Pu92;
            c52499PoR.A00 = interfaceC56198Rxz;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(c52499PoR);
        }
        C53281QAi c53281QAi = this.A02;
        long[] jArr = this.A09[iA06];
        RHO rho = new RHO();
        rho.A00 = c53281QAi;
        rho.A06 = interfaceC56198RxzArr;
        rho.A03 = AnonymousClass001.A0t();
        rho.A04 = AnonymousClass001.A0w();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        RHW rhw = new RHW();
        ImmutableList.Builder builder = ImmutableList.builder();
        int iA0C = 0;
        AbstractC116205dI.A05(AnonymousClass001.A1P(immutableListM410of.size(), immutableListM410of2.size()));
        while (iA0C < immutableListM410of.size()) {
            InterfaceC55839Rqm interfaceC55839Rqm = (InterfaceC55839Rqm) immutableListM410of.get(iA0C);
            Collection collection = (Collection) immutableListM410of2.get(iA0C);
            RHX rhx = new RHX();
            rhx.A01 = interfaceC55839Rqm;
            rhx.A00 = ImmutableList.copyOf(collection);
            iA0C = AbstractC50863Ofy.A0C(builder, rhx, iA0C);
        }
        rhw.A00 = builder.build();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rho.A02 = rhw;
        rho.A05 = new IdentityHashMap();
        int length2 = interfaceC56198RxzArr.length;
        boolean[] zArr = new boolean[length2];
        rho.A07 = zArr;
        for (int i5 = 0; i5 < length2; i5++) {
            long j3 = jArr[i5];
            if (j3 != 0) {
                zArr[i5] = true;
                InterfaceC56198Rxz[] interfaceC56198RxzArr2 = rho.A06;
                InterfaceC56198Rxz interfaceC56198Rxz2 = interfaceC56198RxzArr[i5];
                RHM rhm = new RHM();
                rhm.A02 = interfaceC56198Rxz2;
                rhm.A00 = j3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC56198RxzArr2[i5] = rhm;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rho;
    }

    @Override // p000X.Pbx, p000X.InterfaceC55962RtK
    public void Bjk() throws C52136Pck {
        C52136Pck c52136Pck = this.A03;
        if (c52136Pck != null) {
            throw c52136Pck;
        }
        super.Bjk();
    }

    @Override // p000X.InterfaceC55962RtK
    public void Cn0(InterfaceC56198Rxz interfaceC56198Rxz) {
        RHO rho = (RHO) interfaceC56198Rxz;
        int i = 0;
        while (true) {
            InterfaceC55962RtK[] interfaceC55962RtKArr = this.A08;
            if (i >= interfaceC55962RtKArr.length) {
                return;
            }
            List list = (List) this.A05.get(i);
            boolean z = rho.A07[i];
            InterfaceC56198Rxz interfaceC56198Rxz2 = rho.A06[i];
            if (z) {
                interfaceC56198Rxz2 = ((RHM) interfaceC56198Rxz2).A02;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((C52499PoR) list.get(i2)).A00.equals(interfaceC56198Rxz2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            InterfaceC55962RtK interfaceC55962RtK = interfaceC55962RtKArr[i];
            boolean z2 = rho.A07[i];
            InterfaceC56198Rxz interfaceC56198Rxz3 = rho.A06[i];
            if (z2) {
                interfaceC56198Rxz3 = ((RHM) interfaceC56198Rxz3).A02;
            }
            interfaceC55962RtK.Cn0(interfaceC56198Rxz3);
            i++;
        }
    }
}
