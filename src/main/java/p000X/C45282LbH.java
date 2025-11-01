package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.LbH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45282LbH extends C89174Dt implements InterfaceC50689Och {
    @Override // p000X.InterfaceC50689Och
    public ImmutableList Aoe() {
        ImmutableList immutableListA04 = this.A00.A04(-9363047);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45281LbG(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }
}
