package p000X;

import com.facebook.messaging.rtc.analytics.model.RtcListItemTrackableItem;

/* renamed from: X.FmU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33254FmU {
    public static final void A00(AbstractC62122ri abstractC62122ri, RtcListItemTrackableItem rtcListItemTrackableItem) {
        if (rtcListItemTrackableItem == null || !abstractC62122ri.A0C()) {
            return;
        }
        abstractC62122ri.A07(MDo.__redex_internal_original_name, rtcListItemTrackableItem.A01);
        abstractC62122ri.A07("sec_p", rtcListItemTrackableItem.A00);
        abstractC62122ri.A09("id", rtcListItemTrackableItem.A04);
        String str = rtcListItemTrackableItem.A03;
        if (!"unset".equals(str)) {
            abstractC62122ri.A09("sec", str);
        }
        String str2 = rtcListItemTrackableItem.A05;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        abstractC62122ri.A09("r", str2);
    }
}
