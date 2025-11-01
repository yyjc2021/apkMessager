package p000X;

import java.io.Serializable;

/* loaded from: classes11.dex */
public final class Tk4 implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("payload", (byte) 12, 1);
    public static final C58942lE A01 = ECF.A0z("requestId", (byte) 11, 2);
    public C56614SLp payload;
    public String requestId;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.payload != null) {
            abstractC30253EFc.A0y(A00);
            this.payload.DM3(abstractC30253EFc);
        }
        if (this.requestId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.requestId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof Tk4) {
                    Tk4 tk4 = (Tk4) obj;
                    C56614SLp c56614SLp = this.payload;
                    boolean zA1S = AnonymousClass001.A1S(c56614SLp);
                    C56614SLp c56614SLp2 = tk4.payload;
                    if (GTE.A05(c56614SLp, c56614SLp2, zA1S, AnonymousClass001.A1S(c56614SLp2))) {
                        String str = this.requestId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = tk4.requestId;
                        if (!GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.payload, this.requestId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
