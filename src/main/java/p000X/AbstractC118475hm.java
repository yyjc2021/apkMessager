package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.OperationKt;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkerWrapper;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* renamed from: X.5hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC118475hm {
    public static final C103024rg A00(C101914pP c101914pP, UUID uuid) {
        C24750yX.A0G(uuid, 0);
        InterfaceC161317gv interfaceC161317gv = c101914pP.A02.A04;
        ExecutorC102054pd executorC102054pd = ((C102044pc) c101914pP.A06).A01;
        C24750yX.A0C(executorC102054pd);
        return OperationKt.A00(interfaceC161317gv, "CancelWorkById", executorC102054pd, new L73(12, c101914pP, uuid));
    }

    public static final void A01(C101914pP c101914pP, String str) {
        WorkerWrapper workerWrapperA00;
        WorkDatabase workDatabase = c101914pP.A04;
        C24750yX.A0C(workDatabase);
        InterfaceC102504qV interfaceC102504qVA0M = workDatabase.A0M();
        InterfaceC102514qW interfaceC102514qWA0H = workDatabase.A0H();
        ArrayList arrayListA1E = AbstractC16250gj.A1E(str);
        while (!arrayListA1E.isEmpty()) {
            String str2 = (String) AbstractC11850Vz.A03(arrayListA1E);
            EnumC101844pI enumC101844pIBFL = interfaceC102504qVA0M.BFL(str2);
            if (enumC101844pIBFL != EnumC101844pI.SUCCEEDED && enumC101844pIBFL != EnumC101844pI.FAILED) {
                DBUtil__DBUtil_androidKt.A02(((C102894rF) interfaceC102504qVA0M).A02, new L7X(str2, 9), false, true);
            }
            arrayListA1E.addAll((Collection) DBUtil__DBUtil_androidKt.A02(((C5KS) interfaceC102514qWA0H).A01, new L7X(str2, 0), true, false));
        }
        C102684qn c102684qn = c101914pP.A03;
        C24750yX.A0C(c102684qn);
        synchronized (c102684qn.A09) {
            C101804pE.A01();
            c102684qn.A07.add(str);
            workerWrapperA00 = C102684qn.A00(c102684qn, str);
        }
        if (workerWrapperA00 != null) {
            workerWrapperA00.A08.ADv(new AnonymousClass460(1));
        }
        C101804pE.A01();
        Iterator it = c101914pP.A07.iterator();
        while (it.hasNext()) {
            ((InterfaceC164087lY) it.next()).ADu(str);
        }
    }

    @NeverInline
    public static final void A02(final C101914pP c101914pP, final String str) {
        C24750yX.A0I(str, c101914pP);
        final WorkDatabase workDatabase = c101914pP.A04;
        C24750yX.A0C(workDatabase);
        workDatabase.A0D(new Runnable() { // from class: X.5hn
            public static final String __redex_internal_original_name = "CancelWorkRunnable$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                WorkDatabase workDatabase2 = workDatabase;
                String str2 = str;
                C101914pP c101914pP2 = c101914pP;
                Iterator it = ((List) DBUtil__DBUtil_androidKt.A02(((C102894rF) workDatabase2.A0M()).A02, new L7X(str2, 7), true, false)).iterator();
                while (it.hasNext()) {
                    AbstractC118475hm.A01(c101914pP2, AnonymousClass001.A0h(it));
                }
            }
        });
    }
}
