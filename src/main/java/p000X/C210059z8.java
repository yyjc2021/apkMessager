package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.activity.ReachabilitySettingsActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.9z8 */
/* loaded from: classes5.dex */
public final class C210059z8 {
    public static final void A00(Context context, C9ZN c9zn) {
        AbstractC272018e.A05(100062);
        if (!C18N.A1X(C1CO.A03(), 72341865038356295L)) {
            Intent intent = new Intent(context, (Class<?>) ReachabilitySettingsActivity.class);
            intent.putExtra("entry_point", c9zn);
            AbstractC10200Or.A09(context, intent);
            return;
        }
        AbstractC272018e.A05(147499);
        HXU.A00(context);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC93734aB.A1D(0).nextClearBit(0) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21107A8o.A00);
        }
        new C48944Ndo(true, "com.bloks.www.mwb.new_connections.message_requests.reachability_settings", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(context, new LFO(null, null, null, null, null, false), AbstractC40364JBh.A00(context, null, true));
    }
}
