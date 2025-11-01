package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class Nu9 implements OZM {
    public MWE A00;

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = abstractC38141kx.iterator();
        while (it.hasNext()) {
            builderA0x.add(AbstractC44813L6s.A0K(this.A00.A00).CgU(AbstractC44810L6p.A0V(it), str));
        }
        return builderA0x.build();
    }
}
