package p000X;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RH8 implements InterfaceC56105Rw5 {
    public int A00;
    public int A01;
    public InterfaceC56105Rw5 A02;
    public C54650RHa A03;
    public byte[] A04;

    @Override // p000X.InterfaceC56105Rw5
    public Map BAo() {
        return this.A02.BAo();
    }

    @Override // p000X.InterfaceC56105Rw5
    public Uri BME() {
        return this.A02.BME();
    }

    @Override // p000X.InterfaceC56105Rw5
    public long CfB(C53717QYy c53717QYy) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56105Rw5
    public void close() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        long jMax;
        long j;
        int i3 = this.A00;
        if (i3 == 0) {
            InterfaceC56105Rw5 interfaceC56105Rw5 = this.A02;
            byte[] bArr2 = this.A04;
            if (interfaceC56105Rw5.read(bArr2, 0, 1) != -1) {
                int i4 = (bArr2[0] & 255) << 4;
                if (i4 != 0) {
                    byte[] bArr3 = new byte[i4];
                    int i5 = i4;
                    int i6 = 0;
                    while (i5 > 0) {
                        int i7 = interfaceC56105Rw5.read(bArr3, i6, i5);
                        if (i7 != -1) {
                            i6 += i7;
                            i5 -= i7;
                        }
                    }
                    while (true) {
                        if (i4 <= 0) {
                            break;
                        }
                        int i8 = i4 - 1;
                        if (bArr3[i8] == 0) {
                            i4 = i8;
                        } else {
                            C54650RHa c54650RHa = this.A03;
                            C6OJ c6oj = new C6OJ(bArr3, i4);
                            if (c54650RHa.A04) {
                                RIF rif = c54650RHa.A0C;
                                Map map = RIF.A0e;
                                long jMax2 = Long.MIN_VALUE;
                                int i9 = 0;
                                while (true) {
                                    C54676RIa[] c54676RIaArr = rif.A0Y;
                                    if (i9 >= c54676RIaArr.length) {
                                        break;
                                    }
                                    C54676RIa c54676RIa = c54676RIaArr[i9];
                                    synchronized (c54676RIa) {
                                        j = c54676RIa.A05;
                                    }
                                    jMax2 = Math.max(jMax2, j);
                                    i9++;
                                }
                                jMax = Math.max(jMax2, c54650RHa.A00);
                            } else {
                                jMax = c54650RHa.A00;
                            }
                            int iA05 = c6oj.A05();
                            InterfaceC56102Rvs interfaceC56102Rvs = c54650RHa.A02;
                            AbstractC116205dI.A01(interfaceC56102Rvs);
                            interfaceC56102Rvs.CtJ(c6oj, iA05);
                            interfaceC56102Rvs.CtU(null, 1, iA05, 0, jMax);
                            c54650RHa.A04 = true;
                        }
                    }
                }
                i3 = this.A01;
                this.A00 = i3;
            }
            return -1;
        }
        int i10 = this.A02.read(bArr, i, Math.min(i3, i2));
        if (i10 != -1) {
            this.A00 -= i10;
        }
        return i10;
    }
}
