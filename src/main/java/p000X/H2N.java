package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2N implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean is_b2c;
    public Long product_item_id;
    public String query;
    public String similar_items_uri;
    public static final C58942lE A02 = ECF.A0z("query", (byte) 11, 1);
    public static final C58942lE A01 = ECF.A0z("product_item_id", (byte) 10, 2);
    public static final C58942lE A00 = ECK.A0w("is_b2c", (byte) 2);
    public static final C58942lE A03 = ECH.A0X("similar_items_uri", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.query != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.query);
        }
        if (this.product_item_id != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.product_item_id);
        }
        if (this.is_b2c != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.is_b2c);
        }
        if (this.similar_items_uri != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.similar_items_uri);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2N) {
                    H2N h2n = (H2N) obj;
                    String str = this.query;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h2n.query;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Long l = this.product_item_id;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h2n.product_item_id;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Boolean bool = this.is_b2c;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = h2n.is_b2c;
                            if (GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                                String str3 = this.similar_items_uri;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = h2n.similar_items_uri;
                                if (!GTE.A0D(str3, str4, zA1S4, AnonymousClass001.A1S(str4))) {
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
        return ECK.A07(this.query, this.product_item_id, this.is_b2c, this.similar_items_uri);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
