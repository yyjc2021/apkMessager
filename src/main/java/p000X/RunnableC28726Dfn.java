package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Dfn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28726Dfn implements Runnable {
    public static final String __redex_internal_original_name = "PeopleYouMayKnowItemActionHandler$onOpenThreadViewForUser$1$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ C1289265n A01;

    public RunnableC28726Dfn(ThreadKey threadKey, C1289265n c1289265n) {
        this.A01 = c1289265n;
        this.A00 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A06(this.A00, "inbox_pymk");
    }
}
