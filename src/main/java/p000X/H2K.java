package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2K implements InterfaceC36431HSl, Serializable, Cloneable {
    public String client_context;
    public C35828H3s itemId;
    public Long offlineThreadingId;
    public static final C58942lE A01 = ECF.A0z("itemId", (byte) 12, 1);
    public static final C58942lE A02 = ECF.A0z("offlineThreadingId", (byte) 10, 2);
    public static final C58942lE A00 = ECF.A0z("client_context", (byte) 11, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.itemId == null) {
            throw FEj.A01(this, "Required field 'itemId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.itemId != null) {
            abstractC30253EFc.A0y(A01);
            this.itemId.DM3(abstractC30253EFc);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.offlineThreadingId);
        }
        if (this.client_context != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.client_context);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2K) {
                    H2K h2k = (H2K) obj;
                    C35828H3s c35828H3s = this.itemId;
                    boolean zA1S = AnonymousClass001.A1S(c35828H3s);
                    C35828H3s c35828H3s2 = h2k.itemId;
                    if (GTE.A05(c35828H3s, c35828H3s2, zA1S, AnonymousClass001.A1S(c35828H3s2))) {
                        Long l = this.offlineThreadingId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h2k.offlineThreadingId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.client_context;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h2k.client_context;
                            if (!GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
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
        return ECK.A06(this.itemId, this.offlineThreadingId, this.client_context);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
