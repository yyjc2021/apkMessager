package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.7rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167127rl implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final int A01;
    public final ThreadKey A02;
    public final C167107rj A03;
    public final InterfaceC22130AgG A04;
    public final C4H5 A05;
    public final C47E A06;
    public final C7p1 A07;
    public final InterfaceC44631Kzp A08;
    public final InterfaceC22284Aj4 A09;
    public final C169547w8 A0A;
    public final C167057re A0B;
    public final InterfaceC22143AgT A0C;
    public final InterfaceC22061Aex A0D;
    public final C143536nK A0E;
    public final C169457vz A0F;
    public final C169467w0 A0G;
    public final C145006pl A0H;
    public final InterfaceC90084Ig A0I;
    public final C144636p9 A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;

    public C167127rl(final ThreadKey threadKey, C167107rj c167107rj, InterfaceC22130AgG interfaceC22130AgG, C4H5 c4h5, C47E c47e, InterfaceC44631Kzp interfaceC44631Kzp, InterfaceC22284Aj4 interfaceC22284Aj4, C169547w8 c169547w8, C167057re c167057re, InterfaceC22143AgT interfaceC22143AgT, final InterfaceC22061Aex interfaceC22061Aex, C143536nK c143536nK, C169457vz c169457vz, C169467w0 c169467w0, C145006pl c145006pl, InterfaceC90084Ig interfaceC90084Ig, C144636p9 c144636p9, int i, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(c167057re, 1);
        C24750yX.A0G(interfaceC22130AgG, 2);
        C24750yX.A0G(c143536nK, 3);
        C24750yX.A0G(interfaceC90084Ig, 4);
        C24750yX.A0G(interfaceC22143AgT, 5);
        C24750yX.A0G(c47e, 6);
        C24750yX.A0G(c4h5, 15);
        C24750yX.A0G(interfaceC22284Aj4, 17);
        C24750yX.A0G(threadKey, 20);
        this.A0B = c167057re;
        this.A04 = interfaceC22130AgG;
        this.A0E = c143536nK;
        this.A0I = interfaceC90084Ig;
        this.A0C = interfaceC22143AgT;
        this.A06 = c47e;
        this.A0G = c169467w0;
        this.A0F = c169457vz;
        this.A03 = c167107rj;
        this.A0J = c144636p9;
        this.A0A = c169547w8;
        this.A01 = i;
        this.A05 = c4h5;
        this.A0H = c145006pl;
        this.A09 = interfaceC22284Aj4;
        this.A0L = z;
        this.A0K = z2;
        this.A02 = threadKey;
        this.A08 = interfaceC44631Kzp;
        this.A0M = z3;
        this.A00 = EnumC149266xR.A0c;
        final InterfaceC22061Aex interfaceC22061Aex2 = new InterfaceC22061Aex(interfaceC22061Aex) { // from class: X.7rm
            public final InterfaceC22061Aex A00;

            {
                this.A00 = interfaceC22061Aex;
            }

            @Override // p000X.InterfaceC22061Aex
            public Integer B6r(ThreadKey threadKey2, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
                C24750yX.A0G(interfaceC164647mX, 0);
                C24750yX.A0G(threadKey2, 1);
                C24750yX.A0G(capabilities, 2);
                Integer numB6r = this.A00.B6r(threadKey2, capabilities, interfaceC164647mX);
                C24750yX.A0G(numB6r, 0);
                int iIntValue = numB6r.intValue();
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue != 1) {
                            if (iIntValue != 0) {
                                throw C18N.A16();
                            }
                        }
                    } else if (capabilities.A00(18) || capabilities.A00(139)) {
                        return C0RG.A0N;
                    }
                    return C0RG.A01;
                }
                if (capabilities.A00(18) || capabilities.A00(139)) {
                    return C0RG.A0C;
                }
                return C0RG.A00;
            }
        };
        this.A0D = interfaceC22061Aex2;
        this.A07 = new C7p1(new InterfaceC44631Kzp(threadKey, interfaceC22061Aex2) { // from class: X.7rn
            public final ThreadKey A00;
            public final InterfaceC22061Aex A01;

            {
                this.A00 = threadKey;
                this.A01 = interfaceC22061Aex2;
            }

            @Override // p000X.InterfaceC44631Kzp
            public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i2) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
                return (this.A01.B6r(this.A00, c131016Ek.A01.A00, interfaceC164647mX) == C0RG.A00 || C6EI.A0G(interfaceC164647mX)) ? false : true;
            }
        }, interfaceC44631Kzp);
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        if (!this.A07.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        C169607wF c169607wF = new C169607wF(c44101wk, new C169597wE());
        C167107rj c167107rj = this.A03;
        C169597wE c169597wE = c169607wF.A01;
        c169597wE.A04 = c167107rj;
        BitSet bitSet = c169607wF.A02;
        bitSet.set(0);
        c169597wE.A0B = this.A0C;
        bitSet.set(1);
        c169597wE.A01 = c1gb.makeShallowCopy();
        bitSet.set(3);
        c169597wE.A0C = this.A0D;
        bitSet.set(9);
        c169597wE.A0I = this.A0I;
        bitSet.set(6);
        c169597wE.A09 = this.A0A;
        c169597wE.A0F = this.A0G;
        bitSet.set(4);
        c169597wE.A0E = this.A0F;
        bitSet.set(5);
        c169597wE.A0A = this.A0B;
        bitSet.set(10);
        c169597wE.A05 = this.A04;
        bitSet.set(11);
        c169597wE.A0D = this.A0E;
        bitSet.set(12);
        c169597wE.A0H = interfaceC21908AcS;
        bitSet.set(13);
        c169597wE.A07 = this.A06;
        bitSet.set(15);
        c169597wE.A03 = c6ba;
        bitSet.set(17);
        c169597wE.A0N = true;
        bitSet.set(14);
        c169597wE.A0J = this.A0J;
        c169597wE.A06 = this.A05;
        c169597wE.A00 = this.A01;
        bitSet.set(2);
        c169597wE.A0G = this.A0H;
        c169597wE.A08 = this.A09;
        bitSet.set(8);
        c169597wE.A0L = Boolean.valueOf(this.A0L);
        c169597wE.A0K = Boolean.valueOf(this.A0K);
        bitSet.set(7);
        c169597wE.A0M = this.A0M;
        c169597wE.A02 = this.A02;
        bitSet.set(16);
        AbstractC88894Cm.A05(bitSet, c169607wF.A03, 18);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c169607wF.A0D();
        }
        return c169597wE;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
