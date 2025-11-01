package p000X;

import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.4q6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102314q6 extends C79C {
    public final /* synthetic */ WorkDatabase_Impl A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C102314q6(WorkDatabase_Impl workDatabase_Impl) {
        super(23, "86254750241babac4b8d52996a675549", "1cbd3130fa23b59692c061c594c16cc0");
        this.A00 = workDatabase_Impl;
    }

    public static NGV A00(String str, String str2, String str3, int i) {
        return new NGV(str, str2, str3, i, 1, true);
    }

    public static void A01(String str, AbstractCollection abstractCollection) {
        abstractCollection.add(new N3C("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(str), Arrays.asList("id")));
    }

    public static void A02(String str, AbstractMap abstractMap) {
        abstractMap.put(str, new NGV(str, "TEXT", null, 1, 1, true));
    }

    @Override // p000X.C79C
    public C7Xs A04(final InterfaceC50857OfT connection) {
        StringBuilder sbA0k;
        String str;
        String str2;
        HashMap map = new HashMap(2);
        A02("work_spec_id", map);
        map.put("prerequisite_id", A00("prerequisite_id", "TEXT", null, 2));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new N3C("WorkSpec", "CASCADE", "CASCADE", AbstractC93744aC.A0y("work_spec_id"), AbstractC93744aC.A0y("id")));
        A01("prerequisite_id", hashSet);
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new N38("index_Dependency_work_spec_id", AbstractC93744aC.A0y("work_spec_id"), AbstractC93744aC.A0y("ASC"), false));
        hashSet2.add(new N38("index_Dependency_prerequisite_id", AbstractC93744aC.A0y("prerequisite_id"), AbstractC93744aC.A0y("ASC"), false));
        N39 n39 = new N39("Dependency", map, hashSet, hashSet2);
        N39 n39A00 = AbstractC47002MZy.A00(connection, "Dependency");
        if (n39.equals(n39A00)) {
            HashMap map2 = new HashMap(32);
            A02("id", map2);
            map2.put("state", A00("state", "INTEGER", null, 0));
            map2.put("worker_class_name", A00("worker_class_name", "TEXT", null, 0));
            map2.put("input_merger_class_name", A00("input_merger_class_name", "TEXT", null, 0));
            map2.put("input", A00("input", "BLOB", null, 0));
            map2.put("output", A00("output", "BLOB", null, 0));
            map2.put("initial_delay", A00("initial_delay", "INTEGER", null, 0));
            map2.put("interval_duration", A00("interval_duration", "INTEGER", null, 0));
            map2.put("flex_duration", A00("flex_duration", "INTEGER", null, 0));
            map2.put("run_attempt_count", A00("run_attempt_count", "INTEGER", null, 0));
            map2.put("backoff_policy", A00("backoff_policy", "INTEGER", null, 0));
            map2.put("backoff_delay_duration", A00("backoff_delay_duration", "INTEGER", null, 0));
            map2.put("last_enqueue_time", A00("last_enqueue_time", "INTEGER", "-1", 0));
            map2.put("minimum_retention_duration", A00("minimum_retention_duration", "INTEGER", null, 0));
            map2.put("schedule_requested_at", A00("schedule_requested_at", "INTEGER", null, 0));
            map2.put("run_in_foreground", A00("run_in_foreground", "INTEGER", null, 0));
            map2.put("out_of_quota_policy", A00("out_of_quota_policy", "INTEGER", null, 0));
            map2.put("period_count", A00("period_count", "INTEGER", ConstantsKt.CAMERA_ID_FRONT, 0));
            map2.put("generation", A00("generation", "INTEGER", ConstantsKt.CAMERA_ID_FRONT, 0));
            map2.put("next_schedule_time_override", A00("next_schedule_time_override", "INTEGER", "9223372036854775807", 0));
            map2.put("next_schedule_time_override_generation", A00("next_schedule_time_override_generation", "INTEGER", ConstantsKt.CAMERA_ID_FRONT, 0));
            map2.put("stop_reason", A00("stop_reason", "INTEGER", "-256", 0));
            map2.put("trace_tag", new NGV("trace_tag", "TEXT", null, 0, 1, false));
            map2.put("required_network_type", A00("required_network_type", "INTEGER", null, 0));
            map2.put("required_network_request", A00("required_network_request", "BLOB", "x''", 0));
            map2.put("requires_charging", A00("requires_charging", "INTEGER", null, 0));
            map2.put("requires_device_idle", A00("requires_device_idle", "INTEGER", null, 0));
            map2.put("requires_battery_not_low", A00("requires_battery_not_low", "INTEGER", null, 0));
            map2.put("requires_storage_not_low", A00("requires_storage_not_low", "INTEGER", null, 0));
            map2.put("trigger_content_update_delay", A00("trigger_content_update_delay", "INTEGER", null, 0));
            map2.put("trigger_max_content_delay", A00("trigger_max_content_delay", "INTEGER", null, 0));
            map2.put("content_uri_triggers", A00("content_uri_triggers", "BLOB", null, 0));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new N38("index_WorkSpec_schedule_requested_at", AbstractC93744aC.A0y("schedule_requested_at"), AbstractC93744aC.A0y("ASC"), false));
            hashSet4.add(new N38("index_WorkSpec_last_enqueue_time", AbstractC93744aC.A0y("last_enqueue_time"), AbstractC93744aC.A0y("ASC"), false));
            N39 n392 = new N39("WorkSpec", map2, hashSet3, hashSet4);
            n39A00 = AbstractC47002MZy.A00(connection, "WorkSpec");
            if (n392.equals(n39A00)) {
                HashMap map3 = new HashMap(2);
                A02(FalcoACSProvider.TAG, map3);
                map3.put("work_spec_id", A00("work_spec_id", "TEXT", null, 2));
                HashSet hashSet5 = new HashSet(1);
                A01("work_spec_id", hashSet5);
                HashSet hashSet6 = new HashSet(1);
                hashSet6.add(new N38("index_WorkTag_work_spec_id", AbstractC93744aC.A0y("work_spec_id"), AbstractC93744aC.A0y("ASC"), false));
                n39 = new N39("WorkTag", map3, hashSet5, hashSet6);
                n39A00 = AbstractC47002MZy.A00(connection, "WorkTag");
                if (n39.equals(n39A00)) {
                    HashMap map4 = new HashMap(3);
                    A02("work_spec_id", map4);
                    map4.put("generation", A00("generation", "INTEGER", ConstantsKt.CAMERA_ID_FRONT, 2));
                    map4.put("system_id", A00("system_id", "INTEGER", null, 0));
                    HashSet hashSet7 = new HashSet(1);
                    A01("work_spec_id", hashSet7);
                    n39 = new N39("SystemIdInfo", map4, hashSet7, new HashSet(0));
                    n39A00 = AbstractC47002MZy.A00(connection, "SystemIdInfo");
                    if (n39.equals(n39A00)) {
                        HashMap map5 = new HashMap(2);
                        A02("name", map5);
                        map5.put("work_spec_id", A00("work_spec_id", "TEXT", null, 2));
                        HashSet hashSet8 = new HashSet(1);
                        A01("work_spec_id", hashSet8);
                        HashSet hashSet9 = new HashSet(1);
                        hashSet9.add(new N38("index_WorkName_work_spec_id", AbstractC93744aC.A0y("work_spec_id"), AbstractC93744aC.A0y("ASC"), false));
                        n39 = new N39("WorkName", map5, hashSet8, hashSet9);
                        n39A00 = AbstractC47002MZy.A00(connection, "WorkName");
                        if (n39.equals(n39A00)) {
                            HashMap map6 = new HashMap(2);
                            A02("work_spec_id", map6);
                            map6.put("progress", A00("progress", "BLOB", null, 0));
                            HashSet hashSet10 = new HashSet(1);
                            A01("work_spec_id", hashSet10);
                            n39 = new N39("WorkProgress", map6, hashSet10, new HashSet(0));
                            n39A00 = AbstractC47002MZy.A00(connection, "WorkProgress");
                            if (n39.equals(n39A00)) {
                                HashMap map7 = new HashMap(2);
                                A02("key", map7);
                                map7.put("long_value", new NGV("long_value", "INTEGER", null, 0, 1, false));
                                n392 = new N39("Preference", map7, new HashSet(0), new HashSet(0));
                                n39A00 = AbstractC47002MZy.A00(connection, "Preference");
                                if (n392.equals(n39A00)) {
                                    return new C7Xs(true, null);
                                }
                                sbA0k = AnonymousClass001.A0k();
                                str = "Preference(androidx.work.impl.model.Preference).\n Expected:\n";
                            } else {
                                sbA0k = AnonymousClass001.A0k();
                                str2 = "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n";
                            }
                        } else {
                            sbA0k = AnonymousClass001.A0k();
                            str2 = "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n";
                        }
                    } else {
                        sbA0k = AnonymousClass001.A0k();
                        str2 = "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n";
                    }
                } else {
                    sbA0k = AnonymousClass001.A0k();
                    str2 = "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n";
                }
            } else {
                sbA0k = AnonymousClass001.A0k();
                str = "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n";
            }
            AbstractC93744aC.A1N(n392, str, "\n Found:\n", sbA0k);
            sbA0k.append(n39A00);
            return new C7Xs(false, sbA0k.toString());
        }
        sbA0k = AnonymousClass001.A0k();
        str2 = "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n";
        AbstractC93744aC.A1N(n39, str2, "\n Found:\n", sbA0k);
        sbA0k.append(n39A00);
        return new C7Xs(false, sbA0k.toString());
    }
}
