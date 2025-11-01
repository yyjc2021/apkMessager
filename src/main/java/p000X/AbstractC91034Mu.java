package p000X;

import java.util.ArrayList;

/* renamed from: X.4Mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC91034Mu extends C91044Mv {
    public ArrayList A00 = AnonymousClass001.A0t();

    @Override // p000X.C91044Mv
    public void A0C() {
        this.A00.clear();
        super.A0C();
    }

    @Override // p000X.C91044Mv
    public void A0I(C84363w3 c84363w3) {
        super.A0I(c84363w3);
        int size = this.A00.size();
        for (int i = 0; i < size; i++) {
            ((C91044Mv) this.A00.get(i)).A0I(c84363w3);
        }
    }

    public abstract void A0W();
}
