package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TFi */
/* loaded from: classes11.dex */
public final class C58436TFi {
    public int A00;
    public Sfz A01;
    public final C59779TxW A02 = C59779TxW.A02(new Sfz[16]);

    public Sfz A00(int i) {
        if (i < 0 || i >= this.A00) {
            throw AbstractC50864Ofz.A0r("Index ", ", size ", i, this.A00);
        }
        Sfz sfz = this.A01;
        if (sfz != null) {
            int i2 = sfz.A01;
            if (i < sfz.A00 + i2 && i2 <= i) {
                return sfz;
            }
        }
        C59779TxW c59779TxW = this.A02;
        Sfz sfz2 = (Sfz) c59779TxW.A01[AbstractC57362Sm2.A00(c59779TxW, i)];
        this.A01 = sfz2;
        return sfz2;
    }

    public final void A01(int i, Object obj) {
        String str;
        if (i < 0) {
            str = "size should be >=0";
        } else {
            if (i == 0) {
                return;
            }
            int i2 = this.A00;
            Sfz sfz = new Sfz();
            sfz.A01 = i2;
            sfz.A00 = i;
            sfz.A02 = obj;
            if (i2 >= 0) {
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = i2 + i;
                this.A02.A0E(sfz);
                return;
            }
            str = "startIndex should be >= 0";
        }
        throw AnonymousClass001.A0L(str);
    }
}
