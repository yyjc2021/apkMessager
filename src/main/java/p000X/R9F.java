package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes10.dex */
public final class R9F implements InterfaceC56032Rue {
    public final /* synthetic */ C51383Os8 A00;

    public R9F(C51383Os8 c51383Os8) {
        this.A00 = c51383Os8;
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bq5(int i) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void BqF(C6PD c6pd) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Bw5(String str, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bz2(List list) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bzc(long j, String str, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C1s(C6PD c6pd, String str, List list, long j, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C29() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C3Z(C53860QhX c53860QhX, String str, String str2, String str3, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C6f() {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C6v(String str, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C93(String str, byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C99(C53407QFy c53407QFy) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CAC(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBO(String str, long j, long j2, long j3, long j4) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBn(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBo(String str, byte[] bArr, long j, long j2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CBt(C52648Pqw c52648Pqw) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CFU(Object obj) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CHB(byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CHI(byte[] bArr) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CJb(String str, String str2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKU() {
        C51383Os8 c51383Os8 = this.A00;
        HeroPlayerSetting heroPlayerSetting = C51383Os8.A0A;
        int i = c51383Os8.A07;
        QG4 qg4 = c51383Os8.A04;
        if (qg4 != null) {
            C54037Qmk c54037Qmk = qg4.A00;
            int i2 = c54037Qmk.A00 % 2;
            if (i != c54037Qmk.A01) {
                c54037Qmk.A01 = i;
                if (i == i2) {
                    Iterator it = c54037Qmk.A0A.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC55977Rtd) it.next()).CKU();
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKY(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
        C51383Os8 c51383Os8 = this.A00;
        HeroPlayerSetting heroPlayerSetting = C51383Os8.A0A;
        int i = c51383Os8.A07;
        if (c53860QhX == null) {
            c53860QhX = new C53860QhX();
        }
        c51383Os8.A02 = c53860QhX;
        QG4 qg4 = c51383Os8.A04;
        if (qg4 != null) {
            if (str == null) {
                str = "";
            }
            C54037Qmk c54037Qmk = qg4.A00;
            if (i == c54037Qmk.A00 % 2) {
                if (C54037Qmk.A04(c54037Qmk)) {
                    C54037Qmk.A03(c54037Qmk, str, false);
                }
            } else {
                ConcurrentLinkedQueue concurrentLinkedQueue = c54037Qmk.A0B;
                if (concurrentLinkedQueue.isEmpty()) {
                    return;
                }
                C132016Je c132016Je = (C132016Je) concurrentLinkedQueue.poll();
                C24750yX.A0F(c132016Je);
                C54037Qmk.A01(c132016Je, c54037Qmk, false);
            }
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CKg(EnumC116725e8 enumC116725e8) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKn(C6JP c6jp, float f, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CLy(long j, String str) {
        C131986Jb c131986Jb;
        C51383Os8 c51383Os8 = this.A00;
        HeroPlayerSetting heroPlayerSetting = C51383Os8.A0A;
        int i = c51383Os8.A07;
        QG4 qg4 = c51383Os8.A04;
        if (qg4 != null) {
            C132016Je c132016Je = c51383Os8.A03;
            String str2 = (c132016Je == null || (c131986Jb = c132016Je.A0R) == null) ? null : c131986Jb.A0K;
            boolean z = c51383Os8.A06;
            String str3 = c51383Os8.A05;
            C24750yX.A0G(str3, 3);
            C54037Qmk c54037Qmk = qg4.A00;
            c54037Qmk.A04 = str2;
            int i2 = c54037Qmk.A00;
            if (i == i2 % 2) {
                Iterator it = c54037Qmk.A0A.iterator();
                while (it.hasNext()) {
                    ((InterfaceC55977Rtd) it.next()).CL0();
                }
            } else if (i == (i2 + 1) % 2) {
                Iterator it2 = c54037Qmk.A0A.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC55977Rtd) it2.next()).CHc();
                }
            }
            if (z && C54037Qmk.A04(c54037Qmk)) {
                C54037Qmk.A03(c54037Qmk, str3, true);
            }
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CM7() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CSj(long j, String str) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CVq(C6JQ c6jq, C6JP c6jp, String str, long j, boolean z, boolean z2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CWy(C6JP c6jp, long j, long j2, boolean z, boolean z2, boolean z3) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CX8(QXJ qxj) {
        long j;
        int i;
        C131986Jb c131986Jb;
        C51383Os8 c51383Os8 = this.A00;
        HeroPlayerSetting heroPlayerSetting = C51383Os8.A0A;
        QG4 qg4 = c51383Os8.A04;
        if (qg4 != null) {
            C132016Je c132016Je = c51383Os8.A03;
            String str = (c132016Je == null || (c131986Jb = c132016Je.A0R) == null) ? null : c131986Jb.A0K;
            if (str == null) {
                str = "";
            }
            long j2 = c51383Os8.A00;
            if (qxj != null) {
                j = qxj.A08;
                i = qxj.A03;
            } else {
                j = 0;
                i = 0;
            }
            C118835ih c118835ih = c51383Os8.A08;
            long jA0E = c118835ih.A0E();
            long jA0G = c118835ih.A0G();
            C53860QhX c53860QhX = c51383Os8.A02;
            if (c53860QhX == null) {
                c53860QhX = new C53860QhX();
            }
            String str2 = c51383Os8.A05;
            if (str2 == null) {
                str2 = "";
            }
            C24750yX.A0G(c53860QhX, 7);
            C54037Qmk c54037Qmk = qg4.A00;
            Iterator it = c54037Qmk.A0A.iterator();
            while (it.hasNext()) {
                ((InterfaceC55977Rtd) it.next()).Ce7(c53860QhX, str, str2, i, j2, j, jA0E, jA0G, C54037Qmk.A04(c54037Qmk));
            }
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CXM(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CaF(List list) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cb2(C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, List list, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdM(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdT(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, boolean z, boolean z2) {
        long j;
        int i;
        C131986Jb c131986Jb;
        String str4 = str3;
        C51383Os8 c51383Os8 = this.A00;
        HeroPlayerSetting heroPlayerSetting = C51383Os8.A0A;
        QG4 qg4 = c51383Os8.A04;
        if (qg4 != null) {
            C132016Je c132016Je = c51383Os8.A03;
            String str5 = (c132016Je == null || (c131986Jb = c132016Je.A0R) == null) ? null : c131986Jb.A0K;
            if (str5 == null) {
                str5 = "";
            }
            long j2 = c51383Os8.A00;
            if (qxj != null) {
                j = qxj.A08;
                i = qxj.A03;
            } else {
                j = 0;
                i = 0;
            }
            C118835ih c118835ih = c51383Os8.A08;
            long jA0E = c118835ih.A0E();
            long jA0G = c118835ih.A0G();
            C53860QhX c53860QhX = c51383Os8.A02;
            if (c53860QhX == null) {
                c53860QhX = new C53860QhX();
            }
            if (str3 == null) {
                str4 = "";
            }
            C24750yX.A0G(c53860QhX, 7);
            C54037Qmk c54037Qmk = qg4.A00;
            Iterator it = c54037Qmk.A0A.iterator();
            while (it.hasNext()) {
                ((InterfaceC55977Rtd) it.next()).CdV(c53860QhX, str5, str4, i, j2, j, jA0E, jA0G, C54037Qmk.A04(c54037Qmk));
            }
            if (c54037Qmk.A05) {
                return;
            }
            if (C54037Qmk.A04(c54037Qmk)) {
                C54037Qmk.A03(c54037Qmk, str4, false);
            } else if (c54037Qmk.A08) {
                c54037Qmk.A0D[c54037Qmk.A00 % 2].A00(0L);
            }
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdY(String str, String str2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdf(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdm(C6JP c6jp) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdn() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdo(int i, int i2, float f) {
        C51383Os8 c51383Os8 = this.A00;
        HeroPlayerSetting heroPlayerSetting = C51383Os8.A0A;
        int i3 = c51383Os8.A07;
        QG4 qg4 = c51383Os8.A04;
        if (qg4 != null) {
            P1C p1c = new P1C(i, i2, f);
            C54037Qmk c54037Qmk = qg4.A00;
            c54037Qmk.A0C[i3] = p1c;
            C54037Qmk.A02(c54037Qmk, i3);
            Iterator it = c54037Qmk.A0A.iterator();
            while (it.hasNext()) {
                ((InterfaceC55977Rtd) it.next()).Cds();
            }
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdw(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
        C132016Je c132016Je;
        C51383Os8 c51383Os8 = this.A00;
        HeroPlayerSetting heroPlayerSetting = C51383Os8.A0A;
        c51383Os8.A02 = null;
        c51383Os8.A00 = j;
        QG4 qg4 = c51383Os8.A04;
        if (qg4 != null) {
            C54037Qmk c54037Qmk = qg4.A00;
            if (c54037Qmk.A06) {
                return;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = c54037Qmk.A0B;
            if (concurrentLinkedQueue.isEmpty() || (c132016Je = (C132016Je) concurrentLinkedQueue.poll()) == null) {
                return;
            }
            C54037Qmk.A01(c132016Je, c54037Qmk, false);
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Cdy(C6JP c6jp) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CeX(boolean z, boolean z2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cei(C53860QhX c53860QhX) {
    }

    public R9F() {
    }
}
