package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H1Z implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECK.A0l();
    public static final C58942lE A01 = ECF.A0z("videoRoomMode", (byte) 8, 2);
    public C35827H3r threadKey;
    public FPG videoRoomMode;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.videoRoomMode == null) {
            throw FEj.A02(this, "Required field 'videoRoomMode' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A00);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.videoRoomMode != null) {
            abstractC30253EFc.A0y(A01);
            FPG fpg = this.videoRoomMode;
            abstractC30253EFc.A0w(fpg == null ? 0 : fpg.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1Z) {
                    H1Z h1z = (H1Z) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h1z.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        FPG fpg = this.videoRoomMode;
                        boolean zA1S2 = AnonymousClass001.A1S(fpg);
                        FPG fpg2 = h1z.videoRoomMode;
                        if (!GTE.A06(fpg, fpg2, zA1S2, AnonymousClass001.A1S(fpg2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKey, this.videoRoomMode);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
