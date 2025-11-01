package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Las, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45261Las extends C89174Dt implements InterfaceC50812Oeg {
    @Override // p000X.InterfaceC50812Oeg
    public ImmutableList Aac() {
        ImmutableList immutableListA04 = this.A00.A04(1506815227);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45260Lar(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50812Oeg
    public boolean BBg() {
        return this.A00.A0C(603483555);
    }

    @Override // p000X.InterfaceC50812Oeg
    public boolean BV6() {
        return this.A00.A0C(2120923600);
    }

    @Override // p000X.InterfaceC50812Oeg
    public boolean BZt() {
        return this.A00.A0C(-2110046448);
    }
}
