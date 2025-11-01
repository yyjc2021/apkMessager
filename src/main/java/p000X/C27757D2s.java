package p000X;

import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import java.util.LinkedHashMap;

/* renamed from: X.D2s */
/* loaded from: classes6.dex */
public final class C27757D2s {
    public final C273418w A00 = AbstractC93734aB.A0W();
    public final C273418w A01 = C273318u.A00(83072);

    public static final void A00(CommunityMessagingNotification communityMessagingNotification, C27757D2s c27757D2s, GBN gbn, String str, boolean z) {
        if (z) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put("reason", str);
            C5JW.A00((C5JW) C273418w.A0D(c27757D2s.A01), C5JX.A01(CNX.MESSENGER, communityMessagingNotification, "notification_suppressed", "notification", linkedHashMapA10));
        }
        gbn.A00(z, str);
    }
}
