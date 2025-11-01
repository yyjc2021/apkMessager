package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.6pI */
/* loaded from: classes4.dex */
public final class C144726pI extends AbstractC89334Eq {
    public final InterfaceC164137le A00;
    public final boolean A01;

    public C144726pI(InterfaceC164137le interfaceC164137le, boolean z) {
        this.A00 = interfaceC164137le;
        this.A01 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x000e, code lost:
    
        if (r4 == 0) goto L27;
     */
    @Override // p000X.AbstractC89334Eq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(RecyclerView recyclerView, int i) {
        InterfaceC164137le interfaceC164137le = this.A00;
        if (interfaceC164137le == null) {
            return;
        }
        if (this.A01) {
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                interfaceC164137le.enable();
                return;
            }
            interfaceC164137le.disable();
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        InterfaceC164137le interfaceC164137le = this.A00;
        if (interfaceC164137le != null) {
            interfaceC164137le.CS6(i, i2);
        }
    }

    public C144726pI() {
    }
}
