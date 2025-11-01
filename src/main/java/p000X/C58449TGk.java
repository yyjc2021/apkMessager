package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TGk */
/* loaded from: classes11.dex */
public final class C58449TGk {
    public static final C58449TGk A03;
    public float A00;
    public long A01;
    public long A02;

    static {
        long j = TVs.A01;
        C58449TGk c58449TGk = new C58449TGk();
        c58449TGk.A01 = 4278190080L << 32;
        c58449TGk.A02 = 0L;
        c58449TGk.A00 = 0.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c58449TGk;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58449TGk) {
                long j = this.A01;
                C58449TGk c58449TGk = (C58449TGk) obj;
                long j2 = c58449TGk.A01;
                long j3 = TVs.A01;
                if (j != j2 || this.A02 != c58449TGk.A02 || this.A00 != c58449TGk.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        long j2 = TVs.A01;
        return AbstractC36435HSq.A0B(AnonymousClass002.A01(this.A02, AnonymousClass002.A00(j)), this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC36434HSp.A00(246));
        AbstractC56225RyY.A18(this.A01, sbA0k);
        sbA0k.append(", offset=");
        C58570TUn.A04(this.A02, sbA0k);
        sbA0k.append(", blurRadius=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
