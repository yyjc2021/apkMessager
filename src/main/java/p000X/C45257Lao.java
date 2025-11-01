package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Lao, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45257Lao extends C89174Dt implements InterfaceC50779Oe9 {
    @Override // p000X.InterfaceC50779Oe9
    public ImmutableList AiR() {
        ImmutableList immutableListA04 = this.A00.A04(3076010);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45256Lan(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50779Oe9
    public EnumC99874lS BEq() {
        return (EnumC99874lS) this.A00.A07();
    }
}
