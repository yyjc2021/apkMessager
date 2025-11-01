package p000X;

import com.facebook.pando.TreeWithGraphQL;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.LbN, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45288LbN extends C89174Dt implements InterfaceC50819Oen {
    @Override // p000X.InterfaceC50819Oen
    public ImmutableList Ae4() {
        ImmutableList immutableListA04 = this.A00.A04(-1269628825);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45285LbK(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50819Oen
    public String Axn() {
        return this.A00.A0B(1113849080);
    }

    @Override // p000X.InterfaceC50819Oen
    public /* bridge */ /* synthetic */ InterfaceC50827Oev B49() {
        TreeWithGraphQL treeWithGraphQLA02 = this.A00.A02(2066854973);
        if (treeWithGraphQLA02 != null) {
            return new C45287LbM(treeWithGraphQLA02);
        }
        return null;
    }

    @Override // p000X.InterfaceC50819Oen
    public String BAb() {
        return this.A00.A0B(-2130593485);
    }

    @Override // p000X.InterfaceC50819Oen
    public String getId() {
        return AbstractC44814L6t.A0m(this);
    }

    @Override // p000X.InterfaceC50819Oen
    public String getName() {
        return this.A00.A0B(3373707);
    }
}
