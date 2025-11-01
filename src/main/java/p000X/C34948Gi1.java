package p000X;

import com.facebook.litho.ComponentTree;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Gi1 */
/* loaded from: classes7.dex */
public final class C34948Gi1 implements C47K {

    /* renamed from: $t */
    public final int f1836$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C34948Gi1(Object obj, Object obj2, int i) {
        this.f1836$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C47K
    public void CTw(int i, int i2, int i3, boolean z) {
        if (this.f1836$t != 0) {
            ComponentTree componentTree = (ComponentTree) this.A00;
            componentTree.A0O(this);
            C145996rf c145996rf = (C145996rf) this.A01;
            synchronized (c145996rf.A04) {
                c145996rf.A01 = true;
                C1GB c1gb = c145996rf.A00;
                if (c1gb != null) {
                    componentTree.A0M(c1gb);
                    c145996rf.A00 = null;
                }
            }
            return;
        }
        ComponentTree componentTree2 = (ComponentTree) this.A01;
        componentTree2.A0O(this);
        C145246qI c145246qI = ((C142606lj) this.A00).A00;
        synchronized (c145246qI.A0L) {
            c145246qI.A0A = true;
            C1GB c1gb2 = c145246qI.A00;
            if (c1gb2 != null) {
                componentTree2.A0M(c1gb2);
                c145246qI.A00 = null;
            }
        }
    }
}
