package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H1V implements InterfaceC36431HSl, Serializable, Cloneable {
    public String roomUrl;
    public EnumC32554FPe virtualEventCtaState;
    public static final C58942lE A01 = ECF.A0z("virtualEventCtaState", (byte) 8, 1);
    public static final C58942lE A00 = ECF.A0z("roomUrl", (byte) 11, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.virtualEventCtaState == null) {
            throw FEj.A01(this, "Required field 'virtualEventCtaState' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.virtualEventCtaState != null) {
            abstractC30253EFc.A0y(A01);
            EnumC32554FPe enumC32554FPe = this.virtualEventCtaState;
            abstractC30253EFc.A0w(enumC32554FPe == null ? 0 : enumC32554FPe.value);
        }
        if (this.roomUrl != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.roomUrl);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1V) {
                    H1V h1v = (H1V) obj;
                    EnumC32554FPe enumC32554FPe = this.virtualEventCtaState;
                    boolean zA1S = AnonymousClass001.A1S(enumC32554FPe);
                    EnumC32554FPe enumC32554FPe2 = h1v.virtualEventCtaState;
                    if (GTE.A06(enumC32554FPe, enumC32554FPe2, zA1S, AnonymousClass001.A1S(enumC32554FPe2))) {
                        String str = this.roomUrl;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h1v.roomUrl;
                        if (!GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.virtualEventCtaState, this.roomUrl);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
