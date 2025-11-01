package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Ld6 */
/* loaded from: classes9.dex */
public final class C45388Ld6 extends C89174Dt implements InterfaceC50798OeS {
    @Override // p000X.InterfaceC50798OeS
    public ImmutableList AlY() {
        ImmutableList immutableListA04 = this.A00.A04(-1299765161);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45386Ld4(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50798OeS
    public ImmutableList B5K() {
        ImmutableList immutableListA04 = this.A00.A04(-989040443);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45387Ld5(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }
}
