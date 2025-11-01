package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.NdN */
/* loaded from: classes9.dex */
public final class C48921NdN implements OSg {
    public static final String A05 = C101804pE.A00("CommandHandler");
    public Context A00;
    public InterfaceC161307gu A01;
    public OZY A02;
    public Object A03;
    public Map A04;

    public static void A00(Context context, WorkDatabase workDatabase, C103674t1 id, long triggerAtMillis) {
        int iA01;
        InterfaceC102534qY interfaceC102534qYA0J = workDatabase.A0J();
        C103684t2 c103684t2BHX = interfaceC102534qYA0J.BHX(id);
        if (c103684t2BHX != null) {
            iA01 = c103684t2BHX.A01;
            A01(context, id, iA01);
        } else {
            C103654sz c103654sz = new C103654sz(workDatabase);
            Object objA05 = c103654sz.A00.A05(new LAp(c103654sz, 1));
            C24750yX.A0C(objA05);
            iA01 = AnonymousClass001.A01(objA05);
            C102914rH c102914rH = (C102914rH) interfaceC102534qYA0J;
            DBUtil__DBUtil_androidKt.A02(c102914rH.A01, new C44819L7a(c102914rH, new C103684t2(id.A01, id.A00, iA01), 4), false, true);
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent intentA0E = C18N.A0E(context, SystemAlarmService.class);
        intentA0E.setAction("ACTION_DELAY_MET");
        A02(intentA0E, id);
        PendingIntent service = PendingIntent.getService(context, iA01, intentA0E, 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, triggerAtMillis, service);
        }
    }

    public static void A01(Context context, C103674t1 id, int alarmId) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent intentA0E = C18N.A0E(context, SystemAlarmService.class);
        intentA0E.setAction("ACTION_DELAY_MET");
        A02(intentA0E, id);
        PendingIntent service = PendingIntent.getService(context, alarmId, intentA0E, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        C101804pE.A01();
        alarmManager.cancel(service);
    }

    public static void A02(Intent intent, C103674t1 id) {
        intent.putExtra("KEY_WORKSPEC_ID", id.A01);
        intent.putExtra("KEY_WORKSPEC_GENERATION", id.A00);
    }

