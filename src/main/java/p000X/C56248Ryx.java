package p000X;

import com.facebook.messaging.model.messages.Message;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ryx */
/* loaded from: classes11.dex */
public final class C56248Ryx implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3266$t;

    public C56248Ryx(int i) {
        this.f3266$t = i;
    }

    public static Object A00(Object obj) {
        InterfaceC44831L7o interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        try {
            int iA00 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "id");
            int iA002 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "state");
            int iA003 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "worker_class_name");
            int iA004 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "input_merger_class_name");
            int iA005 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "input");
            int iA006 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "output");
            int iA007 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "initial_delay");
            int iA008 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "interval_duration");
            int iA009 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "flex_duration");
            int iA0010 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "run_attempt_count");
            int iA0011 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "backoff_policy");
            int iA0012 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "backoff_delay_duration");
            int iA0013 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_enqueue_time");
            int iA0014 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "minimum_retention_duration");
            int iA0015 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "schedule_requested_at");
            int iA0016 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "run_in_foreground");
            int iA0017 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "out_of_quota_policy");
            int iA0018 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "period_count");
            int iA0019 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "generation");
            int iA0020 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "next_schedule_time_override");
            int iA0021 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "next_schedule_time_override_generation");
            int iA0022 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "stop_reason");
            int iA0023 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trace_tag");
            int iA0024 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "required_network_type");
            int iA0025 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "required_network_request");
            int iA0026 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_charging");
            int iA0027 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_device_idle");
            int iA0028 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_battery_not_low");
            int iA0029 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_storage_not_low");
            int iA0030 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trigger_content_update_delay");
            int iA0031 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trigger_max_content_delay");
            int iA0032 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "content_uri_triggers");
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            while (interfaceC44831L7oCiQ.DD4()) {
                String strBIV = interfaceC44831L7oCiQ.BIV(iA00);
                EnumC101844pI enumC101844pIA02 = AbstractC103324sN.A02(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA002));
                String strBIV2 = interfaceC44831L7oCiQ.BIV(iA003);
                String strBIV3 = interfaceC44831L7oCiQ.BIV(iA004);
                byte[] blob = interfaceC44831L7oCiQ.getBlob(iA005);
                C101854pJ c101854pJ = C101854pJ.A01;
                C101854pJ c101854pJA00 = AbstractC101874pL.A00(blob);
                C101854pJ c101854pJA002 = AbstractC101874pL.A00(interfaceC44831L7oCiQ.getBlob(iA006));
                long j = interfaceC44831L7oCiQ.getLong(iA007);
                long j2 = interfaceC44831L7oCiQ.getLong(iA008);
                long j3 = interfaceC44831L7oCiQ.getLong(iA009);
                int iA0033 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0010);
                Integer numA04 = AbstractC103324sN.A04(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0011));
                long j4 = interfaceC44831L7oCiQ.getLong(iA0012);
                long j5 = interfaceC44831L7oCiQ.getLong(iA0013);
                long j6 = interfaceC44831L7oCiQ.getLong(iA0014);
                long j7 = interfaceC44831L7oCiQ.getLong(iA0015);
                boolean zA1N = AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0016));
                Integer numA06 = AbstractC103324sN.A06(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0017));
                int iA0034 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0018);
                int iA0035 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0019);
                long j8 = interfaceC44831L7oCiQ.getLong(iA0020);
                int iA0036 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0021);
                int iA0037 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0022);
                String strBIV4 = interfaceC44831L7oCiQ.isNull(iA0023) ? null : interfaceC44831L7oCiQ.BIV(iA0023);
                Integer numA05 = AbstractC103324sN.A05(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0024));
                arrayListA0t.add(new C101824pG(new C101884pM(AbstractC103324sN.A03(interfaceC44831L7oCiQ.getBlob(iA0025)), numA05, AbstractC103324sN.A07(interfaceC44831L7oCiQ.getBlob(iA0032)), interfaceC44831L7oCiQ.getLong(iA0030), interfaceC44831L7oCiQ.getLong(iA0031), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0026)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0027)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0028)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0029))), c101854pJA00, c101854pJA002, enumC101844pIA02, numA04, numA06, strBIV, strBIV2, strBIV3, strBIV4, iA0033, iA0034, iA0035, iA0036, iA0037, j, j2, j3, j4, j5, j6, j7, j8, zA1N));
            }
            return arrayListA0t;
        } finally {
            interfaceC44831L7oCiQ.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC44831L7o interfaceC44831L7oCiQ;
        ArrayList arrayList;
        C181488gO c181488gO;
        Message message;
        C181668gp c181668gp;
        try {
            switch (this.f3266$t) {
                case 0:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
                    interfaceC44831L7oCiQ.ABr(1, 200L);
                    int iA00 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "id");
                    int iA002 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "state");
                    int iA003 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "worker_class_name");
                    int iA004 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "input_merger_class_name");
                    int iA005 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "input");
                    int iA006 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "output");
                    int iA007 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "initial_delay");
                    int iA008 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "interval_duration");
                    int iA009 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "flex_duration");
                    int iA0010 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "run_attempt_count");
                    int iA0011 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "backoff_policy");
                    int iA0012 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "backoff_delay_duration");
                    int iA0013 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_enqueue_time");
                    int iA0014 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "minimum_retention_duration");
                    int iA0015 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "schedule_requested_at");
                    int iA0016 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "run_in_foreground");
                    int iA0017 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "out_of_quota_policy");
                    int iA0018 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "period_count");
                    int iA0019 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "generation");
                    int iA0020 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "next_schedule_time_override");
                    int iA0021 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "next_schedule_time_override_generation");
                    int iA0022 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "stop_reason");
                    int iA0023 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trace_tag");
                    int iA0024 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "required_network_type");
                    int iA0025 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "required_network_request");
                    int iA0026 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_charging");
                    int iA0027 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_device_idle");
                    int iA0028 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_battery_not_low");
                    int iA0029 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_storage_not_low");
                    int iA0030 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trigger_content_update_delay");
                    int iA0031 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trigger_max_content_delay");
                    int iA0032 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "content_uri_triggers");
                    arrayList = new ArrayList();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        String strBIV = interfaceC44831L7oCiQ.BIV(iA00);
                        EnumC101844pI enumC101844pIA02 = AbstractC103324sN.A02((int) interfaceC44831L7oCiQ.getLong(iA002));
                        String strBIV2 = interfaceC44831L7oCiQ.BIV(iA003);
                        String strBIV3 = interfaceC44831L7oCiQ.BIV(iA004);
                        byte[] blob = interfaceC44831L7oCiQ.getBlob(iA005);
                        C101854pJ c101854pJ = C101854pJ.A01;
                        C101854pJ c101854pJA00 = AbstractC101874pL.A00(blob);
                        C101854pJ c101854pJA002 = AbstractC101874pL.A00(interfaceC44831L7oCiQ.getBlob(iA006));
                        long j = interfaceC44831L7oCiQ.getLong(iA007);
                        long j2 = interfaceC44831L7oCiQ.getLong(iA008);
                        long j3 = interfaceC44831L7oCiQ.getLong(iA009);
                        int i = (int) interfaceC44831L7oCiQ.getLong(iA0010);
                        int i2 = (int) interfaceC44831L7oCiQ.getLong(iA0011);
                        Integer numA04 = i2 != 0 ? AbstractC103324sN.A04(i2) : C0RG.A00;
                        long j4 = interfaceC44831L7oCiQ.getLong(iA0012);
                        long j5 = interfaceC44831L7oCiQ.getLong(iA0013);
                        long j6 = interfaceC44831L7oCiQ.getLong(iA0014);
                        long j7 = interfaceC44831L7oCiQ.getLong(iA0015);
                        boolean z = ((int) interfaceC44831L7oCiQ.getLong(iA0016)) != 0;
                        int i3 = (int) interfaceC44831L7oCiQ.getLong(iA0017);
                        Integer numA06 = i3 != 0 ? AbstractC103324sN.A06(i3) : C0RG.A00;
                        int i4 = (int) interfaceC44831L7oCiQ.getLong(iA0018);
                        int i5 = (int) interfaceC44831L7oCiQ.getLong(iA0019);
                        long j8 = interfaceC44831L7oCiQ.getLong(iA0020);
                        int i6 = (int) interfaceC44831L7oCiQ.getLong(iA0021);
                        int i7 = (int) interfaceC44831L7oCiQ.getLong(iA0022);
                        String strBIV4 = interfaceC44831L7oCiQ.isNull(iA0023) ? null : interfaceC44831L7oCiQ.BIV(iA0023);
                        Integer numA05 = AbstractC103324sN.A05((int) interfaceC44831L7oCiQ.getLong(iA0024));
                        C101794pD c101794pDA03 = AbstractC103324sN.A03(interfaceC44831L7oCiQ.getBlob(iA0025));
                        boolean z2 = ((int) interfaceC44831L7oCiQ.getLong(iA0026)) != 0;
                        boolean z3 = ((int) interfaceC44831L7oCiQ.getLong(iA0027)) != 0;
                        boolean z4 = ((int) interfaceC44831L7oCiQ.getLong(iA0028)) != 0;
                        boolean z5 = false;
                        if (((int) interfaceC44831L7oCiQ.getLong(iA0029)) != 0) {
                            z5 = true;
                        }
                        arrayList.add(new C101824pG(new C101884pM(c101794pDA03, numA05, AbstractC103324sN.A07(interfaceC44831L7oCiQ.getBlob(iA0032)), interfaceC44831L7oCiQ.getLong(iA0030), interfaceC44831L7oCiQ.getLong(iA0031), z2, z3, z4, z5), c101854pJA00, c101854pJA002, enumC101844pIA02, numA04, numA06, strBIV, strBIV2, strBIV3, strBIV4, i, i4, i5, i6, i7, j, j2, j3, j4, j5, j6, j7, j8, z));
                    }
                    break;
                case 1:
                    return A00(obj);
                case 2:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
                    interfaceC44831L7oCiQ.ABr(1, 20L);
                    int iA0033 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "id");
                    int iA0034 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "state");
                    int iA0035 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "worker_class_name");
                    int iA0036 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "input_merger_class_name");
                    int iA0037 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "input");
                    int iA0038 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "output");
                    int iA0039 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "initial_delay");
                    int iA0040 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "interval_duration");
                    int iA0041 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "flex_duration");
                    int iA0042 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "run_attempt_count");
                    int iA0043 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "backoff_policy");
                    int iA0044 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "backoff_delay_duration");
                    int iA0045 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_enqueue_time");
                    int iA0046 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "minimum_retention_duration");
                    int iA0047 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "schedule_requested_at");
                    int iA0048 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "run_in_foreground");
                    int iA0049 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "out_of_quota_policy");
                    int iA0050 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "period_count");
                    int iA0051 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "generation");
                    int iA0052 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "next_schedule_time_override");
                    int iA0053 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "next_schedule_time_override_generation");
                    int iA0054 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "stop_reason");
                    int iA0055 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trace_tag");
                    int iA0056 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "required_network_type");
                    int iA0057 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "required_network_request");
                    int iA0058 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_charging");
                    int iA0059 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_device_idle");
                    int iA0060 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_battery_not_low");
                    int iA0061 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_storage_not_low");
                    int iA0062 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trigger_content_update_delay");
                    int iA0063 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trigger_max_content_delay");
                    int iA0064 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "content_uri_triggers");
                    arrayList = new ArrayList();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        String strBIV5 = interfaceC44831L7oCiQ.BIV(iA0033);
                        EnumC101844pI enumC101844pIA022 = AbstractC103324sN.A02((int) interfaceC44831L7oCiQ.getLong(iA0034));
                        String strBIV6 = interfaceC44831L7oCiQ.BIV(iA0035);
                        String strBIV7 = interfaceC44831L7oCiQ.BIV(iA0036);
                        byte[] blob2 = interfaceC44831L7oCiQ.getBlob(iA0037);
                        C101854pJ c101854pJ2 = C101854pJ.A01;
                        C101854pJ c101854pJA003 = AbstractC101874pL.A00(blob2);
                        C101854pJ c101854pJA004 = AbstractC101874pL.A00(interfaceC44831L7oCiQ.getBlob(iA0038));
                        long j9 = interfaceC44831L7oCiQ.getLong(iA0039);
                        long j10 = interfaceC44831L7oCiQ.getLong(iA0040);
                        long j11 = interfaceC44831L7oCiQ.getLong(iA0041);
                        int i8 = (int) interfaceC44831L7oCiQ.getLong(iA0042);
                        int i9 = (int) interfaceC44831L7oCiQ.getLong(iA0043);
                        Integer numA042 = i9 != 0 ? AbstractC103324sN.A04(i9) : C0RG.A00;
                        long j12 = interfaceC44831L7oCiQ.getLong(iA0044);
                        long j13 = interfaceC44831L7oCiQ.getLong(iA0045);
                        long j14 = interfaceC44831L7oCiQ.getLong(iA0046);
                        long j15 = interfaceC44831L7oCiQ.getLong(iA0047);
                        boolean z6 = ((int) interfaceC44831L7oCiQ.getLong(iA0048)) != 0;
                        int i10 = (int) interfaceC44831L7oCiQ.getLong(iA0049);
                        Integer numA062 = i10 != 0 ? AbstractC103324sN.A06(i10) : C0RG.A00;
                        int i11 = (int) interfaceC44831L7oCiQ.getLong(iA0050);
                        int i12 = (int) interfaceC44831L7oCiQ.getLong(iA0051);
                        long j16 = interfaceC44831L7oCiQ.getLong(iA0052);
                        int i13 = (int) interfaceC44831L7oCiQ.getLong(iA0053);
                        int i14 = (int) interfaceC44831L7oCiQ.getLong(iA0054);
                        String strBIV8 = interfaceC44831L7oCiQ.isNull(iA0055) ? null : interfaceC44831L7oCiQ.BIV(iA0055);
                        Integer numA052 = AbstractC103324sN.A05((int) interfaceC44831L7oCiQ.getLong(iA0056));
                        C101794pD c101794pDA032 = AbstractC103324sN.A03(interfaceC44831L7oCiQ.getBlob(iA0057));
                        boolean z7 = ((int) interfaceC44831L7oCiQ.getLong(iA0058)) != 0;
                        boolean z8 = ((int) interfaceC44831L7oCiQ.getLong(iA0059)) != 0;
                        boolean z9 = ((int) interfaceC44831L7oCiQ.getLong(iA0060)) != 0;
                        boolean z10 = false;
                        if (((int) interfaceC44831L7oCiQ.getLong(iA0061)) != 0) {
                            z10 = true;
                        }
                        arrayList.add(new C101824pG(new C101884pM(c101794pDA032, numA052, AbstractC103324sN.A07(interfaceC44831L7oCiQ.getBlob(iA0064)), interfaceC44831L7oCiQ.getLong(iA0062), interfaceC44831L7oCiQ.getLong(iA0063), z7, z8, z9, z10), c101854pJA003, c101854pJA004, enumC101844pIA022, numA042, numA062, strBIV5, strBIV6, strBIV7, strBIV8, i8, i11, i12, i13, i14, j9, j10, j11, j12, j13, j14, j15, j16, z6));
                    }
                    break;
                case 3:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM workspec WHERE state=1");
                    int iA0065 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "id");
                    int iA0066 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "state");
                    int iA0067 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "worker_class_name");
                    int iA0068 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "input_merger_class_name");
                    int iA0069 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "input");
                    int iA0070 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "output");
                    int iA0071 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "initial_delay");
                    int iA0072 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "interval_duration");
                    int iA0073 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "flex_duration");
                    int iA0074 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "run_attempt_count");
                    int iA0075 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "backoff_policy");
                    int iA0076 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "backoff_delay_duration");
                    int iA0077 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_enqueue_time");
                    int iA0078 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "minimum_retention_duration");
                    int iA0079 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "schedule_requested_at");
                    int iA0080 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "run_in_foreground");
                    int iA0081 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "out_of_quota_policy");
                    int iA0082 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "period_count");
                    int iA0083 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "generation");
                    int iA0084 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "next_schedule_time_override");
                    int iA0085 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "next_schedule_time_override_generation");
                    int iA0086 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "stop_reason");
                    int iA0087 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trace_tag");
                    int iA0088 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "required_network_type");
                    int iA0089 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "required_network_request");
                    int iA0090 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_charging");
                    int iA0091 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_device_idle");
                    int iA0092 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_battery_not_low");
                    int iA0093 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_storage_not_low");
                    int iA0094 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trigger_content_update_delay");
                    int iA0095 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trigger_max_content_delay");
                    int iA0096 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "content_uri_triggers");
                    arrayList = new ArrayList();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        String strBIV9 = interfaceC44831L7oCiQ.BIV(iA0065);
                        EnumC101844pI enumC101844pIA023 = AbstractC103324sN.A02(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0066));
                        String strBIV10 = interfaceC44831L7oCiQ.BIV(iA0067);
                        String strBIV11 = interfaceC44831L7oCiQ.BIV(iA0068);
                        byte[] blob3 = interfaceC44831L7oCiQ.getBlob(iA0069);
                        C101854pJ c101854pJ3 = C101854pJ.A01;
                        C101854pJ c101854pJA005 = AbstractC101874pL.A00(blob3);
                        C101854pJ c101854pJA006 = AbstractC101874pL.A00(interfaceC44831L7oCiQ.getBlob(iA0070));
                        long j17 = interfaceC44831L7oCiQ.getLong(iA0071);
                        long j18 = interfaceC44831L7oCiQ.getLong(iA0072);
                        long j19 = interfaceC44831L7oCiQ.getLong(iA0073);
                        int iA0097 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0074);
                        Integer numA043 = AbstractC103324sN.A04(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0075));
                        long j20 = interfaceC44831L7oCiQ.getLong(iA0076);
                        long j21 = interfaceC44831L7oCiQ.getLong(iA0077);
                        long j22 = interfaceC44831L7oCiQ.getLong(iA0078);
                        long j23 = interfaceC44831L7oCiQ.getLong(iA0079);
                        boolean zA1N = AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0080));
                        Integer numA063 = AbstractC103324sN.A06(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0081));
                        int iA0098 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0082);
                        int iA0099 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0083);
                        long j24 = interfaceC44831L7oCiQ.getLong(iA0084);
                        arrayList.add(new C101824pG(new C101884pM(AbstractC103324sN.A03(interfaceC44831L7oCiQ.getBlob(iA0089)), AbstractC103324sN.A05(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0088)), AbstractC103324sN.A07(interfaceC44831L7oCiQ.getBlob(iA0096)), interfaceC44831L7oCiQ.getLong(iA0094), interfaceC44831L7oCiQ.getLong(iA0095), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0090)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0091)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0092)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0093))), c101854pJA005, c101854pJA006, enumC101844pIA023, numA043, numA063, strBIV9, strBIV10, strBIV11, interfaceC44831L7oCiQ.isNull(iA0087) ? null : interfaceC44831L7oCiQ.BIV(iA0087), iA0097, iA0098, iA0099, InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0085), InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0086), j17, j18, j19, j20, j21, j22, j23, j24, zA1N));
                    }
                    break;
                case 4:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
                    int iA00100 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "id");
                    int iA00101 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "state");
                    int iA00102 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "worker_class_name");
                    int iA00103 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "input_merger_class_name");
                    int iA00104 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "input");
                    int iA00105 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "output");
                    int iA00106 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "initial_delay");
                    int iA00107 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "interval_duration");
                    int iA00108 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "flex_duration");
                    int iA00109 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "run_attempt_count");
                    int iA00110 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "backoff_policy");
                    int iA00111 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "backoff_delay_duration");
                    int iA00112 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_enqueue_time");
                    int iA00113 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "minimum_retention_duration");
                    int iA00114 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "schedule_requested_at");
                    int iA00115 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "run_in_foreground");
                    int iA00116 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "out_of_quota_policy");
                    int iA00117 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "period_count");
                    int iA00118 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "generation");
                    int iA00119 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "next_schedule_time_override");
                    int iA00120 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "next_schedule_time_override_generation");
                    int iA00121 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "stop_reason");
                    int iA00122 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trace_tag");
                    int iA00123 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "required_network_type");
                    int iA00124 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "required_network_request");
                    int iA00125 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_charging");
                    int iA00126 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_device_idle");
                    int iA00127 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_battery_not_low");
                    int iA00128 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "requires_storage_not_low");
                    int iA00129 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trigger_content_update_delay");
                    int iA00130 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "trigger_max_content_delay");
                    int iA00131 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "content_uri_triggers");
                    arrayList = new ArrayList();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        String strBIV12 = interfaceC44831L7oCiQ.BIV(iA00100);
                        EnumC101844pI enumC101844pIA024 = AbstractC103324sN.A02(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00101));
                        String strBIV13 = interfaceC44831L7oCiQ.BIV(iA00102);
                        String strBIV14 = interfaceC44831L7oCiQ.BIV(iA00103);
                        byte[] blob4 = interfaceC44831L7oCiQ.getBlob(iA00104);
                        C101854pJ c101854pJ4 = C101854pJ.A01;
                        C101854pJ c101854pJA007 = AbstractC101874pL.A00(blob4);
                        C101854pJ c101854pJA008 = AbstractC101874pL.A00(interfaceC44831L7oCiQ.getBlob(iA00105));
                        long j25 = interfaceC44831L7oCiQ.getLong(iA00106);
                        long j26 = interfaceC44831L7oCiQ.getLong(iA00107);
                        long j27 = interfaceC44831L7oCiQ.getLong(iA00108);
                        int iA00132 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00109);
                        Integer numA044 = AbstractC103324sN.A04(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00110));
                        long j28 = interfaceC44831L7oCiQ.getLong(iA00111);
                        long j29 = interfaceC44831L7oCiQ.getLong(iA00112);
                        long j30 = interfaceC44831L7oCiQ.getLong(iA00113);
                        long j31 = interfaceC44831L7oCiQ.getLong(iA00114);
                        boolean zA1N2 = AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00115));
                        Integer numA064 = AbstractC103324sN.A06(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00116));
                        int iA00133 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00117);
                        int iA00134 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00118);
                        long j32 = interfaceC44831L7oCiQ.getLong(iA00119);
                        arrayList.add(new C101824pG(new C101884pM(AbstractC103324sN.A03(interfaceC44831L7oCiQ.getBlob(iA00124)), AbstractC103324sN.A05(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00123)), AbstractC103324sN.A07(interfaceC44831L7oCiQ.getBlob(iA00131)), interfaceC44831L7oCiQ.getLong(iA00129), interfaceC44831L7oCiQ.getLong(iA00130), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00125)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00126)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00127)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00128))), c101854pJA007, c101854pJA008, enumC101844pIA024, numA044, numA064, strBIV12, strBIV13, strBIV14, interfaceC44831L7oCiQ.isNull(iA00122) ? null : interfaceC44831L7oCiQ.BIV(iA00122), iA00132, iA00133, iA00134, InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00120), InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA00121), j25, j26, j27, j28, j29, j30, j31, j32, zA1N2));
                    }
                    break;
                default:
                    List list = (List) obj;
                    if (list == null) {
                        return C17700kr.A00;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        InterfaceC22329Ajq interfaceC22329Ajq = null;
                        if ((obj2 instanceof C181668gp) && (c181668gp = (C181668gp) obj2) != null) {
                            interfaceC22329Ajq = c181668gp.A02;
                        }
                        if ((interfaceC22329Ajq instanceof C181488gO) && (c181488gO = (C181488gO) interfaceC22329Ajq) != null && (message = c181488gO.A03) != null) {
                            arrayList2.add(message);
                        }
                    }
                    return arrayList2;
            }
            interfaceC44831L7oCiQ.close();
            return arrayList;
        } catch (Throwable th) {
            obj.close();
            throw th;
        }
    }
}
