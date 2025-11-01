package p000X;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import androidx.room.coroutines.ConnectionPoolImpl;
import androidx.room.coroutines.Pool;
import java.io.File;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.4q7 */
/* loaded from: classes4.dex */
public final class C4q7 {
    public InterfaceC165557oC A00;
    public boolean A01;
    public boolean A02;
    public final C102284q2 A03;
    public final C79C A04;
    public final InterfaceC165567oD A05;
    public final List A06;

    public C4q7(C102284q2 c102284q2, C79C c79c) {
        InterfaceC165567oD interfaceC165567oDA00;
        C102354qD c102354qD;
        this.A03 = c102284q2;
        this.A04 = c79c;
        this.A06 = c102284q2.A09;
        C5KH c5kh = c102284q2.A03;
        if (c5kh == null) {
            InterfaceC161887hq interfaceC161887hq = c102284q2.A04;
            if (interfaceC161887hq == null) {
                throw AnonymousClass001.A0L("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            interfaceC165567oDA00 = new C102354qD(new C102344qC(interfaceC161887hq.AIr(new C4q9(c102284q2.A00, new C4q8(this, c79c.A00), c102284q2.A07))));
        } else {
            String str = c102284q2.A07;
            if (str == null) {
                interfaceC165567oDA00 = new ConnectionPoolImpl(new C48904Nd5(this, c5kh));
            } else {
                C48904Nd5 c48904Nd5 = new C48904Nd5(this, c5kh);
                int iIntValue = c102284q2.A06.intValue();
                int i = 1;
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        throw AnonymousClass001.A0P(AbstractC10760Rg.A0a("Can't get max number of reader for journal mode '", "AUTOMATIC", '\''));
                    }
                    i = 4;
                }
                interfaceC165567oDA00 = A00(c48904Nd5, str, i);
            }
        }
        this.A05 = interfaceC165567oDA00;
        boolean z = this.A03.A06 == C0RG.A0C;
        if (!(interfaceC165567oDA00 instanceof C102354qD) || (c102354qD = (C102354qD) interfaceC165567oDA00) == null) {
            return;
        }
        c102354qD.A00.A00.D6t(z);
    }

