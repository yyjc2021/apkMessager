package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Lbz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45326Lbz extends C89174Dt implements InterfaceC50791OeL {
    @Override // p000X.InterfaceC50791OeL
    public ImmutableList B8R() {
        ImmutableList immutableListA04 = this.A00.A04(-938283306);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45325Lby(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50791OeL
    public String BIU() {
        return AbstractC44813L6s.A0c(this);
    }
}
