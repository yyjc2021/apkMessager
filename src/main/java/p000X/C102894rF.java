package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4rF */
/* loaded from: classes4.dex */
public final class C102894rF implements InterfaceC102504qV {
    public final C79B A02;
    public final L80 A01 = new C44835L7s(this, 5);
    public final LA2 A00 = new LA2() { // from class: X.4rG
        @Override // p000X.LA2
        public String A01() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        @Override // p000X.LA2
        public /* bridge */ /* synthetic */ void A03(InterfaceC44831L7o interfaceC44831L7o, Object obj) {
            int i;
            int i2;
            C101824pG c101824pG = (C101824pG) obj;
            String str = c101824pG.A0N;
            interfaceC44831L7o.ABy(1, str);
            interfaceC44831L7o.ABr(2, AbstractC103324sN.A00(c101824pG.A0E));
            interfaceC44831L7o.ABy(3, c101824pG.A0J);
            interfaceC44831L7o.ABy(4, c101824pG.A0H);
            C101854pJ c101854pJ = c101824pG.A0C;
            C101854pJ c101854pJ2 = C101854pJ.A01;
            interfaceC44831L7o.ABk(5, AbstractC101874pL.A01(c101854pJ));
            interfaceC44831L7o.ABk(6, AbstractC101874pL.A01(c101824pG.A0D));
            interfaceC44831L7o.ABr(7, c101824pG.A05);
            interfaceC44831L7o.ABr(8, c101824pG.A06);
            interfaceC44831L7o.ABr(9, c101824pG.A04);
            interfaceC44831L7o.ABr(10, c101824pG.A02);
            int iIntValue = c101824pG.A0F.intValue();
            if (iIntValue == 0) {
                i = 0;
            } else {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                i = 1;
            }
            interfaceC44831L7o.ABr(11, i);
            interfaceC44831L7o.ABr(12, c101824pG.A03);
            interfaceC44831L7o.ABr(13, c101824pG.A07);
            interfaceC44831L7o.ABr(14, c101824pG.A08);
            interfaceC44831L7o.ABr(15, c101824pG.A0A);
            interfaceC44831L7o.ABr(16, c101824pG.A0K ? 1L : 0L);
            int iIntValue2 = c101824pG.A0G.intValue();
            if (iIntValue2 == 0) {
                i2 = 0;
            } else {
                if (iIntValue2 != 1) {
                    throw C18N.A16();
                }
                i2 = 1;
            }
            interfaceC44831L7o.ABr(17, i2);
            interfaceC44831L7o.ABr(18, c101824pG.A01);
            interfaceC44831L7o.ABr(19, c101824pG.A0L);
            interfaceC44831L7o.ABr(20, c101824pG.A09);
            interfaceC44831L7o.ABr(21, c101824pG.A00);
            interfaceC44831L7o.ABr(22, c101824pG.A0M);
            String str2 = c101824pG.A0I;
            if (str2 == null) {
                interfaceC44831L7o.ABs(23);
            } else {
                interfaceC44831L7o.ABy(23, str2);
            }
            C101884pM c101884pM = c101824pG.A0B;
            interfaceC44831L7o.ABr(24, AbstractC103324sN.A01(c101884pM.A03));
            interfaceC44831L7o.ABk(25, AbstractC103324sN.A08(c101884pM.A02));
            interfaceC44831L7o.ABr(26, c101884pM.A06 ? 1L : 0L);
            interfaceC44831L7o.ABr(27, c101884pM.A07 ? 1L : 0L);
            interfaceC44831L7o.ABr(28, c101884pM.A05 ? 1L : 0L);
            interfaceC44831L7o.ABr(29, c101884pM.A08 ? 1L : 0L);
            interfaceC44831L7o.ABr(30, c101884pM.A01);
            interfaceC44831L7o.ABr(31, c101884pM.A00);
            interfaceC44831L7o.ABk(32, AbstractC103324sN.A09(c101884pM.A04));
            interfaceC44831L7o.ABy(33, str);
        }
    };

    public C102894rF(final C79B __db) {
        this.A02 = __db;
    }

