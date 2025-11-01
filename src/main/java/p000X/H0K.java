package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0K implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("sticker_id", (byte) 11, 1);
    public String sticker_id;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.sticker_id != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.sticker_id);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0K) {
                    String str = this.sticker_id;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = ((H0K) obj).sticker_id;
                    if (!GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.sticker_id);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
