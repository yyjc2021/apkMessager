package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2A implements InterfaceC36431HSl, Serializable, Cloneable {
    public H5F attachment;
    public String body;
    public Long stickerId;
    public static final C58942lE A01 = new C58942lE("body", HIL.A00(35), (byte) 11, 1);
    public static final C58942lE A02 = ECF.A0z("stickerId", (byte) 10, 2);
    public static final C58942lE A00 = ECK.A12("attachment", HIL.A00(36), (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.body != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.body);
        }
        if (this.stickerId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.stickerId);
        }
        if (this.attachment != null) {
            abstractC30253EFc.A0y(A00);
            this.attachment.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2A) {
                    H2A h2a = (H2A) obj;
                    String str = this.body;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h2a.body;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Long l = this.stickerId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h2a.stickerId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            H5F h5f = this.attachment;
                            boolean zA1S3 = AnonymousClass001.A1S(h5f);
                            H5F h5f2 = h2a.attachment;
                            if (!GTE.A05(h5f, h5f2, zA1S3, AnonymousClass001.A1S(h5f2))) {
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
        return ECK.A06(this.body, this.stickerId, this.attachment);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
