package p000X;

import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RHj */
/* loaded from: classes10.dex */
public final class C54659RHj implements InterfaceC55963RtL {
    public int A00;
    public int A01;
    public long A02;
    public C6OJ A03;
    public InterfaceC56102Rvs A04;
    public InterfaceC55843Rqq A05;
    public List A06;
    public byte[] A07;
    public long[] A08;

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        AbstractC116205dI.A06(AnonymousClass001.A1O(this.A01));
        this.A04 = interfaceC56085Rva.DFQ(0, 3);
        this.A01 = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x000a  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws C152217Ae {
        boolean z;
        QIQ qiq;
        int i = this.A01;
        if (i != 0) {
            z = i != 5;
        }
        AbstractC116205dI.A06(z);
        if (i == 1) {
            long length = interfaceC56108Rw8.getLength();
            int iA00 = length != -1 ? C1TD.A00(length) : 1024;
            if (iA00 > this.A07.length) {
                this.A07 = new byte[iA00];
            }
            this.A00 = 0;
            this.A01 = 2;
            i = 2;
        }
        if (i == 2) {
            byte[] bArrCopyOf = this.A07;
            int length2 = bArrCopyOf.length;
            if (length2 == this.A00) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, length2 + 1024);
                this.A07 = bArrCopyOf;
            }
            int i2 = this.A00;
            int i3 = interfaceC56108Rw8.read(bArrCopyOf, i2, bArrCopyOf.length - i2);
            if (i3 != -1) {
                this.A00 += i3;
            }
            long length3 = interfaceC56108Rw8.getLength();
            if ((length3 != -1 && this.A00 == length3) || i3 == -1) {
                try {
                    long j = this.A02;
                    if (j != -9223372036854775807L) {
                        qiq = new QIQ();
                        qiq.A00 = j;
                        qiq.A01 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        qiq = QIQ.A02;
                    }
                    this.A05.CgV(new C54214QyS(this, 2), qiq, this.A07, 0, this.A00);
                    List list = this.A06;
                    Collections.sort(list);
                    this.A08 = new long[list.size()];
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        this.A08[i4] = ((RKA) list.get(i4)).A00;
                    }
                    this.A07 = Util.A07;
                    this.A01 = 4;
                } catch (RuntimeException e) {
                    throw AbstractC50864Ofz.A0Y("SubtitleParser failed.", e);
                }
            }
        }
        if (this.A01 == 3) {
            long length4 = interfaceC56108Rw8.getLength();
            if (interfaceC56108Rw8.DB0(length4 != -1 ? C1TD.A00(length4) : 1024) == -1) {
                long j2 = this.A02;
                int iA07 = j2 == -9223372036854775807L ? 0 : Util.A07(this.A08, j2, true);
                while (true) {
                    List list2 = this.A06;
                    if (iA07 >= list2.size()) {
                        break;
                    }
                    RKA rka = (RKA) list2.get(iA07);
                    InterfaceC56102Rvs interfaceC56102Rvs = this.A04;
                    AbstractC116205dI.A02(interfaceC56102Rvs);
                    byte[] bArr = rka.A01;
                    int length5 = bArr.length;
                    C6OJ c6oj = this.A03;
                    c6oj.A0Z(bArr, length5);
                    interfaceC56102Rvs.CtJ(c6oj, length5);
                    InterfaceC56102Rvs.A01(this.A04, length5, rka.A00);
                    iA07++;
                }
                this.A01 = 4;
            }
        }
        return this.A01 == 4 ? -1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0009  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CuT(long j, long j2) {
        boolean z;
        int i = this.A01;
        int i2 = 1;
        if (i != 0) {
            z = i != 5;
        }
        AbstractC116205dI.A06(z);
        this.A02 = j2;
        if (i != 2) {
            if (i != 4) {
                return;
            } else {
                i2 = 3;
            }
        }
        this.A01 = i2;
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        return true;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
        if (this.A01 != 5) {
            this.A05.reset();
            this.A01 = 5;
        }
    }
}