    public static final ConnectionPoolImpl A00(C5KH c5kh, String str, int i) {
        ConnectionPoolImpl connectionPoolImpl = new ConnectionPoolImpl();
        connectionPoolImpl.A04 = new ThreadLocal();
        connectionPoolImpl.A05 = new AtomicBoolean(false);
        connectionPoolImpl.A00 = AbstractC065506r.A02(C06q.A08, 30);
        connectionPoolImpl.A03 = c5kh;
        connectionPoolImpl.A01 = new Pool(new C50234OHu(c5kh, str, 0), i);
        connectionPoolImpl.A02 = new Pool(new C50234OHu(c5kh, str, 1), 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return connectionPoolImpl;
    }

    private final void A01(InterfaceC50857OfT interfaceC50857OfT) {
        AbstractC103134ru.A00(interfaceC50857OfT, AbstractC44809L6o.A00(83));
        AbstractC103134ru.A00(interfaceC50857OfT, AbstractC10760Rg.A0k("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '", this.A04.A01, "')"));
    }

    public static final void A02(InterfaceC50857OfT interfaceC50857OfT) {
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("PRAGMA busy_timeout");
        try {
            interfaceC44831L7oCiQ.DD4();
            long j = interfaceC44831L7oCiQ.getLong(0);
            interfaceC44831L7oCiQ.close();
            if (j < 3000) {
                AbstractC103134ru.A00(interfaceC50857OfT, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C15W.A00(interfaceC44831L7oCiQ, th);
                throw th2;
            }
        }
    }

    public final void A03(InterfaceC50857OfT interfaceC50857OfT) {
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (interfaceC44831L7oCiQ.DD4()) {
                if (interfaceC44831L7oCiQ.getLong(0) == 0) {
                    z = true;
                }
            }
            interfaceC44831L7oCiQ.close();
            C79C c79c = this.A04;
            c79c.A06(interfaceC50857OfT);
            if (!z) {
                C7Xs c7XsA04 = c79c.A04(interfaceC50857OfT);
                if (!c7XsA04.A01) {
                    throw C18O.A0W("Pre-packaged database has an invalid schema: ", c7XsA04.A00);
                }
            }
            A01(interfaceC50857OfT);
            c79c.A05();
            for (C7Sv c7Sv : this.A06) {
                if (interfaceC50857OfT instanceof C103084ro) {
                    InterfaceC165557oC interfaceC165557oC = ((C103084ro) interfaceC50857OfT).A00;
                    if (c7Sv instanceof C7CD) {
                        Cursor cursorCkK = interfaceC165557oC.CkK("SELECT identity_hash FROM room_master_table WHERE id = 42;");
                        cursorCkK.moveToFirst();
                        String string = cursorCkK.getString(0);
                        cursorCkK.close();
                        C24750yX.A0F(string);
                    }
                }
            }
        } finally {
        }
    }

    public final void A04(InterfaceC50857OfT interfaceC50857OfT) throws Throwable {
        Object c0ak;
        C79C c79c;
        C7Xs c7XsA04;
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = false;
            if (interfaceC44831L7oCiQ.DD4()) {
                if (interfaceC44831L7oCiQ.getLong(0) != 0) {
                    z = true;
                }
            }
            interfaceC44831L7oCiQ.close();
            if (z) {
                interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strBIV = interfaceC44831L7oCiQ.DD4() ? interfaceC44831L7oCiQ.BIV(0) : null;
                    interfaceC44831L7oCiQ.close();
                    C79C c79c2 = this.A04;
                    String str = c79c2.A01;
                    if (!C24750yX.areEqual(str, strBIV) && !C24750yX.areEqual(c79c2.A02, strBIV)) {
                        throw AnonymousClass001.A0P(AbstractC10760Rg.A0x("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ", str, ", found: ", strBIV));
                    }
                } finally {
                }
            } else {
                AbstractC103134ru.A00(interfaceC50857OfT, AbstractC44809L6o.A00(189));
                try {
                    c79c = this.A04;
                    c7XsA04 = c79c.A04(interfaceC50857OfT);
                } catch (Throwable th) {
                    c0ak = new C0AK(th);
                }
                if (!c7XsA04.A01) {
                    throw C18O.A0W("Pre-packaged database has an invalid schema: ", c7XsA04.A00);
                }
                c79c.A09(interfaceC50857OfT);
                A01(interfaceC50857OfT);
                c0ak = C0Es.A00;
                if (!(c0ak instanceof C0AK)) {
                    AbstractC103134ru.A00(interfaceC50857OfT, AbstractC44809L6o.A00(221));
                }
                Throwable thA00 = C0AW.A00(c0ak);
                if (thA00 != null) {
                    AbstractC103134ru.A00(interfaceC50857OfT, AbstractC44809L6o.A00(262));
                    throw thA00;
                }
            }
            this.A04.A08(interfaceC50857OfT);
            for (C7Sv c7Sv : this.A06) {
                if (interfaceC50857OfT instanceof C103084ro) {
                    c7Sv.A00(((C103084ro) interfaceC50857OfT).A00);
                }
            }
            this.A01 = true;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00d5  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0kr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(InterfaceC50857OfT interfaceC50857OfT, int i, int i2) {
        ?? A0t;
        Iterable iterableKeySet;
        AbstractMap abstractMap;
        Iterator it;
        String str;
        InterfaceC161877hp interfaceC161877hp;
        C102284q2 c102284q2 = this.A03;
        C102104pj c102104pj = c102284q2.A02;
        int iA08 = i;
        if (i != i2) {
            boolean z = i2 > i;
            A0t = AnonymousClass001.A0t();
            loop1: while (true) {
                int i3 = iA08;
                if (!z) {
                    if (iA08 <= i2) {
                        break;
                    }
                    AbstractMap abstractMap2 = (AbstractMap) AbstractC93744aC.A0h(c102104pj.A00, iA08);
                    if (abstractMap2 == null) {
                        break;
                    }
                    iterableKeySet = abstractMap2.keySet();
                    abstractMap = abstractMap2;
                    it = iterableKeySet.iterator();
                    while (it.hasNext()) {
                    }
                    break loop1;
                    break loop1;
                }
                if (iA08 >= i2) {
                    break;
                }
                TreeMap treeMap = (TreeMap) AbstractC93744aC.A0h(c102104pj.A00, iA08);
                if (treeMap == null) {
                    break;
                }
                iterableKeySet = treeMap.descendingKeySet();
                abstractMap = treeMap;
                it = iterableKeySet.iterator();
                while (it.hasNext()) {
                    iA08 = C18P.A08(it);
                    if (z) {
                        if (i3 + 1 > iA08 || iA08 > i2) {
                        }
                    } else if (i2 > iA08 || iA08 >= i3) {
                    }
                }
                break loop1;
                Object objA0h = AbstractC93744aC.A0h(abstractMap, iA08);
                C24750yX.A0F(objA0h);
                A0t.add(objA0h);
            }
            if (i <= i2 || !c102284q2.A0G) {
                Set set = c102284q2.A0B;
                if (c102284q2.A0H && (set == null || !set.contains(Integer.valueOf(i)))) {
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0q("A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.", i, i2));
                }
            }
            C79C c79c = this.A04;
            c79c.A07(interfaceC50857OfT);
            Iterator it2 = this.A06.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
            c79c.A06(interfaceC50857OfT);
            return;
        }
        A0t = C17700kr.A00;
        C79C c79c2 = this.A04;
        c79c2.A0A(interfaceC50857OfT);
        for (C79D c79d : A0t) {
            if (c79d instanceof C102494qU) {
                str = "ALTER TABLE `WorkSpec` ADD COLUMN `trace_tag` TEXT DEFAULT NULL";
            } else if (c79d instanceof C102484qT) {
                str = "ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''";
            } else {
                if (c79d instanceof C102464qR) {
                    AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `_new_WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
                    C79D.A00(interfaceC50857OfT, "INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`");
                    AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
                    interfaceC161877hp = ((C102464qR) c79d).A00;
                } else if (c79d instanceof C102454qQ) {
                    str = "ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256";
                } else if (c79d instanceof C102444qO) {
                    AbstractC103134ru.A00(interfaceC50857OfT, "ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
                    str = "ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0";
                } else if (c79d instanceof C102434qN) {
                    AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `_new_WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
                    C79D.A00(interfaceC50857OfT, "INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`");
                    str = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)";
                } else if (c79d instanceof C102404qK) {
                    AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `_new_WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
                    C79D.A00(interfaceC50857OfT, "INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`");
                    AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
                    interfaceC161877hp = ((C102404qK) c79d).A00;
                } else if (c79d instanceof C102394qJ) {
                    AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `_new_WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
                    C79D.A00(interfaceC50857OfT, "INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`");
                    str = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)";
                } else {
                    if (!(interfaceC50857OfT instanceof C103084ro)) {
                        throw new C25040zi("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
                    }
                    c79d.A01(((C103084ro) interfaceC50857OfT).A00);
                }
                if (interfaceC50857OfT instanceof C103084ro) {
                    interfaceC161877hp.CLR(((C103084ro) interfaceC50857OfT).A00);
                }
            }
            AbstractC103134ru.A00(interfaceC50857OfT, str);
        }
        C7Xs c7XsA04 = c79c2.A04(interfaceC50857OfT);
        if (!c7XsA04.A01) {
            throw C18O.A0W("Migration didn't properly handle: ", c7XsA04.A00);
        }
        c79c2.A09(interfaceC50857OfT);
        A01(interfaceC50857OfT);
    }

    public C4q7(C102284q2 c102284q2, Function1 function1) {
        this.A03 = c102284q2;
        this.A04 = new C79C() { // from class: X.7CE
        };
        List list = c102284q2.A09;
        this.A06 = list;
        ArrayList arrayListA0f = AbstractC12100Xa.A0f(new LMI(new S1O(this, 1)), list);
        Context context = c102284q2.A00;
        String str = c102284q2.A07;
        InterfaceC161887hq interfaceC161887hq = c102284q2.A04;
        C102104pj c102104pj = c102284q2.A02;
        Integer num = c102284q2.A06;
        Executor executor = c102284q2.A0D;
        Executor executor2 = c102284q2.A0E;
        Intent intent = c102284q2.A01;
        boolean z = c102284q2.A0H;
        boolean z2 = c102284q2.A0G;
        Set set = c102284q2.A0B;
        File file = c102284q2.A05;
        Callable callable = c102284q2.A0C;
        function1.invoke(new C102284q2(context, intent, c102104pj, c102284q2.A03, interfaceC161887hq, file, num, str, arrayListA0f, c102284q2.A0A, c102284q2.A08, set, callable, executor, executor2, c102284q2.A0F, z, z2));
        throw null;
    }

    public C4q7() {
    }
}
