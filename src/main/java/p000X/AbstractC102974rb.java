package p000X;

/* renamed from: X.4rb */
/* loaded from: classes4.dex */
public abstract class AbstractC102974rb {
    public static C102994rd A00(InterfaceC161667hU interfaceC161667hU) {
        C102984rc c102984rc = new C102984rc();
        C102994rd c102994rd = new C102994rd(c102984rc);
        c102984rc.A00 = c102994rd;
        c102984rc.A02 = interfaceC161667hU.getClass();
        try {
            Object objAAT = interfaceC161667hU.AAT(c102984rc);
            if (objAAT != null) {
                c102984rc.A02 = objAAT;
            }
            return c102994rd;
        } catch (Exception e) {
            c102994rd.A00.A07(e);
            return c102994rd;
        }
    }
}
