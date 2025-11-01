package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ATf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21607ATf implements Runnable {
    public static final String __redex_internal_original_name = "SharedMediaLoader$loadMediaFromAttachmentsInRange$1$onSuccess$1";
    public final /* synthetic */ C1738389u A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ ImmutableList A02;

    @NeverInline
    public RunnableC21607ATf(C1738389u c1738389u, ThreadKey threadKey, ImmutableList immutableList) {
        this.A01 = threadKey;
        this.A00 = c1738389u;
        this.A02 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadKey threadKey = this.A01;
        C1738389u c1738389u = this.A00;
        if (!C24750yX.areEqual(threadKey, c1738389u.A07)) {
            C18960nH.A0O("SharedMediaLoader", "Completed loading shared media for thread %s, but the current thread has changed!", threadKey);
            return;
        }
        C1738489v c1738489v = c1738389u.A08;
        ThreadKey threadKey2 = c1738389u.A07;
        ImmutableList immutableList = this.A02;
        C24750yX.A0F(immutableList);
        C24750yX.A0G(immutableList, 1);
        ThreadKey threadKey3 = c1738489v.A01;
        if (threadKey3 != null && threadKey2 != null && threadKey2.equals(threadKey3)) {
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(C1738489v.A00(c1738489v.A00, C1738489v.A01(immutableList)));
            c1738489v.A02 = builder.build();
        }
        c1738389u.A06.ATW(null);
    }
}
