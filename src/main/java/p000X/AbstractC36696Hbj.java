package p000X;

/* renamed from: X.Hbj */
/* loaded from: classes8.dex */
public abstract class AbstractC36696Hbj {
    public static HTZ A00(InterfaceC44570Kyq interfaceC44570Kyq, InterfaceC44481KxN interfaceC44481KxN, HTZ htz) {
        C36695Hbi c36695Hbi = new C36695Hbi(1, interfaceC44570Kyq, interfaceC44481KxN, htz);
        C36538HXr c36538HXr = HYU.A01;
        Object objA01 = c36538HXr.A01();
        c36538HXr.A02(2);
        try {
            Object objInvoke = c36695Hbi.invoke();
            c36538HXr.A02(objA01);
            return (HTZ) objInvoke;
        } catch (Throwable th) {
            c36538HXr.A02(objA01);
            throw th;
        }
    }
}
