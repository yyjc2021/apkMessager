package p000X;

import com.facebook.omnistore.module.OmnistoreComponent;

/* renamed from: X.2nA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C59612nA implements InterfaceC59602n9 {
    public final OmnistoreComponent A00;

    public C59612nA(OmnistoreComponent omnistoreComponent) {
        this.A00 = omnistoreComponent;
    }

    @Override // p000X.InterfaceC59602n9
    public void CIG(C58632jz c58632jz) {
        synchronized (c58632jz) {
            OmnistoreComponent omnistoreComponent = this.A00;
            C59712nP c59712nPProvideSubscriptionInfo = omnistoreComponent.provideSubscriptionInfo(C58632jz.A01(c58632jz));
            if (c59712nPProvideSubscriptionInfo.A01 == C0RG.A01) {
                omnistoreComponent.onCollectionInvalidated();
                C58632jz.A01(c58632jz).unsubscribeCollection(c59712nPProvideSubscriptionInfo.A00);
            }
        }
    }

    @Override // p000X.InterfaceC59602n9
    public void CIH() {
        this.A00.onCollectionInvalidated();
    }
}
