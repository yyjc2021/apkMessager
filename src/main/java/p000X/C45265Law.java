package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Law, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45265Law extends C89174Dt implements InterfaceC50801OeV {
    @Override // p000X.InterfaceC50801OeV
    public ImmutableList AiR() {
        ImmutableList immutableListA04 = this.A00.A04(3076010);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45264Lav(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50801OeV
    public boolean BE1() {
        return this.A00.A0C(-2060070103);
    }

    @Override // p000X.InterfaceC50801OeV
    public EnumC46638MIu BFX() {
        return (EnumC46638MIu) this.A00.A08(EnumC46638MIu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -892481550);
    }
}
