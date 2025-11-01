package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.Fo3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33348Fo3 {
    public static final ImmutableMap A00(ImmutableList immutableList) {
        HashMap mapA0w = AnonymousClass001.A0w();
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
                try {
                    C24750yX.A0F(threadParticipantA0j);
                    mapA0w.put(C18O.A0c(C2NN.A02(threadParticipantA0j)), C2NN.A03(threadParticipantA0j) ? EnumC1079154t.INSTAGRAM : EnumC1079154t.FACEBOOK);
                } catch (NumberFormatException unused) {
                }
            }
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
        C24750yX.A0C(immutableMapCopyOf);
        return immutableMapCopyOf;
    }
}
