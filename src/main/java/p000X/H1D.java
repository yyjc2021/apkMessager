package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H1D implements InterfaceC36431HSl, Serializable, Cloneable {
    public EnumC32553FPd muteState;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("muteState", (byte) 8, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.muteState == null) {
            throw FEj.A02(this, "Required field 'muteState' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.muteState != null) {
            abstractC30253EFc.A0y(A00);
            EnumC32553FPd enumC32553FPd = this.muteState;
            abstractC30253EFc.A0w(enumC32553FPd == null ? 0 : enumC32553FPd.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1D) {
                    H1D h1d = (H1D) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h1d.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        EnumC32553FPd enumC32553FPd = this.muteState;
                        boolean zA1S2 = AnonymousClass001.A1S(enumC32553FPd);
                        EnumC32553FPd enumC32553FPd2 = h1d.muteState;
                        if (!GTE.A06(enumC32553FPd, enumC32553FPd2, zA1S2, AnonymousClass001.A1S(enumC32553FPd2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKey, this.muteState);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
