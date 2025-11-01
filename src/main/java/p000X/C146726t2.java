package p000X;

import java.util.Map;

/* renamed from: X.6t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146726t2 {
    public final EBH A00;
    public final boolean A01;

    public C146726t2(EBH ebh, boolean z) {
        this.A00 = ebh;
        this.A01 = z;
    }

    public static final void A00(InterfaceC163007jk interfaceC163007jk, AnonymousClass724 anonymousClass724, Map map, int i) {
        AbstractC201279go abstractC201279goAXG = interfaceC163007jk.AXG(anonymousClass724);
        if (abstractC201279goAXG != null) {
            map.put(Integer.valueOf(anonymousClass724.itemId), new AnonymousClass727(abstractC201279goAXG, anonymousClass724, i));
        }
    }
}
