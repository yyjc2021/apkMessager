package p000X;

import com.facebook.pando.TreeWithGraphQL;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.LdI */
/* loaded from: classes9.dex */
public final class C45400LdI extends C89174Dt implements InterfaceC50800OeU {
    @Override // p000X.InterfaceC50800OeU
    public ImmutableList AaI() {
        ImmutableList immutableListA04 = this.A00.A04(-1435596768);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45398LdG(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50800OeU
    public /* bridge */ /* synthetic */ InterfaceC50771Oe1 AoL() {
        TreeWithGraphQL treeWithGraphQLA02 = this.A00.A02(-1467128510);
        if (treeWithGraphQLA02 != null) {
            return new C45399LdH(treeWithGraphQLA02);
        }
        return null;
    }
}
