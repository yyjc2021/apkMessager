package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.H3n */
/* loaded from: classes7.dex */
public final class C35823H3n implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("data", DalvikInternals.IOPRIO_CLASS_SHIFT, 1);
    public Map data;

    public static C35823H3n A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        HashMap mapA1H = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35823H3n c35823H3n = new C35823H3n();
                c35823H3n.data = mapA1H;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35823H3n;
            }
            if (c58942lEA0h.A03 == 1 && b == 13) {
                int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                mapA1H = ECK.A1H(iA06 * 2);
                if (iA06 < 0) {
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                for (int i = 0; i < iA06; i++) {
                    String strA0l = abstractC30253EFc.A0l();
                    C32391FEt c32391FEt = new C32391FEt();
                    c32391FEt.A08(abstractC30253EFc);
                    mapA1H.put(strA0l, c32391FEt);
                }
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.data != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0G(abstractC30253EFc, (byte) 11, (byte) 12, this.data.size());
            Iterator itA12 = AnonymousClass001.A12(this.data);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                abstractC30253EFc.A12(AnonymousClass001.A0j(entryA13));
                ((H08) entryA13.getValue()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35823H3n) {
                    Map map = this.data;
                    boolean zA1S = AnonymousClass001.A1S(map);
                    Map map2 = ((C35823H3n) obj).data;
                    if (!GTE.A0F(map, map2, zA1S, AnonymousClass001.A1S(map2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.data);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
