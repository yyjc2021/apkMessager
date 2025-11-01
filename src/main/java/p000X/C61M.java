package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.61M */
/* loaded from: classes4.dex */
public final class C61M {
    public final C273418w A00 = C273318u.A00(68068);

    public boolean A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, List list) {
        C24750yX.A0G(list, 3);
        this.A00.A00.get();
        if (!C6CU.A00(threadKey)) {
            return false;
        }
        C2MQ c2mq = new C2MQ();
        c2mq.A0i = threadKey;
        c2mq.A0c = EnumC28011By.A0M;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5W0 c5w0 = (C5W0) it.next();
            C2ME c2me = new C2ME();
            AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
            C1CS c1csA03 = c5w0.A03();
            C79113lz c79113lz = new C79113lz();
            c79113lz.A0C = c1csA03;
            c79113lz.A0A = new UserKey(EnumC27841Bf.FACEBOOK, c5w0.A06);
            c79113lz.A0E = c5w0.A07;
            c2me.A01(c79113lz.A00());
            builder.add((Object) new ThreadParticipant(c2me));
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        c2mq.A1B = immutableListBuild;
        return AbstractC134076Rg.A00(context, fbUserSession, new ThreadSummary(c2mq));
    }
}
