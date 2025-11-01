package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2Y implements InterfaceC36431HSl, Serializable, Cloneable {
    public FPF fanoutPolicy;
    public EnumC32573FPx folder;
    public C56612SLn folderId;
    public C56612SLn previousFolderId;
    public static final C58942lE A01 = ECF.A0z("folder", (byte) 8, 1);
    public static final C58942lE A00 = ECK.A0v("fanoutPolicy", (byte) 8);
    public static final C58942lE A02 = ECF.A0z("folderId", (byte) 12, 3);
    public static final C58942lE A03 = ECH.A0X("previousFolderId", (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.folder != null) {
            abstractC30253EFc.A0y(A01);
            EnumC32573FPx enumC32573FPx = this.folder;
            abstractC30253EFc.A0w(enumC32573FPx == null ? 0 : enumC32573FPx.value);
        }
        if (this.fanoutPolicy != null) {
            abstractC30253EFc.A0y(A00);
            FPF fpf = this.fanoutPolicy;
            abstractC30253EFc.A0w(fpf != null ? fpf.value : 0);
        }
        if (this.folderId != null) {
            abstractC30253EFc.A0y(A02);
            this.folderId.DM3(abstractC30253EFc);
        }
        if (this.previousFolderId != null) {
            abstractC30253EFc.A0y(A03);
            this.previousFolderId.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2Y) {
                    H2Y h2y = (H2Y) obj;
                    EnumC32573FPx enumC32573FPx = this.folder;
                    boolean zA1S = AnonymousClass001.A1S(enumC32573FPx);
                    EnumC32573FPx enumC32573FPx2 = h2y.folder;
                    if (GTE.A06(enumC32573FPx, enumC32573FPx2, zA1S, AnonymousClass001.A1S(enumC32573FPx2))) {
                        FPF fpf = this.fanoutPolicy;
                        boolean zA1S2 = AnonymousClass001.A1S(fpf);
                        FPF fpf2 = h2y.fanoutPolicy;
                        if (GTE.A06(fpf, fpf2, zA1S2, AnonymousClass001.A1S(fpf2))) {
                            C56612SLn c56612SLn = this.folderId;
                            boolean zA1S3 = AnonymousClass001.A1S(c56612SLn);
                            C56612SLn c56612SLn2 = h2y.folderId;
                            if (GTE.A05(c56612SLn, c56612SLn2, zA1S3, AnonymousClass001.A1S(c56612SLn2))) {
                                C56612SLn c56612SLn3 = this.previousFolderId;
                                boolean zA1S4 = AnonymousClass001.A1S(c56612SLn3);
                                C56612SLn c56612SLn4 = h2y.previousFolderId;
                                if (!GTE.A05(c56612SLn3, c56612SLn4, zA1S4, AnonymousClass001.A1S(c56612SLn4))) {
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A07(this.folder, this.fanoutPolicy, this.folderId, this.previousFolderId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
