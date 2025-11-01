package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.RHq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54666RHq implements InterfaceC55963RtL {
    public boolean A00;
    public final RJ5 A02 = new RJ5(null, 0, "audio/ac3");
    public final C6OJ A01 = AbstractC50863Ofy.A0R(2786);

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A02.AM5(interfaceC56085Rva, new C53979QkH(Integer.MIN_VALUE, 0, 1));
        interfaceC56085Rva.ARX();
        RIS.A00(interfaceC56085Rva);
    }

    @Override // p000X.InterfaceC55963RtL
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) {
        C6OJ c6oj = this.A01;
        int i = interfaceC56108Rw8.read(c6oj.A02, 0, 2786);
        if (i == -1) {
            return -1;
        }
        c6oj.A0X(0);
        c6oj.A0W(i);
        if (!this.A00) {
            this.A02.A03 = 0L;
            this.A00 = true;
        }
        this.A02.AHt(c6oj);
        return 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        this.A00 = false;
        this.A02.CuS();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if ((r6 - r2) >= 8192) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        r12.Cs1();
        r6 = r6 + 1;
     */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        int iA00;
        C6OJ c6ojA0R = AbstractC50863Ofy.A0R(10);
        int i = 0;
        while (true) {
            InterfaceC56108Rw8.A01(c6ojA0R, interfaceC56108Rw8, 10);
            c6ojA0R.A0X(0);
            if (c6ojA0R.A0D() != 4801587) {
                break;
            }
            c6ojA0R.A0Y(3);
            int iA0A = c6ojA0R.A0A();
            i += iA0A + 10;
            interfaceC56108Rw8.A81(iA0A);
        }
        interfaceC56108Rw8.Cs1();
        interfaceC56108Rw8.A81(i);
        int i2 = i;
        loop1: while (true) {
            int i3 = 0;
            while (true) {
                interfaceC56108Rw8.Cgq(c6ojA0R.A02, 0, 6);
                c6ojA0R.A0X(0);
                if (c6ojA0R.A0G() == 2935) {
                    i3++;
                    if (i3 < 4) {
                        byte[] bArr = c6ojA0R.A02;
                        if (bArr.length >= 6) {
                            if (((bArr[5] & 248) >> 3) > 10) {
                                iA00 = (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
                            } else {
                                byte b = bArr[4];
                                iA00 = QVV.A00((b & 192) >> 6, b & 63);
                            }
                            if (iA00 == -1) {
                                break loop1;
                            }
                            interfaceC56108Rw8.A81(iA00 - 6);
                        } else {
                            break loop1;
                        }
                    } else {
                        return true;
                    }
                } else {
                    break;
                }
            }
            interfaceC56108Rw8.A81(i2);
        }
        return false;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }
}
