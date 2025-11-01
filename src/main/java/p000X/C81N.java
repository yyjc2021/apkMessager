package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.sdk.mca.MailboxSDK$MentionsParams;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.81N */
/* loaded from: classes5.dex */
public final class C81N {
    public final C273418w A00 = C273518x.A00(68501);

    public final MailboxSDK$MentionsParams A00(ThreadKey threadKey, CharSequence charSequence) {
        List<Map> listA01 = ((C81H) this.A00.A00.get()).A01(threadKey, charSequence);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Map map : listA01) {
            arrayList.add(map.get("mention_offset"));
            arrayList2.add(map.get("mention_length"));
            arrayList3.add(map.get("mention_id"));
            arrayList4.add(map.get("mention_type"));
        }
        String strA0b = AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayList, null, -1);
        if (strA0b.length() <= 0) {
            strA0b = null;
        }
        String strA0b2 = AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayList2, null, -1);
        if (strA0b2.length() <= 0) {
            strA0b2 = null;
        }
        String strA0b3 = AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayList3, null, -1);
        if (strA0b3.length() <= 0) {
            strA0b3 = null;
        }
        String strA0b4 = AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayList4, null, -1);
        String str = strA0b4.length() > 0 ? strA0b4 : null;
        if (strA0b == null || strA0b2 == null || strA0b3 == null) {
            return null;
        }
        MailboxSDK$MentionsParams mailboxSDK$MentionsParams = new MailboxSDK$MentionsParams(strA0b, strA0b2, strA0b3);
        mailboxSDK$MentionsParams.mentionTypes = str;
        return mailboxSDK$MentionsParams;
    }
}