    public void A03(Intent intent, C48920NdM c48920NdM, int i) throws Throwable {
        List<C5KQ> listCny;
        Executor executor;
        Runnable runnableC49975O6v;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            C101804pE.A01();
            Context context = this.A00;
            C101914pP c101914pP = c48920NdM.A05;
            C102814r1 c102814r1 = new C102814r1(c101914pP.A09);
            boolean z = false;
            List<C101824pG> list = (List) DBUtil__DBUtil_androidKt.A02(((C102894rF) c101914pP.A04.A0M()).A02, new C56248Ryx(1), true, false);
            Iterator it = list.iterator();
            boolean z2 = false;
            boolean z3 = false;
            boolean zA1X = false;
            while (it.hasNext()) {
                C101884pM c101884pM = ((C101824pG) it.next()).A0B;
                z |= c101884pM.A05;
                z2 |= c101884pM.A06;
                z3 |= c101884pM.A08;
                zA1X |= AbstractC93744aC.A1X(c101884pM.A03, C0RG.A00);
                if (z && z2 && z3 && zA1X) {
                    break;
                }
            }
            Intent intentA08 = AnonymousClass001.A08("androidx.work.impl.background.systemalarm.UpdateProxies");
            intentA08.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intentA08.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", zA1X);
            context.sendBroadcast(intentA08);
            ArrayList arrayListA0r = C18O.A0r(list);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (C101824pG c101824pG : list) {
                if (jCurrentTimeMillis >= c101824pG.A00()) {
                    if (!C24750yX.areEqual(C101884pM.A09, c101824pG.A0B)) {
                        List list2 = c102814r1.A00;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj : list2) {
                            if (((OXT) obj).BWG(c101824pG)) {
                                arrayListA0t.add(obj);
                            }
                        }
                        if (!arrayListA0t.isEmpty()) {
                            C101804pE.A01();
                            AbstractC12100Xa.A0b(", ", "", "", arrayListA0t, OPN.A00, -1);
                        }
                        if (arrayListA0t.isEmpty()) {
                        }
                    }
                    arrayListA0r.add(c101824pG);
                }
            }
            Iterator it2 = arrayListA0r.iterator();
            while (it2.hasNext()) {
                C103674t1 c103674t1A00 = AbstractC103664t0.A00((C101824pG) it2.next());
                Intent intentA0E = C18N.A0E(context, SystemAlarmService.class);
                intentA0E.setAction("ACTION_DELAY_MET");
                A02(intentA0E, c103674t1A00);
                C101804pE.A01();
                OGF.A00(intentA0E, c48920NdM, ((C102044pc) c48920NdM.A09).A02, i);
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            C101804pE.A01();
            c48920NdM.A05.A07();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            C101804pE.A01();
            Log.e(A05, AbstractC10760Rg.A12("Invalid request for ", action, " , requires ", "KEY_WORKSPEC_ID", " ."));
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            C103674t1 c103674t1 = new C103674t1(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
            C101804pE.A01();
            String str = A05;
            WorkDatabase workDatabase = c48920NdM.A05.A04;
            workDatabase.A0A();
            try {
                C101824pG c101824pGBP0 = workDatabase.A0M().BP0(c103674t1.A01);
                if (c101824pGBP0 == null) {
                    C101804pE.A01();
                    StringBuilder sbA0n = AnonymousClass001.A0n("Skipping scheduling ");
                    sbA0n.append(c103674t1);
                    Log.w(str, AnonymousClass001.A0e(AbstractC93724aA.A00(507), sbA0n));
                } else if (c101824pGBP0.A0E.A00()) {
                    C101804pE.A01();
                    StringBuilder sbA0n2 = AnonymousClass001.A0n("Skipping scheduling ");
                    sbA0n2.append(c103674t1);
                    Log.w(str, AnonymousClass001.A0e("because it is finished.", sbA0n2));
                } else {
                    long jA00 = c101824pGBP0.A00();
                    if (!C24750yX.areEqual(C101884pM.A09, c101824pGBP0.A0B)) {
                        C101804pE.A01();
                        Context context2 = this.A00;
                        A00(context2, workDatabase, c103674t1, jA00);
                        Intent intentA0E2 = C18N.A0E(context2, SystemAlarmService.class);
                        intentA0E2.setAction("ACTION_CONSTRAINTS_CHANGED");
                        OGF.A00(intentA0E2, c48920NdM, ((C102044pc) c48920NdM.A09).A02, i);
                    } else {
                        C101804pE.A01();
                        A00(this.A00, workDatabase, c103674t1, jA00);
                    }
                    workDatabase.A0B();
                }
                return;
            } finally {
                C79B.A01(workDatabase);
            }
        }
        if (!"ACTION_DELAY_MET".equals(action)) {
            if (!"ACTION_STOP_WORK".equals(action)) {
                if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                    C101804pE.A01();
                    Log.w(A05, AnonymousClass001.A0Z(intent, "Ignoring intent ", AnonymousClass001.A0k()));
                    return;
                } else {
                    C103674t1 c103674t12 = new C103674t1(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
                    boolean z4 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
                    C101804pE.A01();
                    C3u(c103674t12, z4);
                    return;
                }
            }
            Bundle extras2 = intent.getExtras();
            String string = extras2.getString("KEY_WORKSPEC_ID");
            if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
                int i2 = extras2.getInt("KEY_WORKSPEC_GENERATION");
                ArrayList arrayListA0u = AnonymousClass001.A0u(1);
                C5KQ c5kqCnx = this.A02.Cnx(new C103674t1(string, i2));
                listCny = arrayListA0u;
                if (c5kqCnx != null) {
                    arrayListA0u.add(c5kqCnx);
                    listCny = arrayListA0u;
                }
            } else {
                listCny = this.A02.Cny(string);
            }
            for (C5KQ c5kq : listCny) {
                C101804pE.A01();
                InterfaceC161897hr interfaceC161897hr = c48920NdM.A04;
                C24750yX.A0G(c5kq, 1);
                interfaceC161897hr.DDV(c5kq, -512);
                Context context3 = this.A00;
                WorkDatabase workDatabase2 = c48920NdM.A05.A04;
                C103674t1 c103674t13 = c5kq.A00;
                InterfaceC102534qY interfaceC102534qYA0J = workDatabase2.A0J();
                C103684t2 c103684t2BHX = interfaceC102534qYA0J.BHX(c103674t13);
                if (c103684t2BHX != null) {
                    A01(context3, c103674t13, c103684t2BHX.A01);
                    C101804pE.A01();
                    final String str2 = c103674t13.A01;
                    final int i3 = c103674t13.A00;
                    DBUtil__DBUtil_androidKt.A02(((C102914rH) interfaceC102534qYA0J).A01, new Function1() { // from class: X.OI5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            String str3 = str2;
                            int i4 = i3;
                            InterfaceC44831L7o interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj2).CiQ("DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?");
                            try {
                                interfaceC44831L7oCiQ.ABy(1, str3);
                                interfaceC44831L7oCiQ.ABr(2, i4);
                                interfaceC44831L7oCiQ.DD4();
                                interfaceC44831L7oCiQ.close();
                                return null;
                            } catch (Throwable th) {
                                interfaceC44831L7oCiQ.close();
                                throw th;
                            }
                        }
                    }, false, true);
                }
                c48920NdM.C3u(c103674t13, false);
            }
            return;
        }
        synchronized (this.A03) {
            C103674t1 c103674t14 = new C103674t1(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
            C101804pE.A01();
            Map map = this.A04;
            if (map.containsKey(c103674t14)) {
                C101804pE.A01();
            } else {
                Context context4 = this.A00;
                C5KQ c5kqDFN = this.A02.DFN(c103674t14);
                C48923NdP c48923NdP = new C48923NdP();
                c48923NdP.A02 = context4;
                c48923NdP.A01 = i;
                c48923NdP.A05 = c48920NdM;
                c48923NdP.A07 = c5kqDFN.A00;
                c48923NdP.A04 = c5kqDFN;
                C102614qg c102614qg = c48920NdM.A05.A09;
                C102044pc c102044pc = (C102044pc) c48920NdM.A09;
                c48923NdP.A0A = c102044pc.A01;
                c48923NdP.A09 = c102044pc.A02;
                c48923NdP.A0B = c102044pc.A03;
                c48923NdP.A06 = new C102814r1(c102614qg);
                c48923NdP.A0C = false;
                c48923NdP.A00 = 0;
                c48923NdP.A08 = AnonymousClass001.A0S();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(c103674t14, c48923NdP);
                String str3 = c48923NdP.A07.A01;
                c48923NdP.A03 = AbstractC48474N6r.A00(c48923NdP.A02, AbstractC10760Rg.A0G(c48923NdP.A01, str3, " (", ")"));
                C101804pE.A01();
                C0HT.A00(c48923NdP.A03);
                C101824pG c101824pGBP02 = c48923NdP.A05.A05.A04.A0M().BP0(str3);
                if (c101824pGBP02 == null) {
                    executor = c48923NdP.A0A;
                    runnableC49975O6v = new RunnableC49974O6u(c48923NdP);
                } else {
                    boolean z5 = !C24750yX.areEqual(C101884pM.A09, c101824pGBP02.A0B);
                    c48923NdP.A0C = z5;
                    if (z5) {
                        c48923NdP.A0D = C5KO.A00(c48923NdP, c48923NdP.A06, c101824pGBP02, c48923NdP.A0B);
                    } else {
                        C101804pE.A01();
                        executor = c48923NdP.A0A;
                        runnableC49975O6v = new RunnableC49975O6v(c48923NdP);
                    }
                }
                executor.execute(runnableC49975O6v);
            }
        }
    }

    @Override // p000X.OSg
    public void C3u(C103674t1 id, boolean needsReschedule) {
        synchronized (this.A03) {
            C48923NdP c48923NdP = (C48923NdP) this.A04.remove(id);
            this.A02.Cnx(id);
            if (c48923NdP != null) {
                C101804pE.A01();
                C103674t1 c103674t1 = c48923NdP.A07;
                C48923NdP.A00(c48923NdP);
                if (needsReschedule) {
                    Intent intentA0E = C18N.A0E(c48923NdP.A02, SystemAlarmService.class);
                    intentA0E.setAction("ACTION_SCHEDULE_WORK");
                    A02(intentA0E, c103674t1);
                    OGF.A00(intentA0E, c48923NdP.A05, c48923NdP.A09, c48923NdP.A01);
                }
                if (c48923NdP.A0C) {
                    Intent intentA0E2 = C18N.A0E(c48923NdP.A02, SystemAlarmService.class);
                    intentA0E2.setAction("ACTION_CONSTRAINTS_CHANGED");
                    OGF.A00(intentA0E2, c48923NdP.A05, c48923NdP.A09, c48923NdP.A01);
                }
            }
        }
    }
}
