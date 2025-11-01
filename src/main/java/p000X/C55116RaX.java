package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: X.RaX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55116RaX implements InterfaceC55990Rtr {
    public static final List A06 = AbstractC54088QoN.A06("connection", ConstantsKt.DEVICE_ID_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List A07 = AbstractC54088QoN.A06("connection", ConstantsKt.DEVICE_ID_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public PhG A00;
    public C55484Rie A01;
    public C52797PtX A02;
    public RJX A03;
    public volatile C53781Qb3 A04;
    public volatile boolean A05;

    @Override // p000X.InterfaceC55990Rtr
    public C55484Rie AHp() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55990Rtr
    public InterfaceC56201Ry2 ALc(QON qon) {
        return this.A04.A01();
    }

    @Override // p000X.InterfaceC55990Rtr
    public void AUl() {
        this.A04.A01().close();
    }

    @Override // p000X.InterfaceC55990Rtr
    public void AV8() {
        this.A03.A0H.A01();
    }

    @Override // p000X.InterfaceC55990Rtr
    public InterfaceC56200Ry1 Cfw(RJO rjo) {
        return this.A04.A09;
    }

    @Override // p000X.InterfaceC55990Rtr
    public QZ0 Cl1(boolean z) throws NumberFormatException, IOException {
        Deque deque;
        Qm5 qm5;
        C53781Qb3 c53781Qb3 = this.A04;
        synchronized (c53781Qb3) {
            C55494Rio c55494Rio = c53781Qb3.A0A;
            c55494Rio.A07();
            while (true) {
                try {
                    deque = c53781Qb3.A06;
                    if (!deque.isEmpty() || c53781Qb3.A03 != null) {
                        break;
                    }
                    try {
                        c53781Qb3.wait();
                    } catch (InterruptedException unused) {
                        AnonymousClass001.A16();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    c55494Rio.A0A();
                    throw th;
                }
            }
            c55494Rio.A0A();
            if (deque.isEmpty()) {
                IOException iOException = c53781Qb3.A02;
                if (iOException == null) {
                    throw new C52148Pcz(c53781Qb3.A03);
                }
                throw iOException;
            }
            qm5 = (Qm5) deque.removeFirst();
        }
        PhG phG = this.A00;
        QQW qqw = new QQW();
        int length = qm5.A00.length / 2;
        C53545QNk c53545QNkA00 = null;
        for (int i = 0; i < length; i++) {
            String[] strArr = qm5.A00;
            int i2 = i * 2;
            String str = strArr[i2];
            String str2 = strArr[i2 + 1];
            if (str.equals(":status")) {
                c53545QNkA00 = C53545QNk.A00(AbstractC10760Rg.A0Z("HTTP/1.1 ", str2));
            } else if (!A07.contains(str)) {
                qqw.A01(str, str2);
            }
        }
        if (c53545QNkA00 == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        QZ0 qz0 = new QZ0();
        qz0.A06 = phG;
        qz0.A00 = c53545QNkA00.A00;
        qz0.A03 = c53545QNkA00.A01;
        qz0.A05 = Qm5.A00(new Qm5(qqw));
        if (z && qz0.A00 == 100) {
            return null;
        }
        return qz0;
    }

    @Override // p000X.InterfaceC55990Rtr
    public long Cr5(RJO rjo) {
        C111865Md c111865Md = AbstractC53965Qk1.A00;
        String strA04 = rjo.A05.A04("Content-Length");
        if (strA04 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA04);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a3 A[PHI: r2
      0x01a3: PHI (r2v18 int) = (r2v17 int), (r2v21 int) binds: [B:75:0x0198, B:143:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a8 A[Catch: all -> 0x02a5, TryCatch #1 {all -> 0x02a5, blocks: (B:39:0x00f2, B:41:0x00f6, B:43:0x00fc, B:45:0x0106, B:46:0x0109, B:47:0x0115, B:50:0x011e, B:52:0x0138, B:56:0x0144, B:58:0x0152, B:60:0x015c, B:65:0x0166, B:67:0x016f, B:69:0x017b, B:71:0x0187, B:73:0x018f, B:74:0x0195, B:86:0x01cb, B:87:0x01d3, B:89:0x01dc, B:90:0x01ed, B:95:0x0223, B:91:0x01f0, B:93:0x0200, B:94:0x0211, B:80:0x01a8, B:82:0x01b4, B:84:0x01bc, B:85:0x01c5, B:76:0x019a, B:96:0x0227, B:100:0x023a, B:101:0x023d, B:103:0x024a, B:106:0x0251, B:109:0x0260, B:119:0x029e, B:120:0x02a4), top: B:133:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01dc A[Catch: all -> 0x02a5, TryCatch #1 {all -> 0x02a5, blocks: (B:39:0x00f2, B:41:0x00f6, B:43:0x00fc, B:45:0x0106, B:46:0x0109, B:47:0x0115, B:50:0x011e, B:52:0x0138, B:56:0x0144, B:58:0x0152, B:60:0x015c, B:65:0x0166, B:67:0x016f, B:69:0x017b, B:71:0x0187, B:73:0x018f, B:74:0x0195, B:86:0x01cb, B:87:0x01d3, B:89:0x01dc, B:90:0x01ed, B:95:0x0223, B:91:0x01f0, B:93:0x0200, B:94:0x0211, B:80:0x01a8, B:82:0x01b4, B:84:0x01bc, B:85:0x01c5, B:76:0x019a, B:96:0x0227, B:100:0x023a, B:101:0x023d, B:103:0x024a, B:106:0x0251, B:109:0x0260, B:119:0x029e, B:120:0x02a4), top: B:133:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f0 A[Catch: all -> 0x02a5, TryCatch #1 {all -> 0x02a5, blocks: (B:39:0x00f2, B:41:0x00f6, B:43:0x00fc, B:45:0x0106, B:46:0x0109, B:47:0x0115, B:50:0x011e, B:52:0x0138, B:56:0x0144, B:58:0x0152, B:60:0x015c, B:65:0x0166, B:67:0x016f, B:69:0x017b, B:71:0x0187, B:73:0x018f, B:74:0x0195, B:86:0x01cb, B:87:0x01d3, B:89:0x01dc, B:90:0x01ed, B:95:0x0223, B:91:0x01f0, B:93:0x0200, B:94:0x0211, B:80:0x01a8, B:82:0x01b4, B:84:0x01bc, B:85:0x01c5, B:76:0x019a, B:96:0x0227, B:100:0x023a, B:101:0x023d, B:103:0x024a, B:106:0x0251, B:109:0x0260, B:119:0x029e, B:120:0x02a4), top: B:133:0x00f2 }] */
    @Override // p000X.InterfaceC55990Rtr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DMW(QON qon) throws IOException {
        int i;
        C53781Qb3 c53781Qb3;
        boolean z;
        int i2;
        int iIntValue;
        int i3;
        int i4;
        int i5;
        if (this.A04 == null) {
            boolean zA1S = AnonymousClass001.A1S(qon.A04);
            Qm5 qm5 = qon.A02;
            int length = qm5.A00.length / 2;
            ArrayList arrayListA0u = AnonymousClass001.A0u(length + 4);
            arrayListA0u.add(new C53918Qir(qon.A00, C53918Qir.A06));
            C111865Md c111865Md = C53918Qir.A07;
            C54056QnG c54056QnG = qon.A03;
            String strA07 = c54056QnG.A07();
            String strA08 = c54056QnG.A08();
            if (strA08 != null) {
                strA07 = AbstractC10760Rg.A0b(strA07, strA08, '?');
            }
            arrayListA0u.add(new C53918Qir(strA07, c111865Md));
            String strA04 = qm5.A04("Host");
            if (strA04 != null) {
                arrayListA0u.add(new C53918Qir(strA04, C53918Qir.A05));
            }
            arrayListA0u.add(new C53918Qir(c54056QnG.A04, C53918Qir.A08));
            for (int i6 = 0; i6 < length; i6++) {
                String lowerCase = qm5.A00[i6 * 2].toLowerCase(Locale.US);
                if (!A06.contains(lowerCase) || (lowerCase.equals("te") && qm5.A00[(i6 * 2) + 1].equals("trailers"))) {
                    arrayListA0u.add(AbstractC50865Og0.A1A(lowerCase, qm5.A00[(i6 * 2) + 1]));
                }
            }
            RJX rjx = this.A03;
            boolean z2 = !zA1S;
            RJU rju = rjx.A0H;
            synchronized (rju) {
                synchronized (rjx) {
                    try {
                        if (rjx.A01 > 1073741823) {
                            RJX.A01(PfW.REFUSED_STREAM, rjx);
                        }
                        if (rjx.A0M) {
                            throw new Pcs();
                        }
                        i = rjx.A01;
                        rjx.A01 = i + 2;
                        c53781Qb3 = new C53781Qb3(null, rjx, i, z2, false);
                        if (!zA1S || rjx.A03 == 0) {
                            z = true;
                        } else {
                            z = false;
                            if (c53781Qb3.A00 == 0) {
                            }
                        }
                        if (c53781Qb3.A07()) {
                            C18N.A1M(c53781Qb3, rjx.A0B, i);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    if (rju.A05) {
                        throw AnonymousClass001.A0H("closed");
                    }
                    C53872Qhj c53872Qhj = rju.A01;
                    if (c53872Qhj.A06) {
                        int i7 = c53872Qhj.A04;
                        if (i7 < c53872Qhj.A02) {
                            C53872Qhj.A01(c53872Qhj, i7, 31, 32);
                        }
                        c53872Qhj.A06 = false;
                        c53872Qhj.A04 = Integer.MAX_VALUE;
                        C53872Qhj.A01(c53872Qhj, c53872Qhj.A02, 31, 32);
                    }
                    int size = arrayListA0u.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        C53918Qir c53918Qir = (C53918Qir) arrayListA0u.get(i8);
                        C111865Md c111865MdA0B = c53918Qir.A01.A0B();
                        C111865Md c111865Md2 = c53918Qir.A02;
                        Integer num = (Integer) QVG.A00.get(c111865MdA0B);
                        if (num != null) {
                            iIntValue = num.intValue() + 1;
                            if (iIntValue <= 1 || iIntValue >= 8) {
                                i2 = iIntValue;
                            } else {
                                C53918Qir[] c53918QirArr = QVG.A01;
                                if (!AbstractC57752iI.A00(c53918QirArr[iIntValue - 1].A02, c111865Md2)) {
                                    if (AbstractC57752iI.A00(c53918QirArr[iIntValue].A02, c111865Md2)) {
                                        int i9 = iIntValue + 1;
                                        i2 = iIntValue;
                                        iIntValue = i9;
                                        if (i9 == -1) {
                                        }
                                        if (iIntValue == -1) {
                                            if (i2 != -1) {
                                                c53872Qhj.A05.DME(64);
                                                C53872Qhj.A02(c53872Qhj, c111865MdA0B);
                                            } else {
                                                C111865Md c111865Md3 = C53918Qir.A03;
                                                if (!c111865MdA0B.A0D(c111865Md3, c111865Md3.A06()) || C53918Qir.A05.equals(c111865MdA0B)) {
                                                    C53872Qhj.A01(c53872Qhj, i2, 63, 64);
                                                } else {
                                                    C53872Qhj.A01(c53872Qhj, i2, 15, 0);
                                                    C53872Qhj.A02(c53872Qhj, c111865Md2);
                                                }
                                            }
                                            C53872Qhj.A02(c53872Qhj, c111865Md2);
                                            i3 = c53918Qir.A00;
                                            i4 = c53872Qhj.A02;
                                            if (i3 <= i4) {
                                                Arrays.fill(c53872Qhj.A08, (Object) null);
                                                c53872Qhj.A03 = c53872Qhj.A08.length - 1;
                                                i5 = 0;
                                                c53872Qhj.A01 = 0;
                                            } else {
                                                C53872Qhj.A00(c53872Qhj, (c53872Qhj.A00 + i3) - i4);
                                                int i10 = c53872Qhj.A01 + 1;
                                                C53918Qir[] c53918QirArr2 = c53872Qhj.A08;
                                                int length2 = c53918QirArr2.length;
                                                if (i10 > length2) {
                                                    C53918Qir[] c53918QirArr3 = new C53918Qir[length2 * 2];
                                                    System.arraycopy(c53918QirArr2, 0, c53918QirArr3, length2, length2);
                                                    c53872Qhj.A03 = c53872Qhj.A08.length - 1;
                                                    c53872Qhj.A08 = c53918QirArr3;
                                                    c53918QirArr2 = c53918QirArr3;
                                                }
                                                int i11 = c53872Qhj.A03;
                                                c53872Qhj.A03 = i11 - 1;
                                                c53918QirArr2[i11] = c53918Qir;
                                                c53872Qhj.A01++;
                                                i5 = c53872Qhj.A00 + i3;
                                            }
                                            c53872Qhj.A00 = i5;
                                        }
                                    }
                                }
                                C53872Qhj.A01(c53872Qhj, iIntValue, StringTreeSet.OFFSET_BASE_ENCODING, 128);
                            }
                        } else {
                            i2 = -1;
                        }
                        int length3 = c53872Qhj.A08.length;
                        for (int i12 = c53872Qhj.A03 + 1; i12 < length3; i12++) {
                            if (AbstractC57752iI.A00(c53872Qhj.A08[i12].A01, c111865MdA0B)) {
                                if (AbstractC57752iI.A00(c53872Qhj.A08[i12].A02, c111865Md2)) {
                                    iIntValue = (i12 - c53872Qhj.A03) + 61;
                                    if (iIntValue == -1) {
                                        C53872Qhj.A01(c53872Qhj, iIntValue, StringTreeSet.OFFSET_BASE_ENCODING, 128);
                                    }
                                } else if (i2 == -1) {
                                    i2 = (i12 - c53872Qhj.A03) + 61;
                                }
                            }
                        }
                        if (i2 != -1) {
                        }
                        C53872Qhj.A02(c53872Qhj, c111865Md2);
                        i3 = c53918Qir.A00;
                        i4 = c53872Qhj.A02;
                        if (i3 <= i4) {
                        }
                        c53872Qhj.A00 = i5;
                    }
                    C5MX c5mx = rju.A02;
                    long j = c5mx.A00;
                    int iA09 = AbstractC50863Ofy.A09(rju.A00, j);
                    long j2 = iA09;
                    byte b = j == j2 ? (byte) 4 : (byte) 0;
                    if (z2) {
                        b = (byte) (b | 1);
                    }
                    RJU.A00(rju, (byte) 1, b, i, iA09);
                    rju.A03.DM8(c5mx, j2);
                    if (j > j2) {
                        long j3 = j - j2;
                        while (j3 > 0) {
                            int iA092 = AbstractC50863Ofy.A09(rju.A00, j3);
                            long j4 = iA092;
                            j3 -= j4;
                            byte b2 = 0;
                            if (j3 == 0) {
                                b2 = 4;
                            }
                            RJU.A00(rju, (byte) 9, b2, i, iA092);
                            rju.A03.DM8(rju.A02, j4);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z) {
                rju.A01();
            }
            this.A04 = c53781Qb3;
            boolean z3 = this.A05;
            C53781Qb3 c53781Qb32 = this.A04;
            if (z3) {
                c53781Qb32.A06(PfW.CANCEL);
                throw AnonymousClass001.A0H("Canceled");
            }
            C55494Rio c55494Rio = c53781Qb32.A0A;
            long j5 = this.A02.A02;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c55494Rio.A04(timeUnit, j5);
            this.A04.A0B.A04(timeUnit, r4.A03);
        }
    }

    @Override // p000X.InterfaceC55990Rtr
    public void cancel() {
        this.A05 = true;
        if (this.A04 != null) {
            this.A04.A06(PfW.CANCEL);
        }
    }
}
