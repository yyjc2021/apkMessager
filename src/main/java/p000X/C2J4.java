package p000X;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2J4, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2J4 {
    public static final Object A00(C479229a c479229a, Function0 function0, final Object[] objArr) {
        C24750yX.A0G(c479229a, 0);
        C24750yX.A0G(objArr, 1);
        C41681s6 c41681s6 = c479229a.A06;
        if (c41681s6.A03.A01.A0Z) {
            return C2JB.A02(c479229a, function0, Arrays.copyOf(objArr, objArr.length));
        }
        String strA0O = c41681s6.A0O();
        int i = c479229a.A00;
        c479229a.A00 = i + 1;
        Object obj = new Object(objArr) { // from class: X.2J5
            public final Object[] A00;

            {
                this.A00 = objArr;
            }

            public boolean equals(Object obj2) {
                return (obj2 instanceof C2J5) && C2HV.A02(this.A00, ((C2J5) obj2).A00);
            }

            public int hashCode() {
                return Arrays.hashCode(this.A00);
            }
        };
        Object objA0N = c41681s6.A0N(obj, strA0O, i);
        if (objA0N != null) {
            return objA0N;
        }
        Object objInvoke = function0.invoke();
        c41681s6.A0U(obj, objInvoke, strA0O, i);
        return objInvoke;
    }
}
