package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Lbx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45324Lbx extends C89174Dt implements InterfaceC50790OeK {
    @Override // p000X.InterfaceC50790OeK
    public EnumC46646MJc AXJ() {
        return (EnumC46646MJc) this.A00.A08(EnumC46646MJc.A01, 1583758243);
    }

    @Override // p000X.InterfaceC50790OeK
    public ImmutableList BFe() {
        ImmutableList immutableListA04 = this.A00.A04(109761319);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45323Lbw(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }
}
