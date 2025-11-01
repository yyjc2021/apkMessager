package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1F3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1F3 {
    public static final void A00(C1F3 c1f3, C06F c06f, AbstractC38141kx abstractC38141kx, String str) {
        Iterator itA0Q = abstractC38141kx.A0Q();
        while (itA0Q.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
            if (C24750yX.areEqual(entryA13.getKey(), "*")) {
                c06f.A08(str, ((AbstractC38141kx) entryA13.getValue()).A06());
            } else {
                String strA0b = AbstractC10760Rg.A0b(str, AnonymousClass001.A0j(entryA13), ':');
                AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) entryA13.getValue();
                if (abstractC38141kx2.A0Y()) {
                    A00(c1f3, c06f, abstractC38141kx2, strA0b);
                } else {
                    c06f.A08(strA0b, abstractC38141kx2.A06());
                }
            }
        }
    }
}
