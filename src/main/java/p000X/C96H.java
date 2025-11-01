package p000X;

import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.96H */
/* loaded from: classes5.dex */
public final class C96H {
    public final C273418w A02 = C273318u.A00(69068);
    public final C273418w A01 = C273318u.A00(67880);
    public final C273418w A00 = C273518x.A00(16759);

    public final boolean A00(C137466cK c137466cK) {
        ImmutableList immutableList;
        if ((c137466cK != null ? c137466cK.A00 : null) != null && (immutableList = c137466cK.A00) != null) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                String str = ((QuickReplyItem) it.next()).A0A;
                if (str != null && AbstractC18130li.A0V(str, "SMART_QUICK_REPLIES::", false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
