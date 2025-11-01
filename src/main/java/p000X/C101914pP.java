package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.room.TriggerBasedInvalidationTracker;
import androidx.room.TriggerBasedInvalidationTracker$createFlow$1;
import androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.OperationKt;
import androidx.work.OverwritingInputMerger;
import androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1;
import androidx.work.impl.WorkDatabase;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function2;

/* renamed from: X.4pP */
/* loaded from: classes4.dex */
public final class C101914pP extends MYO {
    public static C101914pP A0C;
    public static C101914pP A0D;
    public static final Object A0E;
    public BroadcastReceiver.PendingResult A00;
    public Context A01;
    public C101944pS A02;
    public C102684qn A03;
    public WorkDatabase A04;
    public C4rA A05;
    public InterfaceC161337gx A06;
    public List A07;
    public boolean A08 = false;
    public final C102614qg A09;
    public final C4D0 A0A;
    public volatile RemoteWorkManagerClient A0B;

    static {
        C101804pE.A00("WorkManagerImpl");
        A0E = new Object();
    }

    public C101914pP(Context context, final C101944pS configuration, C102684qn workTaskExecutor, WorkDatabase workDatabase, C102614qg schedulers, InterfaceC161337gx processor, final List trackers) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            throw AnonymousClass001.A0P("Cannot initialize WorkManager in direct boot mode");
        }
        C101804pE c101804pE = new C101804pE();
        synchronized (C101804pE.A00) {
            if (C101804pE.A01 == null) {
                C101804pE.A01 = c101804pE;
            }
        }
        this.A01 = applicationContext;
        this.A06 = processor;
        this.A04 = workDatabase;
        this.A03 = workTaskExecutor;
        this.A09 = schedulers;
        this.A02 = configuration;
        this.A07 = trackers;
        C102044pc c102044pc = (C102044pc) processor;
        AbstractC63382tr abstractC63382tr = c102044pc.A03;
        C24750yX.A0C(abstractC63382tr);
        C43081up c43081upA02 = AbstractC42831uN.A02(abstractC63382tr);
        this.A0A = c43081upA02;
        final WorkDatabase workDatabase2 = this.A04;
        this.A05 = new C4rA(workDatabase2);
        C102684qn c102684qn = this.A03;
        final ExecutorC102054pd executorC102054pd = c102044pc.A01;
        c102684qn.A01(new OSg() { // from class: X.4rB
            @Override // p000X.OSg
            public final void C3u(final C103674t1 c103674t1, boolean z) {
                Executor executor = executorC102054pd;
                final List list = trackers;
                final C101944pS c101944pS = configuration;
                final WorkDatabase workDatabase3 = workDatabase2;
                executor.execute(new Runnable() { // from class: X.5Kl
                    public static final String __redex_internal_original_name = "Schedulers$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        List list2 = list;
                        C103674t1 c103674t12 = c103674t1;
                        WorkDatabase workDatabase4 = workDatabase3;
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC164087lY) it.next()).ADu(c103674t12.A01);
                        }
                        AbstractC103644sy.A00(workDatabase4, list2);
                    }
                });
            }
        });
        ((C102044pc) this.A06).A01.execute(new RunnableC102864rC(applicationContext, this));
        Context context2 = this.A01;
        C24750yX.A0G(context2, 1);
        if (AbstractC102884rE.A00(context2, configuration)) {
            final C79B c79b = ((C102894rF) workDatabase.A0M()).A02;
            String[] strArr = {"workspec"};
            final L7W l7w = new L7W(5);
            C102364qE c102364qEA03 = c79b.A00;
            c102364qEA03 = c102364qEA03 == null ? c79b.A03() : c102364qEA03;
            String[] strArr2 = (String[]) Arrays.copyOf(strArr, 1);
            C24750yX.A0G(strArr2, 0);
            TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = c102364qEA03.A03;
            C03R c03rA06 = triggerBasedInvalidationTracker.A06(strArr2);
            String[] strArr3 = (String[]) c03rA06.first;
            int[] iArr = (int[]) c03rA06.second;
            C24750yX.A0G(strArr3, 0);
            C24750yX.A0G(iArr, 1);
            InterfaceC17500kW c07400Ar = new C07400Ar(new TriggerBasedInvalidationTracker$createFlow$1(triggerBasedInvalidationTracker, null, iArr, strArr3, true));
            CXd cXd = c102364qEA03.A01;
            c07400Ar = cXd != null ? AbstractC07300Ae.A03(c07400Ar, new C28953DjT(cXd.A0A, strArr3)) : c07400Ar;
            Integer num = C0RG.A00;
            final InterfaceC17500kW interfaceC17500kWA00 = C0B4.A00(num, c07400Ar, -1);
            C0B1.A03(c43081upA02, new AnonymousClass189((Function2) new C22438Alc(context2, null, 0), AbstractC07440Ax.A01(C0B4.A00(num, new AnonymousClass189(new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1(null), new InterfaceC17500kW() { // from class: X.4rP
                @Override // p000X.InterfaceC17500kW
                public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
                    Object objCollect = interfaceC17500kWA00.collect(new FlowUtil$createFlow$$inlined$map$1$2(c79b, l7w, interfaceC17470kT), interfaceC09350Kg);
                    return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
                }
            }, 2), -1)), 4));
        }
    }

    public static C101914pP A00(Context context) {
        C101914pP c101914pPA00;
        synchronized (A0E) {
            try {
                c101914pPA00 = A0D;
                if (c101914pPA00 == null) {
                    c101914pPA00 = A0C;
                }
                if (c101914pPA00 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof C0Z1) {
                        A01(applicationContext, AbstractC101924pQ.A00());
                        c101914pPA00 = A00(applicationContext);
                    } else {
                        Object objInvoke = null;
                        try {
                            objInvoke = applicationContext.getClass().getMethod("getDelegate", null).invoke(applicationContext, null);
                        } catch (Exception unused) {
                        }
                        if (objInvoke == null || !(objInvoke instanceof C0Z1)) {
                            throw AnonymousClass001.A0P("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                        }
                        A01(applicationContext, AbstractC101924pQ.A00());
                        c101914pPA00 = A00(applicationContext);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c101914pPA00;
    }

    public static void A01(Context context, C101944pS configuration) {
        synchronized (A0E) {
            if (A0D == null) {
                Context applicationContext = context.getApplicationContext();
                C101914pP c101914pP = A0C;
                if (c101914pP == null) {
                    C24750yX.A0G(applicationContext, 0);
                    C102044pc c102044pc = new C102044pc(configuration.A08);
                    final Context applicationContext2 = applicationContext.getApplicationContext();
                    C24750yX.A0C(applicationContext2);
                    ExecutorC102054pd executorC102054pd = c102044pc.A01;
                    C24750yX.A0C(executorC102054pd);
                    InterfaceC161307gu interfaceC161307gu = configuration.A01;
                    applicationContext.getResources();
                    final int i = 2;
                    C24750yX.A0G(interfaceC161307gu, 2);
                    C102094pi c102094piA00 = AbstractC102074pg.A00(applicationContext2, WorkDatabase.class, "androidx.work.workdb");
                    c102094piA00.A00 = new InterfaceC161887hq() { // from class: X.4pk
                        @Override // p000X.InterfaceC161887hq
                        public final InterfaceC165537oA AIr(C4q9 c4q9) {
                            Context context2 = applicationContext2;
                            String str = c4q9.A02;
                            C4q8 c4q8 = c4q9.A01;
                            if (str == null || str.length() == 0) {
                                throw AnonymousClass001.A0L("Must set a non-null database name to a configuration that uses the no backup directory.");
                            }
                            return new C102324qA(context2, c4q8, str, true, true);
                        }
                    };
                    c102094piA00.A03 = executorC102054pd;
                    c102094piA00.A0B.add(new C7Sv(interfaceC161307gu) { // from class: X.4pm
                        public final InterfaceC161307gu A00;

                        public C102124pm(InterfaceC161307gu interfaceC161307gu2) {
                            this.A00 = interfaceC161307gu2;
                        }
                    });
                    c102094piA00.A02(new C79D() { // from class: X.4po
                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS("\n    CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id`\n    INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
                            interfaceC165557oC.ASS("\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    ");
                            interfaceC165557oC.ASS("DROP TABLE IF EXISTS alarmInfo");
                            interfaceC165557oC.ASS("\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                ");
                        }
                    });
                    final int i2 = 3;
                    c102094piA00.A02(new C79D(applicationContext2, i, i2) { // from class: X.4pq
                        public final Context A00;

                        {
                            super(i, i2);
                            this.A00 = applicationContext2;
                        }

                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            if (super.A00 >= 10) {
                                interfaceC165557oC.AST(AnonymousClass001.A1a("reschedule_needed", 1));
                            } else {
                                this.A00.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                            }
                        }
                    });
                    c102094piA00.A02(new C79D() { // from class: X.4pr
                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
                        }
                    });
                    c102094piA00.A02(new C79D() { // from class: X.4pt
                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
                            interfaceC165557oC.ASS("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
                        }
                    });
                    final int i3 = 5;
                    final int i4 = 6;
                    c102094piA00.A02(new C79D(applicationContext2, i3, i4) { // from class: X.4pq
                        public final Context A00;

                        {
                            super(i3, i4);
                            this.A00 = applicationContext2;
                        }

                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            if (super.A00 >= 10) {
                                interfaceC165557oC.AST(AnonymousClass001.A1a("reschedule_needed", 1));
                            } else {
                                this.A00.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                            }
                        }
                    });
                    c102094piA00.A02(new C79D() { // from class: X.4pu
                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS("\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
                        }
                    });
                    c102094piA00.A02(new C79D() { // from class: X.4pv
                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
                        }
                    });
                    c102094piA00.A02(new C79D() { // from class: X.4pw
                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
                        }
                    });
                    c102094piA00.A02(new C79D(applicationContext2) { // from class: X.4px
                        public final Context A00;

                        {
                            super(9, 10);
                            this.A00 = applicationContext2;
                        }

                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                            Context context2 = this.A00;
                            SharedPreferences sharedPreferences = context2.getSharedPreferences("androidx.work.util.preferences", 0);
                            if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                                long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                                long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                                interfaceC165557oC.ABP();
                                try {
                                    interfaceC165557oC.AST(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                                    interfaceC165557oC.AST(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                                    sharedPreferences.edit().clear().apply();
                                    interfaceC165557oC.D5i();
                                } finally {
                                    interfaceC165557oC.ARY();
                                }
                            }
                            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("androidx.work.util.id", 0);
                            if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                                int i5 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                                int i6 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                                interfaceC165557oC.ABP();
                                interfaceC165557oC.AST(new Object[]{"next_job_scheduler_id", Integer.valueOf(i5)});
                                interfaceC165557oC.AST(new Object[]{"next_alarm_manager_id", Integer.valueOf(i6)});
                                sharedPreferences2.edit().clear().apply();
                                interfaceC165557oC.D5i();
                            }
                        }
                    });
                    final int i5 = 10;
                    final int i6 = 11;
                    c102094piA00.A02(new C79D(applicationContext2, i5, i6) { // from class: X.4pq
                        public final Context A00;

                        {
                            super(i5, i6);
                            this.A00 = applicationContext2;
                        }

                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            if (super.A00 >= 10) {
                                interfaceC165557oC.AST(AnonymousClass001.A1a("reschedule_needed", 1));
                            } else {
                                this.A00.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                            }
                        }
                    });
                    c102094piA00.A02(new C79D() { // from class: X.4py
                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
                        }
                    });
                    c102094piA00.A02(new C79D() { // from class: X.4pz
                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
                            interfaceC165557oC.ASS("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
                        }
                    });
                    c102094piA00.A02(new C79D() { // from class: X.4q0
                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS("DELETE FROM SystemIdInfo WHERE work_spec_id IN (SELECT work_spec_id FROM SystemIdInfo LEFT JOIN WorkSpec ON work_spec_id = id WHERE WorkSpec.id IS NULL)");
                            interfaceC165557oC.ASS("ALTER TABLE `WorkSpec` ADD COLUMN `generation` INTEGER NOT NULL DEFAULT 0");
                            interfaceC165557oC.ASS("CREATE TABLE IF NOT EXISTS `_new_SystemIdInfo` (\n            `work_spec_id` TEXT NOT NULL, \n            `generation` INTEGER NOT NULL DEFAULT 0, \n            `system_id` INTEGER NOT NULL, \n            PRIMARY KEY(`work_spec_id`, `generation`), \n            FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) \n                ON UPDATE CASCADE ON DELETE CASCADE )");
                            interfaceC165557oC.ASS("INSERT INTO `_new_SystemIdInfo` (`work_spec_id`,`system_id`) SELECT `work_spec_id`,`system_id` FROM `SystemIdInfo`");
                            interfaceC165557oC.ASS("DROP TABLE `SystemIdInfo`");
                            interfaceC165557oC.ASS("ALTER TABLE `_new_SystemIdInfo` RENAME TO `SystemIdInfo`");
                        }
                    });
                    c102094piA00.A02(new C79D() { // from class: X.4q1
                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            interfaceC165557oC.ASS(AbstractC18280lx.A0m(AbstractC10760Rg.A0k("UPDATE WorkSpec\n                SET input_merger_class_name = '", OverwritingInputMerger.class.getName(), "'\n                WHERE input_merger_class_name IS NULL\n                ")));
                            interfaceC165557oC.ASS("CREATE TABLE IF NOT EXISTS `_new_WorkSpec` (\n                `id` TEXT NOT NULL,\n                `state` INTEGER NOT NULL,\n                `worker_class_name` TEXT NOT NULL,\n                `input_merger_class_name` TEXT NOT NULL,\n                `input` BLOB NOT NULL,\n                `output` BLOB NOT NULL,\n                `initial_delay` INTEGER NOT NULL,\n                `interval_duration` INTEGER NOT NULL,\n                `flex_duration` INTEGER NOT NULL,\n                `run_attempt_count` INTEGER NOT NULL,\n                `backoff_policy` INTEGER NOT NULL,\n                `backoff_delay_duration` INTEGER NOT NULL,\n                `last_enqueue_time` INTEGER NOT NULL,\n                `minimum_retention_duration` INTEGER NOT NULL,\n                `schedule_requested_at` INTEGER NOT NULL,\n                `run_in_foreground` INTEGER NOT NULL,\n                `out_of_quota_policy` INTEGER NOT NULL,\n                `period_count` INTEGER NOT NULL DEFAULT 0,\n                `generation` INTEGER NOT NULL DEFAULT 0,\n                `required_network_type` INTEGER NOT NULL,\n                `requires_charging` INTEGER NOT NULL,\n                `requires_device_idle` INTEGER NOT NULL,\n                `requires_battery_not_low` INTEGER NOT NULL,\n                `requires_storage_not_low` INTEGER NOT NULL,\n                `trigger_content_update_delay` INTEGER NOT NULL,\n                `trigger_max_content_delay` INTEGER NOT NULL,\n                `content_uri_triggers` BLOB NOT NULL,\n                PRIMARY KEY(`id`)\n                )");
                            interfaceC165557oC.ASS("INSERT INTO `_new_WorkSpec` (\n            `id`,\n            `state`,\n            `worker_class_name`,\n            `input_merger_class_name`,\n            `input`,\n            `output`,\n            `initial_delay`,\n            `interval_duration`,\n            `flex_duration`,\n            `run_attempt_count`,\n            `backoff_policy`,\n            `backoff_delay_duration`,\n            `last_enqueue_time`,\n            `minimum_retention_duration`,\n            `schedule_requested_at`,\n            `run_in_foreground`,\n            `out_of_quota_policy`,\n            `period_count`,\n            `generation`,\n            `required_network_type`,\n            `requires_charging`,\n            `requires_device_idle`,\n            `requires_battery_not_low`,\n            `requires_storage_not_low`,\n            `trigger_content_update_delay`,\n            `trigger_max_content_delay`,\n            `content_uri_triggers`\n            ) SELECT\n            `id`,\n            `state`,\n            `worker_class_name`,\n            `input_merger_class_name`,\n            `input`,\n            `output`,\n            `initial_delay`,\n            `interval_duration`,\n            `flex_duration`,\n            `run_attempt_count`,\n            `backoff_policy`,\n            `backoff_delay_duration`,\n            `last_enqueue_time`,\n            `minimum_retention_duration`,\n            `schedule_requested_at`,\n            `run_in_foreground`,\n            `out_of_quota_policy`,\n            `period_count`,\n            `generation`,\n            `required_network_type`,\n            `requires_charging`,\n            `requires_device_idle`,\n            `requires_battery_not_low`,\n            `requires_storage_not_low`,\n            `trigger_content_update_delay`,\n            `trigger_max_content_delay`,\n            `content_uri_triggers`\n            FROM `WorkSpec`");
                            interfaceC165557oC.ASS("DROP TABLE `WorkSpec`");
                            interfaceC165557oC.ASS("ALTER TABLE `_new_WorkSpec` RENAME TO `WorkSpec`");
                            interfaceC165557oC.ASS("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at`ON `WorkSpec` (`schedule_requested_at`)");
                            interfaceC165557oC.ASS("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON`WorkSpec` (`last_enqueue_time`)");
                        }
                    });
                    final int i7 = 21;
                    final int i8 = 22;
                    c102094piA00.A02(new C79D(applicationContext2, i7, i8) { // from class: X.4pq
                        public final Context A00;

                        {
                            super(i7, i8);
                            this.A00 = applicationContext2;
                        }

                        @Override // p000X.C79D
                        public void A01(InterfaceC165557oC interfaceC165557oC) {
                            C24750yX.A0G(interfaceC165557oC, 0);
                            if (super.A00 >= 10) {
                                interfaceC165557oC.AST(AnonymousClass001.A1a("reschedule_needed", 1));
                            } else {
                                this.A00.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                            }
                        }
                    });
                    c102094piA00.A06 = false;
                    c102094piA00.A05 = true;
                    WorkDatabase workDatabase = (WorkDatabase) c102094piA00.A01();
                    Context applicationContext3 = applicationContext.getApplicationContext();
                    C24750yX.A0C(applicationContext3);
                    C102614qg c102614qg = new C102614qg(applicationContext3, c102044pc);
                    C102684qn c102684qn = new C102684qn(applicationContext.getApplicationContext(), configuration, workDatabase, c102044pc);
                    C102694qo c102694qo = C102694qo.A00;
                    C24750yX.A0G(workDatabase, 3);
                    C24750yX.A0G(c102694qo, 6);
                    c101914pP = new C101914pP(applicationContext.getApplicationContext(), configuration, c102684qn, workDatabase, c102614qg, c102044pc, (List) c102694qo.invoke(applicationContext, configuration, c102044pc, workDatabase, c102614qg, c102684qn));
                    A0C = c101914pP;
                }
                A0D = c101914pP;
            } else if (A0C != null) {
                throw AnonymousClass001.A0P("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
        }
    }

    public C102994rd A04(String str) {
        WorkDatabase workDatabase = this.A04;
        InterfaceC161337gx interfaceC161337gx = this.A06;
        C22373AkZ c22373AkZ = new C22373AkZ(str, C24750yX.A0V(workDatabase, interfaceC161337gx) ? 1 : 0);
        ExecutorC102054pd executorC102054pd = ((C102044pc) interfaceC161337gx).A01;
        C24750yX.A0C(executorC102054pd);
        return AbstractC102974rb.A00(new C123865sL("loadStatusFuture", executorC102054pd, new L73(13, workDatabase, c22373AkZ)));
    }

    public C103024rg A05(String uniqueWorkName) {
        C24750yX.A0G(uniqueWorkName, 0);
        InterfaceC161317gv interfaceC161317gv = this.A02.A04;
        String strA0Z = AbstractC10760Rg.A0Z("CancelWorkByName_", uniqueWorkName);
        ExecutorC102054pd executorC102054pd = ((C102044pc) this.A06).A01;
        C24750yX.A0C(executorC102054pd);
        return OperationKt.A00(interfaceC161317gv, strA0Z, executorC102054pd, new C22410AlA(uniqueWorkName, this, 0));
    }

    public void A06() {
        synchronized (A0E) {
            this.A08 = true;
            BroadcastReceiver.PendingResult pendingResult = this.A00;
            if (pendingResult != null) {
                pendingResult.finish();
                AsyncBroadcastReceiverObserver.finish(pendingResult);
                this.A00 = null;
            }
        }
    }

    public void A07() throws Throwable {
        C24750yX.A0G(this.A02.A04, 0);
        boolean zA04 = AbstractC12320Yq.A04();
        if (zA04) {
            try {
                AbstractC12320Yq.A01("ReschedulingWork");
            } finally {
                if (zA04) {
                    AbstractC12330Yr.A00();
                }
            }
        }
        C102714qq.A02(this.A01);
        WorkDatabase workDatabase = this.A04;
        DBUtil__DBUtil_androidKt.A02(((C102894rF) workDatabase.A0M()).A02, new L7W(6), false, true);
        AbstractC103644sy.A00(workDatabase, this.A07);
    }
}
