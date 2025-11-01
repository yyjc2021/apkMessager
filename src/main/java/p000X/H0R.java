package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0R implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("serialized_directives", (byte) 11, 1);
    public String serialized_directives;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.serialized_directives != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.serialized_directives);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0R) {
                    String str = this.serialized_directives;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = ((H0R) obj).serialized_directives;
                    if (!GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.serialized_directives);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
