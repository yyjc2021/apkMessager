package p000X;

import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Map;

/* renamed from: X.5Ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110965Ii {
    public final InterfaceC12540aG A00;

    public C110965Ii(InterfaceC12540aG interfaceC12540aG) {
        C24750yX.A0G(interfaceC12540aG, 1);
        this.A00 = interfaceC12540aG;
    }

    public static final void A00(C110965Ii c110965Ii, PushInfraMetaData pushInfraMetaData, String str, String str2, Map map) {
        String str3 = pushInfraMetaData.A0B;
        if (str3 == null || str3.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            return;
        }
        C62112rg c62112rgA00 = C1NF.A00((C1NF) c110965Ii.A00, C1OD.A02, "messaging_notification_event");
        if (c62112rgA00.isSampled()) {
            boolean z = pushInfraMetaData.A06 != null;
            boolean z2 = pushInfraMetaData.A05 != null;
            map.put("isHPKEEncrypted", String.valueOf(z));
            map.put("isZSTDCompressed", String.valueOf(z2));
            map.put("push_lite_logger", ConstantsKt.CAMERA_ID_BACK);
            Long l = pushInfraMetaData.A03;
            if (l != null) {
                c62112rgA00.A6X("push_usecase_id", l);
            }
            String str4 = pushInfraMetaData.A0E;
            if (str4 != null) {
                c62112rgA00.A7f("pi_nid", str4);
            }
            String str5 = pushInfraMetaData.A0D;
            if (str5 != null) {
                c62112rgA00.A7f("notif_id", str5);
            }
            String str6 = pushInfraMetaData.A0C;
            if (str6 != null) {
                c62112rgA00.A7f("notif_type", str6);
            }
            C5I5 c5i5 = C5I4.A03;
            C5IV c5iv = C5IV.A01;
            String strA01 = c5i5.A01(map, new C111075It(c5iv, c5iv));
            c62112rgA00.A7f("notif_event", str);
            c62112rgA00.A7f("channel", str2);
            c62112rgA00.A7f("notif_event_log_flag", str3);
            c62112rgA00.A7f("extra_info", strA01);
            c62112rgA00.Beo();
        }
    }
}
