package p000X;

import android.net.Uri;
import android.util.Log;
import com.google.common.base.Charsets;
import java.util.Map;

/* renamed from: X.Ohd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50957Ohd implements InterfaceC56106Rw6, InterfaceC163887lD {
    public long A00;
    public long A01;
    public Uri A02;
    public InterfaceC56106Rw6 A03;
    public InterfaceC56106Rw6 A04;
    public InterfaceC56106Rw6 A05;
    public InterfaceC165007nB A06;
    public boolean A07;
    public long A08;
    public long A09;
    public long A0A;
    public C6OB A0B;
    public C6OB A0C;
    public C6OD A0D;
    public C116825eJ A0E;
    public boolean A0F;
    public boolean A0G;
    public final InterfaceC56106Rw6 A0H;
    public final boolean A0I;
    public final RDT A0J = new RDT();
    public final InterfaceC50947OhT A0K;
    public final boolean A0L;

    public C50957Ohd(InterfaceC55851Rr3 interfaceC55851Rr3, InterfaceC56106Rw6 interfaceC56106Rw6, InterfaceC56106Rw6 interfaceC56106Rw62, InterfaceC165007nB interfaceC165007nB, InterfaceC50947OhT interfaceC50947OhT, int i, boolean z, boolean z2) {
        this.A0L = z2;
        this.A06 = interfaceC165007nB;
        this.A0H = interfaceC56106Rw62;
        this.A0K = interfaceC50947OhT;
        this.A0I = AnonymousClass001.A1N(i & 2);
        C50958Ohe c50958Ohe = null;
        if (interfaceC56106Rw6 != null) {
            this.A05 = interfaceC56106Rw6;
            if (interfaceC55851Rr3 != null) {
                c50958Ohe = new C50958Ohe(interfaceC55851Rr3, interfaceC56106Rw6, z);
            }
        } else {
            C54240Qys c54240Qys = C54240Qys.A00;
            AbstractC116205dI.A01(c54240Qys);
            this.A05 = c54240Qys;
        }
        this.A03 = c50958Ohe;
    }

    private final void A00() {
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A04;
        if (interfaceC56106Rw6 != null) {
            try {
                interfaceC56106Rw6.close();
            } finally {
                this.A0B = null;
                this.A04 = null;
                C116825eJ c116825eJ = this.A0E;
                if (c116825eJ != null) {
                    this.A06.Cmp(c116825eJ);
                    this.A0E = null;
                }
            }
        }
    }

    private final void A01(C6OB c6ob, boolean z, boolean z2) {
        C6OB c6obA00;
        InterfaceC56106Rw6 interfaceC56106Rw6;
        InterfaceC56106Rw6 interfaceC56106Rw62 = this.A05;
        if (this.A0L && z2 && (interfaceC56106Rw62 instanceof InterfaceC163887lD)) {
            this.A0F = ((InterfaceC163887lD) interfaceC56106Rw62).DB3(c6ob);
        }
        String str = c6ob.A08;
        C116825eJ c116825eJDCb = this.A0F ? null : this.A06.DCb(z2 ? C0RG.A0N : C0RG.A0C, str, this.A01, this.A00);
        long j = -1;
        if (c116825eJDCb == null) {
            interfaceC56106Rw6 = interfaceC56106Rw62;
            if (this.A0G) {
                interfaceC56106Rw6 = null;
            }
            C53713QYu c53713QYu = new C53713QYu(c6ob);
            c53713QYu.A03 = this.A01;
            c53713QYu.A02 = this.A00;
            C6OD c6od = this.A0D;
            if (c6od == null) {
                c6od = new C6OD();
            }
            c53713QYu.A06 = c6od;
            c6obA00 = c53713QYu.A00();
        } else if (c116825eJDCb.A07) {
            Uri uriFromFile = Uri.fromFile(c116825eJDCb.A05);
            long j2 = c116825eJDCb.A04;
            long j3 = this.A01 - j2;
            long jMin = c116825eJDCb.A03 - j3;
            long j4 = this.A00;
            if (j4 != -1) {
                jMin = (long) Math.min(jMin, j4);
            }
            C53713QYu c53713QYu2 = new C53713QYu(c6ob);
            c53713QYu2.A05 = uriFromFile;
            c53713QYu2.A04 = j2;
            c53713QYu2.A03 = j3;
            c53713QYu2.A02 = jMin;
            C6OD c6od2 = this.A0D;
            if (c6od2 == null) {
                c6od2 = new C6OD();
            }
            c53713QYu2.A06 = c6od2;
            c6obA00 = c53713QYu2.A00();
            interfaceC56106Rw6 = this.A0H;
        } else {
            long jMin2 = c116825eJDCb.A03;
            if (jMin2 == -1) {
                jMin2 = this.A00;
            } else {
                long j5 = this.A00;
                if (j5 != -1) {
                    jMin2 = (long) Math.min(jMin2, j5);
                }
            }
            C53713QYu c53713QYu3 = new C53713QYu(c6ob);
            c53713QYu3.A03 = this.A01;
            c53713QYu3.A02 = jMin2;
            C6OD c6od3 = this.A0D;
            if (c6od3 == null) {
                c6od3 = new C6OD();
            }
            c53713QYu3.A06 = c6od3;
            c6obA00 = c53713QYu3.A00();
            interfaceC56106Rw6 = this.A03;
            if (interfaceC56106Rw6 == null) {
                interfaceC56106Rw6 = interfaceC56106Rw62;
                this.A06.Cmp(c116825eJDCb);
                c116825eJDCb = null;
            }
        }
        this.A08 = (this.A0F || interfaceC56106Rw6 != interfaceC56106Rw62) ? Long.MAX_VALUE : this.A01 + 102400;
        if (z) {
            AbstractC116205dI.A06(C18O.A1W(this.A04, interfaceC56106Rw62));
            if (interfaceC56106Rw6 == interfaceC56106Rw62) {
                return;
            }
            try {
                A00();
            } catch (Throwable th) {
                if (!c116825eJDCb.A07) {
                    this.A06.Cmp(c116825eJDCb);
                }
                throw th;
            }
        }
        if (c116825eJDCb != null && (!c116825eJDCb.A07)) {
            this.A0E = c116825eJDCb;
        }
        this.A04 = interfaceC56106Rw6;
        this.A0B = c6obA00;
        this.A09 = 0L;
        Long lValueOf = interfaceC56106Rw6 != null ? Long.valueOf(interfaceC56106Rw6.Cf9(c6obA00)) : null;
        C53857QhR c53857QhR = new C53857QhR();
        if (c6obA00.A03 == -1) {
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                if (jLongValue != -1) {
                    j = jLongValue;
                    this.A00 = j;
                    C53857QhR.A01(c53857QhR, this.A01 + j);
                }
            } else {
                this.A00 = j;
                C53857QhR.A01(c53857QhR, this.A01 + j);
            }
        }
        if (this.A04 != this.A0H) {
            Uri uriBME = interfaceC56106Rw6 != null ? interfaceC56106Rw6.BME() : null;
            this.A02 = uriBME;
            C53857QhR.A00(!C24750yX.areEqual(c6ob.A06, uriBME) ? this.A02 : null, c53857QhR);
        }
        InterfaceC56106Rw6 interfaceC56106Rw63 = this.A04;
        InterfaceC56106Rw6 interfaceC56106Rw64 = this.A03;
        if (interfaceC56106Rw63 == interfaceC56106Rw64) {
            this.A06.A94(c53857QhR, str);
        }
        Object obj = this.A02;
        if (this.A04 == interfaceC56106Rw64) {
            C53857QhR c53857QhR2 = new C53857QhR();
            C53857QhR.A00((obj == null || obj.equals(obj)) ? null : this.A02, c53857QhR2);
            try {
                this.A06.A94(c53857QhR2, str);
            } catch (C52128Pcc e) {
                Log.w(AbstractC36434HSp.A00(190), "Couldn't update redirected URI. This might cause relative URIs get resolved incorrectly.", e);
            }
        }
    }

    private final void A02(Throwable th) {
        if (this.A04 == this.A0H || (th instanceof C52128Pcc)) {
            this.A07 = true;
        }
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        C24750yX.A0G(interfaceC55897Rrz, 0);
        this.A0H.A7p(interfaceC55897Rrz);
        this.A05.A7p(interfaceC55897Rrz);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public Map BAo() {
        Map mapBAo;
        return (this.A04 == this.A0H || (mapBAo = this.A05.BAo()) == null) ? C05A.A0E() : mapBAo;
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return this.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cf9(C6OB c6ob) {
        char c;
        Uri uri;
        C24750yX.A0G(c6ob, 0);
        try {
            String strACY = this.A0K.ACY(c6ob);
            C53713QYu c53713QYu = new C53713QYu(c6ob);
            c53713QYu.A07 = strACY;
            C6OB c6obA00 = c53713QYu.A00();
            this.A0C = c6obA00;
            InterfaceC165007nB interfaceC165007nB = this.A06;
            AbstractC116205dI.A01(interfaceC165007nB);
            C24750yX.A0F(strACY);
            Uri uri2 = c6obA00.A06;
            C24750yX.A0B(uri2);
            byte[] bArr = (byte[]) ((C51018Oic) interfaceC165007nB.AgK(strACY)).A01.get("exo_redir");
            if (bArr != null && (uri = Uri.parse(new String(bArr, Charsets.UTF_8))) != null) {
                uri2 = uri;
            }
            this.A02 = uri2;
            long j = c6ob.A04;
            this.A01 = j;
            C6OD c6odA00 = C6OD.A00(c6ob);
            this.A0D = new C6OD(c6odA00, c6odA00.A0M);
            if (this.A0I) {
                c = this.A07 ? (char) 0 : '\uffff';
            }
            boolean z = c != '\uffff';
            this.A0F = z;
            if (z) {
                this.A00 = -1L;
            } else {
                long jA00 = AbstractC53264Q9q.A00(this.A06.AgK(strACY));
                this.A00 = jA00;
                if (jA00 != -1) {
                    long j2 = jA00 - j;
                    this.A00 = j2;
                    if (j2 < 0) {
                        throw new OlK();
                    }
                }
            }
            boolean z2 = C6OD.A00(c6ob).A07 <= 0 && C6OD.A00(c6ob).A06 <= 0;
            long j3 = c6ob.A03;
            if (j3 != -1) {
                long j4 = this.A00;
                this.A00 = j4 == -1 ? j3 : (long) Math.min(j4, j3);
            }
            long j5 = this.A00;
            if (j5 > 0 || j5 == -1) {
                A01(c6obA00, false, z2);
            }
            return j3 == -1 ? this.A00 : j3;
        } catch (Throwable th) {
            A02(th);
            throw th;
        }
    }

    @Override // p000X.InterfaceC163887lD
    public boolean DB3(C6OB c6ob) {
        return false;
    }

    @Override // p000X.InterfaceC163887lD
    public void DFJ() {
        this.A0G = true;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        this.A0C = null;
        this.A02 = null;
        this.A01 = 0L;
        try {
            A00();
        } catch (Throwable th) {
            A02(th);
            throw th;
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A05;
        if (interfaceC56106Rw6 instanceof InterfaceC163887lD) {
            C24750yX.A0K(interfaceC56106Rw6, "null cannot be cast to non-null type com.facebook.video.heroplayer.e2ee.datasourceextension.DataSourceExtension");
            if (((InterfaceC163887lD) interfaceC56106Rw6).DB3(null)) {
                InterfaceC165007nB interfaceC165007nB = this.A06;
                RDT rdt = this.A0J;
                if (interfaceC165007nB != rdt) {
                    this.A06 = rdt;
                }
            }
        }
        if (i2 == 0) {
            return 0;
        }
        if (this.A00 == 0) {
            return -1;
        }
        C6OB c6ob = this.A0C;
        C6OB c6ob2 = this.A0B;
        try {
            if (this.A01 >= this.A08) {
                C24750yX.A0F(c6ob);
                A01(c6ob, true, false);
            }
            InterfaceC56106Rw6 interfaceC56106Rw62 = this.A04;
            if (interfaceC56106Rw62 == null && this.A0G) {
                return 0;
            }
            int i3 = interfaceC56106Rw62.read(bArr, i, i2);
            if (i3 != -1) {
                if (this.A04 == this.A0H) {
                    this.A0A += i3;
                }
                long j = i3;
                this.A01 += j;
                this.A09 += j;
                long j2 = this.A00;
                if (j2 != -1) {
                    this.A00 = j2 - j;
                    return i3;
                }
            } else {
                if (this.A04 == this.A0H || ((c6ob2 == null || c6ob2.A03 != -1) && this.A09 >= c6ob2.A03)) {
                    long j3 = this.A00;
                    if (j3 <= 0) {
                        if (j3 == -1) {
                        }
                    }
                    A00();
                    C24750yX.A0F(c6ob);
                    A01(c6ob, false, false);
                    return read(bArr, i, i2);
                }
                String str = c6ob != null ? c6ob.A08 : null;
                C24750yX.A0C(str);
                this.A00 = 0L;
                if (this.A04 == this.A03) {
                    C53857QhR c53857QhR = new C53857QhR();
                    C53857QhR.A01(c53857QhR, this.A01);
                    this.A06.A94(c53857QhR, str);
                    return i3;
                }
            }
            return i3;
        } catch (Throwable th) {
            A02(th);
            throw th;
        }
    }
}
