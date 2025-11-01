package androidx.work.impl.workers;

import android.content.Context;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC103664t0;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22360AkL;
import p000X.C101804pE;
import p000X.C101824pG;
import p000X.C101914pP;
import p000X.C102894rF;
import p000X.C103464se;
import p000X.C111405Ki;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44820L7b;
import p000X.C56248Ryx;
import p000X.C5KL;
import p000X.C79B;
import p000X.InterfaceC102504qV;
import p000X.InterfaceC102524qX;
import p000X.InterfaceC102534qY;
import p000X.InterfaceC102544qZ;
import p000X.MWH;

/* loaded from: classes9.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
    }

    public static final void A01(InterfaceC102534qY interfaceC102534qY, InterfaceC102544qZ interfaceC102544qZ, InterfaceC102524qX interfaceC102524qX, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C101824pG c101824pG = (C101824pG) it.next();
            interfaceC102534qY.BHX(AbstractC103664t0.A00(c101824pG));
            String str = c101824pG.A0N;
            AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", (Iterable) DBUtil__DBUtil_androidKt.A02(((C5KL) interfaceC102544qZ).A01, new C44820L7b(str, 4), true, false), null, -1);
            AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", (Iterable) DBUtil__DBUtil_androidKt.A02(((C103464se) interfaceC102524qX).A01, new C44820L7b(str, 9), true, false), null, -1);
        }
    }

    @Override // androidx.work.Worker
    public MWH doWork() {
        C101914pP c101914pPA00 = C101914pP.A00(this.mAppContext);
        C24750yX.A0C(c101914pPA00);
        WorkDatabase workDatabase = c101914pPA00.A04;
        C24750yX.A0C(workDatabase);
        InterfaceC102504qV interfaceC102504qVA0M = workDatabase.A0M();
        InterfaceC102544qZ interfaceC102544qZA0K = workDatabase.A0K();
        InterfaceC102524qX interfaceC102524qXA0N = workDatabase.A0N();
        InterfaceC102534qY interfaceC102534qYA0J = workDatabase.A0J();
        final long jCurrentTimeMillis = System.currentTimeMillis() - AbstractC22360AkL.A08();
        C79B c79b = ((C102894rF) interfaceC102504qVA0M).A02;
        List list = (List) DBUtil__DBUtil_androidKt.A02(c79b, new Function1() { // from class: X.Tyi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j = jCurrentTimeMillis;
                InterfaceC44831L7o interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
                try {
                    interfaceC44831L7oCiQ.ABr(1, j);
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
                        long j2 = interfaceC44831L7oCiQ.getLong(iA007);
                        long j3 = interfaceC44831L7oCiQ.getLong(iA008);
                        long j4 = interfaceC44831L7oCiQ.getLong(iA009);
                        int iA0033 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0010);
                        Integer numA04 = AbstractC103324sN.A04(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0011));
                        long j5 = interfaceC44831L7oCiQ.getLong(iA0012);
                        long j6 = interfaceC44831L7oCiQ.getLong(iA0013);
                        long j7 = interfaceC44831L7oCiQ.getLong(iA0014);
                        long j8 = interfaceC44831L7oCiQ.getLong(iA0015);
                        boolean zA1N = AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0016));
                        Integer numA06 = AbstractC103324sN.A06(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0017));
                        int iA0034 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0018);
                        int iA0035 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0019);
                        long j9 = interfaceC44831L7oCiQ.getLong(iA0020);
                        int iA0036 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0021);
                        int iA0037 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0022);
                        String strBIV4 = interfaceC44831L7oCiQ.isNull(iA0023) ? null : interfaceC44831L7oCiQ.BIV(iA0023);
                        Integer numA05 = AbstractC103324sN.A05(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0024));
                        arrayListA0t.add(new C101824pG(new C101884pM(AbstractC103324sN.A03(interfaceC44831L7oCiQ.getBlob(iA0025)), numA05, AbstractC103324sN.A07(interfaceC44831L7oCiQ.getBlob(iA0032)), interfaceC44831L7oCiQ.getLong(iA0030), interfaceC44831L7oCiQ.getLong(iA0031), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0026)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0027)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0028)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0029))), c101854pJA00, c101854pJA002, enumC101844pIA02, numA04, numA06, strBIV, strBIV2, strBIV3, strBIV4, iA0033, iA0034, iA0035, iA0036, iA0037, j2, j3, j4, j5, j6, j7, j8, j9, zA1N));
                    }
                    return arrayListA0t;
                } finally {
                    interfaceC44831L7oCiQ.close();
                }
            }
        }, true, false);
        List list2 = (List) DBUtil__DBUtil_androidKt.A02(c79b, new C56248Ryx(3), true, false);
        List list3 = (List) DBUtil__DBUtil_androidKt.A02(c79b, new C56248Ryx(0), true, false);
        if (!list.isEmpty()) {
            C101804pE.A01();
            C101804pE.A01();
            A01(interfaceC102534qYA0J, interfaceC102544qZA0K, interfaceC102524qXA0N, list);
        }
        if (!list2.isEmpty()) {
            C101804pE.A01();
            C101804pE.A01();
            A01(interfaceC102534qYA0J, interfaceC102544qZA0K, interfaceC102524qXA0N, list2);
        }
        if (!list3.isEmpty()) {
            C101804pE.A01();
            C101804pE.A01();
            A01(interfaceC102534qYA0J, interfaceC102544qZA0K, interfaceC102524qXA0N, list3);
        }
        return new C111405Ki();
    }
}
