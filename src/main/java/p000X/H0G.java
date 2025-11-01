package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0G implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("timestamp", (byte) 8, 1);
    public Integer timestamp;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.timestamp);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0G) {
                    Integer num = this.timestamp;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = ((H0G) obj).timestamp;
                    if (!GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.timestamp);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
