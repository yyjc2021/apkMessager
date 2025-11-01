package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class H7T implements Function {
    public static final H7T A00 = new H7T();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        String strA0m;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        HT4 ht4 = (HT4) ((AbstractC1519679d) obj).A03;
        ImmutableList immutableListA0a = null;
        if (ht4 != null) {
            HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C58462jc.class, -176151230);
            TreeJNI treeJNIA0L = (ht4A0F == null || (ht4A0J3 = C18N.A0J(ht4A0F, C58462jc.class, -374028873, 1397518310)) == null) ? null : ht4A0J3.A0L(2667950, C58462jc.class, -867349224);
            if (ht4A0F != null && (ht4A0J = C18N.A0J(ht4A0F, C58462jc.class, -374028873, 1397518310)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 2667950, -867349224)) != null) {
                immutableListA0a = ht4A0J2.A0a(-2031153392, C58462jc.class);
            }
            if (treeJNIA0L != null && immutableListA0a != null && !immutableListA0a.isEmpty()) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C4GG c4ggA0e = C18N.A0e(immutableListA0a);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0D = ECH.A0D(AbstractC93734aB.A0V(c4ggA0e), C58462jc.class, -470701998);
                    if (ht4A0D != null && (strA0m = ht4A0D.A0m()) != null) {
                        arrayListA0t.add(C18N.A0a(strA0m));
                    }
                }
                return arrayListA0t;
            }
        }
        return AnonymousClass001.A0t();
    }
}
