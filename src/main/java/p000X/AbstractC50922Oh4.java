package p000X;

import android.os.SystemClock;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oh4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50922Oh4 implements InterfaceC165187nV {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A07;
    public long A08;
    public long A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public long A0E;
    public long A0F;
    public boolean A0G;
    public boolean A0H;
    public final InterfaceC111315Jt A0I;
    public final InterfaceC56114RwE A0J;
    public long A05 = -1;
    public long A06 = -1;
    public long A04 = -1;

    public AbstractC50922Oh4(InterfaceC111315Jt interfaceC111315Jt, InterfaceC56114RwE interfaceC56114RwE, boolean z) {
        this.A0I = interfaceC111315Jt;
        this.A0J = interfaceC56114RwE;
        this.A0G = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(boolean z) {
        boolean z2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.A03;
        if (j <= 0) {
            j = this.A08;
        }
        long j2 = this.A09;
        if (j2 >= j && jElapsedRealtime >= j2) {
            if (this.A0G && this.A0B && this.A00 != 0) {
                z2 = true;
                if (this.A07 == 0) {
                }
                long j3 = this.A08;
                int i = (int) (j - j3);
                int i2 = (int) (j2 - j3);
                if (z2) {
                }
                int i3 = (int) (jElapsedRealtime - j2);
                if (!z2) {
                }
                long j4 = this.A0E;
                long j5 = this.A0F;
                boolean z3 = this.A0C;
                if (z) {
                }
            } else {
                z2 = false;
                long j32 = this.A08;
                int i4 = (int) (j - j32);
                int i22 = (int) (j2 - j32);
                if (z2) {
                    jElapsedRealtime = this.A07;
                }
                int i32 = (int) (jElapsedRealtime - j2);
                int i5 = !z2 ? this.A00 : this.A01;
                long j42 = this.A0E;
                long j52 = this.A0F;
                boolean z32 = this.A0C;
                if (z) {
                    boolean z4 = this.A01 <= 0;
                    A01(new C116345dW(i4, i22, i32, i5, j32, j42, j52, this.A02, this.A05, this.A06, this.A04, z32, z4, this.A0H));
                }
            }
        }
        this.A08 = 0L;
        this.A09 = 0L;
        this.A01 = 0;
        this.A0C = false;
        this.A03 = -1L;
        this.A00 = 0;
        this.A0B = false;
        this.A07 = 0L;
    }

    public void A01(C116345dW c116345dW) {
        C51729OzW c51729OzW = (C51729OzW) this;
        if (c116345dW.A08 > 0 || c116345dW.A09 > 0 || c116345dW.A07 > 0) {
            C139566g6 c139566g6 = c51729OzW.A04;
            QIS qis = c139566g6.A05;
            PdY pdY = C139566g6.A0B;
            C24750yX.A0G(pdY, 1);
            Map map = qis.A01;
            long jCurrentTimeMillis = System.currentTimeMillis();
            C7Pk c7Pk = new C7Pk();
            c7Pk.A01 = c116345dW;
            c7Pk.A00 = jCurrentTimeMillis;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(pdY, c7Pk);
            QIS qis2 = c139566g6.A04;
            if (qis2 != null) {
                Map map2 = qis2.A01;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C7Pk c7Pk2 = new C7Pk();
                c7Pk2.A01 = c116345dW;
                c7Pk2.A00 = jCurrentTimeMillis2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map2.put(pdY, c7Pk2);
            }
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void BsL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, int i, boolean z) {
        int i2;
        int i3 = this.A01 + i;
        this.A01 = i3;
        if (this.A07 > 0 || !this.A0H || (i2 = this.A00) <= 0 || i3 < i2) {
            return;
        }
        this.A07 = SystemClock.elapsedRealtime();
        this.A0B = true;
    }

    @Override // p000X.InterfaceC165187nV
    public void C64(EnumC139586g8 enumC139586g8, long j, long j2, long j3) {
    }

    @Override // p000X.InterfaceC165187nV
    public void C65(long j, long j2) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CPp() {
        this.A03 = SystemClock.elapsedRealtime();
        this.A0F = -1L;
        this.A0E = -1L;
        InterfaceC164157lg bandwidthEstimate = this.A0J.getBandwidthEstimate();
        if (bandwidthEstimate != null) {
            this.A0E = bandwidthEstimate.getEstimatedThroughput(-1, this.A0A);
            this.A0F = bandwidthEstimate.getEstimatedRequestTTFBMs(-1, this.A0A);
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void CbC() {
        A00(true);
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbD(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        if (this.A08 != 0) {
            A00(false);
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void CbE(IOException iOException) {
        if (this.A08 != 0) {
            A00(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008c A[Catch: NumberFormatException -> 0x0103, TryCatch #1 {NumberFormatException -> 0x0103, blocks: (B:18:0x0047, B:20:0x004c, B:21:0x0057, B:23:0x0064, B:24:0x0068, B:26:0x006e, B:28:0x0074, B:29:0x0078, B:32:0x008c, B:34:0x009a, B:35:0x009e, B:37:0x00a4, B:39:0x00aa, B:40:0x00ae, B:42:0x00b6, B:44:0x00ba, B:45:0x00bf, B:47:0x00c5, B:53:0x00d8, B:54:0x00dd, B:56:0x00e3, B:60:0x00ef, B:61:0x00f4, B:63:0x00fa, B:64:0x0100, B:49:0x00cf, B:30:0x0087), top: B:78:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6 A[Catch: NumberFormatException -> 0x0103, TryCatch #1 {NumberFormatException -> 0x0103, blocks: (B:18:0x0047, B:20:0x004c, B:21:0x0057, B:23:0x0064, B:24:0x0068, B:26:0x006e, B:28:0x0074, B:29:0x0078, B:32:0x008c, B:34:0x009a, B:35:0x009e, B:37:0x00a4, B:39:0x00aa, B:40:0x00ae, B:42:0x00b6, B:44:0x00ba, B:45:0x00bf, B:47:0x00c5, B:53:0x00d8, B:54:0x00dd, B:56:0x00e3, B:60:0x00ef, B:61:0x00f4, B:63:0x00fa, B:64:0x0100, B:49:0x00cf, B:30:0x0087), top: B:78:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0111 A[EDGE_INSN: B:86:0x0111->B:67:0x0111 BREAK  A[LOOP:1: B:31:0x008a->B:64:0x0100], SYNTHETIC] */
    @Override // p000X.InterfaceC162857jV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CbH(String str, Object obj) {
        List listA0t;
        List listA0t2;
        String[] strArrA1b;
        C24750yX.A0G(str, 0);
        if (this.A0D && AbstractC93724aA.A00(501).equalsIgnoreCase(str) && obj != null) {
            try {
                this.A02 = Long.parseLong((String) obj);
            } catch (NumberFormatException e) {
                AbstractC19000nL.A05("DefaultFbTransferListener", e, AnonymousClass001.A0Z(obj, "Failed to parse CDN response time: ", AnonymousClass001.A0k()));
            }
        }
        boolean z = this instanceof C51729OzW;
        if ((z ? ((C51729OzW) this).A00 : "x-bwe-mean").equalsIgnoreCase(str) && obj != null) {
            try {
                String str2 = (String) obj;
                if (z) {
                    C24750yX.A0G(str2, 1);
                    ((C51729OzW) this).A04.A09 = str2;
                }
                List listA0x = AbstractC93744aC.A0x(str2, ";", 0);
                if (listA0x.isEmpty()) {
                    listA0t = C17700kr.A00;
                    String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                    this.A05 = 0L;
                    this.A06 = 0L;
                    this.A04 = 0L;
                    while (i < r8) {
                    }
                } else {
                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                    while (listIteratorA0z.hasPrevious()) {
                        if (C18P.A09(listIteratorA0z) != 0) {
                            listA0t = C18P.A0t(listA0x, listIteratorA0z);
                            break;
                        }
                    }
                    listA0t = C17700kr.A00;
                    String[] strArrA1b22 = C18N.A1b(listA0t, 0);
                    this.A05 = 0L;
                    this.A06 = 0L;
                    this.A04 = 0L;
                    for (String str3 : strArrA1b22) {
                        List listA0x2 = AbstractC93744aC.A0x(str3, ":", 0);
                        if (!listA0x2.isEmpty()) {
                            ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(listA0x2);
                            while (listIteratorA0z2.hasPrevious()) {
                                if (C18P.A09(listIteratorA0z2) != 0) {
                                    listA0t2 = C18P.A0t(listA0x2, listIteratorA0z2);
                                    break;
                                }
                            }
                            listA0t2 = C17700kr.A00;
                            strArrA1b = C18N.A1b(listA0t2, 0);
                            if (strArrA1b.length == 2) {
                                break;
                            }
                            String str4 = strArrA1b[0];
                            if (AbstractC18140lj.A0c(str4, z ? ((C51729OzW) this).A02 : "aggressive", true)) {
                                this.A05 = C18N.A0C(strArrA1b, 1);
                            }
                            if (AbstractC18140lj.A0c(str4, z ? ((C51729OzW) this).A03 : "mean", true)) {
                                this.A06 = C18N.A0C(strArrA1b, 1);
                            }
                            if (AbstractC18140lj.A0c(str4, z ? ((C51729OzW) this).A01 : "conservative", true)) {
                                this.A04 = C18N.A0C(strArrA1b, 1);
                            }
                        } else {
                            listA0t2 = C17700kr.A00;
                            strArrA1b = C18N.A1b(listA0t2, 0);
                            if (strArrA1b.length == 2) {
                            }
                        }
                    }
                }
            } catch (NumberFormatException e2) {
                AbstractC19000nL.A05("DefaultFbTransferListener", e2, AnonymousClass001.A0Z(obj, "Failed to parse server-side bandwidth estimate: ", AnonymousClass001.A0k()));
            }
        }
        if (!AbstractC93724aA.A00(500).equalsIgnoreCase(str) || obj == null) {
            return;
        }
        try {
            this.A00 = Integer.parseInt((String) obj);
        } catch (NumberFormatException e3) {
            AbstractC19000nL.A05("DefaultFbTransferListener", e3, AnonymousClass001.A0Z(obj, "Failed to parse chunk size: ", AnonymousClass001.A0k()));
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbI(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CbJ(C6OB c6ob, EnumC139586g8 enumC139586g8) {
        String host;
        C24750yX.A0I(c6ob, enumC139586g8);
        String string = c6ob.A06.toString();
        C6OD.A00(c6ob);
        C6OD.A00(c6ob);
        C6OD.A00(c6ob);
        C6OD.A00(c6ob);
        C6OD.A00(c6ob);
        C6OD.A00(c6ob);
        C6OD.A00(c6ob);
        C6OD.A00(c6ob);
        boolean z = C6OD.A00(c6ob).A0U;
        try {
            host = new URL(string).getHost();
        } catch (MalformedURLException e) {
            AbstractC19000nL.A05("DefaultFbTransferListener", e, AbstractC10760Rg.A0Z("Failed to parse URL: ", string));
            host = null;
        }
        this.A0A = host;
        this.A0C = AbstractC93744aC.A1X(enumC139586g8, EnumC139586g8.NOT_CACHED);
        this.A08 = SystemClock.elapsedRealtime();
        this.A02 = 0L;
        this.A0D = z;
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        C24750yX.A0G(c6ob, 1);
        this.A0H = C6OD.A00(c6ob).A0S;
        this.A09 = SystemClock.elapsedRealtime();
    }

    @Override // p000X.InterfaceC165187nV
    public void Cxk(long j) {
    }

    @Override // p000X.InterfaceC165187nV
    public void Cyb(String str) {
    }

    @Override // p000X.InterfaceC165187nV
    public void D5W(int i) {
    }
}
