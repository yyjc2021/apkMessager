package p000X;

import com.facebook.messaging.threadview.params.ThreadViewParams;

/* renamed from: X.Dfm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28725Dfm implements Runnable {
    public static final String __redex_internal_original_name = "PeopleYouMayKnowItemActionHandler$onNavigateToThreadViewFromInbox$1$2";
    public final /* synthetic */ InterfaceC88804Cb A00;
    public final /* synthetic */ ThreadViewParams A01;

    public RunnableC28725Dfm(InterfaceC88804Cb interfaceC88804Cb, ThreadViewParams threadViewParams) {
        this.A00 = interfaceC88804Cb;
        this.A01 = threadViewParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.Cg9(null, this.A01);
    }
}
