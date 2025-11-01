package p000X;

/* renamed from: X.79C */
/* loaded from: classes4.dex */
public abstract class C79C implements InterfaceC161297gt {
    public final int A00;
    public final String A01;
    public final String A02;

    public C79C(int i, String str, String str2) {
        this.A00 = i;
        this.A01 = str;
        this.A02 = str2;
    }

    public C7Xs A04(InterfaceC50857OfT interfaceC50857OfT) {
        throw AnonymousClass001.A0P("NOP delegate should never be called");
    }

    public void A05() {
        if (!(this instanceof C102314q6)) {
            throw AnonymousClass001.A0P("NOP delegate should never be called");
        }
    }

    public void A06(InterfaceC50857OfT interfaceC50857OfT) {
        if (!(this instanceof C102314q6)) {
            throw AnonymousClass001.A0P("NOP delegate should never be called");
        }
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        AbstractC103134ru.A00(interfaceC50857OfT, AbstractC44809L6o.A00(83));
        AbstractC103134ru.A00(interfaceC50857OfT, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
    }

    public void A07(InterfaceC50857OfT interfaceC50857OfT) {
        if (!(this instanceof C102314q6)) {
            throw AnonymousClass001.A0P("NOP delegate should never be called");
        }
        AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `Dependency`");
        AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `WorkSpec`");
        AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `WorkTag`");
        AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `SystemIdInfo`");
        AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `WorkName`");
        AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `WorkProgress`");
        AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `Preference`");
    }

    public void A08(InterfaceC50857OfT interfaceC50857OfT) {
        if (!(this instanceof C102314q6)) {
            throw AnonymousClass001.A0P("NOP delegate should never be called");
        }
        AbstractC103134ru.A00(interfaceC50857OfT, AbstractC44809L6o.A00(256));
        ((C102314q6) this).A00.A0C(interfaceC50857OfT);
    }

    public void A09(InterfaceC50857OfT interfaceC50857OfT) {
        if (!(this instanceof C102314q6)) {
            throw AnonymousClass001.A0P("NOP delegate should never be called");
        }
    }

    public void A0A(InterfaceC50857OfT interfaceC50857OfT) {
        if (!(this instanceof C102314q6)) {
            throw AnonymousClass001.A0P("NOP delegate should never be called");
        }
        AbstractC155927Te.A00(interfaceC50857OfT);
    }
}
