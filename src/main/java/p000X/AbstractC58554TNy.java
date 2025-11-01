package p000X;

/* renamed from: X.TNy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58554TNy {
    public static final long A00 = C58567TSv.A01;

    public static final C58740Tbr A00(C58740Tbr c58740Tbr, int i, long j) {
        return A01(c58740Tbr, null, null, null, null, i, Integer.MIN_VALUE, 0, Integer.MIN_VALUE, j);
    }

    public static final C58740Tbr A01(C58740Tbr c58740Tbr, C53587QQa c53587QQa, C53595QQn c53595QQn, C58446TGf c58446TGf, C58447TGg c58447TGg, int i, int i2, int i3, int i4, long j) {
        int i5 = i;
        C53587QQa c53587QQa2 = c53587QQa;
        C58447TGg c58447TGg2 = c58447TGg;
        int i6 = i3;
        int i7 = i4;
        C53595QQn c53595QQn2 = c53595QQn;
        int i8 = i2;
        C58446TGf c58446TGf2 = c58446TGf;
        long j2 = j;
        boolean zA1P = AnonymousClass001.A1P(i5, Integer.MIN_VALUE);
        if (zA1P || i5 == c58740Tbr.A02) {
            C57306Skt[] c57306SktArr = C58567TSv.A02;
            if (((j & 1095216660480L) == 0 || j == c58740Tbr.A04) && ((c58446TGf2 == null || c58446TGf2.equals(c58740Tbr.A07)) && ((i8 == Integer.MIN_VALUE || i8 == c58740Tbr.A03) && ((c53587QQa2 == null || c53587QQa2.equals(c58740Tbr.A05)) && ((c53595QQn2 == null || c53595QQn2.equals(c58740Tbr.A06)) && ((i6 == 0 || i6 == c58740Tbr.A01) && ((i7 == Integer.MIN_VALUE || i7 == c58740Tbr.A00) && (c58447TGg2 == null || c58447TGg2.equals(c58740Tbr.A08))))))))) {
                return c58740Tbr;
            }
        }
        C57306Skt[] c57306SktArr2 = C58567TSv.A02;
        if ((j & 1095216660480L) == 0) {
            j2 = c58740Tbr.A04;
        }
        if (c58446TGf2 == null) {
            c58446TGf2 = c58740Tbr.A07;
        }
        if (zA1P) {
            i5 = c58740Tbr.A02;
        }
        if (i8 == Integer.MIN_VALUE) {
            i8 = c58740Tbr.A03;
        }
        C53587QQa c53587QQa3 = c58740Tbr.A05;
        if (c53587QQa3 != null) {
            if (c53587QQa2 != null) {
                c53587QQa3 = c53587QQa2;
            }
            c53587QQa2 = c53587QQa3;
        }
        if (c53595QQn2 == null) {
            c53595QQn2 = c58740Tbr.A06;
        }
        if (i6 == 0) {
            i6 = c58740Tbr.A01;
        }
        if (i7 == Integer.MIN_VALUE) {
            i7 = c58740Tbr.A00;
        }
        if (c58447TGg2 == null) {
            c58447TGg2 = c58740Tbr.A08;
        }
        return new C58740Tbr(c53587QQa2, c53595QQn2, c58446TGf2, c58447TGg2, i5, i8, i6, i7, j2);
    }
}
