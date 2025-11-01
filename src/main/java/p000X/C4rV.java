package p000X;

import androidx.work.OperationKt;

/* renamed from: X.4rV, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C4rV {
    public static final C103024rg A00(C79V c79v, C101914pP c101914pP, String str) {
        C24750yX.A0G(c101914pP, 0);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(c79v, 2);
        InterfaceC161317gv interfaceC161317gv = c101914pP.A02.A04;
        String strA0Z = AbstractC10760Rg.A0Z("enqueueUniquePeriodic_", str);
        ExecutorC102054pd executorC102054pd = ((C102044pc) c101914pP.A06).A01;
        C24750yX.A0C(executorC102054pd);
        return OperationKt.A00(interfaceC161317gv, strA0Z, executorC102054pd, new LA3(c79v, c101914pP, str));
    }
}
