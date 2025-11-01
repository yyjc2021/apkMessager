package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0Y implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("pageHMPSState", (byte) 8, 1);
    public FP8 pageHMPSState;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.pageHMPSState == null) {
            throw FEj.A01(this, "Required field 'pageHMPSState' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.pageHMPSState != null) {
            abstractC30253EFc.A0y(A00);
            FP8 fp8 = this.pageHMPSState;
            abstractC30253EFc.A0w(fp8 == null ? 0 : fp8.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0Y) {
                    FP8 fp8 = this.pageHMPSState;
                    boolean zA1S = AnonymousClass001.A1S(fp8);
                    FP8 fp82 = ((H0Y) obj).pageHMPSState;
                    if (!GTE.A06(fp8, fp82, zA1S, AnonymousClass001.A1S(fp82))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.pageHMPSState);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
