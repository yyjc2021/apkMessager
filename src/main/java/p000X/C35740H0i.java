package p000X;

import java.io.Serializable;

/* renamed from: X.H0i, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35740H0i implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("product_item_id", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("product_status", (byte) 8, 2);
    public Long product_item_id;
    public FPN product_status;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.product_item_id != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.product_item_id);
        }
        if (this.product_status != null) {
            abstractC30253EFc.A0y(A01);
            FPN fpn = this.product_status;
            abstractC30253EFc.A0w(fpn == null ? 0 : fpn.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35740H0i) {
                    C35740H0i c35740H0i = (C35740H0i) obj;
                    Long l = this.product_item_id;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35740H0i.product_item_id;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        FPN fpn = this.product_status;
                        boolean zA1S2 = AnonymousClass001.A1S(fpn);
                        FPN fpn2 = c35740H0i.product_status;
                        if (!GTE.A06(fpn, fpn2, zA1S2, AnonymousClass001.A1S(fpn2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.product_item_id, this.product_status);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
