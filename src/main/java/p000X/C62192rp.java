package p000X;

import com.facebook.msys.mci.ExecutionLogger;

/* renamed from: X.2rp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62192rp extends AbstractC63212tX {

    /* renamed from: $t */
    public final int f139$t;
    public final Object A00;

    public C62192rp(Object obj, int i) {
        this.f139$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC63212tX
    public void A02(int i, short s) {
        C1Oq c1Oq;
        C1VX c1vx;
        String str;
        C29321Iv c29321Iv;
        int i2;
        switch (this.f139$t) {
            case 0:
                C1P0 c1p0 = (C1P0) this.A00;
                ((C1SK) C273418w.A0D(c1p0.A04)).A01(c1p0.A0G);
                C1Oq c1Oq2 = (C1Oq) C273418w.A0D(c1p0.A05);
                C1VX c1vx2 = new C1VX();
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                c1vx2.A00 = num;
                c1vx2.A01 = num;
                c1vx2.A03(num);
                c1vx2.A02 = Short.valueOf(s);
                AbstractC63212tX.A00(c1Oq2, c1vx2, c1p0.A00);
                if (c1p0.A02) {
                    C18P.A0v();
                    ((C1SL) C273418w.A0D(c1p0.A08)).A01();
                }
                c1p0.A0X("applock_enabled", ((C1UO) C273418w.A0D(c1p0.A07)).A01());
                C273418w.A0G(c1p0.A0A);
                ExecutionLogger.activeFlowMarkerEnd(544416960);
                C273418w.A0I(c1p0.A09, 544416960);
                ((C1VI) C273418w.A0D(c1p0.A0B)).A01(c1p0.A0F);
                return;
            case 1:
                C1WM c1wm = (C1WM) this.A00;
                ((C1VI) C273418w.A0D(c1wm.A04)).A01(c1wm.A09);
                c1Oq = (C1Oq) C273418w.A0D(c1wm.A02);
                c1vx = new C1VX();
                Integer num2 = C0RG.A01;
                C24750yX.A0G(num2, 0);
                c1vx.A00 = num2;
                Integer num3 = C0RG.A00;
                c1vx.A03(num3);
                C1VX.A01(c1vx, num3, s);
                str = c1wm.A01;
                break;
            case 2:
                C1WN c1wn = (C1WN) this.A00;
                ((C1VI) C273418w.A0D(c1wn.A04)).A01(c1wn.A08);
                c1Oq = (C1Oq) C273418w.A0D(c1wn.A02);
                c1vx = new C1VX();
                Integer num4 = C0RG.A0C;
                C24750yX.A0G(num4, 0);
                c1vx.A00 = num4;
                Integer num5 = C0RG.A00;
                c1vx.A03(num5);
                C1VX.A01(c1vx, num5, s);
                str = c1wn.A01;
                break;
            case 3:
                C31601Vo c31601Vo = (C31601Vo) this.A00;
                C1Oq c1Oq3 = (C1Oq) C273418w.A0D(c31601Vo.A03);
                C1VX c1vx3 = new C1VX();
                Integer num6 = C0RG.A00;
                C24750yX.A0G(num6, 0);
                c1vx3.A00 = num6;
                c1vx3.A03(C0RG.A0C);
                C1VX.A01(c1vx3, num6, s);
                AbstractC63212tX.A00(c1Oq3, c1vx3, c31601Vo.A00);
                ((C1SK) C273418w.A0D(c31601Vo.A02)).A01(c31601Vo.A07);
                C273418w.A0I(c31601Vo.A05, i);
                return;
            case 4:
                C1WP c1wp = (C1WP) this.A00;
                C1Oq c1Oq4 = (C1Oq) C273418w.A0D(c1wp.A03);
                C1VX c1vx4 = new C1VX();
                Integer num7 = C0RG.A01;
                C24750yX.A0G(num7, 0);
                c1vx4.A00 = num7;
                c1vx4.A03(C0RG.A0C);
                C1VX.A01(c1vx4, C0RG.A00, s);
                AbstractC63212tX.A00(c1Oq4, c1vx4, c1wp.A00);
                ((C1SK) C273418w.A0D(c1wp.A02)).A01(c1wp.A07);
                c29321Iv = (C29321Iv) C273418w.A0D(c1wp.A05);
                i2 = 544409900;
                c29321Iv.A05(i2, (short) 2);
                return;
            default:
                C1WR c1wr = (C1WR) this.A00;
                C1Oq c1Oq5 = (C1Oq) C273418w.A0D(c1wr.A02);
                C1VX c1vx5 = new C1VX();
                Integer num8 = C0RG.A0C;
                C24750yX.A0G(num8, 0);
                c1vx5.A00 = num8;
                c1vx5.A03(num8);
                C1VX.A01(c1vx5, C0RG.A00, s);
                AbstractC63212tX.A00(c1Oq5, c1vx5, c1wr.A00);
                ((C1SK) C273418w.A0D(c1wr.A01)).A01(c1wr.A06);
                c29321Iv = (C29321Iv) C273418w.A0D(c1wr.A04);
                i2 = 544419979;
                c29321Iv.A05(i2, (short) 2);
                return;
        }
        AbstractC63212tX.A00(c1Oq, c1vx, str);
    }
}
