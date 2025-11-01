package p000X;

import android.app.Application;
import android.os.RemoteException;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.42C */
/* loaded from: classes3.dex */
public final class C42C {
    public static volatile C42C A01;
    public final C0JF A00;

    public C42C(C0JF c0jf) {
        this.A00 = c0jf;
    }

    public static synchronized C0JF A00() {
        if (A01 == null) {
            final Application applicationA00 = C14280dL.A00();
            C0SJ c0sj = new C0SJ(0);
            c0sj.put(C09040If.class, AbstractC09050Ig.A00);
            c0sj.put(C0Ij.class, AbstractC09080Ik.A00);
            c0sj.put(C0Io.class, new C0Ip());
            c0sj.put(C0Iq.class, new C0Ir());
            c0sj.put(C0Is.class, new C0It(applicationA00));
            c0sj.put(C09100Iv.class, new C0Iw());
            c0sj.put(C0Ix.class, new C0Iy());
            c0sj.put(C0Iz.class, new C0Kd(applicationA00) { // from class: X.0J0
                public final C0J1 A01;
                public boolean A00 = true;
                public final long[] A02 = new long[8];
                public final long[] A03 = new long[8];

                public static void A00(C0Iz c0Iz, long[] jArr, int i) {
                    c0Iz.mobileBytesTx += jArr[i | 3];
                    c0Iz.mobileBytesRx += jArr[i | 2];
                    c0Iz.wifiBytesTx += jArr[i | 1];
                    c0Iz.wifiBytesRx += jArr[i];
                }

                @Override // p000X.C0Kd
                public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
                    return new C0Iz();
                }

                @Override // p000X.C0Kd
                public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
                    boolean z;
                    C0Iz c0Iz = (C0Iz) abstractC14600ds;
                    synchronized (this) {
                        if (this.A00) {
                            C0J1 c0j1 = this.A01;
                            long[] jArr = this.A02;
                            try {
                                Arrays.fill(jArr, 0L);
                                C0J1.A00(c0j1, jArr, 0, 2);
                                C0J1.A00(c0j1, jArr, 1, 0);
                                long[] jArr2 = this.A03;
                                int i = 0;
                                while (true) {
                                    int length = jArr.length;
                                    if (i >= length) {
                                        System.arraycopy(jArr, 0, jArr2, 0, length);
                                        z = true;
                                        break;
                                    }
                                    if (jArr[i] < jArr2[i]) {
                                        AbstractC09940Nm.A00("NetworkMetricsCollector", AbstractC10760Rg.A0x("Network Bytes decreased from ", Arrays.toString(jArr2), " to ", Arrays.toString(jArr)), null);
                                        z = false;
                                        break;
                                    }
                                    i++;
                                }
                                this.A00 = z;
                                if (z) {
                                    c0Iz.mobileBytesTx = 0L;
                                    c0Iz.mobileBytesRx = 0L;
                                    c0Iz.wifiBytesTx = 0L;
                                    c0Iz.wifiBytesRx = 0L;
                                    A00(c0Iz, jArr, 0);
                                    A00(c0Iz, jArr, 4);
                                    return true;
                                }
                            } catch (RemoteException | IllegalArgumentException | NullPointerException e) {
                                AbstractC09940Nm.A00("NetworkStatsManagerBytesCollector", "Unable to get bytes transferred", e);
                            }
                        }
                        return false;
                    }
                }

                {
                    this.A01 = new C0J1(applicationA00);
                }
            });
            c0sj.put(C0J2.class, new C0J3());
            c0sj.put(C0J4.class, C0HQ.A00);
            c0sj.put(C0J5.class, C0J6.A00);
            c0sj.put(C0J8.class, C0J9.A00());
            c0sj.put(C0CE.class, C0CC.A00);
            c0sj.put(C0JA.class, new C0JB());
            c0sj.put(C0JC.class, C0JD.A01);
            c0sj.put(C0DQ.class, C0JE.A02);
            A01 = new C42C(new C0JF(c0sj));
        }
        return A01.A00;
    }

    public static synchronized void A01() {
        C0JE c0je = C0JE.A02;
        C0DO c0do = C0DO.A02;
        C24750yX.A0G(c0do, 1);
        C14630dv c14630dv = new C14630dv();
        c14630dv.A00 = c0do;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0je.A01 = c14630dv;
        C0JE c0je2 = (C0JE) ((C0Kd) A00().A00.get(C0DQ.class));
        if (c0je2 != null) {
            synchronized (c0je2) {
                c0je2.A00 = true;
            }
        }
    }
}
