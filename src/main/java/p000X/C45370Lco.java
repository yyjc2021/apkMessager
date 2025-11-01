package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Lco, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45370Lco extends C89174Dt implements InterfaceC50795OeP {
    @Override // p000X.InterfaceC50795OeP
    public String Agr() {
        return this.A00.A0B(1481071862);
    }

    @Override // p000X.InterfaceC50795OeP
    public ImmutableList ApU() {
        ImmutableList immutableListA04 = this.A00.A04(-708425068);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45369Lcn(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }
}
