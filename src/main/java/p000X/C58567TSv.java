package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TSv */
/* loaded from: classes11.dex */
public final class C58567TSv {
    public static final long A01;
    public static final C57306Skt[] A02;
    public long A00;

    static {
        C57306Skt c57306Skt = new C57306Skt();
        c57306Skt.A00 = 0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57306Skt c57306Skt2 = new C57306Skt();
        c57306Skt2.A00 = 4294967296L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57306Skt c57306Skt3 = new C57306Skt();
        c57306Skt3.A00 = 8589934592L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = new C57306Skt[]{c57306Skt, c57306Skt2, c57306Skt3};
        A01 = AbstractC58470THr.A00(Float.NaN, 0L);
    }

    public static final float A00(long j) {
        return AbstractC56224RyX.A03(j);
    }

    public static final long A01(long j) {
        return A02[(int) ((j & 1095216660480L) >>> 32)].A00;
    }

    public static String A02(long j) {
        StringBuilder sbA0k;
        String str;
        long jA01 = A01(j);
        if (jA01 == 0) {
            return "Unspecified";
        }
        if (jA01 == 4294967296L) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AbstractC56224RyX.A03(j));
            str = ".sp";
        } else {
            if (jA01 != 8589934592L) {
                return "Invalid";
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AbstractC56224RyX.A03(j));
            str = ".em";
        }
        return AnonymousClass001.A0e(str, sbA0k);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C58567TSv) && this.A00 == ((C58567TSv) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return A02(this.A00);
    }
}
