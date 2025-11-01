package p000X;

import android.content.Context;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.96J */
/* loaded from: classes5.dex */
public final class C96J {
    public final C273418w A00;
    public final Context A01;
    public final Map A02;

    public C96J(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A00 = C27791Ba.A00(context, 68319);
        this.A02 = Collections.synchronizedMap(new C06A(0));
    }

    public final C96O A00(EnumC179518cB enumC179518cB, EnumC179498c9 enumC179498c9, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C18P.A1I(enumC179518cB, enumC179498c9);
        int iHashCode = Arrays.hashCode(new Object[]{Boolean.valueOf(z), enumC179518cB, enumC179498c9, Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)});
        Map map = this.A02;
        Integer numValueOf = Integer.valueOf(iHashCode);
        C96O c96o = (C96O) map.get(numValueOf);
        if (c96o != null) {
            return c96o;
        }
        C96O c96o2 = new C96O(((C179528cC) C273418w.A0D(this.A00)).A00(enumC179518cB, enumC179498c9, z, z2, z3, z4, z5), !enumC179498c9.mergeWithBottom, !enumC179498c9.mergeWithTop);
        map.put(numValueOf, c96o2);
        return c96o2;
    }
}
