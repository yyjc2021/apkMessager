package p000X;

import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.4kT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99314kT {
    public LithoView A00;
    public ImmutableList A01 = C18N.A0c();

    public final void A00(C46118Lqn c46118Lqn) {
        ComponentTree componentTree;
        if (this.A00 != null) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            builderA0x.add((Object) c46118Lqn);
            builderA0x.addAll(this.A01.iterator());
            ImmutableList immutableListBuild = builderA0x.build();
            this.A01 = immutableListBuild;
            LithoView lithoView = this.A00;
            if (lithoView == null || (componentTree = lithoView.A00) == null) {
                return;
            }
            C24750yX.A0G(immutableListBuild, 1);
            C24074BZv c24074BZv = new C24074BZv();
            c24074BZv.A00 = immutableListBuild;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            componentTree.A0L(c24074BZv);
        }
    }

    public final void A01(C41997JtS c41997JtS) {
        this.A00 = (LithoView) c41997JtS.A00();
        ImmutableList immutableList = this.A01;
        C24750yX.A0G(immutableList, 1);
        C24074BZv c24074BZv = new C24074BZv();
        c24074BZv.A00 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoView = this.A00;
        if (lithoView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ComponentTree componentTree = lithoView.A00;
        if (componentTree == null) {
            lithoView.A12(ComponentTree.A01(c24074BZv, lithoView.A0A).A00());
        } else {
            componentTree.A0L(c24074BZv);
        }
    }
}
