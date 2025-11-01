package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H1M implements InterfaceC36431HSl, Serializable, Cloneable {
    public H0U addressContent;
    public EnumC32549FOz featureType;
    public static final C58942lE A01 = ECF.A0z("featureType", (byte) 8, 1);
    public static final C58942lE A00 = ECF.A0z("addressContent", (byte) 12, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.featureType == null) {
            throw FEj.A01(this, "Required field 'featureType' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.featureType != null) {
            abstractC30253EFc.A0y(A01);
            EnumC32549FOz enumC32549FOz = this.featureType;
            abstractC30253EFc.A0w(enumC32549FOz == null ? 0 : enumC32549FOz.value);
        }
        if (this.addressContent != null) {
            abstractC30253EFc.A0y(A00);
            this.addressContent.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1M) {
                    H1M h1m = (H1M) obj;
                    EnumC32549FOz enumC32549FOz = this.featureType;
                    boolean zA1S = AnonymousClass001.A1S(enumC32549FOz);
                    EnumC32549FOz enumC32549FOz2 = h1m.featureType;
                    if (GTE.A06(enumC32549FOz, enumC32549FOz2, zA1S, AnonymousClass001.A1S(enumC32549FOz2))) {
                        H0U h0u = this.addressContent;
                        boolean zA1S2 = AnonymousClass001.A1S(h0u);
                        H0U h0u2 = h1m.addressContent;
                        if (!GTE.A05(h0u, h0u2, zA1S2, AnonymousClass001.A1S(h0u2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.featureType, this.addressContent);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
