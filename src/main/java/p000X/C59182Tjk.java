package p000X;

import java.io.Serializable;

/* renamed from: X.Tjk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59182Tjk implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("oculusMutation", (byte) 12, 1);
    public C59229TkX oculusMutation;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.oculusMutation != null) {
            abstractC30253EFc.A0y(A00);
            this.oculusMutation.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59182Tjk) {
                    C59229TkX c59229TkX = this.oculusMutation;
                    boolean zA1S = AnonymousClass001.A1S(c59229TkX);
                    C59229TkX c59229TkX2 = ((C59182Tjk) obj).oculusMutation;
                    if (!GTE.A05(c59229TkX, c59229TkX2, zA1S, AnonymousClass001.A1S(c59229TkX2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.oculusMutation);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
