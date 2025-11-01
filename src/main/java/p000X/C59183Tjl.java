package p000X;

import java.io.Serializable;

/* renamed from: X.Tjl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59183Tjl implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("contextMutationArgument", (byte) 12, 1);
    public C56613SLo contextMutationArgument;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.contextMutationArgument != null) {
            abstractC30253EFc.A0y(A00);
            this.contextMutationArgument.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59183Tjl) {
                    C56613SLo c56613SLo = this.contextMutationArgument;
                    boolean zA1S = AnonymousClass001.A1S(c56613SLo);
                    C56613SLo c56613SLo2 = ((C59183Tjl) obj).contextMutationArgument;
                    if (!GTE.A05(c56613SLo, c56613SLo2, zA1S, AnonymousClass001.A1S(c56613SLo2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.contextMutationArgument);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
