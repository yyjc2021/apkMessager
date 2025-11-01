package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.A4q */
/* loaded from: classes5.dex */
public final class C21081A4q {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "event_xma";
            case 2:
                return "community_channel_list_autoopen";
            case 3:
                return "community_thread_view";
            case 4:
                return "event_creation_qp";
            case 5:
                return "composer";
            default:
                return "event_reminder_notif";
        }
    }

    public static final void A01(Context context, MigColorScheme migColorScheme, Integer num, long j, long j2) {
        MigColorScheme migColorSchemeA0Y = migColorScheme;
        HXU.A00(context);
        HYA hyaA00 = AbstractC40364JBh.A00(context, null, true);
        BTE bte = new BTE(context.getString(2132025334), false);
        if (migColorScheme == null) {
            migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        }
        LFO lfo = new LFO(bte, migColorSchemeA0Y, null, null, null, false);
        String strA00 = A00(num);
        Map mapA0z = AbstractC165637oT.A0z("thread_id", Long.valueOf(j2), C18N.A17("community_id", Long.valueOf(j)), C18N.A17("entry_point", strA00));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0z) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21110A8r.A00);
        }
        new C48944Ndo(true, "com.bloks.www.screen_query.msg.BloksMessengerCommunitiesEventCreationFullScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 5L, true).A01(context, lfo, hyaA00);
    }

    public final void A02(Context context, ThreadKey threadKey, MigColorScheme migColorScheme, Integer num) {
        long jA0w = threadKey.A0w();
        HXU.A00(context);
        HYA hyaA00 = AbstractC40364JBh.A00(context, null, true);
        LFO lfo = new LFO(new BTE(context.getString(2132025334), false), migColorScheme, null, null, null, false);
        Map mapA0z = AbstractC165637oT.A0z("timezone", null, C18N.A17("entry_point", A00(num)), C18N.A17("thread_id", Long.valueOf(jA0w)));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0z) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21112A8t.A00);
        }
        new C48944Ndo(true, "com.bloks.www.screen_query.msg.BloksMessengerGroupChatEventCreationFullScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 5L, true).A01(context, lfo, hyaA00);
    }

    public final void A03(Context context, Integer num, long j) {
        C24750yX.A0G(context, 0);
        HXU.A00(context);
        HYA hyaA00 = AbstractC40364JBh.A00(context, null, true);
        C44971LEw c44971LEw = new C44971LEw(null, false, true, null, 50);
        Map mapA0y = AbstractC93754aD.A0y("event_id", Long.valueOf(j), C18N.A17("entry_point", num != null ? A00(num) : null));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0y) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21111A8s.A00);
        }
        new C48944Ndo(true, "com.bloks.www.screen_query.msg.BloksMessengerEventDetailsBottomSheetScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 5L, true).A01(context, c44971LEw, hyaA00);
    }
}
