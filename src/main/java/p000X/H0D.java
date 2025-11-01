package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0D implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("search_str", (byte) 11, 1);
    public String search_str;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.search_str != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.search_str);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0D) {
                    String str = this.search_str;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = ((H0D) obj).search_str;
                    if (!GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.search_str);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
