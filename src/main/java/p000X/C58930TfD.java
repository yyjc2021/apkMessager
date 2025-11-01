package p000X;

import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;

/* renamed from: X.TfD */
/* loaded from: classes11.dex */
public final class C58930TfD implements C47K {

    /* renamed from: $t */
    public final int f3366$t;
    public final Object A00;

    public C58930TfD(Object obj, int i) {
        this.f3366$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C47K
    public void CTw(int i, int i2, int i3, boolean z) {
        ComponentTree componentTree;
        if (this.f3366$t == 0) {
            O0T o0t = (O0T) this.A00;
            o0t.A0P = i2;
            o0t.A0O = i3;
            return;
        }
        C56565SHw c56565SHw = (C56565SHw) this.A00;
        ComponentTree componentTree2 = ((LithoView) c56565SHw).A00;
        if (componentTree2 != null) {
            synchronized (c56565SHw) {
                if (c56565SHw.A01 != null) {
                    componentTree2.A0M(c56565SHw.A00);
                    c56565SHw.A03 = false;
                    C47K c47k = c56565SHw.A01;
                    if (c47k != null && (componentTree = ((LithoView) c56565SHw).A00) != null) {
                        componentTree.A0O(c47k);
                    }
                    c56565SHw.A00 = null;
                    c56565SHw.A01 = null;
                }
            }
        }
    }
}
