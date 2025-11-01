package p000X;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.util.Util;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RIF implements InterfaceC56085Rva, InterfaceC56198Rxz, InterfaceC55924RsX {
    public static final C132756Mc A0d;
    public static final Map A0e;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public Uri A06;
    public Handler A07;
    public C132756Mc A08;
    public C6JR A09;
    public InterfaceC56105Rw5 A0A;
    public QRm A0B;
    public InterfaceC56091Rvg A0C;
    public C52562PpV A0D;
    public InterfaceC56197Rxy A0E;
    public C53858QhV A0F;
    public C52411Pms A0G;
    public C52124Pby A0H;
    public C52620PqR A0I;
    public Rl1 A0J;
    public QZW A0K;
    public InterfaceC55891Rrs A0L;
    public C54204QyI A0M;
    public Runnable A0N;
    public Runnable A0O;
    public String A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public C52818Ptw[] A0X;
    public C54676RIa[] A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("Icy-MetaData", ConstantsKt.CAMERA_ID_BACK);
        A0e = Collections.unmodifiableMap(mapA0w);
        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
        c133136NoA0M.A0W = "icy";
        A0d = AbstractC50863Ofy.A0P(c133136NoA0M, "application/x-icy");
    }

    public static InterfaceC56102Rvs A00(C52818Ptw c52818Ptw, RIF rif) {
        C54676RIa[] c54676RIaArr = rif.A0Y;
        int length = c54676RIaArr.length;
        for (int i = 0; i < length; i++) {
            if (c52818Ptw.equals(rif.A0X[i])) {
                return c54676RIaArr[i];
            }
        }
        if (rif.A0c) {
            AbstractC116545dq.A04("ProgressiveMediaPeriod", AbstractC10760Rg.A0i("Extractor added new track (id=", ") after finishing tracks.", c52818Ptw.A00));
            return new RIY();
        }
        C52620PqR c52620PqR = rif.A0I;
        InterfaceC56091Rvg interfaceC56091Rvg = rif.A0C;
        QRm qRm = rif.A0B;
        AbstractC116205dI.A01(interfaceC56091Rvg);
        AbstractC116205dI.A01(qRm);
        C54676RIa c54676RIa = new C54676RIa(qRm, interfaceC56091Rvg, c52620PqR);
        c54676RIa.A0A = rif;
        int i2 = length + 1;
        Object[] objArrCopyOf = Arrays.copyOf(rif.A0X, i2);
        objArrCopyOf[length] = c52818Ptw;
        rif.A0X = (C52818Ptw[]) objArrCopyOf;
        Object[] objArrCopyOf2 = Arrays.copyOf(rif.A0Y, i2);
        objArrCopyOf2[length] = c54676RIa;
        rif.A0Y = (C54676RIa[]) objArrCopyOf2;
        return c54676RIa;
    }

    private void A01() {
        C54650RHa c54650RHa = new C54650RHa(this.A06, this.A09, this.A0A, this.A0D, this, this);
        if (this.A0V) {
            long j = this.A04;
            AbstractC116205dI.A06(AnonymousClass001.A1N((j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1))));
            long j2 = this.A03;
            if (j2 != -9223372036854775807L && j > j2) {
                this.A0S = true;
                this.A04 = -9223372036854775807L;
                return;
            }
            InterfaceC55891Rrs interfaceC55891Rrs = this.A0L;
            AbstractC116205dI.A01(interfaceC55891Rrs);
            long j3 = interfaceC55891Rrs.BCb(this.A04).A00.A00;
            long j4 = this.A04;
            c54650RHa.A06.A00 = j3;
            c54650RHa.A00 = j4;
            c54650RHa.A03 = true;
            c54650RHa.A04 = false;
            for (C54676RIa c54676RIa : this.A0Y) {
                c54676RIa.A06 = j4;
            }
            this.A04 = -9223372036854775807L;
        }
        int i = 0;
        for (C54676RIa c54676RIa2 : this.A0Y) {
            i += c54676RIa2.A00 + c54676RIa2.A02;
        }
        this.A01 = i;
        this.A0K.A01(this, c54650RHa);
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(RIF rif) {
        boolean z;
        boolean z2;
        int i;
        if (rif.A0W || rif.A0V || !rif.A0c || rif.A0L == null) {
            return;
        }
        for (C54676RIa c54676RIa : rif.A0Y) {
            if (c54676RIa.A03() == null) {
                return;
            }
        }
        rif.A09.A02();
        int length = rif.A0Y.length;
        C6M3[] c6m3Arr = new C6M3[length];
        for (int i2 = 0; i2 < length; i2++) {
            C132756Mc c132756McA03 = rif.A0Y[i2].A03();
            AbstractC116205dI.A01(c132756McA03);
            String str = c132756McA03.A0b;
            boolean zA05 = AbstractC116985ea.A05(str);
            if (!zA05) {
                z = AbstractC116985ea.A09(str);
            }
            rif.A0Z = z | rif.A0Z;
            boolean zA06 = AbstractC116985ea.A06(str);
            if (rif.A05 == -9223372036854775807L || length != 1) {
                z2 = false;
            } else {
                z2 = true;
                if (!zA06) {
                }
            }
            rif.A0a = z2;
            C54204QyI c54204QyI = rif.A0M;
            if (c54204QyI != null && (zA05 || rif.A0X[i2].A01)) {
                C6OY c6oy = c132756McA03.A0U;
                InterfaceC164057lV[] interfaceC164057lVArr = {c54204QyI};
                C6OY c6oy2 = c6oy == null ? new C6OY(interfaceC164057lVArr) : c6oy.A00(interfaceC164057lVArr);
                C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756McA03);
                c133136NoA0N.A0S = c6oy2;
                c132756McA03 = AbstractC50863Ofy.A0O(c133136NoA0N);
                if (zA05 && c132756McA03.A04 == -1 && c132756McA03.A0I == -1 && (i = c54204QyI.A00) != -1) {
                    C133136No c133136NoA0N2 = AbstractC50863Ofy.A0N(c132756McA03);
                    c133136NoA0N2.A03 = i;
                    c132756McA03 = AbstractC50863Ofy.A0O(c133136NoA0N2);
                }
            }
            int iAh6 = rif.A0C.Ah6(c132756McA03);
            C133136No c133136NoA0N3 = AbstractC50863Ofy.A0N(c132756McA03);
            c133136NoA0N3.A05 = iAh6;
            C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N3);
            c6m3Arr[i2] = new C6M3(Integer.toString(i2), c132756McA0O);
            rif.A0b = c132756McA0O.A0e | rif.A0b;
        }
        C53748QaF c53748QaF = new C53748QaF(c6m3Arr);
        C52411Pms c52411Pms = new C52411Pms();
        c52411Pms.A00 = c53748QaF;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rif.A0G = c52411Pms;
        if (rif.A0a && rif.A03 == -9223372036854775807L) {
            rif.A03 = rif.A05;
            rif.A0L = new Pc7(rif, rif.A0L);
        }
        rif.A0H.A05(rif.A0L, rif.A03, rif.A0R);
        rif.A0V = true;
        InterfaceC56197Rxy interfaceC56197Rxy = rif.A0E;
        AbstractC116205dI.A01(interfaceC56197Rxy);
        interfaceC56197Rxy.CM3(rif);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(RIF rif, InterfaceC55891Rrs interfaceC55891Rrs) {
        boolean z;
        rif.A0L = rif.A0M == null ? interfaceC55891Rrs : new RIS(-9223372036854775807L);
        long jAks = interfaceC55891Rrs.Aks();
        rif.A03 = jAks;
        if (!rif.A0Q) {
            z = interfaceC55891Rrs.Aks() == -9223372036854775807L;
        }
        rif.A0R = z;
        rif.A00 = z ? 7 : 1;
        if (rif.A0V) {
            rif.A0H.A05(interfaceC55891Rrs, jAks, z);
        } else {
            A02(rif);
        }
    }

    @Override // p000X.InterfaceC56198Rxz, p000X.InterfaceC55839Rqm
    public boolean AID(C52822Pu1 c52822Pu1) {
        if (this.A0S) {
            return false;
        }
        QZW qzw = this.A0K;
        if (qzw.A02 != null || this.A0U || this.A0V || this.A08 != null) {
            return false;
        }
        boolean zA03 = this.A09.A03();
        if (qzw.A00 != null) {
            return zA03;
        }
        A01();
        return true;
    }

    @Override // p000X.InterfaceC56085Rva
    public void ARX() {
        this.A0c = true;
        this.A07.post(this.A0N);
    }

    @Override // p000X.InterfaceC56198Rxz, p000X.InterfaceC55839Rqm
    public long B20() {
        AbstractC116205dI.A06(this.A0V);
        AbstractC116205dI.A01(this.A0G);
        AbstractC116205dI.A01(this.A0L);
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC56198Rxz
    public C53748QaF BKg() {
        AbstractC116205dI.A06(this.A0V);
        AbstractC116205dI.A01(this.A0G);
        AbstractC116205dI.A01(this.A0L);
        return this.A0G.A00;
    }

    @Override // p000X.InterfaceC56198Rxz
    public void Bjj() throws IOException {
        IOException iOException;
        QZW qzw = this.A0K;
        int i = this.A00 == 7 ? 6 : 3;
        IOException iOException2 = qzw.A02;
        if (iOException2 != null) {
            throw iOException2;
        }
        HandlerC51363Orj handlerC51363Orj = qzw.A00;
        if (handlerC51363Orj != null && (iOException = handlerC51363Orj.A02) != null && handlerC51363Orj.A00 > i) {
            throw iOException;
        }
        if (this.A0S && !this.A0V) {
            throw C152217Ae.A00(AbstractC93724aA.A00(758));
        }
    }

    @Override // p000X.InterfaceC55924RsX
    public /* bridge */ /* synthetic */ void CC3(InterfaceC55840Rqn interfaceC55840Rqn, boolean z) {
        C54650RHa c54650RHa = (C54650RHa) interfaceC55840Rqn;
        QJN qjnA00 = RHB.A00(c54650RHa.A01, c54650RHa.A05);
        C53858QhV c53858QhV = this.A0F;
        C53858QhV.A01(new C54220QyY(1, c53858QhV, qjnA00, new C53494QKb(null, null, 1, -1, 0, Util.A0C(c54650RHa.A00), Util.A0C(this.A03))), c53858QhV);
        if (z) {
            return;
        }
        for (C54676RIa c54676RIa : this.A0Y) {
            C54676RIa.A01(c54676RIa, false);
        }
    }

    @Override // p000X.InterfaceC55924RsX
    public /* bridge */ /* synthetic */ void CC9(InterfaceC55840Rqn interfaceC55840Rqn) {
        long j;
        C54650RHa c54650RHa = (C54650RHa) interfaceC55840Rqn;
        if (this.A03 == -9223372036854775807L && this.A0L != null) {
            long jMax = Long.MIN_VALUE;
            int i = 0;
            while (true) {
                C54676RIa[] c54676RIaArr = this.A0Y;
                if (i >= c54676RIaArr.length) {
                    break;
                }
                C54676RIa c54676RIa = c54676RIaArr[i];
                synchronized (c54676RIa) {
                    j = c54676RIa.A05;
                }
                jMax = Math.max(jMax, j);
                i++;
            }
            long j2 = jMax == Long.MIN_VALUE ? 0L : jMax + 10000;
            this.A03 = j2;
            this.A0H.A05(this.A0L, j2, this.A0R);
        }
        QJN qjnA00 = RHB.A00(c54650RHa.A01, c54650RHa.A05);
        C53858QhV c53858QhV = this.A0F;
        C53858QhV.A01(new C54220QyY(2, c53858QhV, qjnA00, new C53494QKb(null, null, 1, -1, 0, Util.A0C(c54650RHa.A00), Util.A0C(this.A03))), c53858QhV);
        this.A0S = true;
        InterfaceC56197Rxy interfaceC56197Rxy = this.A0E;
        AbstractC116205dI.A01(interfaceC56197Rxy);
        interfaceC56197Rxy.ByK();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0047  */
    @Override // p000X.InterfaceC55924RsX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C52501PoT CCG(InterfaceC55840Rqn interfaceC55840Rqn, IOException iOException, int i) {
        C52501PoT c52501PoT;
        InterfaceC55891Rrs interfaceC55891Rrs;
        C54650RHa c54650RHa = (C54650RHa) interfaceC55840Rqn;
        QJN qjnA00 = RHB.A00(c54650RHa.A01, c54650RHa.A05);
        if ((iOException instanceof C152217Ae) || (iOException instanceof FileNotFoundException) || (iOException instanceof Pbs) || (iOException instanceof C52143Pcr) || Pd1.A01(iOException)) {
            c52501PoT = QZW.A04;
        } else {
            long jA0F = AbstractC50866Og1.A0F(i);
            if (jA0F != -9223372036854775807L) {
                C54676RIa[] c54676RIaArr = this.A0Y;
                int i2 = 0;
                for (C54676RIa c54676RIa : c54676RIaArr) {
                    i2 += c54676RIa.A00 + c54676RIa.A02;
                }
                boolean zA1W = AbstractC165627oS.A1W(i2, this.A01);
                if (this.A0Q || !((interfaceC55891Rrs = this.A0L) == null || interfaceC55891Rrs.Aks() == -9223372036854775807L)) {
                    this.A01 = i2;
                } else {
                    boolean z = this.A0V;
                    if (z && !this.A0T && this.A04 == -9223372036854775807L) {
                        this.A0U = true;
                        c52501PoT = QZW.A03;
                    } else {
                        this.A0T = z;
                        this.A01 = 0;
                        for (C54676RIa c54676RIa2 : c54676RIaArr) {
                            C54676RIa.A01(c54676RIa2, false);
                        }
                        c54650RHa.A06.A00 = 0L;
                        c54650RHa.A00 = 0L;
                        c54650RHa.A03 = true;
                        c54650RHa.A04 = false;
                    }
                }
                c52501PoT = new C52501PoT();
                c52501PoT.A00 = zA1W ? 1 : 0;
                c52501PoT.A01 = jA0F;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        int i3 = c52501PoT.A00;
        boolean z2 = true;
        if (i3 != 0 && i3 != 1) {
            z2 = false;
        }
        C53858QhV c53858QhV = this.A0F;
        C53858QhV.A01(new C54223Qyb(qjnA00, new C53494QKb(null, null, 1, -1, 0, Util.A0C(c54650RHa.A00), Util.A0C(this.A03)), c53858QhV, iOException, !z2), c53858QhV);
        return c52501PoT;
    }

    @Override // p000X.InterfaceC55924RsX
    public /* bridge */ /* synthetic */ void CCh(InterfaceC55840Rqn interfaceC55840Rqn, int i) {
        Uri uri;
        Map mapEmptyMap;
        C54650RHa c54650RHa = (C54650RHa) interfaceC55840Rqn;
        RHB rhb = c54650RHa.A05;
        C53717QYy c53717QYy = c54650RHa.A01;
        if (i == 0) {
            AtomicLong atomicLong = QJN.A03;
            uri = c53717QYy.A05;
            mapEmptyMap = Collections.emptyMap();
        } else {
            uri = rhb.A01;
            mapEmptyMap = rhb.A02;
        }
        QJN qjn = new QJN();
        qjn.A01 = c53717QYy;
        qjn.A00 = uri;
        qjn.A02 = mapEmptyMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53858QhV c53858QhV = this.A0F;
        C53858QhV.A01(new C54221QyZ(qjn, new C53494QKb(null, null, 1, -1, 0, Util.A0C(c54650RHa.A00), Util.A0C(this.A03)), c53858QhV, i), c53858QhV);
    }

    @Override // p000X.InterfaceC56198Rxz
    public void CiU(InterfaceC56197Rxy interfaceC56197Rxy, long j) {
        this.A0E = interfaceC56197Rxy;
        C132756Mc c132756Mc = this.A08;
        if (c132756Mc == null) {
            this.A09.A03();
            A01();
        } else {
            DFQ(0, 3).AVT(c132756Mc);
            A03(this, new RIP(new long[]{0}, new long[]{0}, -9223372036854775807L));
            ARX();
            this.A04 = j;
        }
    }

    @Override // p000X.InterfaceC56085Rva
    public void CuW(final InterfaceC55891Rrs interfaceC55891Rrs) {
        this.A07.post(new Runnable() { // from class: X.RSX
            public static final String __redex_internal_original_name = "ProgressiveMediaPeriod$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                RIF.A03(this.A00, interfaceC55891Rrs);
            }
        });
    }

    @Override // p000X.InterfaceC56085Rva
    public InterfaceC56102Rvs DFQ(int i, int i2) {
        C52818Ptw c52818Ptw = new C52818Ptw();
        c52818Ptw.A00 = i;
        c52818Ptw.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A00(c52818Ptw, this);
    }
}
