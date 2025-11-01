package p000X;

import android.text.TextUtils;
import android.util.Log;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* renamed from: X.5KK, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5KK {
    public static final String A00 = C101804pE.A00("EnqueueRunnable");

    public static void A00(C5KJ workContinuation) {
        int i;
        if (C5KJ.A01(workContinuation, new HashSet())) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("WorkContinuation has cycles (");
            sbA0k.append(workContinuation);
            throw AnonymousClass001.A0Q(")", sbA0k);
        }
        C101914pP c101914pP = workContinuation.A02;
        WorkDatabase workDatabase = c101914pP.A04;
        workDatabase.A0A();
        try {
            C24750yX.A0G(c101914pP.A02, 1);
            ArrayList arrayListA1E = AbstractC16250gj.A1E(workContinuation);
            int i2 = 0;
            while (!arrayListA1E.isEmpty()) {
                C5KJ c5kj = (C5KJ) AbstractC11850Vz.A03(arrayListA1E);
                List list = c5kj.A07;
                C24750yX.A0C(list);
                if ((list instanceof Collection) && list.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = list.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (!((C79V) it.next()).A00.A0B.A04.isEmpty() && (i = i + 1) < 0) {
                            AbstractC16250gj.A1K();
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                i2 += i;
                List list2 = c5kj.A06;
                if (list2 != null) {
                    arrayListA1E.addAll(list2);
                }
            }
            if (i2 != 0) {
                int iIntValue = ((Integer) DBUtil__DBUtil_androidKt.A02(((C102894rF) workDatabase.A0M()).A02, new L7W(4), true, false)).intValue();
                if (iIntValue + i2 > 8) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A10("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: ", ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.", 8, iIntValue, i2));
                }
            }
            boolean zA01 = A01(workContinuation);
            workDatabase.A0B();
            if (zA01) {
                AbstractC103644sy.A00(workDatabase, c101914pP.A07);
            }
        } finally {
            C79B.A01(workDatabase);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bb A[PHI: r8 r17 r19 r20 r21 r22
      0x01bb: PHI (r8v2 java.lang.String[]) = 
      (r8v1 java.lang.String[])
      (r8v1 java.lang.String[])
      (r8v1 java.lang.String[])
      (r8v4 java.lang.String[])
      (r8v1 java.lang.String[])
     binds: [B:32:0x00b3, B:33:0x00b5, B:35:0x00d0, B:76:0x01b0, B:54:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r17v2 boolean) = (r17v1 boolean), (r17v1 boolean), (r17v1 boolean), (r17v4 boolean), (r17v1 boolean) binds: [B:32:0x00b3, B:33:0x00b5, B:35:0x00d0, B:76:0x01b0, B:54:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r19v2 boolean) = (r19v1 boolean), (r19v1 boolean), (r19v1 boolean), (r19v4 boolean), (r19v1 boolean) binds: [B:32:0x00b3, B:33:0x00b5, B:35:0x00d0, B:76:0x01b0, B:54:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r20v2 boolean) = (r20v1 boolean), (r20v1 boolean), (r20v1 boolean), (r20v4 boolean), (r20v1 boolean) binds: [B:32:0x00b3, B:33:0x00b5, B:35:0x00d0, B:76:0x01b0, B:54:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r21v2 boolean) = (r21v1 boolean), (r21v1 boolean), (r21v1 boolean), (r21v3 boolean), (r21v1 boolean) binds: [B:32:0x00b3, B:33:0x00b5, B:35:0x00d0, B:76:0x01b0, B:54:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r22v3 boolean) = (r22v0 boolean), (r22v0 boolean), (r22v0 boolean), (r22v0 boolean), (r22v7 boolean) binds: [B:32:0x00b3, B:33:0x00b5, B:35:0x00d0, B:76:0x01b0, B:54:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c5  */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C5KJ c5kj) {
        boolean zA1T;
        boolean zA1W;
        boolean z;
        boolean z2;
        int length;
        List<C5KJ> list = c5kj.A06;
        boolean zA01 = false;
        if (list != null) {
            for (C5KJ c5kj2 : list) {
                if (c5kj2.A00) {
                    C101804pE.A01();
                    Log.w(A00, AbstractC10760Rg.A0k("Already enqueued work ids (", TextUtils.join(", ", c5kj2.A05), ")"));
                } else {
                    zA01 |= A01(c5kj2);
                }
            }
        }
        HashSet hashSetA00 = C5KJ.A00(c5kj);
        C101914pP c101914pP = c5kj.A02;
        List<C79V> list2 = c5kj.A07;
        String[] strArr = (String[]) hashSetA00.toArray(new String[0]);
        String str = c5kj.A04;
        Integer num = c5kj.A03;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase = c101914pP.A04;
        boolean z3 = false;
        if (strArr == null || (length = strArr.length) <= 0) {
            zA1T = false;
            zA1W = true;
            z = false;
            z2 = false;
        } else {
            zA1T = true;
            int i = 0;
            zA1W = true;
            z = false;
            z2 = false;
            do {
                String str2 = strArr[i];
                C101824pG c101824pGBP0 = workDatabase.A0M().BP0(str2);
                if (c101824pGBP0 == null) {
                    C101804pE.A01();
                    Log.e(A00, AbstractC10760Rg.A0k("Prerequisite ", str2, " doesn't exist; not enqueuing"));
                    break;
                }
                EnumC101844pI enumC101844pI = c101824pGBP0.A0E;
                zA1W &= C18O.A1W(enumC101844pI, EnumC101844pI.SUCCEEDED);
                if (enumC101844pI == EnumC101844pI.FAILED) {
                    z2 = true;
                } else if (enumC101844pI == EnumC101844pI.CANCELLED) {
                    z = true;
                }
                i++;
            } while (i < length);
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || zA1T) {
            for (C79V c79v : list2) {
                C101824pG c101824pG = c79v.A00;
                if (!zA1T || zA1W) {
                    c101824pG.A07 = jCurrentTimeMillis;
                } else {
                    c101824pG.A0E = z2 ? EnumC101844pI.FAILED : z ? EnumC101844pI.CANCELLED : EnumC101844pI.BLOCKED;
                }
                if (c101824pG.A0E == EnumC101844pI.ENQUEUED) {
                    z3 = true;
                }
                C102894rF c102894rF = (C102894rF) workDatabase.A0M();
                DBUtil__DBUtil_androidKt.A02(c102894rF.A02, new C44819L7a(c102894rF, AbstractC103474sf.A00(c101824pG, c101914pP.A07), 9), false, true);
                if (zA1T) {
                    for (String str3 : strArr) {
                        C47885Mpv c47885Mpv = new C47885Mpv(C24750yX.A03(c79v.A02), str3);
                        C5KS c5ks = (C5KS) workDatabase.A0H();
                        DBUtil__DBUtil_androidKt.A02(c5ks.A01, new C44819L7a(c5ks, c47885Mpv, 2), false, true);
                    }
                }
                InterfaceC102524qX interfaceC102524qXA0N = workDatabase.A0N();
                UUID uuid = c79v.A02;
                String string = uuid.toString();
                C24750yX.A0C(string);
                interfaceC102524qXA0N.BUK(string, c79v.A01);
                if (!zIsEmpty) {
                    C5KL c5kl = (C5KL) workDatabase.A0K();
                    DBUtil__DBUtil_androidKt.A02(c5kl.A01, new C44819L7a(c5kl, new C5KM(str, C24750yX.A03(uuid)), 5), false, true);
                }
            }
        } else {
            List<C103334sO> list3 = (List) DBUtil__DBUtil_androidKt.A02(((C102894rF) workDatabase.A0M()).A02, new L7X(str, 6), true, false);
            if (!list3.isEmpty()) {
                if (num == C0RG.A0C || num == C0RG.A0N) {
                    InterfaceC102514qW interfaceC102514qWA0H = workDatabase.A0H();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (C103334sO c103334sO : list3) {
                        String str4 = c103334sO.A01;
                        if (!AnonymousClass001.A1U(DBUtil__DBUtil_androidKt.A02(((C5KS) interfaceC102514qWA0H).A01, new L7X(str4, 1), true, false))) {
                            EnumC101844pI enumC101844pI2 = c103334sO.A00;
                            boolean zA1W2 = C18O.A1W(enumC101844pI2, EnumC101844pI.SUCCEEDED) & zA1W;
                            if (enumC101844pI2 == EnumC101844pI.FAILED) {
                                z2 = true;
                            } else if (enumC101844pI2 == EnumC101844pI.CANCELLED) {
                                z = true;
                            }
                            arrayListA0t.add(str4);
                            zA1W = zA1W2;
                        }
                    }
                    ArrayList arrayListEmptyList = arrayListA0t;
                    arrayListEmptyList = arrayListA0t;
                    if (num == C0RG.A0N && (z || z2)) {
                        C79B c79b = ((C102894rF) workDatabase.A0M()).A02;
                        Iterator it = ((List) DBUtil__DBUtil_androidKt.A02(c79b, new L7X(str, 6), true, false)).iterator();
                        while (it.hasNext()) {
                            DBUtil__DBUtil_androidKt.A02(c79b, new L7X(((C103334sO) it.next()).A01, 5), false, true);
                        }
                        z = false;
                        z2 = false;
                        arrayListEmptyList = Collections.emptyList();
                    }
                    strArr = (String[]) arrayListEmptyList.toArray(strArr);
                    zA1T = C18O.A1T(strArr.length);
                } else {
                    if (num == C0RG.A01) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            EnumC101844pI enumC101844pI3 = ((C103334sO) it2.next()).A00;
                            if (enumC101844pI3 == EnumC101844pI.ENQUEUED || enumC101844pI3 == EnumC101844pI.RUNNING) {
                                break;
                            }
                        }
                    }
                    AbstractC118475hm.A02(c101914pP, str);
                    InterfaceC102504qV interfaceC102504qVA0M = workDatabase.A0M();
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        DBUtil__DBUtil_androidKt.A02(((C102894rF) interfaceC102504qVA0M).A02, new L7X(((C103334sO) it3.next()).A01, 5), false, true);
                    }
                    z3 = true;
                }
                while (r16.hasNext()) {
                }
            }
        }
        c5kj.A00 = true;
        return z3 | zA01;
    }
}
