package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2X implements InterfaceC36431HSl, Serializable, Cloneable {
    public String actionTitle;
    public String attachedStoryId;
    public String attachedStoryUrl;
    public H5I bounds;
    public static final C58942lE A03 = ECF.A0z("bounds", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A11("actionTitle", HIL.A00(43), (byte) 11);
    public static final C58942lE A01 = ECK.A0w("attachedStoryId", (byte) 11);
    public static final C58942lE A02 = new C58942lE("attachedStoryUrl", HIL.A00(44), (byte) 11, 4);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.bounds == null) {
            throw FEj.A02(this, "Required field 'bounds' was not present! Struct: ");
        }
        if (this.actionTitle == null) {
            throw FEj.A02(this, "Required field 'actionTitle' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.bounds != null) {
            abstractC30253EFc.A0y(A03);
            this.bounds.DM3(abstractC30253EFc);
        }
        if (this.actionTitle != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.actionTitle);
        }
        if (this.attachedStoryId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.attachedStoryId);
        }
        if (this.attachedStoryUrl != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.attachedStoryUrl);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2X) {
                    H2X h2x = (H2X) obj;
                    H5I h5i = this.bounds;
                    boolean zA1S = AnonymousClass001.A1S(h5i);
                    H5I h5i2 = h2x.bounds;
                    if (GTE.A05(h5i, h5i2, zA1S, AnonymousClass001.A1S(h5i2))) {
                        String str = this.actionTitle;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h2x.actionTitle;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.attachedStoryId;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h2x.attachedStoryId;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.attachedStoryUrl;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = h2x.attachedStoryUrl;
                                if (!GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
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
        return ECK.A07(this.bounds, this.actionTitle, this.attachedStoryId, this.attachedStoryUrl);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
