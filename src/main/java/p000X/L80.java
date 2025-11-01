package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public abstract class L80 {
    public String A00() {
        if (this instanceof C44835L7s) {
            switch (((C44835L7s) this).f2647$t) {
                case 0:
                    return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
                case 1:
                    return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
                case 2:
                    return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
                case 3:
                    return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
                case 4:
                    return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
                case 5:
                    return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                default:
                    return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            }
        }
        switch (((LMG) this).f2716$t) {
            case 0:
                return "INSERT OR REPLACE INTO `chat_thread_metadata` (`threadId`,`lastMessageTimeStamp`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `chat_thread_suppressed_notifs` (`threadId`,`messageId`,`messageTimeStamp`) VALUES (?,?,?)";
            case 2:
                return "INSERT INTO `mdcore_threads` (`thread_id`,`last_activity_timestamp_ms`,`folder`,`tags`,`data`) VALUES (?,?,?,?,?)";
            case 3:
                return "INSERT INTO `mdcore_authoritative_store_pagination_cursors` (`folder`,`tag`,`data`) VALUES (?,?,?)";
            case 4:
                return "INSERT INTO `mdcore_message_list_pagination_cursors` (`thread_id`,`end_cursor`,`has_more_messages`) VALUES (?,?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `mdcore_messages` (`message_id`,`thread_id`,`timestamp`,`data`) VALUES (?,?,?,?)";
            case 6:
                return "INSERT OR IGNORE INTO `mdcore_threads` (`thread_id`,`last_activity_timestamp_ms`,`folder`,`tags`,`data`) VALUES (?,?,?,?,?)";
            case 7:
                return "INSERT OR REPLACE INTO `mdcore_authoritative_store_info` (`user_id`,`sequence_id`,`data`) VALUES (?,?,?)";
            default:
                return "INSERT INTO `mdcore_messages` (`message_id`,`thread_id`,`timestamp`,`data`) VALUES (?,?,?,?)";
        }
    }

    public final void A01(InterfaceC50857OfT interfaceC50857OfT, Iterable iterable) {
        C24750yX.A0G(interfaceC50857OfT, 0);
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(A00());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    A03(interfaceC44831L7oCiQ, obj);
                    interfaceC44831L7oCiQ.DD4();
                    interfaceC44831L7oCiQ.reset();
                }
            }
            if (interfaceC44831L7oCiQ != null) {
                interfaceC44831L7oCiQ.close();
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

    @NeverInline
    public final void A02(InterfaceC50857OfT interfaceC50857OfT, Object obj) {
        C24750yX.A0G(interfaceC50857OfT, 0);
        if (obj == null) {
            return;
        }
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(A00());
        try {
            A03(interfaceC44831L7oCiQ, obj);
            interfaceC44831L7oCiQ.DD4();
            interfaceC44831L7oCiQ.close();
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(InterfaceC44831L7o interfaceC44831L7o, Object obj) {
        int i;
        long jLongValue;
        Object obj2;
        byte[] bArrA09;
        int i2;
        Object obj3;
        int i3;
        int i4;
        int i5;
        String str;
        if (!(this instanceof C44835L7s)) {
            switch (((LMG) this).f2716$t) {
                case 0:
                    C46109LqY c46109LqY = (C46109LqY) obj;
                    interfaceC44831L7o.ABy(1, c46109LqY.A01);
                    i = 2;
                    jLongValue = c46109LqY.A00;
                    interfaceC44831L7o.ABr(i, jLongValue);
                    return;
                case 1:
                    BSl bSl = (BSl) obj;
                    interfaceC44831L7o.ABy(1, bSl.A02);
                    interfaceC44831L7o.ABy(2, bSl.A01);
                    i = 3;
                    jLongValue = bSl.A00;
                    interfaceC44831L7o.ABr(i, jLongValue);
                    return;
                case 2:
                case 6:
                    C46115Lqi c46115Lqi = (C46115Lqi) obj;
                    interfaceC44831L7o.ABy(1, c46115Lqi.A04);
                    interfaceC44831L7o.ABr(2, c46115Lqi.A00);
                    interfaceC44831L7o.ABy(3, c46115Lqi.A02);
                    interfaceC44831L7o.ABy(4, c46115Lqi.A03);
                    i2 = 5;
                    obj3 = c46115Lqi.A01;
                    bArrA09 = (byte[]) obj3;
                    interfaceC44831L7o.ABk(i2, bArrA09);
                    return;
                case 3:
                    BTO bto = (BTO) obj;
                    interfaceC44831L7o.ABy(1, bto.A02);
                    interfaceC44831L7o.ABy(2, bto.A01);
                    obj2 = bto.A00;
                    bArrA09 = (byte[]) obj2;
                    i2 = 3;
                    if (bArrA09 == null) {
                        interfaceC44831L7o.ABs(3);
                        return;
                    }
                    interfaceC44831L7o.ABk(i2, bArrA09);
                    return;
                case 4:
                    C23944BRv c23944BRv = (C23944BRv) obj;
                    interfaceC44831L7o.ABy(1, c23944BRv.A02);
                    String str2 = c23944BRv.A01;
                    if (str2 == null) {
                        interfaceC44831L7o.ABs(2);
                    } else {
                        interfaceC44831L7o.ABy(2, str2);
                    }
                    i = 3;
                    jLongValue = c23944BRv.A00 ? 1L : 0L;
                    interfaceC44831L7o.ABr(i, jLongValue);
                    return;
                case 5:
                default:
                    C46095Lq4 c46095Lq4 = (C46095Lq4) obj;
                    interfaceC44831L7o.ABy(1, c46095Lq4.A02);
                    interfaceC44831L7o.ABy(2, c46095Lq4.A03);
                    interfaceC44831L7o.ABr(3, c46095Lq4.A00);
                    i2 = 4;
                    obj3 = c46095Lq4.A01;
                    bArrA09 = (byte[]) obj3;
                    interfaceC44831L7o.ABk(i2, bArrA09);
                    return;
                case 7:
                    C22775ArS c22775ArS = (C22775ArS) obj;
                    interfaceC44831L7o.ABy(1, c22775ArS.A02);
                    interfaceC44831L7o.ABr(2, c22775ArS.A00);
                    obj2 = c22775ArS.A01;
                    bArrA09 = (byte[]) obj2;
                    i2 = 3;
                    if (bArrA09 == null) {
                    }
                    interfaceC44831L7o.ABk(i2, bArrA09);
                    return;
            }
        }
        switch (((C44835L7s) this).f2647$t) {
            case 0:
                C47885Mpv c47885Mpv = (C47885Mpv) obj;
                interfaceC44831L7o.ABy(1, c47885Mpv.A01);
                i5 = 2;
                str = c47885Mpv.A00;
                interfaceC44831L7o.ABy(i5, str);
                return;
            case 1:
                C103704t5 c103704t5 = (C103704t5) obj;
                interfaceC44831L7o.ABy(1, c103704t5.A01);
                Long l = c103704t5.A00;
                i = 2;
                if (l == null) {
                    interfaceC44831L7o.ABs(2);
                    return;
                } else {
                    jLongValue = l.longValue();
                    interfaceC44831L7o.ABr(i, jLongValue);
                    return;
                }
            case 2:
                interfaceC44831L7o.ABy(1, ((C103684t2) obj).A02);
                interfaceC44831L7o.ABr(2, r7.A00);
                interfaceC44831L7o.ABr(3, r7.A01);
                return;
            case 3:
                C5KM c5km = (C5KM) obj;
                interfaceC44831L7o.ABy(1, c5km.A00);
                i5 = 2;
                str = c5km.A01;
                interfaceC44831L7o.ABy(i5, str);
                return;
            case 4:
                C46780MPm c46780MPm = (C46780MPm) obj;
                interfaceC44831L7o.ABy(1, c46780MPm.A01);
                C101854pJ c101854pJ = c46780MPm.A00;
                C101854pJ c101854pJ2 = C101854pJ.A01;
                bArrA09 = AbstractC101874pL.A01(c101854pJ);
                i2 = 2;
                interfaceC44831L7o.ABk(i2, bArrA09);
                return;
            case 5:
                C101824pG c101824pG = (C101824pG) obj;
                interfaceC44831L7o.ABy(1, c101824pG.A0N);
                interfaceC44831L7o.ABr(2, AbstractC103324sN.A00(c101824pG.A0E));
                interfaceC44831L7o.ABy(3, c101824pG.A0J);
                interfaceC44831L7o.ABy(4, c101824pG.A0H);
                C101854pJ c101854pJ3 = c101824pG.A0C;
                C101854pJ c101854pJ4 = C101854pJ.A01;
                interfaceC44831L7o.ABk(5, AbstractC101874pL.A01(c101854pJ3));
                interfaceC44831L7o.ABk(6, AbstractC101874pL.A01(c101824pG.A0D));
                interfaceC44831L7o.ABr(7, c101824pG.A05);
                interfaceC44831L7o.ABr(8, c101824pG.A06);
                interfaceC44831L7o.ABr(9, c101824pG.A04);
                interfaceC44831L7o.ABr(10, c101824pG.A02);
                int iIntValue = c101824pG.A0F.intValue();
                if (iIntValue == 0) {
                    i3 = 0;
                } else {
                    if (iIntValue != 1) {
                        throw C18N.A16();
                    }
                    i3 = 1;
                }
                interfaceC44831L7o.ABr(11, i3);
                interfaceC44831L7o.ABr(12, c101824pG.A03);
                interfaceC44831L7o.ABr(13, c101824pG.A07);
                interfaceC44831L7o.ABr(14, c101824pG.A08);
                interfaceC44831L7o.ABr(15, c101824pG.A0A);
                interfaceC44831L7o.ABr(16, c101824pG.A0K ? 1L : 0L);
                int iIntValue2 = c101824pG.A0G.intValue();
                if (iIntValue2 == 0) {
                    i4 = 0;
                } else {
                    if (iIntValue2 != 1) {
                        throw C18N.A16();
                    }
                    i4 = 1;
                }
                interfaceC44831L7o.ABr(17, i4);
                interfaceC44831L7o.ABr(18, c101824pG.A01);
                interfaceC44831L7o.ABr(19, c101824pG.A0L);
                interfaceC44831L7o.ABr(20, c101824pG.A09);
                interfaceC44831L7o.ABr(21, c101824pG.A00);
                interfaceC44831L7o.ABr(22, c101824pG.A0M);
                String str3 = c101824pG.A0I;
                if (str3 == null) {
                    interfaceC44831L7o.ABs(23);
                } else {
                    interfaceC44831L7o.ABy(23, str3);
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
                bArrA09 = AbstractC103324sN.A09(c101884pM.A04);
                i2 = 32;
                interfaceC44831L7o.ABk(i2, bArrA09);
                return;
            default:
                C103604su c103604su = (C103604su) obj;
                interfaceC44831L7o.ABy(1, c103604su.A00);
                i5 = 2;
                str = c103604su.A01;
                interfaceC44831L7o.ABy(i5, str);
                return;
        }
    }
}
