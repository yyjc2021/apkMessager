package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.RHx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54673RHx implements InterfaceC55963RtL {
    public long A00;
    public InterfaceC56085Rva A01;
    public boolean A02;
    public long A03;
    public boolean A04;
    public final C133336Oj A05;
    public final C6OJ A06;
    public final RJC A07;
    public final C6OJ A08;

    public C54673RHx(int i) {
        this.A07 = new RJC(true, null, 0, "audio/mp4a-latm");
        this.A08 = AbstractC50863Ofy.A0R(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
        this.A00 = -1L;
        C6OJ c6ojA0R = AbstractC50863Ofy.A0R(10);
        this.A06 = c6ojA0R;
        this.A05 = new C133336Oj(c6ojA0R.A02);
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A01 = interfaceC56085Rva;
        this.A07.AM5(interfaceC56085Rva, new C53979QkH(Integer.MIN_VALUE, 0, 1));
        interfaceC56085Rva.ARX();
    }

    @Override // p000X.InterfaceC55963RtL
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws C152217Ae {
        AbstractC116205dI.A02(this.A01);
        C6OJ c6oj = this.A08;
        int i = interfaceC56108Rw8.read(c6oj.A02, 0, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
        boolean zA1P = AnonymousClass001.A1P(i, -1);
        if (!this.A02) {
            this.A01.CuW(new RIS(-9223372036854775807L));
            this.A02 = true;
        }
        if (zA1P) {
            return -1;
        }
        c6oj.A0X(0);
        c6oj.A0W(i);
        if (!this.A04) {
            this.A07.A09 = this.A03;
            this.A04 = true;
        }
        this.A07.AHt(c6oj);
        return 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        this.A04 = false;
        this.A07.CuS();
        this.A03 = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        C6OJ c6oj;
        int i = 0;
        while (true) {
            c6oj = this.A06;
            interfaceC56108Rw8.Cgq(c6oj.A02, 0, 10);
            c6oj.A0X(0);
            if (c6oj.A0D() != 4801587) {
                break;
            }
            c6oj.A0Y(3);
            int iA0A = c6oj.A0A();
            i += iA0A + 10;
            interfaceC56108Rw8.A81(iA0A);
        }
        interfaceC56108Rw8.Cs1();
        interfaceC56108Rw8.A81(i);
        if (this.A00 == -1) {
            this.A00 = i;
        }
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        do {
            interfaceC56108Rw8.Cgq(c6oj.A02, 0, 2);
            c6oj.A0X(0);
            if ((c6oj.A0G() & 65526) != 65520) {
                i2++;
                interfaceC56108Rw8.Cs1();
                interfaceC56108Rw8.A81(i2);
                i3 = 0;
                i4 = 0;
            } else {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                InterfaceC56108Rw8.A01(c6oj, interfaceC56108Rw8, 4);
                C133336Oj c133336Oj = this.A05;
                c133336Oj.A06(14);
                int iA03 = c133336Oj.A03(13);
                if (iA03 > 6) {
                    interfaceC56108Rw8.A81(iA03 - 6);
                    i4 += iA03;
                }
            }
        } while (i2 - i < 8192);
        return false;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }

    public C54673RHx() {
        this(0);
    }
}
