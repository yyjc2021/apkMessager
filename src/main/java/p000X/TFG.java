package p000X;

/* loaded from: classes11.dex */
public final class TFG {
    public C42161t3 A00;
    public C56376S3v A01;
    public THH A02;
    public InterfaceC60153UAx A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public static final void A00(AbstractC58722TbZ abstractC58722TbZ, TFG tfg) {
        if (tfg.A06) {
            tfg.A07 = true;
            tfg.A01.A06(abstractC58722TbZ);
            return;
        }
        THH thh = tfg.A02;
        C56376S3v c56376S3v = thh.A00;
        c56376S3v.A04();
        c56376S3v.A06(thh);
        while (true) {
            int i = c56376S3v.A00;
            if (i == 0) {
                return;
            }
            THH thh2 = (THH) c56376S3v.A03(i - 1);
            int i2 = 0;
            while (true) {
                C59779TxW c59779TxW = thh2.A01;
                if (i2 < c59779TxW.A00) {
                    C56435S6j c56435S6j = (C56435S6j) c59779TxW.A01[i2];
                    if (C24750yX.areEqual(c56435S6j.A01, abstractC58722TbZ)) {
                        c59779TxW.A0G(c56435S6j);
                        c56435S6j.A00();
                    } else {
                        c56376S3v.A06(c56435S6j);
                        i2++;
                    }
                }
            }
        }
    }

    public final void A01() {
        if (this.A04) {
            this.A04 = true;
        } else {
            this.A02.A01.A08();
        }
    }
}
