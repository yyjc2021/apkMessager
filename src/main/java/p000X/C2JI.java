package p000X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2JI */
/* loaded from: classes2.dex */
public abstract class C2JI {
    public static final void A00(C479229a c479229a, Function0 function0, Object[] objArr) {
        C24750yX.A0G(objArr, 1);
        List arrayList = c479229a.A04;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        c479229a.A04 = arrayList;
        arrayList.add(new C2JJ(AbstractC10760Rg.A0P(c479229a.A06.A0O(), ':', arrayList.size()), function0, objArr));
    }
}
