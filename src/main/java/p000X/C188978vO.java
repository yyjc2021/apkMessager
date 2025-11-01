package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.8vO */
/* loaded from: classes5.dex */
public final class C188978vO {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public static final EventBuilder A00(C188978vO c188978vO, String str, String str2, String str3, String str4) {
        EventBuilder level = C273418w.A0C(c188978vO.A00).markEventBuilder(1900625, str).annotate("fbgroot_player", str2).annotate("groot_player", str3).annotate("hero_player", str4).setLevel(7);
        C24750yX.A0C(level);
        return level;
    }

    public static final void A01(C188978vO c188978vO, String str, String str2, String str3, String str4, Map map) {
        if (AbstractC131976Ja.A00()) {
            EventBuilder eventBuilderA00 = A00(c188978vO, str4, str, str2, str3);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                eventBuilderA00.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            eventBuilderA00.report();
        }
    }

    public final void A02(EnumC51000OiK enumC51000OiK, String str, String str2, String str3, String str4, String str5) {
        if (AbstractC131976Ja.A00()) {
            C273418w.A0C(this.A00).markEventBuilder(1904664, "groot_warning").annotate("fbgroot_player", str).annotate("groot_player", str2).annotate("hero_player", str3).annotate("report_video_id", str4).annotate("error_details", str5).annotate(AnonymousClass000.A00(69), "GROOT_INFRA").annotate(TraceFieldType.ErrorCode, enumC51000OiK.errorCode).setLevel(5);
        }
    }
}
