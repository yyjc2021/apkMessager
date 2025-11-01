package p000X;

/* renamed from: X.RHf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54655RHf implements InterfaceC55841Rqo {
    public int A00;
    public C53416QGh A01;
    public Qj0 A02;

    private long A00(InterfaceC56108Rw8 interfaceC56108Rw8) {
        long length;
        long j;
        while (true) {
            long jB55 = interfaceC56108Rw8.B55();
            length = interfaceC56108Rw8.getLength();
            j = length - 6;
            if (jB55 >= j) {
                break;
            }
            Qj0 qj0 = this.A02;
            int i = this.A00;
            C53416QGh c53416QGh = this.A01;
            byte[] bArr = new byte[2];
            interfaceC56108Rw8.Cgq(bArr, 0, 2);
            if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) == i) {
                C6OJ c6ojA0R = AbstractC50863Ofy.A0R(16);
                System.arraycopy(bArr, 0, c6ojA0R.A02, 0, 2);
                byte[] bArr2 = c6ojA0R.A02;
                int i2 = 0;
                do {
                    int iCgo = interfaceC56108Rw8.Cgo(bArr2, i2 + 2, 14 - i2);
                    if (iCgo == -1) {
                        break;
                    }
                    i2 += iCgo;
                } while (i2 < 14);
                c6ojA0R.A0W(i2);
                interfaceC56108Rw8.Cs1();
                interfaceC56108Rw8.A81((int) (jB55 - interfaceC56108Rw8.B6d()));
                if (AbstractC53620QTl.A01(c6ojA0R, c53416QGh, qj0, i)) {
                    break;
                }
            } else {
                interfaceC56108Rw8.Cs1();
                interfaceC56108Rw8.A81((int) (jB55 - interfaceC56108Rw8.B6d()));
            }
            interfaceC56108Rw8.A81(1);
        }
        long jB552 = interfaceC56108Rw8.B55();
        if (jB552 < j) {
            return this.A01.A00;
        }
        interfaceC56108Rw8.A81((int) (length - jB552));
        return this.A02.A09;
    }

    @Override // p000X.InterfaceC55841Rqo
    public /* synthetic */ void CSh() {
    }

    @Override // p000X.InterfaceC55841Rqo
    public C53681QWo CuJ(InterfaceC56108Rw8 interfaceC56108Rw8, long j) {
        long jB6d = interfaceC56108Rw8.B6d();
        long jA00 = A00(interfaceC56108Rw8);
        long jB55 = interfaceC56108Rw8.B55();
        interfaceC56108Rw8.A81(Math.max(6, this.A02.A06));
        long jA002 = A00(interfaceC56108Rw8);
        return (jA00 > j || jA002 <= j) ? jA002 <= j ? new C53681QWo(jA002, interfaceC56108Rw8.B55(), -2) : new C53681QWo(jA00, jB6d, -1) : new C53681QWo(-9223372036854775807L, jB55, 0);
    }
}
