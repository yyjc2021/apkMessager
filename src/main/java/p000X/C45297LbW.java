package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.LbW */
/* loaded from: classes9.dex */
public final class C45297LbW extends C89174Dt implements InterfaceC50788OeI {
    @Override // p000X.InterfaceC50788OeI
    public ImmutableList AZh() {
        ImmutableList immutableListA04 = this.A00.A04(-1408207997);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45296LbV(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50788OeI
    public String getName() {
        return this.A00.A0B(3373707);
    }
}
