package p000X;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;

/* renamed from: X.4qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C102694qo extends C0L1 implements C08S {
    public static final C102694qo A00 = new C102694qo();

    public C102694qo() {
        super(6, AbstractC102704qp.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
    }

    @Override // p000X.C08S
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Context context = (Context) obj;
        C101944pS c101944pS = (C101944pS) obj2;
        InterfaceC161337gx interfaceC161337gx = (InterfaceC161337gx) obj3;
        WorkDatabase workDatabase = (WorkDatabase) obj4;
        C102614qg c102614qg = (C102614qg) obj5;
        C102684qn c102684qn = (C102684qn) obj6;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c101944pS, 1);
        C24750yX.A0G(interfaceC161337gx, 2);
        C24750yX.A0G(workDatabase, 3);
        C24750yX.A0G(c102614qg, 4);
        C24750yX.A0G(c102684qn, 5);
        C102714qq c102714qq = new C102714qq(context, c101944pS, workDatabase);
        AbstractC102744qu.A00(context, SystemJobService.class, true);
        C101804pE.A01();
        return AbstractC16250gj.A1H(c102714qq, new C102764qw(context, c101944pS, c102684qn, new C102754qv(c102684qn, interfaceC161337gx), c102614qg, interfaceC161337gx));
    }
}