    public static void A00(C06A c06a, InterfaceC50857OfT interfaceC50857OfT, C102894rF c102894rF) {
        Set setKeySet = c06a.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (c06a.size() > 999) {
            AbstractC155937Tf.A00(c06a, new C44819L7a(c102894rF, interfaceC50857OfT, 7));
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        AbstractC123895sO.A00(sbA0k, setKeySet.size());
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(AnonymousClass001.A0e(")", sbA0k));
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            interfaceC44831L7oCiQ.ABy(i, AnonymousClass001.A0h(it));
            i++;
        }
        try {
            C24750yX.A0G(interfaceC44831L7oCiQ, 0);
            int iA00 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "work_spec_id");
            if (iA00 != -1) {
                while (interfaceC44831L7oCiQ.DD4()) {
                    ArrayList arrayList = (ArrayList) c06a.get(interfaceC44831L7oCiQ.BIV(iA00));
                    if (arrayList != null) {
                        byte[] blob = interfaceC44831L7oCiQ.getBlob(0);
                        C101854pJ c101854pJ = C101854pJ.A01;
                        arrayList.add(AbstractC101874pL.A00(blob));
                    }
                }
            }
        } finally {
            interfaceC44831L7oCiQ.close();
        }
    }

    public static void A01(C06A c06a, InterfaceC50857OfT interfaceC50857OfT, C102894rF c102894rF) {
        Set setKeySet = c06a.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (c06a.size() > 999) {
            AbstractC155937Tf.A00(c06a, new C44819L7a(c102894rF, interfaceC50857OfT, 8));
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        AbstractC123895sO.A00(sbA0k, setKeySet.size());
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(AnonymousClass001.A0e(")", sbA0k));
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            interfaceC44831L7oCiQ.ABy(i, AnonymousClass001.A0h(it));
            i++;
        }
        try {
            C24750yX.A0G(interfaceC44831L7oCiQ, 0);
            int iA00 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "work_spec_id");
            if (iA00 != -1) {
                while (interfaceC44831L7oCiQ.DD4()) {
                    ArrayList arrayList = (ArrayList) c06a.get(interfaceC44831L7oCiQ.BIV(iA00));
                    if (arrayList != null) {
                        arrayList.add(interfaceC44831L7oCiQ.BIV(0));
                    }
                }
            }
        } finally {
            interfaceC44831L7oCiQ.close();
        }
    }

    @Override // p000X.InterfaceC102504qV
    public EnumC101844pI BFL(final String id) {
        return (EnumC101844pI) DBUtil__DBUtil_androidKt.A02(this.A02, new L7X(id, 10), true, false);
    }

    @Override // p000X.InterfaceC102504qV
    public C101824pG BP0(final String id) {
        return (C101824pG) DBUtil__DBUtil_androidKt.A02(this.A02, new Function1() { // from class: X.4sP
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str = id;
                InterfaceC44831L7o interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM workspec WHERE id=?");
                try {
                    interfaceC44831L7oCiQ.ABy(1, str);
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
                    if (interfaceC44831L7oCiQ.DD4()) {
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
                        c101824pG = new C101824pG(new C101884pM(AbstractC103324sN.A03(interfaceC44831L7oCiQ.getBlob(iA0025)), AbstractC103324sN.A05((int) interfaceC44831L7oCiQ.getLong(iA0024)), AbstractC103324sN.A07(interfaceC44831L7oCiQ.getBlob(iA0032)), interfaceC44831L7oCiQ.getLong(iA0030), interfaceC44831L7oCiQ.getLong(iA0031), ((int) interfaceC44831L7oCiQ.getLong(iA0026)) != 0, ((int) interfaceC44831L7oCiQ.getLong(iA0027)) != 0, ((int) interfaceC44831L7oCiQ.getLong(iA0028)) != 0, ((int) interfaceC44831L7oCiQ.getLong(iA0029)) != 0), c101854pJA00, c101854pJA002, enumC101844pIA02, numA04, numA06, strBIV, strBIV2, strBIV3, interfaceC44831L7oCiQ.isNull(iA0023) ? null : interfaceC44831L7oCiQ.BIV(iA0023), i, i4, i5, i6, i7, j, j2, j3, j4, j5, j6, j7, j8, z);
                    }
                    return c101824pG;
                } finally {
                    interfaceC44831L7oCiQ.close();
                }
            }
        }, true, false);
    }

    @Override // p000X.InterfaceC102504qV
    public void BiW(final String id, final long startTime) {
        DBUtil__DBUtil_androidKt.A02(this.A02, new Function1() { // from class: X.4sx
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j = startTime;
                String str = id;
                InterfaceC50857OfT interfaceC50857OfT = (InterfaceC50857OfT) obj;
                InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("UPDATE workspec SET schedule_requested_at=? WHERE id=?");
                try {
                    interfaceC44831L7oCiQ.ABr(1, j);
                    interfaceC44831L7oCiQ.ABy(2, str);
                    interfaceC44831L7oCiQ.DD4();
                    return Integer.valueOf(AbstractC103584ss.A00(interfaceC50857OfT));
                } finally {
                    interfaceC44831L7oCiQ.close();
                }
            }
        }, false, true);
    }

    @Override // p000X.InterfaceC102504qV
    public void D4t(final EnumC101844pI state, final String id) {
        DBUtil__DBUtil_androidKt.A02(this.A02, new C79G(id, state, 1), false, true);
    }

    @Override // p000X.InterfaceC102504qV
    public void D4v(final String id, final int stopReason) {
        DBUtil__DBUtil_androidKt.A02(this.A02, new L7d(stopReason, id, 1), false, true);
    }
}
