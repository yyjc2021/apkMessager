package p000X;

import java.io.Serializable;

/* renamed from: X.H0b, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35733H0b implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("powerUpStyle", (byte) 8, 1);
    public EnumC32565FPp powerUpStyle;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.powerUpStyle == null) {
            throw FEj.A01(this, "Required field 'powerUpStyle' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.powerUpStyle != null) {
            abstractC30253EFc.A0y(A00);
            EnumC32565FPp enumC32565FPp = this.powerUpStyle;
            abstractC30253EFc.A0w(enumC32565FPp == null ? 0 : enumC32565FPp.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35733H0b) {
                    EnumC32565FPp enumC32565FPp = this.powerUpStyle;
                    boolean zA1S = AnonymousClass001.A1S(enumC32565FPp);
                    EnumC32565FPp enumC32565FPp2 = ((C35733H0b) obj).powerUpStyle;
                    if (!GTE.A06(enumC32565FPp, enumC32565FPp2, zA1S, AnonymousClass001.A1S(enumC32565FPp2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.powerUpStyle);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
