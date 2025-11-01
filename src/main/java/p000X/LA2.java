package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class LA2 {
    public static C46920MWj A00(L80 l80, Object obj, int i) {
        LMF lmf = new LMF(obj, i);
        C46920MWj c46920MWj = new C46920MWj();
        c46920MWj.A01 = l80;
        c46920MWj.A00 = lmf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46920MWj;
    }

    public String A01() {
        switch (((LMF) this).f2715$t) {
            case 0:
                return "UPDATE OR ABORT `chat_thread_metadata` SET `threadId` = ?,`lastMessageTimeStamp` = ? WHERE `threadId` = ?";
            case 1:
                return "UPDATE `mdcore_threads` SET `thread_id` = ?,`last_activity_timestamp_ms` = ?,`folder` = ?,`tags` = ?,`data` = ? WHERE `thread_id` = ?";
            case 2:
                return "UPDATE `mdcore_authoritative_store_pagination_cursors` SET `folder` = ?,`tag` = ?,`data` = ? WHERE `folder` = ? AND `tag` = ?";
            case 3:
                return "UPDATE `mdcore_message_list_pagination_cursors` SET `thread_id` = ?,`end_cursor` = ?,`has_more_messages` = ? WHERE `thread_id` = ?";
            case 4:
                return "DELETE FROM `mdcore_messages` WHERE `message_id` = ? AND `thread_id` = ?";
            case 5:
                return "DELETE FROM `mdcore_threads` WHERE `thread_id` = ?";
            case 6:
                return "UPDATE OR ABORT `mdcore_messages` SET `message_id` = ?,`thread_id` = ?,`timestamp` = ?,`data` = ? WHERE `message_id` = ? AND `thread_id` = ?";
            case 7:
                return "UPDATE OR ABORT `mdcore_authoritative_store_info` SET `user_id` = ?,`sequence_id` = ?,`data` = ? WHERE `user_id` = ?";
            default:
                return "UPDATE `mdcore_messages` SET `message_id` = ?,`thread_id` = ?,`timestamp` = ?,`data` = ? WHERE `message_id` = ? AND `thread_id` = ?";
        }
    }

    @NeverInline
    public final void A02(InterfaceC50857OfT interfaceC50857OfT, Object obj) {
        C24750yX.A0G(interfaceC50857OfT, 0);
        if (obj == null) {
            return;
        }
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(A01());
        try {
            A03(interfaceC44831L7oCiQ, obj);
            interfaceC44831L7oCiQ.DD4();
            interfaceC44831L7oCiQ.close();
            AbstractC103584ss.A00(interfaceC50857OfT);
        } finally {
        }
    }

    public void A03(InterfaceC44831L7o interfaceC44831L7o, Object obj) {
        int i;
        String str;
        String str2;
        int i2;
        switch (((LMF) this).f2715$t) {
            case 0:
                C46109LqY c46109LqY = (C46109LqY) obj;
                str2 = c46109LqY.A01;
                interfaceC44831L7o.ABy(1, str2);
                interfaceC44831L7o.ABr(2, c46109LqY.A00);
                i2 = 3;
                interfaceC44831L7o.ABy(i2, str2);
                break;
            case 1:
                C46115Lqi c46115Lqi = (C46115Lqi) obj;
                str2 = c46115Lqi.A04;
                interfaceC44831L7o.ABy(1, str2);
                interfaceC44831L7o.ABr(2, c46115Lqi.A00);
                interfaceC44831L7o.ABy(3, c46115Lqi.A02);
                interfaceC44831L7o.ABy(4, c46115Lqi.A03);
                interfaceC44831L7o.ABk(5, (byte[]) c46115Lqi.A01);
                i2 = 6;
                interfaceC44831L7o.ABy(i2, str2);
                break;
            case 2:
                BTO bto = (BTO) obj;
                String str3 = bto.A02;
                interfaceC44831L7o.ABy(1, str3);
                str2 = bto.A01;
                interfaceC44831L7o.ABy(2, str2);
                byte[] bArr = (byte[]) bto.A00;
                if (bArr == null) {
                    interfaceC44831L7o.ABs(3);
                } else {
                    interfaceC44831L7o.ABk(3, bArr);
                }
                interfaceC44831L7o.ABy(4, str3);
                i2 = 5;
                interfaceC44831L7o.ABy(i2, str2);
                break;
            case 3:
                C23944BRv c23944BRv = (C23944BRv) obj;
                str2 = c23944BRv.A02;
                interfaceC44831L7o.ABy(1, str2);
                String str4 = c23944BRv.A01;
                if (str4 == null) {
                    interfaceC44831L7o.ABs(2);
                } else {
                    interfaceC44831L7o.ABy(2, str4);
                }
                interfaceC44831L7o.ABr(3, c23944BRv.A00 ? 1L : 0L);
                i2 = 4;
                interfaceC44831L7o.ABy(i2, str2);
                break;
            case 4:
                C46095Lq4 c46095Lq4 = (C46095Lq4) obj;
                interfaceC44831L7o.ABy(1, c46095Lq4.A02);
                i = 2;
                str = c46095Lq4.A03;
                interfaceC44831L7o.ABy(i, str);
                break;
            case 5:
                i = 1;
                str = ((C46115Lqi) obj).A04;
                interfaceC44831L7o.ABy(i, str);
                break;
            case 6:
            default:
                C46095Lq4 c46095Lq42 = (C46095Lq4) obj;
                String str5 = c46095Lq42.A02;
                interfaceC44831L7o.ABy(1, str5);
                str2 = c46095Lq42.A03;
                interfaceC44831L7o.ABy(2, str2);
                interfaceC44831L7o.ABr(3, c46095Lq42.A00);
                interfaceC44831L7o.ABk(4, (byte[]) c46095Lq42.A01);
                interfaceC44831L7o.ABy(5, str5);
                i2 = 6;
                interfaceC44831L7o.ABy(i2, str2);
                break;
            case 7:
                C22775ArS c22775ArS = (C22775ArS) obj;
                str2 = c22775ArS.A02;
                interfaceC44831L7o.ABy(1, str2);
                interfaceC44831L7o.ABr(2, c22775ArS.A00);
                byte[] bArr2 = (byte[]) c22775ArS.A01;
                if (bArr2 == null) {
                    interfaceC44831L7o.ABs(3);
                } else {
                    interfaceC44831L7o.ABk(3, bArr2);
                }
                i2 = 4;
                interfaceC44831L7o.ABy(i2, str2);
                break;
        }
    }
}
