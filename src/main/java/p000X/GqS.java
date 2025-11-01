package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GqS implements HNZ {
    public static final GqS A00 = new GqS();
    public static final InterfaceC36381HQg A01 = new C35390GrE();

    @Override // p000X.HNZ
    public ImmutableList DFf(G65 g65, ImmutableList immutableList) {
        ImmutableList.Builder builderA0i = ECI.A0i(immutableList);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            EEv eEv = (EEv) c4ggA0e.next();
            Object objA02 = eEv.A02(A01, eEv.A00);
            if (objA02 != null) {
                builderA0i.add(objA02);
            }
        }
        return C1C4.A01(builderA0i);
    }
}
