package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0E implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("native_uri", (byte) 11, 1);
    public String native_uri;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.native_uri != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.native_uri);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0E) {
                    String str = this.native_uri;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = ((H0E) obj).native_uri;
                    if (!GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.native_uri);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
