package p000X;

import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;

/* renamed from: X.SHw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56565SHw extends LithoView {
    public C1GB A00;
    public C47K A01;
    public boolean A02;
    public boolean A03;

    @Override // com.facebook.litho.LithoView
    public synchronized void A10(C1GB c1gb) {
        ComponentTree componentTree;
        this.A02 = false;
        this.A03 = false;
        C47K c47k = this.A01;
        if (c47k != null && (componentTree = ((LithoView) this).A00) != null) {
            componentTree.A0O(c47k);
        }
        this.A00 = null;
        this.A01 = null;
        super.A10(c1gb);
    }

    @Override // com.facebook.litho.LithoView
    public void A11(C1GB c1gb) {
        synchronized (this) {
            if (((LithoView) this).A00 != null && this.A01 == null) {
                super.A11(c1gb);
                return;
            }
            if (this.A02) {
                this.A00 = c1gb;
                this.A01 = new C58930TfD(this, 1);
                super.A10(new C479929i());
                ComponentTree componentTree = ((LithoView) this).A00;
                if (componentTree != null) {
                    componentTree.A0N(this.A01);
                }
                this.A02 = false;
            } else if (this.A03) {
                this.A00 = c1gb;
            }
        }
    }
}
