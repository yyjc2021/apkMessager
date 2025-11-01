package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1Ib */
/* loaded from: classes2.dex */
public final class C29201Ib extends C4FU implements InterfaceC89204Dz {
    public final AwakeTimeSinceBootClock A00;
    public final C0K3 A01;
    public final C1GL A02;
    public final C1FT A03;
    public final AtomicReference A04 = new AtomicReference();
    public final InterfaceC12750aj A05;
    public final InterfaceC12750aj A06;
    public final C77953jk A07;
    public final Random A08;
    public final InterfaceC12750aj A09;
    public final InterfaceC12750aj A0A;
    public final InterfaceC12750aj A0B;
    public volatile int A0C;
    public volatile int A0D;
    public volatile long A0E;
    public volatile long A0F;
    public volatile C4D9 A0G;
    public volatile InterfaceC88944Cu A0H;
    public volatile C1JV A0I;
    public volatile C4J8 A0J;
    public volatile C31011Qu A0K;

    public C29201Ib(AwakeTimeSinceBootClock awakeTimeSinceBootClock, C0K3 c0k3, C77953jk c77953jk, C1GL c1gl, C1FT c1ft, Random random, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3, InterfaceC12750aj interfaceC12750aj4, InterfaceC12750aj interfaceC12750aj5) {
        this.A01 = c0k3;
        this.A05 = interfaceC12750aj;
        this.A09 = interfaceC12750aj2;
        this.A0B = interfaceC12750aj3;
        this.A0A = interfaceC12750aj4;
        this.A06 = interfaceC12750aj5;
        this.A02 = c1gl;
        this.A03 = c1ft;
        this.A08 = random;
        this.A00 = awakeTimeSinceBootClock;
        this.A07 = c77953jk;
        c0k3.execute(new RunnableC29211Ic(this));
    }

    public void A00(C4D9 c4d9) {
        this.A0G = c4d9;
        long j = this.A0E;
        long j2 = this.A0F;
        int i = this.A0C;
        int i2 = this.A0D;
        if (j != 0) {
            c4d9.AHP(Math.abs(j), i, C18O.A1T((j > 0L ? 1 : (j == 0L ? 0 : -1))));
        }
        if (j2 != 0) {
            c4d9.AHQ(Math.abs(j2), i2, j2 > 0);
        }
    }

    @Override // p000X.C4FU, p000X.C0L7
    public C0LQ Agw() {
        C1LZ c1lz;
        C1JU c1ju = (C1JU) this.A04.get();
        return (c1ju == null || (c1lz = c1ju.A04) == null) ? C77503ip.A00 : c1lz;
    }

    @Override // p000X.C0L7
    public long B0H(int i) {
        C45D c45d;
        if (i == 36322981) {
            return -1L;
        }
        C1JU c1ju = (C1JU) this.A04.get();
        if (this.A0K == null) {
            this.A0K = (C31011Qu) this.A0B.get();
        }
        if (c1ju != null && (c45d = c1ju.A01) != null) {
            return c45d.A03(i);
        }
        if (this.A0J == null) {
            this.A0J = (C4J8) this.A09.get();
        }
        return this.A0J.A00(i);
    }

    @Override // p000X.C0L7
    public long BBe(int i) {
        int i2;
        C1JU c1ju;
        InterfaceC76473fO interfaceC76473fO;
        if (i == 27792138) {
            return AbstractC063205p.A00(1, 3, 1);
        }
        AtomicReference atomicReference = this.A04;
        C1JU c1ju2 = (C1JU) atomicReference.get();
        if (c1ju2 == null) {
            if (this.A0I == null) {
                this.A0I = (C1JV) this.A0A.get();
                if (this.A0I == null) {
                    return AbstractC063205p.A00(-1, 5, 1);
                }
            }
            return AbstractC063205p.A00(this.A0I.A00(i), 3, 1);
        }
        C1JH c1jh = c1ju2.A02;
        int iA03 = c1jh.A03(i);
        C77953jk c77953jk = this.A07;
        if (c77953jk == null || iA03 != -1) {
            int i3 = iA03 != -1 ? 6 : 19;
            i2 = 1;
            c1ju = (C1JU) atomicReference.get();
            if (c1ju != null && (interfaceC76473fO = c1ju.A02.A01) != null) {
                i2 = interfaceC76473fO.get(i, 1);
            }
            return AbstractC063205p.A00(iA03, i3, i2);
        }
        int iA00 = c77953jk.A00(i);
        if (iA00 != -1) {
            return AbstractC063205p.A00(iA00, 11, 1);
        }
        iA03 = c1jh.A00;
        i2 = 1;
        c1ju = (C1JU) atomicReference.get();
        if (c1ju != null) {
            i2 = interfaceC76473fO.get(i, 1);
        }
        return AbstractC063205p.A00(iA03, i3, i2);
    }

    @Override // p000X.C4FU, p000X.C0L7
    public boolean BZ6(int i) {
        C1JU c1ju = (C1JU) this.A04.get();
        return c1ju != null && Arrays.binarySearch(c1ju.A00.A00, i) >= 0;
    }

    @Override // p000X.C4FU, p000X.C0L7
    public boolean Bls(int i) {
        C77953jk c77953jk = this.A07;
        if (c77953jk != null) {
            return c77953jk.A01(i);
        }
        return true;
    }

    @Override // p000X.InterfaceC89204Dz
    public void Cct() {
        this.A04.set(null);
        this.A01.execute(new RunnableC29211Ic(this));
    }

    @Override // p000X.InterfaceC89204Dz
    public void Cd5() {
        this.A04.set(null);
        this.A05.get();
    }

    @Override // p000X.C0L7
    public int Ckb(int i) {
        return C1KN.A00(this.A08, i);
    }

    @Override // p000X.C4FU, p000X.C0L7
    public int CsL(int i, String str) {
        C1JW c1jw;
        AbstractMap abstractMap;
        Number number;
        C1JU c1ju = (C1JU) this.A04.get();
        return (c1ju == null || (c1jw = c1ju.A03) == null || (abstractMap = (AbstractMap) c1jw.A00.get(i)) == null || (number = (Number) abstractMap.get(str)) == null) ? i : number.intValue();
    }
}
