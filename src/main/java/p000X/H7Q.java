package p000X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class H7Q implements Function {
    public static final H7Q A00 = new H7Q();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        HT4 ht4A0J;
        String strA0m;
        HT4 ht4 = (HT4) obj;
        C24750yX.A0G(ht4, 0);
        HT4 ht4A0J2 = C18N.A0J(ht4, C30995EfM.class, 1026442562, -1906475116);
        if (ht4A0J2 == null || ht4A0J2.A0L(-413756418, C30994EfL.class, -991067475) == null) {
            return ImmutableList.m410of();
        }
        HT4 ht4A0J3 = C18N.A0J(ht4, C30995EfM.class, 1026442562, -1906475116);
        if (ht4A0J3 == null || (ht4A0J = C18N.A0J(ht4A0J3, C30994EfL.class, -413756418, -991067475)) == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0m = ECI.A0m(ht4A0J.A0a(428317061, C30993EfK.class));
        while (c4ggA0m.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0m);
            if (ht4A0V.A0N(C30992EfJ.class, -77629682) != null) {
                HT4 ht42 = (HT4) ht4A0V.A0N(C30992EfJ.class, -77629682);
                if (ht42 != null && (strA0m = ht42.A0m()) != null && strA0m.length() != 0) {
                    HT4 ht43 = (HT4) ht4A0V.A0N(C30992EfJ.class, -77629682);
                    builderA0x.add((Object) (ht43 != null ? ht43.A0m() : null));
                }
            }
        }
        return C1C4.A01(builderA0x);
    }
}
