package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class HE4 implements Runnable {
    public static final String __redex_internal_original_name = "DeleteThreadsHelper$removeDeletedGroupFromRecentSearch$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34213GCu A01;
    public final /* synthetic */ ImmutableList A02;

    public HE4(FbUserSession fbUserSession, C34213GCu c34213GCu, ImmutableList immutableList) {
        this.A02 = immutableList;
        this.A01 = c34213GCu;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(this.A02);
        while (c4ggA0e.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(c4ggA0e);
            if (ThreadKey.A0m(threadKeyA0m) || threadKeyA0m.A1P()) {
                builder.add((Object) C18O.A0g(threadKeyA0m));
            }
        }
        ((C30376EKi) C273418w.A0D(this.A01.A04)).A02(builder.build());
    }
}
