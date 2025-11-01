package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H20 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Map gamesMutedUntil;
    public Long muteUntil;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A01 = ECF.A0z("muteUntil", (byte) 10, 2);
    public static final C58942lE A00 = ECF.A0z("gamesMutedUntil", DalvikInternals.IOPRIO_CLASS_SHIFT, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A01(this, "Required field 'threadKey' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A02);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.muteUntil != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.muteUntil);
        }
        if (this.gamesMutedUntil != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A10(new C56341S1p((byte) 10, (byte) 10, this.gamesMutedUntil.size()));
            Iterator itA12 = AnonymousClass001.A12(this.gamesMutedUntil);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C18Q.A0T(abstractC30253EFc, (Number) entryA13.getKey());
                C18Q.A0T(abstractC30253EFc, (Number) entryA13.getValue());
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H20) {
                    H20 h20 = (H20) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h20.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.muteUntil;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h20.muteUntil;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Map map = this.gamesMutedUntil;
                            boolean zA1S3 = AnonymousClass001.A1S(map);
                            Map map2 = h20.gamesMutedUntil;
                            if (!GTE.A0F(map, map2, zA1S3, AnonymousClass001.A1S(map2))) {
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
        return ECK.A06(this.threadKey, this.muteUntil, this.gamesMutedUntil);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
