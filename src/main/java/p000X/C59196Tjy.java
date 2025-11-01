package p000X;

import java.io.Serializable;

/* renamed from: X.Tjy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59196Tjy implements InterfaceC36431HSl, Serializable, Cloneable {
    public C59194Tjw reelsTogetherMutation;
    public C59195Tjx threadCopresenceMutation;
    public static final C58942lE A01 = ECF.A0z("threadCopresenceMutation", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0v("reelsTogetherMutation", (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadCopresenceMutation != null) {
            abstractC30253EFc.A0y(A01);
            this.threadCopresenceMutation.DM3(abstractC30253EFc);
        }
        if (this.reelsTogetherMutation != null) {
            abstractC30253EFc.A0y(A00);
            this.reelsTogetherMutation.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59196Tjy) {
                    C59196Tjy c59196Tjy = (C59196Tjy) obj;
                    C59195Tjx c59195Tjx = this.threadCopresenceMutation;
                    boolean zA1S = AnonymousClass001.A1S(c59195Tjx);
                    C59195Tjx c59195Tjx2 = c59196Tjy.threadCopresenceMutation;
                    if (GTE.A05(c59195Tjx, c59195Tjx2, zA1S, AnonymousClass001.A1S(c59195Tjx2))) {
                        C59194Tjw c59194Tjw = this.reelsTogetherMutation;
                        boolean zA1S2 = AnonymousClass001.A1S(c59194Tjw);
                        C59194Tjw c59194Tjw2 = c59196Tjy.reelsTogetherMutation;
                        if (!GTE.A05(c59194Tjw, c59194Tjw2, zA1S2, AnonymousClass001.A1S(c59194Tjw2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadCopresenceMutation, this.reelsTogetherMutation);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
