package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.H1n, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35771H1n implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECK.A0j();
    public static final C58942lE A01 = ECF.A0z("uriMap", DalvikInternals.IOPRIO_CLASS_SHIFT, 2);
    public Long fbid;
    public Map uriMap;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.fbid == null) {
            throw FEj.A02(this, "Required field 'fbid' was not present! Struct: ");
        }
        if (this.uriMap == null) {
            throw FEj.A02(this, "Required field 'uriMap' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.fbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.uriMap != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0a(abstractC30253EFc, this.uriMap);
            Iterator itA12 = AnonymousClass001.A12(this.uriMap);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0T(abstractC30253EFc, itA12);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35771H1n) {
                    C35771H1n c35771H1n = (C35771H1n) obj;
                    Long l = this.fbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35771H1n.fbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Map map = this.uriMap;
                        boolean zA1S2 = AnonymousClass001.A1S(map);
                        Map map2 = c35771H1n.uriMap;
                        if (!GTE.A0F(map, map2, zA1S2, AnonymousClass001.A1S(map2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.fbid, this.uriMap);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
