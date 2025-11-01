package p000X;

import com.facebook.pando.TreeWithGraphQL;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Lap */
/* loaded from: classes9.dex */
public final class C45258Lap extends C89174Dt implements InterfaceC50780OeA {
    @Override // p000X.InterfaceC50780OeA
    public ImmutableList AaR() {
        ImmutableList immutableListA04 = this.A00.A04(-129937450);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45257Lao(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50780OeA
    public /* bridge */ /* synthetic */ InterfaceC60195UDa BOU() {
        TreeWithGraphQL treeWithGraphQLA02 = this.A00.A02(28845267);
        if (treeWithGraphQLA02 != null) {
            return new SCL(treeWithGraphQLA02);
        }
        return null;
    }
}
