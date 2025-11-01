package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.7UH, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UH {
    public static final ThreadSummary A00(ThreadKey threadKey, C60X c60x) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(c60x.A04);
        while (c4ggA0e.hasNext()) {
            C5W0 c5w0 = (C5W0) c4ggA0e.next();
            C2ME c2me = new C2ME();
            C79113lz c79113lz = new C79113lz();
            c79113lz.A0A = new UserKey(EnumC27841Bf.FACEBOOK, c5w0.A06);
            c79113lz.A0E = c5w0.A07;
            c2me.A01(c79113lz.A00());
            builderA0x.add((Object) new ThreadParticipant(c2me));
        }
        C2MQ c2mq = new C2MQ();
        c2mq.A0i = threadKey;
        c2mq.A0D(builderA0x.build());
        c2mq.A0c = EnumC28011By.A0M;
        return new ThreadSummary(c2mq);
    }
}
