package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.273 */
/* loaded from: classes2.dex */
public final class AnonymousClass273 extends C4KA {
    public AnonymousClass271 A00;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        return this.A00;
    }

    @Override // p000X.C4KA
    public /* bridge */ /* synthetic */ void A2T(EnumC25949CKv enumC25949CKv) {
        this.A00.A03 = enumC25949CKv;
    }

    public final void A2U() {
        A2R(C28u.CENTER);
    }

    public final void A2V() {
        A2S(EnumC49622Gn.CENTER);
    }

    @Override // p000X.C4KA
    /* renamed from: A2W */
    public void A2O(AbstractC88894Cm abstractC88894Cm) {
        if (abstractC88894Cm != null) {
            A2P(abstractC88894Cm.A2N());
        }
    }

    @Override // p000X.C4KA
    /* renamed from: A2X */
    public void A2P(C1GB c1gb) {
        if (c1gb != null) {
            AnonymousClass271 anonymousClass271 = this.A00;
            List arrayList = anonymousClass271.A04;
            if (arrayList == null) {
                arrayList = new ArrayList();
                anonymousClass271.A04 = arrayList;
            }
            arrayList.add(c1gb);
        }
    }

    @Override // p000X.C4KA
    /* renamed from: A2Y */
    public void A2Q(C28u c28u) {
        this.A00.A00 = c28u;
    }

    @Override // p000X.C4KA
    /* renamed from: A2Z */
    public void A2R(C28u c28u) {
        this.A00.A01 = c28u;
    }

    @Override // p000X.C4KA
    /* renamed from: A2a */
    public void A2S(EnumC49622Gn enumC49622Gn) {
        this.A00.A02 = enumC49622Gn;
    }
}
