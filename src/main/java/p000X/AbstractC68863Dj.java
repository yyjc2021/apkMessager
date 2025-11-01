package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3Dj */
/* loaded from: classes2.dex */
public abstract class AbstractC68863Dj {
    @NeverInline
    public static final ImmutableList A00(ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) c4ggA0e.next();
            if (threadParticipant.A00() != C2MG.A04) {
                builder.add((Object) threadParticipant);
            }
        }
        return C1C4.A01(builder);
    }
}
