package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.presence.plugins.core.groupthreadsubtitledata.GroupThreadSubtitleData;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AEL implements InterfaceC162637j3 {

    /* renamed from: $t */
    public final int f782$t;
    public final Object A00;

    @NeverInline
    public AEL(Object obj, int i) {
        this.f782$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162637j3
    public final void CWI(C56K c56k, UserKey userKey) {
        ThreadKey threadKey;
        switch (this.f782$t) {
            case 0:
                C24750yX.A0G(c56k, 1);
                ((GroupThreadSubtitleData) this.A00).A02.A02(c56k);
                break;
            case 1:
                C24750yX.A0G(c56k, 1);
                C136476aa c136476aa = (C136476aa) this.A00;
                ThreadSummary threadSummary = c136476aa.A01;
                if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1L()) {
                    if (c136476aa.A05 != c56k || C273418w.A0K(c136476aa.A0C)) {
                        c136476aa.A05 = c56k;
                        ((C35261ff) C273418w.A0D(c136476aa.A0B)).A01("canonical_new_presence_push");
                    }
                }
                c136476aa.A02();
                break;
            default:
                C6SR c6sr = (C6SR) this.A00;
                ImmutableSet immutableSet = C6SR.A4C;
                C6SR.A0v(c6sr, ((C136086Zo) c6sr.A3A.get()).A06(), true);
                break;
        }
    }
}
