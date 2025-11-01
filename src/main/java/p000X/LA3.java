package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class LA3 extends C0RQ implements Function0 {
    public final /* synthetic */ String $name;
    public final /* synthetic */ C101914pP $this_enqueueUniquelyNamedPeriodic;
    public final /* synthetic */ C79V $workRequest;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LA3(C79V c79v, C101914pP c101914pP, String str) {
        super(0);
        this.$this_enqueueUniquelyNamedPeriodic = c101914pP;
        this.$name = str;
        this.$workRequest = c79v;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C79V c79v = this.$workRequest;
        C101914pP c101914pP = this.$this_enqueueUniquelyNamedPeriodic;
        C43376KeO c43376KeO = new C43376KeO(c101914pP, c79v, this.$name, 0);
        InterfaceC102504qV interfaceC102504qVA0M = c101914pP.A04.A0M();
        String str = this.$name;
        C79B c79b = ((C102894rF) interfaceC102504qVA0M).A02;
        List list = (List) DBUtil__DBUtil_androidKt.A02(c79b, new L7X(str, 6), true, false);
        if (list.size() > 1) {
            throw AnonymousClass001.A0q("Can't apply UPDATE policy to the chains of work.");
        }
        C103334sO c103334sO = (C103334sO) AbstractC12100Xa.A0V(list);
        if (c103334sO == null) {
            c43376KeO.invoke();
        } else {
            String str2 = c103334sO.A01;
            C101824pG c101824pGBP0 = interfaceC102504qVA0M.BP0(str2);
            if (c101824pGBP0 == null) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A12("WorkSpec with ", str2, ", that matches a name \"", this.$name, "\", wasn't found"));
            }
            if (c101824pGBP0.A06 == 0) {
                throw AnonymousClass001.A0q("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
            }
            if (c103334sO.A00 == EnumC101844pI.CANCELLED) {
                DBUtil__DBUtil_androidKt.A02(c79b, new L7X(str2, 5), false, true);
                c43376KeO.invoke();
            } else {
                C101824pG c101824pG = this.$workRequest.A00;
                EnumC101844pI enumC101844pI = c101824pG.A0E;
                String str3 = c101824pG.A0J;
                String str4 = c101824pG.A0H;
                C101854pJ c101854pJ = c101824pG.A0C;
                C101854pJ c101854pJ2 = c101824pG.A0D;
                long j = c101824pG.A05;
                long j2 = c101824pG.A06;
                long j3 = c101824pG.A04;
                C101884pM c101884pM = c101824pG.A0B;
                int i = c101824pG.A02;
                Integer num = c101824pG.A0F;
                long j4 = c101824pG.A03;
                long j5 = c101824pG.A07;
                long j6 = c101824pG.A08;
                long j7 = c101824pG.A0A;
                boolean z = c101824pG.A0K;
                Integer num2 = c101824pG.A0G;
                int i2 = c101824pG.A01;
                int i3 = c101824pG.A0L;
                long j8 = c101824pG.A09;
                int i4 = c101824pG.A00;
                int i5 = c101824pG.A0M;
                String str5 = c101824pG.A0I;
                C18O.A1L(str2, 0, str4);
                C24750yX.A0G(c101884pM, 9);
                final C101824pG c101824pG2 = new C101824pG(c101884pM, c101854pJ, c101854pJ2, enumC101844pI, num, num2, str2, str3, str4, str5, i, i2, i3, i4, i5, j, j2, j3, j4, j5, j6, j7, j8, z);
                C102684qn c102684qn = this.$this_enqueueUniquelyNamedPeriodic.A03;
                C24750yX.A0C(c102684qn);
                final WorkDatabase workDatabase = this.$this_enqueueUniquelyNamedPeriodic.A04;
                C24750yX.A0C(workDatabase);
                C24750yX.A0C(this.$this_enqueueUniquelyNamedPeriodic.A02);
                final List list2 = this.$this_enqueueUniquelyNamedPeriodic.A07;
                C24750yX.A0C(list2);
                final Set set = this.$workRequest.A01;
                final String str6 = c101824pG2.A0N;
                final C101824pG c101824pGBP02 = workDatabase.A0M().BP0(str6);
                if (c101824pGBP02 == null) {
                    throw C18O.A0S("Worker with ", str6, " doesn't exist");
                }
                if (!c101824pGBP02.A0E.A00()) {
                    if (AnonymousClass001.A1N((c101824pGBP02.A06 > 0L ? 1 : (c101824pGBP02.A06 == 0L ? 0 : -1))) ^ AnonymousClass001.A1N((c101824pG2.A06 > 0L ? 1 : (c101824pG2.A06 == 0L ? 0 : -1)))) {
                        OPM opm = OPM.A00;
                        throw AnonymousClass001.A0q(AbstractC10760Rg.A12("Can't update ", (String) opm.invoke(c101824pGBP02), " Worker to ", (String) opm.invoke(c101824pG2), " Worker. Update operation must preserve worker's type."));
                    }
                    final boolean zA04 = c102684qn.A04(str6);
                    if (!zA04) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC164087lY) it.next()).ADu(str6);
                        }
                    }
                    workDatabase.A0D(new Runnable() { // from class: X.4sc
                        public static final String __redex_internal_original_name = "WorkerUpdater$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            WorkDatabase workDatabase2 = workDatabase;
                            C101824pG c101824pG3 = c101824pGBP02;
                            C101824pG c101824pG4 = c101824pG2;
                            List list3 = list2;
                            String str7 = str6;
                            Set set2 = set;
                            boolean z2 = zA04;
                            InterfaceC102504qV interfaceC102504qVA0M2 = workDatabase2.A0M();
                            InterfaceC102524qX interfaceC102524qXA0N = workDatabase2.A0N();
                            EnumC101844pI enumC101844pI2 = c101824pG3.A0E;
                            int i6 = c101824pG3.A02;
                            long j9 = c101824pG3.A07;
                            int i7 = c101824pG3.A0L + 1;
                            int i8 = c101824pG3.A01;
                            long j10 = c101824pG3.A09;
                            int i9 = c101824pG3.A00;
                            String str8 = c101824pG4.A0N;
                            String str9 = c101824pG4.A0J;
                            String str10 = c101824pG4.A0H;
                            C101854pJ c101854pJ3 = c101824pG4.A0C;
                            C101854pJ c101854pJ4 = c101824pG4.A0D;
                            long j11 = c101824pG4.A05;
                            long j12 = c101824pG4.A06;
                            long j13 = c101824pG4.A04;
                            C101884pM c101884pM2 = c101824pG4.A0B;
                            Integer num3 = c101824pG4.A0F;
                            long j14 = c101824pG4.A03;
                            long j15 = c101824pG4.A08;
                            long j16 = c101824pG4.A0A;
                            boolean z3 = c101824pG4.A0K;
                            Integer num4 = c101824pG4.A0G;
                            int i10 = c101824pG4.A0M;
                            String str11 = c101824pG4.A0I;
                            C24750yX.A0G(str10, 3);
                            C24750yX.A0G(c101884pM2, 9);
                            C101824pG c101824pG5 = new C101824pG(c101884pM2, c101854pJ3, c101854pJ4, enumC101844pI2, num3, num4, str8, str9, str10, str11, i6, i8, i7, i9, i10, j11, j12, j13, j14, j9, j15, j16, j10, z3);
                            if (c101824pG4.A00 == 1) {
                                c101824pG5.A09 = c101824pG4.A09;
                                c101824pG5.A00++;
                            }
                            C102894rF c102894rF = (C102894rF) interfaceC102504qVA0M2;
                            DBUtil__DBUtil_androidKt.A02(c102894rF.A02, new C44819L7a(c102894rF, AbstractC103474sf.A00(c101824pG5, list3), 6), false, true);
                            DBUtil__DBUtil_androidKt.A02(((C103464se) interfaceC102524qXA0N).A01, new L7X(str7, 11), false, true);
                            interfaceC102524qXA0N.BUK(str7, set2);
                            if (z2) {
                                return;
                            }
                            interfaceC102504qVA0M2.BiW(str7, -1L);
                            DBUtil__DBUtil_androidKt.A02(((C103184s5) workDatabase2.A0L()).A01, new L7X(str7, 4), false, true);
                        }
                    });
                    if (!zA04) {
                        AbstractC103644sy.A00(workDatabase, list2);
                    }
                }
            }
        }
        return C0Es.A00;
    }
}
