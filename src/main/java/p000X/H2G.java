package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H2G implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long batchId;
    public List deliveryReceipts;
    public String source;
    public static final C58942lE A01 = ECF.A0z("deliveryReceipts", (byte) 15, 1);
    public static final C58942lE A00 = ECF.A0z("batchId", (byte) 10, 2);
    public static final C58942lE A02 = ECF.A0z(Property.SYMBOL_Z_ORDER_SOURCE, (byte) 11, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.deliveryReceipts != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.deliveryReceipts);
            Iterator it = this.deliveryReceipts.iterator();
            while (it.hasNext()) {
                ((H3K) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.batchId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.batchId);
        }
        if (this.source != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.source);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2G) {
                    H2G h2g = (H2G) obj;
                    List list = this.deliveryReceipts;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = h2g.deliveryReceipts;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        Long l = this.batchId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h2g.batchId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.source;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h2g.source;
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
        return ECK.A06(this.deliveryReceipts, this.batchId, this.source);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
