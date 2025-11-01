package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Map;
import java.util.Set;

/* renamed from: X.3NZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3NZ implements InterfaceC89954Hn {
    public Set A00;

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
        Map mapA05;
        C24750yX.A0G(c48442Bl, 0);
        C1BN.A0A();
        String strA0b = c48442Bl.A02;
        String str = c48442Bl.A03;
        if (strA0b == null) {
            strA0b = str == null ? "" : str;
        } else if (str != null) {
            strA0b = AbstractC10760Rg.A0b(strA0b, str, ':');
        }
        Set setA0x = this.A00;
        if (setA0x == null) {
            setA0x = AbstractC12100Xa.A0x(C18O.A0w(C18O.A0k(C1CO.A08(), 36884650857596439L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
            this.A00 = setA0x;
        }
        if (setA0x == null || !setA0x.contains(strA0b) || (mapA05 = c48442Bl.A05()) == null || mapA05.isEmpty()) {
            return;
        }
        if (mapA05.containsKey("bookmarkType")) {
            Object obj = mapA05.get("bookmarkType");
            if (obj instanceof String) {
                C24750yX.areEqual(obj, "VideoHome");
            }
        }
        if (mapA05.containsKey("bookmarkName")) {
            Object obj2 = mapA05.get("bookmarkName");
            if (obj2 instanceof String) {
                C24750yX.areEqual(obj2, "Reels");
            }
        }
        if (mapA05.containsKey("reels_entry_post_id")) {
            mapA05.get("reels_entry_post_id");
        }
        if (mapA05.containsKey("reels_entry_pivot_type")) {
            mapA05.get("reels_entry_pivot_type");
        }
        if (mapA05.containsKey("reels_entry_feed_position")) {
            mapA05.get("reels_entry_feed_position");
        }
    }
}
