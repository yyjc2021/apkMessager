package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class N1O {
    public ImmutableList A00 = ImmutableList.m410of();

    public N1O() {
        FbInjector.A00();
    }

    public final int A00(String str) {
        int size = this.A00.size();
        for (int i = 0; i < size; i++) {
            if (AbstractC18140lj.A0c(str, AbstractC165647oU.A0K(AbstractC165607oQ.A0G(this.A00, i), C45568Lg4.class, 187022711, 1291669363).A0m(), true)) {
                return i;
            }
        }
        return -1;
    }

    public final String A01(String str) {
        String strA0m;
        C4GG c4ggA0e = C18N.A0e(this.A00);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0K = AbstractC165647oU.A0K(AbstractC93734aB.A0V(c4ggA0e), C45568Lg4.class, 187022711, 1291669363);
            if (C24750yX.areEqual(ht4A0K.A0v(GraphQLStringDefUtil.A00(), "GraphQLAvatarCategoryGlyph", -1949705313), str) && (strA0m = ht4A0K.A0m()) != null) {
                return strA0m;
            }
        }
        return "";
    }
}
