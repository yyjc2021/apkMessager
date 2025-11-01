package p000X;

/* loaded from: classes11.dex */
public abstract class TIF {
    public static void A00(AbstractC30253EFc abstractC30253EFc, byte b) {
        A01(abstractC30253EFc, b, Integer.MAX_VALUE);
    }

    public static void A01(AbstractC30253EFc abstractC30253EFc, byte b, int i) {
        if (i <= 0) {
            throw new C79233mE("Maximum skip depth exceeded");
        }
        if (b == 2) {
            abstractC30253EFc.A16();
            return;
        }
        if (b == 3) {
            abstractC30253EFc.A0c();
            return;
        }
        if (b == 4) {
            abstractC30253EFc.A0d();
            return;
        }
        if (b == 6) {
            abstractC30253EFc.A0m();
            return;
        }
        if (b == 8) {
            abstractC30253EFc.A0f();
            return;
        }
        if (b == 19) {
            abstractC30253EFc.A0e();
            return;
        }
        int i2 = 0;
        switch (b) {
            case 10:
                abstractC30253EFc.A0g();
                return;
            case 11:
                abstractC30253EFc.A17();
                return;
            case 12:
                abstractC30253EFc.A0o();
                while (true) {
                    byte b2 = abstractC30253EFc.A0h().A00;
                    if (b2 == 0) {
                        abstractC30253EFc.A0p();
                        return;
                    }
                    A01(abstractC30253EFc, b2, i - 1);
                }
            case 13:
                C56341S1p c56341S1pA0j = abstractC30253EFc.A0j();
                while (true) {
                    int i3 = c56341S1pA0j.A02;
                    if (i3 < 0) {
                        AbstractC30253EFc.A0E();
                        break;
                    } else {
                        if (i2 >= i3) {
                            return;
                        }
                        int i4 = i - 1;
                        A01(abstractC30253EFc, c56341S1pA0j.A00, i4);
                        A01(abstractC30253EFc, c56341S1pA0j.A01, i4);
                        i2++;
                    }
                }
            case 14:
                C8NL c8nlA0k = abstractC30253EFc.A0k();
                while (true) {
                    int i5 = c8nlA0k.A01;
                    if (i5 < 0) {
                        AbstractC30253EFc.A0F();
                        break;
                    } else {
                        if (i2 >= i5) {
                            return;
                        }
                        A01(abstractC30253EFc, c8nlA0k.A00, i - 1);
                        i2++;
                    }
                }
            case 15:
                C83453u7 c83453u7A0i = abstractC30253EFc.A0i();
                while (true) {
                    int i6 = c83453u7A0i.A01;
                    if (i6 < 0) {
                        AbstractC30253EFc.A0D();
                        break;
                    } else {
                        if (i2 >= i6) {
                            return;
                        }
                        A01(abstractC30253EFc, c83453u7A0i.A00, i - 1);
                        i2++;
                    }
                }
            default:
                throw new FEj(1, AbstractC10760Rg.A0V("Invalid type encountered during skipping: ", b));
        }
        throw C0RU.createAndThrow();
    }
}
