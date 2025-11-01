package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H19 implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("audience", (byte) 11, 1);
    public static final C58942lE A01 = ECK.A0v("delivery_option", (byte) 11);
    public String audience;
    public String delivery_option;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.audience == null) {
            throw FEj.A02(this, "Required field 'audience' was not present! Struct: ");
        }
        if (this.delivery_option == null) {
            throw FEj.A02(this, "Required field 'delivery_option' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.audience != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.audience);
        }
        if (this.delivery_option != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.delivery_option);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H19) {
                    H19 h19 = (H19) obj;
                    String str = this.audience;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h19.audience;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.delivery_option;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h19.delivery_option;
                        if (!GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.audience, this.delivery_option);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
