package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TGf */
/* loaded from: classes11.dex */
public final class C58446TGf {
    public static final C58446TGf A02;
    public long A00;
    public long A01;

    static {
        long jA01 = AbstractC58470THr.A01(0);
        long jA012 = AbstractC58470THr.A01(0);
        C58446TGf c58446TGf = new C58446TGf();
        c58446TGf.A00 = jA01;
        c58446TGf.A01 = jA012;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c58446TGf;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58446TGf) {
                long j = this.A00;
                C58446TGf c58446TGf = (C58446TGf) obj;
                long j2 = c58446TGf.A00;
                C57306Skt[] c57306SktArr = C58567TSv.A02;
                if (j != j2 || this.A01 != c58446TGf.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        C57306Skt[] c57306SktArr = C58567TSv.A02;
        return AnonymousClass002.A02(this.A01, AnonymousClass002.A00(j));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextIndent(firstLine=");
        AbstractC56225RyY.A19(this.A00, sbA0k);
        sbA0k.append(", restLine=");
        return AnonymousClass001.A0a(C58567TSv.A02(this.A01), sbA0k);
    }
}
