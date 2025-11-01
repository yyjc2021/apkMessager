package p000X;

import com.facebook.common.dextricks.Constants;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.RHr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54667RHr implements InterfaceC55963RtL {
    public boolean A00;
    public final RJ6 A02 = new RJ6(null, 0, "audio/ac4");
    public final C6OJ A01 = AbstractC50863Ofy.A0R(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);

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
        int i = interfaceC56108Rw8.read(c6oj.A02, 0, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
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

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r12.Cs1();
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        if ((r5 - r2) >= 8192) goto L31;
     */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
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
                interfaceC56108Rw8.Cgq(c6ojA0R.A02, 0, 7);
                c6ojA0R.A0X(0);
                int iA0G = c6ojA0R.A0G();
                if (iA0G != 44096 && iA0G != 44097) {
                    break;
                }
                i3++;
                if (i3 < 4) {
                    byte[] bArr = c6ojA0R.A02;
                    if (bArr.length < 7) {
                        break loop1;
                    }
                    int i4 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    int i5 = 4;
                    if (i4 == 65535) {
                        i4 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                        i5 = 7;
                    }
                    if (iA0G == 44097) {
                        i5 += 2;
                    }
                    int i6 = i4 + i5;
                    if (i6 == -1) {
                        break loop1;
                    }
                    interfaceC56108Rw8.A81(i6 - 7);
                } else {
                    return true;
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
