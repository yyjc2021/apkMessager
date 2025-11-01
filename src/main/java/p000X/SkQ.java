package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class SkQ {
    public C42121sv A00;
    public U99 A01;
    public Function0 A02;

    public final Object A00(Object obj) {
        if (obj == null) {
            return null;
        }
        TD9 td9 = (TD9) this.A00.A04(obj);
        if (td9 != null) {
            return td9.A02;
        }
        UA5 ua5 = (UA5) this.A02.invoke();
        int iAss = ((TZF) ua5).A03.Ass(obj);
        if (iAss != -1) {
            return ua5.AgP(iAss);
        }
        return null;
    }

    public final Function2 A01(Object obj, Object obj2, int i) {
        C42121sv c42121sv = this.A00;
        TD9 td9 = (TD9) c42121sv.A04(obj);
        if (td9 == null || td9.A00 != i || !C24750yX.areEqual(td9.A02, obj2)) {
            td9 = new TD9(this, obj, obj2, i);
            c42121sv.A0E(obj, td9);
        }
        Function2 function2 = td9.A01;
        if (function2 != null) {
            return function2;
        }
        C59874Tz5 c59874Tz5A01 = AbstractC58461THe.A01(new C59840TyW(td9, td9.A04, 0), 818252804, true);
        td9.A01 = c59874Tz5A01;
        return c59874Tz5A01;
    }
}
