package p000X;

import android.content.Context;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class AOT implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Pair A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ C8LS A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public AOT(Context context, Pair pair, FbUserSession fbUserSession, ThreadKey threadKey, C8LS c8ls, int i, boolean z, boolean z2) {
        this.A00 = i;
        this.A02 = pair;
        this.A04 = threadKey;
        this.A07 = z;
        this.A06 = z2;
        this.A05 = c8ls;
        this.A03 = fbUserSession;
        this.A01 = context;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ThreadSummary threadSummary = (ThreadSummary) obj;
        String str = threadSummary != null ? threadSummary.A1s : null;
        int i = this.A00;
        Pair pair = this.A02;
        ImmutableList immutableList = (ImmutableList) pair.first;
        ImmutableList immutableList2 = (ImmutableList) pair.second;
        ThreadKey threadKey = this.A04;
        ((C30383EKq) this.A05.A00.get()).A01(this.A01, AbstractC33384Fod.A00(immutableList, immutableList2, C18O.A0g(threadKey), str, i, threadKey.A1C(), this.A07, this.A06), this.A03, "MANAGE_CALLING");
    }
}
