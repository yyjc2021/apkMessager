package p000X;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.util.Util;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.6Nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133126Nn implements InterfaceC165217nY, C7B7, InterfaceC164417m8, InterfaceC161817hj, InterfaceC161237gn {
    public static final C132756Mc A0d;
    public static final Map A0e;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public InterfaceC56111RwB A05;
    public C133426Ot A06;
    public InterfaceC164077lX A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public C133206Nv[] A0G;
    public C133216Nw[] A0H;
    public long A0I;
    public boolean A0J;
    public boolean A0K;
    public final long A0L;
    public final Handler A0M;
    public final C6N2 A0N;
    public final C6N3 A0O;
    public final C6N1 A0P;
    public final InterfaceC161777hf A0Q;
    public final InterfaceC163387kN A0R;
    public final InterfaceC55610RlX A0S;
    public final C133166Nr A0T;
    public final Runnable A0U;
    public final Runnable A0V;
    public final String A0W;
    public final Uri A0X;
    public final C6JR A0Y;
    public final InterfaceC56106Rw6 A0Z;
    public final InterfaceC161227gm A0a;
    public final boolean A0b;
    public final boolean A0c;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", ConstantsKt.CAMERA_ID_BACK);
        A0e = Collections.unmodifiableMap(map);
        C133136No c133136No = new C133136No();
        c133136No.A0W = "icy";
        c133136No.A02("application/x-icy");
        A0d = new C132756Mc(c133136No);
    }

    public C133126Nn(Uri uri, InterfaceC56106Rw6 interfaceC56106Rw6, C6N2 c6n2, C6N3 c6n3, C6N1 c6n1, InterfaceC161227gm interfaceC161227gm, InterfaceC161777hf interfaceC161777hf, InterfaceC163387kN interfaceC163387kN, InterfaceC55610RlX interfaceC55610RlX, InterfaceExecutorC165587oO interfaceExecutorC165587oO, String str, int i) {
        this.A0X = uri;
        this.A0Z = interfaceC56106Rw6;
        this.A0O = c6n3;
        this.A0N = c6n2;
        this.A0S = interfaceC55610RlX;
        this.A0P = c6n1;
        this.A0Q = interfaceC161777hf;
        this.A0R = interfaceC163387kN;
        this.A0W = str;
        this.A0L = i;
        this.A0T = interfaceExecutorC165587oO != null ? new C133166Nr(interfaceExecutorC165587oO) : new C133166Nr("Loader:ProgressiveMediaPeriod");
        this.A0a = interfaceC161227gm;
        this.A0Y = new C6JR();
        this.A0U = new Runnable() { // from class: X.6Nt
            public static final String __redex_internal_original_name = "ProgressiveMediaPeriod$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C133126Nn.A02(this.A00);
            }
        };
        this.A0V = new Runnable() { // from class: X.6Nu
            public static final String __redex_internal_original_name = "ProgressiveMediaPeriod$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                C133126Nn c133126Nn = this.A00;
                if (c133126Nn.A0F) {
                    return;
                }
                InterfaceC56111RwB interfaceC56111RwB = c133126Nn.A05;
                if (interfaceC56111RwB != null) {
                    interfaceC56111RwB.ByI(c133126Nn);
                } else {
                    AbstractC116205dI.A01(interfaceC56111RwB);
                    throw C0RU.createAndThrow();
                }
            }
        };
        this.A0M = Util.A0H(null);
        this.A0G = new C133206Nv[0];
        this.A0H = new C133216Nw[0];
        this.A0I = -9223372036854775807L;
        this.A03 = -9223372036854775807L;
        this.A00 = 1;
        this.A0c = AbstractC116625dy.A02(EnumC116615dx.A0d) || AbstractC116625dy.A02(EnumC116615dx.A1k);
        this.A0b = AbstractC116625dy.A02(EnumC116615dx.A0f);
    }

    private void A00() {
        boolean z = this.A0E;
        if (z) {
            Object obj = this.A06;
            if (obj != null && (obj = this.A07) != null) {
                return;
            } else {
                AbstractC116205dI.A01(obj);
            }
        } else {
            AbstractC116205dI.A06(z);
        }
        throw C0RU.createAndThrow();
    }

    private void A01() {
        C133236Ny c133236Ny = new C133236Ny(this.A0X, this.A0Y, this.A0Z, this.A0a, this, this);
        if (this.A0E) {
            AbstractC116205dI.A06(A06(this));
            long j = this.A03;
            if (j != -9223372036854775807L && this.A0I >= j) {
                this.A0B = true;
                this.A0I = -9223372036854775807L;
                return;
            }
            InterfaceC164077lX interfaceC164077lX = this.A07;
            AbstractC116205dI.A01(interfaceC164077lX);
            long j2 = interfaceC164077lX.BCZ(this.A0I).A00.A00;
            long j3 = this.A0I;
            c133236Ny.A04.A00 = j2;
            c133236Ny.A00 = j3;
            c133236Ny.A02 = true;
            for (C133216Nw c133216Nw : this.A0H) {
                c133216Nw.A08 = j3;
            }
            this.A0I = -9223372036854775807L;
        }
        int i = 0;
        for (C133216Nw c133216Nw2 : this.A0H) {
            i += c133216Nw2.A00 + c133216Nw2.A02;
        }
        this.A02 = i;
        C133166Nr c133166Nr = this.A0T;
        InterfaceC55610RlX interfaceC55610RlX = this.A0S;
        int i2 = this.A00;
        int i3 = ((C132986Mz) interfaceC55610RlX).A00;
        if (i3 == -1) {
            i3 = 3;
            if (i2 == 7) {
                i3 = 6;
            }
        }
        c133166Nr.A01(this, c133236Ny, i3);
        this.A0P.A02(null, new C6O1(c133236Ny.A01), null, 1, -1, 0, 0, c133236Ny.A00, this.A03);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005b  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.RwB] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.6Mc] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C133126Nn c133126Nn) {
        Object obj;
        boolean z;
        C132756Mc c132756Mc;
        if (c133126Nn.A0F || c133126Nn.A0E || !c133126Nn.A0J || c133126Nn.A07 == null) {
            return;
        }
        for (C133216Nw c133216Nw : c133126Nn.A0H) {
            synchronized (c133216Nw) {
                c132756Mc = c133216Nw.A0H ? null : c133216Nw.A0A;
            }
            if (c132756Mc == null) {
                return;
            }
        }
        c133126Nn.A0Y.A02();
        int length = c133126Nn.A0H.length;
        C6M3[] c6m3Arr = new C6M3[length];
        boolean[] zArr = new boolean[length];
        int i = 0;
        while (true) {
            if (i < length) {
                C133216Nw c133216Nw2 = c133126Nn.A0H[i];
                synchronized (c133216Nw2) {
                    obj = c133216Nw2.A0H ? 0 : c133216Nw2.A0A;
                }
                if (obj == 0) {
                    break;
                }
                String str = obj.A0b;
                if (!AbstractC116985ea.A05(str)) {
                    boolean zA09 = AbstractC116985ea.A09(str);
                    z = false;
                    if (zA09) {
                        z = true;
                    }
                }
                zArr[i] = z;
                c133126Nn.A08 = z | c133126Nn.A08;
                c6m3Arr[i] = new C6M3("", obj);
                i++;
            } else {
                c133126Nn.A06 = new C133426Ot(new C6M2(c6m3Arr), zArr);
                c133126Nn.A0E = true;
                obj = c133126Nn.A05;
                if (obj != 0) {
                    obj.CM0(c133126Nn);
                    return;
                }
            }
        }
        AbstractC116205dI.A01(obj);
        throw C0RU.createAndThrow();
    }

    public static void A03(C133126Nn c133126Nn) {
        C133166Nr c133166Nr = c133126Nn.A0T;
        InterfaceC55610RlX interfaceC55610RlX = c133126Nn.A0S;
        int i = c133126Nn.A00;
        int i2 = ((C132986Mz) interfaceC55610RlX).A00;
        if (i2 == -1) {
            i2 = 3;
            if (i == 7) {
                i2 = 6;
            }
        }
        IOException iOException = c133166Nr.A01;
        if (iOException != null) {
            throw iOException;
        }
        C6O2 c6o2 = c133166Nr.A00;
        if (c6o2 != null) {
            if (i2 == Integer.MIN_VALUE) {
                i2 = c6o2.A05;
            }
            IOException iOException2 = c6o2.A01;
            if (iOException2 != null && c6o2.A00 > i2) {
                throw iOException2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A04(C133126Nn c133126Nn, int i) {
        c133126Nn.A00();
        C133426Ot c133426Ot = c133126Nn.A06;
        boolean[] zArr = c133426Ot.A03;
        if (zArr[i]) {
            return;
        }
        C132756Mc c132756Mc = ((C6M3) c133426Ot.A00.A02.get(i)).A04[0];
        c133126Nn.A0P.A05(c132756Mc, null, AbstractC116985ea.A00(c132756Mc.A0b), 0, c133126Nn.A04);
        zArr[i] = true;
    }

    public static void A05(C133126Nn c133126Nn, int i) {
        c133126Nn.A00();
        boolean[] zArr = c133126Nn.A06.A02;
        if (c133126Nn.A0D && zArr[i]) {
            if (c133126Nn.A0H[i].A0G(false)) {
                return;
            }
            c133126Nn.A0I = 0L;
            c133126Nn.A0D = false;
            c133126Nn.A0C = true;
            c133126Nn.A04 = 0L;
            c133126Nn.A02 = 0;
            for (C133216Nw c133216Nw : c133126Nn.A0H) {
                C133216Nw.A03(c133216Nw, false);
            }
            InterfaceC56111RwB interfaceC56111RwB = c133126Nn.A05;
            AbstractC116205dI.A01(interfaceC56111RwB);
            interfaceC56111RwB.ByI(c133126Nn);
        }
    }

    public static boolean A06(C133126Nn c133126Nn) {
        return c133126Nn.A0I != -9223372036854775807L;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean AIC(C6OA c6oa) {
        if (!this.A0B) {
            C133166Nr c133166Nr = this.A0T;
            if (c133166Nr.A01 == null && !this.A0D && (!this.A0E || this.A01 != 0)) {
                boolean zA03 = this.A0Y.A03();
                if (c133166Nr.A00 != null) {
                    return zA03;
                }
                A01();
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC165217nY
    public void AOY(long j, boolean z) {
        A00();
        if (A06(this)) {
            return;
        }
        boolean[] zArr = this.A06.A01;
        int length = this.A0H.length;
        for (int i = 0; i < length; i++) {
            this.A0H[i].A0E(j, z, zArr[i]);
        }
    }

    @Override // p000X.C7B7
    public void ARX() {
        this.A0J = true;
        this.A0M.post(this.A0U);
    }

    @Override // p000X.InterfaceC165217nY
    public long AY9(C116795eF c116795eF, long j) {
        A00();
        InterfaceC164077lX interfaceC164077lX = this.A07;
        if (!interfaceC164077lX.Bb5()) {
            return 0L;
        }
        C157267Zd c157267ZdBCZ = interfaceC164077lX.BCZ(j);
        return c116795eF.A00(j, c157267ZdBCZ.A00.A01, c157267ZdBCZ.A01.A01);
    }

    @Override // p000X.InterfaceC55948Rt3
    public long Acc(long j) {
        if (!this.A0c || this.A0E) {
            return (this.A0B ? this.A03 : Acf()) - j;
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Acf() {
        long jMax;
        boolean z;
        A00();
        if (this.A0B || this.A01 == 0) {
            return Long.MIN_VALUE;
        }
        if (A06(this)) {
            return this.A0I;
        }
        if (this.A08) {
            int length = this.A0H.length;
            jMax = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                C133426Ot c133426Ot = this.A06;
                if (c133426Ot.A02[i] && c133426Ot.A01[i]) {
                    C133216Nw c133216Nw = this.A0H[i];
                    synchronized (c133216Nw) {
                        z = c133216Nw.A0D;
                    }
                    if (!z) {
                        jMax = Math.min(jMax, this.A0H[i].A07());
                    }
                }
            }
            if (jMax == Long.MAX_VALUE) {
                jMax = Long.MIN_VALUE;
                int i2 = 0;
                while (true) {
                    C133216Nw[] c133216NwArr = this.A0H;
                    if (i2 >= c133216NwArr.length) {
                        break;
                    }
                    C133426Ot c133426Ot2 = this.A06;
                    if (c133426Ot2 == null) {
                        AbstractC116205dI.A01(c133426Ot2);
                        throw C0RU.createAndThrow();
                    }
                    if (c133426Ot2.A01[i2]) {
                        jMax = Math.max(jMax, c133216NwArr[i2].A07());
                    }
                    i2++;
                }
            }
        }
        return jMax == Long.MIN_VALUE ? this.A04 : jMax;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long B20() {
        return Acf();
    }

    @Override // p000X.InterfaceC165217nY
    public C6M2 BKe() {
        A00();
        return this.A06.A00;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean BYo() {
        return this.A0T.A00 != null;
    }

    @Override // p000X.InterfaceC165217nY
    public void Bjj() throws C152217Ae {
        A03(this);
        if (!this.A0B || this.A0E) {
        } else {
            throw C152217Ae.A00(this.A0b ? AbstractC93744aC.A0u("Loading finished before preparation is complete. URI: ", this.A0X) : "Loading finished before preparation is complete.");
        }
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC4(InterfaceC163397kO interfaceC163397kO, boolean z) {
        C133236Ny c133236Ny = (C133236Ny) interfaceC163397kO;
        C133246Nz c133246Nz = c133236Ny.A03;
        this.A0P.A03(null, new C6O1(c133246Nz.A01, c133236Ny.A01, c133246Nz.A02), null, 1, -1, 0, c133236Ny.A00, this.A03);
        if (z) {
            return;
        }
        for (C133216Nw c133216Nw : this.A0H) {
            C133216Nw.A03(c133216Nw, false);
        }
        if (this.A01 > 0) {
            InterfaceC56111RwB interfaceC56111RwB = this.A05;
            AbstractC116205dI.A01(interfaceC56111RwB);
            interfaceC56111RwB.ByI(this);
        }
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC6(InterfaceC163397kO interfaceC163397kO, long j, long j2) {
        InterfaceC164077lX interfaceC164077lX;
        C133236Ny c133236Ny = (C133236Ny) interfaceC163397kO;
        if (this.A03 == -9223372036854775807L && (interfaceC164077lX = this.A07) != null) {
            boolean zBb5 = interfaceC164077lX.Bb5();
            long jMax = Long.MIN_VALUE;
            int i = 0;
            while (true) {
                C133216Nw[] c133216NwArr = this.A0H;
                if (i >= c133216NwArr.length) {
                    break;
                }
                jMax = Math.max(jMax, c133216NwArr[i].A07());
                i++;
            }
            long j3 = jMax == Long.MIN_VALUE ? 0L : jMax + 10000;
            this.A03 = j3;
            this.A0Q.CVJ(j3, zBb5, this.A0A);
        }
        C133246Nz c133246Nz = c133236Ny.A03;
        this.A0P.A04(null, new C6O1(c133246Nz.A01, c133236Ny.A01, c133246Nz.A02), null, 1, -1, 0, c133236Ny.A00, this.A03);
        this.A0B = true;
        InterfaceC56111RwB interfaceC56111RwB = this.A05;
        AbstractC116205dI.A01(interfaceC56111RwB);
        interfaceC56111RwB.ByI(this);
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ C133176Ns CCE(InterfaceC163397kO interfaceC163397kO, IOException iOException, int i, long j, long j2) {
        C133176Ns c133176Ns;
        InterfaceC164077lX interfaceC164077lX;
        C133236Ny c133236Ny = (C133236Ny) interfaceC163397kO;
        C133246Nz c133246Nz = c133236Ny.A03;
        C6O1 c6o1 = new C6O1(c133246Nz.A01, c133236Ny.A01, c133246Nz.A02);
        long jBAx = this.A0S.BAx(new QJS(c6o1, new C6O3(null, null, 1, -1, 0, Util.A0C(c133236Ny.A00), Util.A0C(this.A03)), iOException, i));
        if (jBAx == -9223372036854775807L) {
            c133176Ns = C133166Nr.A04;
        } else {
            C133216Nw[] c133216NwArr = this.A0H;
            int i2 = 0;
            for (C133216Nw c133216Nw : c133216NwArr) {
                i2 += c133216Nw.A00 + c133216Nw.A02;
            }
            int i3 = i2 > this.A02 ? 1 : 0;
            if (this.A09 || !((interfaceC164077lX = this.A07) == null || interfaceC164077lX.Aks() == -9223372036854775807L)) {
                this.A02 = i2;
            } else {
                boolean z = this.A0E;
                if (!z || this.A0C || A06(this)) {
                    this.A0C = z;
                    this.A04 = 0L;
                    this.A02 = 0;
                    for (C133216Nw c133216Nw2 : c133216NwArr) {
                        C133216Nw.A03(c133216Nw2, false);
                    }
                    c133236Ny.A04.A00 = 0L;
                    c133236Ny.A00 = 0L;
                    c133236Ny.A02 = true;
                } else {
                    this.A0D = true;
                    c133176Ns = C133166Nr.A03;
                }
            }
            c133176Ns = new C133176Ns(i3, jBAx);
        }
        int i4 = c133176Ns.A00;
        boolean z2 = true;
        if (i4 != 0 && i4 != 1) {
            z2 = false;
        }
        this.A0P.A01(null, c6o1, iOException, null, 1, -1, 0, c133236Ny.A00, this.A03, !z2);
        return c133176Ns;
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CCg(InterfaceC163397kO interfaceC163397kO, int i) {
        C6O1 c6o1;
        C133236Ny c133236Ny = (C133236Ny) interfaceC163397kO;
        C133246Nz c133246Nz = c133236Ny.A03;
        if (i == 0) {
            c6o1 = new C6O1(c133236Ny.A01);
        } else {
            c6o1 = new C6O1(c133246Nz.A01, c133236Ny.A01, c133246Nz.A02);
        }
        this.A0P.A02(null, c6o1, null, 1, -1, 0, i, c133236Ny.A00, this.A03);
    }

    @Override // p000X.InterfaceC161817hj
    public void CD0() {
        for (C133216Nw c133216Nw : this.A0H) {
            c133216Nw.A0A();
        }
        C133146Np c133146Np = (C133146Np) this.A0a;
        InterfaceC164687mb interfaceC164687mb = c133146Np.A00;
        if (interfaceC164687mb != null) {
            interfaceC164687mb.release();
            c133146Np.A00 = null;
        }
        c133146Np.A01 = null;
    }

    @Override // p000X.InterfaceC165217nY
    public void CiS(InterfaceC56111RwB interfaceC56111RwB, long j) {
        this.A05 = interfaceC56111RwB;
        this.A0Y.A03();
        A01();
    }

    @Override // p000X.InterfaceC165217nY
    public long Cku() {
        if (!this.A0C) {
            return -9223372036854775807L;
        }
        if (!this.A0B) {
            int i = 0;
            for (C133216Nw c133216Nw : this.A0H) {
                i += c133216Nw.A00 + c133216Nw.A02;
            }
            if (i <= this.A02) {
                return -9223372036854775807L;
            }
        }
        this.A0C = false;
        return this.A04;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public void Cln(long j) {
    }

    @Override // p000X.C7B7
    public void CuU(final InterfaceC164077lX interfaceC164077lX) {
        this.A0M.post(new Runnable() { // from class: X.6Os
            public static final String __redex_internal_original_name = "ProgressiveMediaPeriod$$ExternalSyntheticLambda3";

            /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z;
                C133126Nn c133126Nn = this.A00;
                InterfaceC164077lX interfaceC164077lX2 = interfaceC164077lX;
                c133126Nn.A07 = interfaceC164077lX2;
                long jAks = interfaceC164077lX2.Aks();
                c133126Nn.A03 = jAks;
                if (!c133126Nn.A09) {
                    z = interfaceC164077lX2.Aks() == -9223372036854775807L;
                }
                c133126Nn.A0A = z;
                c133126Nn.A00 = z ? 7 : 1;
                c133126Nn.A0Q.CVJ(jAks, interfaceC164077lX2.Bb5(), z);
                if (c133126Nn.A0E) {
                    return;
                }
                C133126Nn.A02(c133126Nn);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    @Override // p000X.InterfaceC165217nY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cuf(long j) {
        C133166Nr c133166Nr;
        A00();
        boolean[] zArr = this.A06.A02;
        if (!this.A07.Bb5()) {
            j = 0;
        }
        int i = 0;
        this.A0C = false;
        this.A04 = j;
        if (A06(this)) {
            this.A0I = j;
        } else if (this.A00 != 7) {
            int length = this.A0H.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (!this.A0H[i2].A0F(j, false) && (zArr[i2] || !this.A08)) {
                    this.A0D = false;
                    this.A0I = j;
                    this.A0B = false;
                    c133166Nr = this.A0T;
                    if (c133166Nr.A00 == null) {
                        C133216Nw[] c133216NwArr = this.A0H;
                        int length2 = c133216NwArr.length;
                        while (i < length2) {
                            c133216NwArr[i].A0B();
                            i++;
                        }
                        c133166Nr.A00();
                        return j;
                    }
                    c133166Nr.A01 = null;
                    C133216Nw[] c133216NwArr2 = this.A0H;
                    int length3 = c133216NwArr2.length;
                    while (i < length3) {
                        C133216Nw.A03(c133216NwArr2[i], false);
                        i++;
                    }
                }
            }
        } else {
            this.A0D = false;
            this.A0I = j;
            this.A0B = false;
            c133166Nr = this.A0T;
            if (c133166Nr.A00 == null) {
            }
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    @Override // p000X.InterfaceC165217nY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cul(InterfaceC133076Ni[] interfaceC133076NiArr, InterfaceC132646Lr[] interfaceC132646LrArr, boolean[] zArr, boolean[] zArr2, long j) {
        int length;
        InterfaceC132646Lr interfaceC132646Lr;
        long jCuf = j;
        A00();
        C133426Ot c133426Ot = this.A06;
        C6M2 c6m2 = c133426Ot.A00;
        boolean[] zArr3 = c133426Ot.A01;
        int i = this.A01;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            length = interfaceC132646LrArr.length;
            if (i4 >= length) {
                break;
            }
            InterfaceC133076Ni interfaceC133076Ni = interfaceC133076NiArr[i4];
            if (interfaceC133076Ni != null && (interfaceC132646LrArr[i4] == null || !zArr[i4])) {
                int i5 = ((C6P1) interfaceC133076Ni).A00;
                AbstractC116205dI.A06(zArr3[i5]);
                i2--;
                this.A01 = i2;
                zArr3[i5] = false;
                interfaceC133076NiArr[i4] = null;
            }
            i4++;
        }
        boolean z = !this.A0K ? j == 0 : i != 0;
        for (int i6 = 0; i6 < length; i6++) {
            if (interfaceC133076NiArr[i6] == null && (interfaceC132646Lr = interfaceC132646LrArr[i6]) != null) {
                AbstractC116205dI.A06(interfaceC132646Lr.length() == 1);
                AbstractC116205dI.A06(interfaceC132646Lr.Asu(0) == 0);
                int iIndexOf = c6m2.A02.indexOf(interfaceC132646Lr.BKd());
                if (iIndexOf < 0) {
                    iIndexOf = -1;
                }
                AbstractC116205dI.A06(!zArr3[iIndexOf]);
                this.A01++;
                zArr3[iIndexOf] = true;
                interfaceC133076NiArr[i6] = new C6P1(this, iIndexOf);
                zArr2[i6] = true;
                if (!z) {
                    C133216Nw c133216Nw = this.A0H[iIndexOf];
                    if (!c133216Nw.A0F(jCuf, true)) {
                        z = true;
                        if (c133216Nw.A00 + c133216Nw.A03 == 0) {
                            z = false;
                        }
                    }
                }
            }
        }
        if (this.A01 == 0) {
            this.A0D = false;
            this.A0C = false;
            C133166Nr c133166Nr = this.A0T;
            boolean zA1S = AnonymousClass001.A1S(c133166Nr.A00);
            C133216Nw[] c133216NwArr = this.A0H;
            int length2 = c133216NwArr.length;
            if (zA1S) {
                while (i3 < length2) {
                    c133216NwArr[i3].A0B();
                    i3++;
                }
                c133166Nr.A00();
            } else {
                while (i3 < length2) {
                    C133216Nw.A03(c133216NwArr[i3], false);
                    i3++;
                }
            }
        } else if (z) {
            jCuf = Cuf(jCuf);
            while (i3 < interfaceC133076NiArr.length) {
                if (interfaceC133076NiArr[i3] != null) {
                    zArr2[i3] = true;
                }
                i3++;
            }
        }
        this.A0K = true;
        return jCuf;
    }

    @Override // p000X.C7B7
    public InterfaceC55965RtN DFP(final int i, int i2) {
        Object obj = new Object(i) { // from class: X.6Nv
            public final int A00;

            {
                this.A00 = i;
            }

            public boolean equals(Object obj2) {
                return this == obj2 || (obj2 != null && getClass() == obj2.getClass() && this.A00 == ((C133206Nv) obj2).A00);
            }

            public int hashCode() {
                return this.A00 * 31;
            }
        };
        C133216Nw[] c133216NwArr = this.A0H;
        int length = c133216NwArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (obj.equals(this.A0G[i3])) {
                return c133216NwArr[i3];
            }
        }
        InterfaceC163387kN interfaceC163387kN = this.A0R;
        C6N3 c6n3 = this.A0O;
        C6N2 c6n2 = this.A0N;
        if (c6n3 == null) {
            AbstractC116205dI.A01(c6n3);
            throw C0RU.createAndThrow();
        }
        C133216Nw c133216Nw = new C133216Nw(c6n2, c6n3, interfaceC163387kN);
        c133216Nw.A0C = this;
        int i4 = length + 1;
        Object[] objArrCopyOf = Arrays.copyOf(this.A0G, i4);
        objArrCopyOf[length] = obj;
        this.A0G = (C133206Nv[]) objArrCopyOf;
        Object[] objArrCopyOf2 = Arrays.copyOf(this.A0H, i4);
        objArrCopyOf2[length] = c133216Nw;
        this.A0H = (C133216Nw[]) objArrCopyOf2;
        return c133216Nw;
    }
}
