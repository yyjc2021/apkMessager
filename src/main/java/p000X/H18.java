package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H18 implements InterfaceC36431HSl, Serializable, Cloneable {
    public C32390FEs message;
    public EnumC32563FPn powerUpStyle;
    public static final C58942lE A01 = ECF.A0z("powerUpStyle", (byte) 8, 1);
    public static final C58942lE A00 = ECF.A0z("message", (byte) 12, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.powerUpStyle == null) {
            throw FEj.A02(this, "Required field 'powerUpStyle' was not present! Struct: ");
        }
        if (this.message == null) {
            throw FEj.A02(this, "Required field 'message' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.powerUpStyle != null) {
            abstractC30253EFc.A0y(A01);
            EnumC32563FPn enumC32563FPn = this.powerUpStyle;
            abstractC30253EFc.A0w(enumC32563FPn == null ? 0 : enumC32563FPn.value);
        }
        if (this.message != null) {
            abstractC30253EFc.A0y(A00);
            this.message.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H18) {
                    H18 h18 = (H18) obj;
                    EnumC32563FPn enumC32563FPn = this.powerUpStyle;
                    boolean zA1S = AnonymousClass001.A1S(enumC32563FPn);
                    EnumC32563FPn enumC32563FPn2 = h18.powerUpStyle;
                    if (GTE.A06(enumC32563FPn, enumC32563FPn2, zA1S, AnonymousClass001.A1S(enumC32563FPn2))) {
                        C32390FEs c32390FEs = this.message;
                        boolean zA1S2 = AnonymousClass001.A1S(c32390FEs);
                        C32390FEs c32390FEs2 = h18.message;
                        if (!GTE.A05(c32390FEs, c32390FEs2, zA1S2, AnonymousClass001.A1S(c32390FEs2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.powerUpStyle, this.message);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
