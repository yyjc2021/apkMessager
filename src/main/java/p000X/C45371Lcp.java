package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Lcp */
/* loaded from: classes9.dex */
public final class C45371Lcp extends C89174Dt implements InterfaceC50796OeQ {
    @Override // p000X.InterfaceC50796OeQ
    public ImmutableList Agt() {
        ImmutableList immutableListA04 = this.A00.A04(896699284);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45370Lco(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50796OeQ
    public String AjA() {
        return this.A00.A0B(954532760);
    }
}
