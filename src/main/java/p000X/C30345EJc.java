package p000X;

import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.EJc */
/* loaded from: classes7.dex */
public final class C30345EJc {
    public final Map A01 = Collections.synchronizedMap(ECF.A0E(0));
    public final Map A00 = Collections.synchronizedMap(ECF.A0E(0));

    @NeverInline
    public C30345EJc() {
    }

    public void A00(ImmutableList immutableList, String str) {
        MontageFeedbackPoll montageFeedbackPoll;
        ImmutableSet immutableSet;
        if (immutableList != null) {
            C0SN c0snA0A = AbstractC93744aC.A0A();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                MontageFeedbackOverlay montageFeedbackOverlay = (MontageFeedbackOverlay) it.next();
                if (montageFeedbackOverlay != null && (montageFeedbackPoll = montageFeedbackOverlay.A05) != null) {
                    C4GG it2 = montageFeedbackPoll.A03.iterator();
                    while (it2.hasNext()) {
                        MontageFeedbackPollOption montageFeedbackPollOption = (MontageFeedbackPollOption) it2.next();
                        if (montageFeedbackPollOption != null && (immutableSet = montageFeedbackPollOption.A03) != null && !immutableSet.isEmpty()) {
                            c0snA0A.addAll(immutableSet);
                        }
                    }
                }
            }
            this.A00.put(str, c0snA0A);
        }
    }

    @NeverInline
    public void A01(C4G6 c4g6, String str) {
        if (c4g6 != null) {
            C0SN c0snA0A = AbstractC93744aC.A0A();
            for (UserKey userKey : c4g6.Bd1()) {
                if (userKey != null) {
                    c0snA0A.add(userKey.f3830id);
                }
            }
            this.A01.put(str, c0snA0A);
        }
    }
}
