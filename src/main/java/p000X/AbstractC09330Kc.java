package p000X;

/* renamed from: X.0Kc */
/* loaded from: classes.dex */
public abstract class AbstractC09330Kc {
    public C0PO[] A00;
    public final C0A1 A01;

    public abstract C0A1 A00();

    public abstract void A05(C0PO c0po);

    public abstract void A06(C0PO c0po);

    public final void A01() {
        C0PO[] c0poArr = this.A00;
        if (c0poArr != null) {
            C0PO c0poA0C = c0poArr[0];
            C0PO c0poA0C2 = c0poArr[1];
            if (c0poA0C2 == null) {
                c0poA0C2 = this.A01.A00.A0C(2);
            }
            if (c0poA0C == null) {
                c0poA0C = this.A01.A00.A0C(1);
            }
            A06(C0PO.A02(c0poA0C, c0poA0C2));
            C0PO c0po = this.A00[4];
            if (c0po != null) {
                A03(c0po);
            }
            C0PO c0po2 = this.A00[5];
            if (c0po2 != null) {
                A02(c0po2);
            }
            C0PO c0po3 = this.A00[6];
            if (c0po3 != null) {
                A04(c0po3);
            }
        }
    }

    public void A07(C0PO c0po, int i) {
        char c;
        C0PO[] c0poArr = this.A00;
        if (c0poArr == null) {
            c0poArr = new C0PO[9];
            this.A00 = c0poArr;
        }
        int i2 = 1;
        do {
            if ((i & i2) != 0) {
                char c2 = 1;
                if (i2 != 1) {
                    c = 2;
                    if (i2 != 2) {
                        c2 = 4;
                        if (i2 != 4) {
                            c = '\b';
                            if (i2 == 8) {
                                c2 = 3;
                            } else if (i2 != 16) {
                                if (i2 == 32) {
                                    c2 = 5;
                                } else if (i2 == 64) {
                                    c2 = 6;
                                } else if (i2 == 128) {
                                    c2 = 7;
                                } else if (i2 != 256) {
                                    throw new IllegalArgumentException(AbstractC10760Rg.A0V("type needs to be >= FIRST and <= LAST, type=", i2));
                                }
                            }
                        }
                        c0poArr[c] = c0po;
                    }
                } else {
                    c2 = 0;
                }
                c = c2;
                c0poArr[c] = c0po;
            }
            i2 <<= 1;
        } while (i2 <= 256);
    }

    public AbstractC09330Kc(C0A1 c0a1) {
        this.A01 = c0a1;
    }

    public void A02(C0PO c0po) {
    }

    public void A03(C0PO c0po) {
    }

    public void A04(C0PO c0po) {
    }

    public AbstractC09330Kc() {
        this(new C0A1());
    }
}
