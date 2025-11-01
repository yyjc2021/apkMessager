package p000X;

import java.nio.charset.Charset;
import java.util.List;

/* renamed from: X.RDx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54615RDx implements InterfaceC56031Rud {
    public final C51904PMl A00;

    public C54615RDx(C51904PMl c51904PMl) {
        Charset charset = Qlj.A02;
        this.A00 = c51904PMl;
        c51904PMl.A01 = this;
    }

    public static C54615RDx A00(C51904PMl c51904PMl) {
        C54615RDx c54615RDx = c51904PMl.A01;
        return c54615RDx == null ? new C54615RDx(c51904PMl) : c54615RDx;
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DND(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.A00.A0J(i, ECI.A08(list, i2));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl = this.A00;
        c51904PMl.A0H(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4);
            i3 += 8;
        }
        c51904PMl.A0E(i3);
        while (i2 < list.size()) {
            c51904PMl.A0N(ECI.A08(list, i2));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNE(int i, int i2) throws Pd5 {
        this.A00.A0I(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNF(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!(list instanceof C51901PMi)) {
            if (!z) {
                while (i2 < list.size()) {
                    C51904PMl c51904PMl = this.A00;
                    int iA06 = AbstractC93754aD.A06(list, i2);
                    c51904PMl.A0I(i, (iA06 >> 31) ^ (iA06 + iA06));
                    i2++;
                }
                return;
            }
            C51904PMl c51904PMl2 = this.A00;
            c51904PMl2.A0H(i, 2);
            int iA00 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iA062 = AbstractC93754aD.A06(list, i3);
                iA00 += C51904PMl.A00((iA062 >> 31) ^ (iA062 + iA062));
            }
            c51904PMl2.A0E(iA00);
            while (i2 < list.size()) {
                int iA063 = AbstractC93754aD.A06(list, i2);
                c51904PMl2.A0E((iA063 >> 31) ^ (iA063 + iA063));
                i2++;
            }
            return;
        }
        C51901PMi c51901PMi = (C51901PMi) list;
        if (!z) {
            while (i2 < c51901PMi.size()) {
                C51904PMl c51904PMl3 = this.A00;
                int iA04 = c51901PMi.A04(i2);
                c51904PMl3.A0I(i, (iA04 >> 31) ^ (iA04 + iA04));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl4 = this.A00;
        c51904PMl4.A0H(i, 2);
        int iA002 = 0;
        for (int i4 = 0; i4 < c51901PMi.size(); i4++) {
            int iA042 = c51901PMi.A04(i4);
            iA002 += C51904PMl.A00((iA042 >> 31) ^ (iA042 + iA042));
        }
        c51904PMl4.A0E(iA002);
        while (i2 < c51901PMi.size()) {
            int iA043 = c51901PMi.A04(i2);
            c51904PMl4.A0E((iA043 >> 31) ^ (iA043 + iA043));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNG(int i, long j) throws Pd5 {
        C51904PMl c51904PMl = this.A00;
        c51904PMl.A0K(i, (j >> 63) ^ (j + j));
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNJ(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                C51904PMl c51904PMl = this.A00;
                long jA08 = ECI.A08(list, i2);
                c51904PMl.A0K(i, (jA08 >> 63) ^ (jA08 + jA08));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl2 = this.A00;
        c51904PMl2.A0H(i, 2);
        int iA01 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jA082 = ECI.A08(list, i3);
            iA01 += C51904PMl.A01((jA082 >> 63) ^ (jA082 + jA082));
        }
        c51904PMl2.A0E(iA01);
        while (i2 < list.size()) {
            long jA083 = ECI.A08(list, i2);
            c51904PMl2.A0O((jA083 >> 63) ^ (jA083 + jA083));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    @Deprecated
    public final void DNK(int i) throws Pd5 {
        this.A00.A0H(i, 3);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNL(int i, String str) throws Pd5 {
        this.A00.A0L(i, str);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNM(List list, int i) throws Pd5 {
        int i2 = 0;
        if (!(list instanceof InterfaceC56202Ry3)) {
            while (i2 < list.size()) {
                this.A00.A0L(i, C18N.A0w(list, i2));
                i2++;
            }
            return;
        }
        InterfaceC56202Ry3 interfaceC56202Ry3 = (InterfaceC56202Ry3) list;
        while (i2 < list.size()) {
            Object objDOG = interfaceC56202Ry3.DOG(i2);
            boolean z = objDOG instanceof String;
            C51904PMl c51904PMl = this.A00;
            if (z) {
                c51904PMl.A0L(i, (String) objDOG);
            } else {
                c51904PMl.A0P((RKT) objDOG, i);
            }
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNN(int i, int i2) throws Pd5 {
        this.A00.A0I(i, i2);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNO(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!(list instanceof C51901PMi)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.A00.A0I(i, AbstractC93754aD.A06(list, i2));
                    i2++;
                }
                return;
            }
            C51904PMl c51904PMl = this.A00;
            c51904PMl.A0H(i, 2);
            int iA00 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA00 += C51904PMl.A00(AbstractC93754aD.A06(list, i3));
            }
            c51904PMl.A0E(iA00);
            while (i2 < list.size()) {
                c51904PMl.A0E(AbstractC93754aD.A06(list, i2));
                i2++;
            }
            return;
        }
        C51901PMi c51901PMi = (C51901PMi) list;
        if (!z) {
            while (i2 < c51901PMi.size()) {
                this.A00.A0I(i, c51901PMi.A04(i2));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl2 = this.A00;
        c51904PMl2.A0H(i, 2);
        int iA002 = 0;
        for (int i4 = 0; i4 < c51901PMi.size(); i4++) {
            iA002 += C51904PMl.A00(c51901PMi.A04(i4));
        }
        c51904PMl2.A0E(iA002);
        while (i2 < c51901PMi.size()) {
            c51904PMl2.A0E(c51901PMi.A04(i2));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNP(int i, long j) throws Pd5 {
        this.A00.A0K(i, j);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNQ(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.A00.A0K(i, ECI.A08(list, i2));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl = this.A00;
        c51904PMl.A0H(i, 2);
        int iA01 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA01 += C51904PMl.A01(ECI.A08(list, i3));
        }
        c51904PMl.A0E(iA01);
        while (i2 < list.size()) {
            c51904PMl.A0O(ECI.A08(list, i2));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNm(int i, boolean z) throws Pd5 {
        this.A00.A0M(i, z);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DNy(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.A00.A0M(i, AnonymousClass001.A1U(list.get(i2)));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl = this.A00;
        c51904PMl.A0H(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4);
            i3++;
        }
        c51904PMl.A0E(i3);
        while (i2 < list.size()) {
            c51904PMl.A0B(AnonymousClass001.A1U(list.get(i2)) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DO5(RKT rkt, int i) throws Pd5 {
        this.A00.A0P(rkt, i);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOD(List list, int i) throws Pd5 {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.A00.A0P((RKT) list.get(i2), i);
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOH(int i, double d) throws Pd5 {
        this.A00.A0J(i, Double.doubleToRawLongBits(d));
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DON(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.A00.A0J(i, AbstractC50865Og0.A0I(list, i2));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl = this.A00;
        c51904PMl.A0H(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4);
            i3 += 8;
        }
        c51904PMl.A0E(i3);
        while (i2 < list.size()) {
            c51904PMl.A0N(AbstractC50865Og0.A0I(list, i2));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    @Deprecated
    public final void DOR(int i) throws Pd5 {
        this.A00.A0H(i, 4);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOW(int i, int i2) throws Pd5 {
        this.A00.A0G(i, i2);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOb(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!(list instanceof C51901PMi)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.A00.A0G(i, AbstractC93754aD.A06(list, i2));
                    i2++;
                }
                return;
            }
            C51904PMl c51904PMl = this.A00;
            c51904PMl.A0H(i, 2);
            int iA01 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA01 += C51904PMl.A01(AbstractC93754aD.A06(list, i3));
            }
            c51904PMl.A0E(iA01);
            while (i2 < list.size()) {
                c51904PMl.A0D(AbstractC93754aD.A06(list, i2));
                i2++;
            }
            return;
        }
        C51901PMi c51901PMi = (C51901PMi) list;
        if (!z) {
            while (i2 < c51901PMi.size()) {
                this.A00.A0G(i, c51901PMi.A04(i2));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl2 = this.A00;
        c51904PMl2.A0H(i, 2);
        int iA012 = 0;
        for (int i4 = 0; i4 < c51901PMi.size(); i4++) {
            iA012 += C51904PMl.A01(c51901PMi.A04(i4));
        }
        c51904PMl2.A0E(iA012);
        while (i2 < c51901PMi.size()) {
            c51904PMl2.A0D(c51901PMi.A04(i2));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOd(int i, int i2) throws Pd5 {
        this.A00.A0F(i, i2);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOh(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!(list instanceof C51901PMi)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.A00.A0F(i, AbstractC93754aD.A06(list, i2));
                    i2++;
                }
                return;
            }
            C51904PMl c51904PMl = this.A00;
            c51904PMl.A0H(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                list.get(i4);
                i3 += 4;
            }
            c51904PMl.A0E(i3);
            while (i2 < list.size()) {
                c51904PMl.A0C(AbstractC93754aD.A06(list, i2));
                i2++;
            }
            return;
        }
        C51901PMi c51901PMi = (C51901PMi) list;
        if (!z) {
            while (i2 < c51901PMi.size()) {
                this.A00.A0F(i, c51901PMi.A04(i2));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl2 = this.A00;
        c51904PMl2.A0H(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < c51901PMi.size(); i6++) {
            c51901PMi.A04(i6);
            i5 += 4;
        }
        c51904PMl2.A0E(i5);
        while (i2 < c51901PMi.size()) {
            c51904PMl2.A0C(c51901PMi.A04(i2));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOj(int i, long j) throws Pd5 {
        this.A00.A0J(i, j);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOk(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.A00.A0J(i, ECI.A08(list, i2));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl = this.A00;
        c51904PMl.A0H(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4);
            i3 += 8;
        }
        c51904PMl.A0E(i3);
        while (i2 < list.size()) {
            c51904PMl.A0N(ECI.A08(list, i2));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOl(int i, float f) throws Pd5 {
        this.A00.A0F(i, Float.floatToRawIntBits(f));
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOm(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.A00.A0F(i, Float.floatToRawIntBits(AbstractC50864Ofz.A02(list, i2)));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl = this.A00;
        c51904PMl.A0H(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4);
            i3 += 4;
        }
        c51904PMl.A0E(i3);
        while (i2 < list.size()) {
            c51904PMl.A0C(Float.floatToRawIntBits(AbstractC50864Ofz.A02(list, i2)));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOo(InterfaceC55988Rtp interfaceC55988Rtp, Object obj, int i) {
        C51904PMl c51904PMl = this.A00;
        c51904PMl.A0H(i, 3);
        interfaceC55988Rtp.DOX(c51904PMl.A01, obj);
        c51904PMl.A0H(i, 4);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOp(int i, int i2) throws Pd5 {
        this.A00.A0G(i, i2);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOq(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!(list instanceof C51901PMi)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.A00.A0G(i, AbstractC93754aD.A06(list, i2));
                    i2++;
                }
                return;
            }
            C51904PMl c51904PMl = this.A00;
            c51904PMl.A0H(i, 2);
            int iA01 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA01 += C51904PMl.A01(AbstractC93754aD.A06(list, i3));
            }
            c51904PMl.A0E(iA01);
            while (i2 < list.size()) {
                c51904PMl.A0D(AbstractC93754aD.A06(list, i2));
                i2++;
            }
            return;
        }
        C51901PMi c51901PMi = (C51901PMi) list;
        if (!z) {
            while (i2 < c51901PMi.size()) {
                this.A00.A0G(i, c51901PMi.A04(i2));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl2 = this.A00;
        c51904PMl2.A0H(i, 2);
        int iA012 = 0;
        for (int i4 = 0; i4 < c51901PMi.size(); i4++) {
            iA012 += C51904PMl.A01(c51901PMi.A04(i4));
        }
        c51904PMl2.A0E(iA012);
        while (i2 < c51901PMi.size()) {
            c51904PMl2.A0D(c51901PMi.A04(i2));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOr(int i, long j) throws Pd5 {
        this.A00.A0K(i, j);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOs(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.A00.A0K(i, ECI.A08(list, i2));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl = this.A00;
        c51904PMl.A0H(i, 2);
        int iA01 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA01 += C51904PMl.A01(ECI.A08(list, i3));
        }
        c51904PMl.A0E(iA01);
        while (i2 < list.size()) {
            c51904PMl.A0O(ECI.A08(list, i2));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOt(InterfaceC55988Rtp interfaceC55988Rtp, Object obj, int i) {
        InterfaceC56188Rxm interfaceC56188Rxm = (InterfaceC56188Rxm) obj;
        C51904PMl c51904PMl = this.A00;
        c51904PMl.A0E((i << 3) | 2);
        c51904PMl.A0E(((AbstractC54610RDs) interfaceC56188Rxm).A0I(interfaceC55988Rtp));
        interfaceC55988Rtp.DOX(c51904PMl.A01, interfaceC56188Rxm);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOv(int i, int i2) throws Pd5 {
        this.A00.A0F(i, i2);
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOw(List list, int i, boolean z) throws Pd5 {
        int i2 = 0;
        if (!(list instanceof C51901PMi)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.A00.A0F(i, AbstractC93754aD.A06(list, i2));
                    i2++;
                }
                return;
            }
            C51904PMl c51904PMl = this.A00;
            c51904PMl.A0H(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                list.get(i4);
                i3 += 4;
            }
            c51904PMl.A0E(i3);
            while (i2 < list.size()) {
                c51904PMl.A0C(AbstractC93754aD.A06(list, i2));
                i2++;
            }
            return;
        }
        C51901PMi c51901PMi = (C51901PMi) list;
        if (!z) {
            while (i2 < c51901PMi.size()) {
                this.A00.A0F(i, c51901PMi.A04(i2));
                i2++;
            }
            return;
        }
        C51904PMl c51904PMl2 = this.A00;
        c51904PMl2.A0H(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < c51901PMi.size(); i6++) {
            c51901PMi.A04(i6);
            i5 += 4;
        }
        c51904PMl2.A0E(i5);
        while (i2 < c51901PMi.size()) {
            c51904PMl2.A0C(c51901PMi.A04(i2));
            i2++;
        }
    }

    @Override // p000X.InterfaceC56031Rud
    public final void DOy(int i, long j) throws Pd5 {
        this.A00.A0J(i, j);
    }
}
