package p000X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class H7U implements Function {
    public static final H7U A00 = new H7U();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        HT4 ht4A0F;
        HT4 ht4A0J;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA1J;
        String strA0m;
        HT4 ht4 = (HT4) ((AbstractC1519679d) obj).A03;
        if (ht4 == null || (ht4A0F = AbstractC165607oQ.A0F(ht4, C58462jc.class, 2030125410)) == null || (ht4A0J = C18N.A0J(ht4A0F, C58462jc.class, -374028873, 1416725270)) == null || (c58462jcA0K = C18N.A0K(ht4A0J, -544080109, 189157554)) == null || (immutableListA1J = c58462jcA0K.A1J(39328275)) == null || immutableListA1J.isEmpty()) {
            return AnonymousClass001.A0t();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(immutableListA1J);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0D = ECH.A0D(AbstractC93734aB.A0V(c4ggA0e), C58462jc.class, -1341547379);
            if (ht4A0D != null && (strA0m = ht4A0D.A0m()) != null) {
                arrayListA0t.add(C18N.A0a(strA0m));
            }
        }
        return arrayListA0t;
    }
}
