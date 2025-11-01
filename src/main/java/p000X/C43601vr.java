package p000X;

/* renamed from: X.1vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43601vr {
    public final C0SJ A01 = new C0SJ(0);
    public final AnonymousClass033 A00 = new AnonymousClass033();

    public static C110505Gb A00(C44C c44c, C43601vr c43601vr, int i) {
        C51862Ro c51862Ro;
        C110505Gb c110505Gb;
        C0SJ c0sj = c43601vr.A01;
        int iA02 = c0sj.A02(c44c);
        if (iA02 >= 0 && (c51862Ro = (C51862Ro) c0sj.A06(iA02)) != null) {
            int i2 = c51862Ro.A00;
            if ((i2 & i) != 0) {
                int i3 = i2 & (i ^ (-1));
                c51862Ro.A00 = i3;
                if (i == 4) {
                    c110505Gb = c51862Ro.A02;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c110505Gb = c51862Ro.A01;
                }
                if ((i3 & 12) == 0) {
                    c0sj.A05(iA02);
                    c51862Ro.A00 = 0;
                    c51862Ro.A02 = null;
                    c51862Ro.A01 = null;
                    C51862Ro.A03.Cmm(c51862Ro);
                }
                return c110505Gb;
            }
        }
        return null;
    }

    public void A01(C110505Gb c110505Gb, C44C c44c) {
        C0SJ c0sj = this.A01;
        C51862Ro c51862Ro = (C51862Ro) c0sj.get(c44c);
        if (c51862Ro == null) {
            c51862Ro = (C51862Ro) C51862Ro.A03.A3k();
            if (c51862Ro == null) {
                c51862Ro = new C51862Ro();
            }
            c0sj.put(c44c, c51862Ro);
        }
        c51862Ro.A01 = c110505Gb;
        c51862Ro.A00 |= 8;
    }

    public void A02(C110505Gb c110505Gb, C44C c44c) {
        C0SJ c0sj = this.A01;
        C51862Ro c51862Ro = (C51862Ro) c0sj.get(c44c);
        if (c51862Ro == null) {
            c51862Ro = (C51862Ro) C51862Ro.A03.A3k();
            if (c51862Ro == null) {
                c51862Ro = new C51862Ro();
            }
            c0sj.put(c44c, c51862Ro);
        }
        c51862Ro.A02 = c110505Gb;
        c51862Ro.A00 |= 4;
    }

    public void A03(C44C c44c) {
        C0SJ c0sj = this.A01;
        C51862Ro c51862Ro = (C51862Ro) c0sj.get(c44c);
        if (c51862Ro == null) {
            c51862Ro = (C51862Ro) C51862Ro.A03.A3k();
            if (c51862Ro == null) {
                c51862Ro = new C51862Ro();
            }
            c0sj.put(c44c, c51862Ro);
        }
        c51862Ro.A00 |= 1;
    }

    public void A04(C44C c44c) {
        C51862Ro c51862Ro = (C51862Ro) this.A01.get(c44c);
        if (c51862Ro != null) {
            c51862Ro.A00 &= -2;
        }
    }

    public void A05(C44C c44c) {
        AnonymousClass033 anonymousClass033 = this.A00;
        int iA01 = anonymousClass033.A01();
        while (true) {
            iA01--;
            if (iA01 < 0) {
                break;
            } else if (c44c == anonymousClass033.A05(iA01)) {
                anonymousClass033.A09(iA01);
                break;
            }
        }
        C51862Ro c51862Ro = (C51862Ro) this.A01.remove(c44c);
        if (c51862Ro != null) {
            c51862Ro.A00 = 0;
            c51862Ro.A02 = null;
            c51862Ro.A01 = null;
            C51862Ro.A03.Cmm(c51862Ro);
        }
    }
}
