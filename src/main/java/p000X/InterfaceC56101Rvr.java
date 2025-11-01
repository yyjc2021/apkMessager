package p000X;

import java.util.Collections;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rvr */
/* loaded from: classes10.dex */
public interface InterfaceC56101Rvr {
    public static final QHj A00;
    public static final QHj A01;

    @Deprecated
    public static final QHj A02;
    public static final QHj A09;
    public static final QHj A0A;
    public static final QHj A0B;
    public static final QHj A0C;
    public static final QHj A0D;
    public static final QHj A0E;
    public static final QHj A0F;
    public static final QHj A0G;
    public static final QHj A0H;
    public static final QHj A0M;
    public static final QHj A0N;
    public static final QHj A0S;
    public static final QHj A0T;
    public static final QHj A0V;
    public static final QHj A0X;
    public static final QHj A0Y;
    public static final QHj A0Z;
    public static final QHj A0a;
    public static final QHj A0c;
    public static final QHj A0P = A00(true, 0);
    public static final QHj A0L = A00(false, 1);
    public static final QHj A0I = A00(false, 3);
    public static final QHj A0O = A00(false, 4);
    public static final QHj A0W = A00(false, 5);
    public static final QHj A06 = A00(false, 7);
    public static final QHj A0R = A00(false, 8);
    public static final QHj A0K = A00(false, 33);
    public static final QHj A05 = A00(false, 9);
    public static final QHj A07 = A00(false, 10);
    public static final QHj A08 = A00(false, 31);
    public static final QHj A03 = A00(false, 11);
    public static final QHj A0b = A00(false, 13);
    public static final QHj A0U = A00(false, 16);
    public static final QHj A04 = A00(false, 44);
    public static final QHj A0J = A00(false, 17);
    public static final QHj A0Q = A00(false, 18);

    static {
        PfD pfD = PfD.HIGH;
        A0V = A00(pfD, 19);
        A0c = A00(pfD, 20);
        A0Y = A00(new C54490R7x(), 21);
        A0H = A00(new C54486R7t(), 22);
        A0S = A00(0, 23);
        A01 = A00(AbstractC22354AkF.A0r(), 24);
        A0A = A00(false, 43);
        A00 = A00(false, 45);
        A0T = A00(false, 47);
        C52333Pko c52333Pko = new C52333Pko();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0X = A00(c52333Pko, 48);
        A0F = A00(false, 49);
        A0C = A00(false, 50);
        A0E = A00(false, 51);
        A0D = A00(false, 52);
        A0B = A00(false, 53);
        A0N = A00(false, 54);
        A0M = A00(false, 55);
        A0G = A00(false, 58);
        A0Z = A00(new Q6M(), 59);
        A0a = A00(true, 61);
        A09 = A00(false, 63);
        A02 = A00(Collections.emptyMap(), 12);
    }

    static QHj A00(Object obj, int i) {
        return new QHj(i, obj);
    }

    Object AWK(QHj qHj);
}
