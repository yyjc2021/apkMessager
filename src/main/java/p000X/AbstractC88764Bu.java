package p000X;

/* renamed from: X.4Bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC88764Bu {
    public long A00;
    public long A01;
    public final InterfaceC09520Lc[] A02;
    public final InterfaceC93404Za A03;
    public final InterfaceC93404Za A04;
    public final InterfaceC25060zl A05;
    public final C1FT A06;

    public AbstractC88764Bu(InterfaceC25060zl interfaceC25060zl, C1FT c1ft, InterfaceC09520Lc[] interfaceC09520LcArr) {
        int length;
        this.A02 = interfaceC09520LcArr;
        this.A05 = interfaceC25060zl;
        this.A06 = c1ft;
        if (interfaceC09520LcArr == null || (length = interfaceC09520LcArr.length) == 0) {
            this.A04 = null;
            this.A03 = null;
            this.A00 = 0L;
            this.A01 = 0L;
            return;
        }
        if (length > 64) {
            throw AnonymousClass001.A0q("We support up to 64 listeners");
        }
        if (length > 58 && interfaceC25060zl != null) {
            interfaceC25060zl.DBP(AnonymousClass001.A0L(AbstractC10760Rg.A0i("We are reaching limit of listeners: ", " registered", length)));
        }
        C1HX c1hx = new C1HX(30);
        this.A04 = c1hx;
        C1HX c1hx2 = new C1HX(4);
        this.A03 = c1hx2;
        long j = 1;
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        do {
            int[] iArrA04 = A04(interfaceC09520LcArr[i]);
            if (iArrA04 != null) {
                for (int i2 : iArrA04) {
                    if (i2 == -1) {
                        j2 |= j;
                    } else {
                        if (i2 != -2) {
                            c1hx.put(i2, c1hx.get(i2, 0L) | j);
                        }
                    }
                    j3 |= j;
                }
            }
            i++;
            j <<= 1;
        } while (i < length);
        this.A00 = j2;
        this.A01 = j3;
        long j4 = 1;
        int i3 = 0;
        do {
            int iA03 = A03(interfaceC09520LcArr[i3]);
            if (iA03 != 0) {
                c1hx2.put(iA03, c1hx2.get(iA03, 0L) | j4);
            }
            i3++;
            j4 <<= 1;
        } while (i3 < length);
    }

    public long A01(int i) {
        InterfaceC93404Za interfaceC93404Za = this.A04;
        if (interfaceC93404Za == null || this.A02 == null) {
            return 0L;
        }
        return interfaceC93404Za.get(i, 0L) | this.A01;
    }

    public long A02(int i, int i2) {
        InterfaceC93404Za interfaceC93404Za;
        InterfaceC93404Za interfaceC93404Za2 = this.A04;
        if (interfaceC93404Za2 == null || this.A02 == null || (interfaceC93404Za = this.A03) == null || (i2 & 32) == 32) {
            return 0L;
        }
        return (i2 & 128) == 128 ? interfaceC93404Za.get(i2 & 64, 0L) & interfaceC93404Za2.get(i, 0L) : interfaceC93404Za.get(i2, 0L) | this.A00 | interfaceC93404Za2.get(i, 0L);
    }

    public int A03(InterfaceC09520Lc interfaceC09520Lc) {
        return 0;
    }

    public abstract int[] A04(InterfaceC09520Lc interfaceC09520Lc);
}
