package p000X;

import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6rE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145766rE {
    public final C0K4 A00;

    public C145766rE(EnumC145746rC enumC145746rC) {
        this.A00 = AnonymousClass016.A00(C0RG.A01, new C186688qS(0, null, enumC145746rC));
    }

    public final /* synthetic */ Object A00(final String str, Function0 function0, final Object[] objArr) {
        C24750yX.A0G(str, 0);
        Object obj = new Object(objArr, str) { // from class: X.8Ao
            public final Object A00;
            public final Object[] A01;

            {
                this.A00 = str;
                this.A01 = objArr;
            }

            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && C24750yX.areEqual(getClass(), obj2.getClass())) {
                        C174028Ao c174028Ao = (C174028Ao) obj2;
                        if (!C24750yX.areEqual(this.A00, c174028Ao.A00) || !Arrays.equals(this.A01, c174028Ao.A01)) {
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return C18N.A06(this.A00) + Arrays.hashCode(this.A01);
            }
        };
        C0K4 c0k4 = this.A00;
        C03R c03r = (C03R) ((Map) c0k4.getValue()).get(str);
        if (c03r != null && C24750yX.areEqual(c03r.first, obj)) {
            return c03r.second;
        }
        Object objInvoke = function0.invoke();
        ((Map) c0k4.getValue()).put(str, new C03R(obj, objInvoke));
        return objInvoke;
    }

    public C145766rE() {
        this(EnumC145746rC.A02);
    }
}
