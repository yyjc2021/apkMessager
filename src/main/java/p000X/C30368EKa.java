package p000X;

import com.facebook.litho.ComponentTree;

/* renamed from: X.EKa */
/* loaded from: classes7.dex */
public final class C30368EKa implements C47K {
    public final /* synthetic */ ComponentTree A00;
    public final /* synthetic */ C30304EHj A01;
    public final /* synthetic */ C03G A02;

    public C30368EKa(ComponentTree componentTree, C30304EHj c30304EHj, C03G c03g) {
        this.A00 = componentTree;
        this.A02 = c03g;
        this.A01 = c30304EHj;
    }

    @Override // p000X.C47K
    public final void CTw(int i, int i2, int i3, boolean z) {
        ComponentTree componentTree = this.A00;
        if (componentTree != null) {
            C03G c03g = this.A02;
            C30304EHj c30304EHj = this.A01;
            componentTree.A0O((C47K) c03g.element);
            c30304EHj.A02 = true;
            componentTree.A0M(c30304EHj.A00);
            c30304EHj.A00 = null;
        }
    }
}
