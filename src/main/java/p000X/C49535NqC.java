package p000X;

import java.util.List;

/* renamed from: X.NqC */
/* loaded from: classes9.dex */
public final class C49535NqC implements C49K {
    public final List A00 = AnonymousClass001.A0t();
    public volatile boolean A01;

    @Override // p000X.C49K
    public void A78(C2OC c2oc) {
        synchronized (this) {
            if (!this.A01) {
                this.A00.add(c2oc);
            }
        }
    }

    @Override // p000X.C49K
    public boolean BaW() {
        return this.A01;
    }
}
