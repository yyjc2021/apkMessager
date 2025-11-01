package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Random;

/* renamed from: X.EHd */
/* loaded from: classes7.dex */
public final class C30298EHd implements HQY {
    public final Context A00;
    public final C2BU A01;
    public final HQY A02;
    public final Random A03;

    public C30298EHd(Context context, HQY hqy) {
        C18P.A1I(context, hqy);
        this.A00 = context;
        this.A02 = hqy;
        this.A01 = (C2BU) C272118f.A01(67386);
        this.A03 = new Random();
    }

    @Override // p000X.HQY
    public ListenableFuture ATs(FbUserSession fbUserSession, C34337GIt c34337GIt, UserKey userKey) {
        C24750yX.A0G(c34337GIt, 2);
        return this.A02.ATs(fbUserSession, c34337GIt, userKey);
    }

    @Override // p000X.HQY
    public ListenableFuture ATt(FbUserSession fbUserSession, ThreadSummary threadSummary, ImmutableList immutableList) {
        return this.A02.ATt(fbUserSession, threadSummary, immutableList);
    }

    @Override // p000X.HQY
    public ListenableFuture ATu(FbUserSession fbUserSession, C34337GIt c34337GIt, ImmutableList immutableList) {
        C24750yX.A0G(c34337GIt, 2);
        return this.A02.ATu(fbUserSession, c34337GIt, immutableList);
    }

    @Override // p000X.HQY
    public LiveData AU9(FbUserSession fbUserSession, UserKey userKey) {
        return this.A02.AU9(fbUserSession, userKey);
    }
}
