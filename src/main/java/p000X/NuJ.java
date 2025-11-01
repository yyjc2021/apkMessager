package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class NuJ implements OZM {
    public MWE A00;
    public NuN A01;

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = abstractC38141kx.iterator();
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kxA0V = AbstractC44810L6p.A0V(it);
            AbstractC44814L6t.A1N(abstractC38141kxA0V, "identifier");
            MLD mldA00 = MLD.A00(AbstractC93754aD.A0r(abstractC38141kxA0V, "identifier"));
            builderA0x.add(mldA00.ordinal() != 5 ? this.A01.A00(mldA00, abstractC38141kxA0V, str) : AbstractC44813L6s.A0K(this.A00.A0J).CgU(abstractC38141kxA0V, str));
        }
        return builderA0x.build();
    }
}
