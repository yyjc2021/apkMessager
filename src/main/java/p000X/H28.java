package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H28 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long length;
    public Long offset;
    public String url;
    public static final C58942lE A01 = ECF.A0z("offset", (byte) 10, 1);
    public static final C58942lE A00 = ECK.A0v("length", (byte) 10);
    public static final C58942lE A02 = ECF.A0z("url", (byte) 11, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.offset != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.offset);
        }
        if (this.length != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.length);
        }
        if (this.url != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.url);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H28) {
                    H28 h28 = (H28) obj;
                    Long l = this.offset;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h28.offset;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.length;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h28.length;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            String str = this.url;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h28.url;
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
        return ECK.A06(this.offset, this.length, this.url);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
