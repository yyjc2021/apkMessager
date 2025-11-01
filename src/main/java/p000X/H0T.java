package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0T implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("platformIntegrationType", (byte) 8, 1);
    public FPS platformIntegrationType;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.platformIntegrationType == null) {
            throw FEj.A01(this, "Required field 'platformIntegrationType' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.platformIntegrationType != null) {
            abstractC30253EFc.A0y(A00);
            FPS fps = this.platformIntegrationType;
            abstractC30253EFc.A0w(fps == null ? 0 : fps.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0T) {
                    FPS fps = this.platformIntegrationType;
                    boolean zA1S = AnonymousClass001.A1S(fps);
                    FPS fps2 = ((H0T) obj).platformIntegrationType;
                    if (!GTE.A06(fps, fps2, zA1S, AnonymousClass001.A1S(fps2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.platformIntegrationType);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
