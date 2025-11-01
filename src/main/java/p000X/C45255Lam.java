package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Lam, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45255Lam extends C89174Dt implements InterfaceC50668OcM {
    @Override // p000X.InterfaceC50668OcM
    public ImmutableList AaQ() {
        ImmutableList immutableListA04 = this.A00.A04(-442963864);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45254Lal(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }
}
