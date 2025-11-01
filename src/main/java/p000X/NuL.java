package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class NuL implements OZM {
    public InterfaceC76673fl A00;
    public MWE A01;
    public NuJ A02;

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        C0M4 c0m4;
        Object objCgU;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = abstractC38141kx.iterator();
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kxA0V = AbstractC44810L6p.A0V(it);
            AbstractC44814L6t.A1N(abstractC38141kxA0V, "identifier");
            MLD mldA00 = MLD.A00(AbstractC93754aD.A0r(abstractC38141kxA0V, "identifier"));
            int iOrdinal = mldA00.ordinal();
            if (iOrdinal == 4) {
                c0m4 = this.A01.A0N;
            } else if (iOrdinal != 12) {
                NuJ nuJ = this.A02;
                objCgU = iOrdinal != 5 ? nuJ.A01.A00(mldA00, abstractC38141kxA0V, str) : AbstractC44813L6s.A0K(nuJ.A00.A0J).CgU(abstractC38141kxA0V, str);
                builderA0x.add(objCgU);
            } else {
                c0m4 = this.A01.A0P;
            }
            objCgU = AbstractC44813L6s.A0K(c0m4).CgU(abstractC38141kxA0V, str);
            builderA0x.add(objCgU);
        }
        return builderA0x.build();
    }
}
