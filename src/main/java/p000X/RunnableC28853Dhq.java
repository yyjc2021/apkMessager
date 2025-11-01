package p000X;

import android.content.Context;

/* renamed from: X.Dhq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28853Dhq implements Runnable {
    public static final String __redex_internal_original_name = "InboxPymkRepository$paginateSuggestionsForStories$runnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ InterfaceC88664Bi A02;
    public final /* synthetic */ C21D A03;

    public RunnableC28853Dhq(Context context, InterfaceC88664Bi interfaceC88664Bi, C21D c21d, int i) {
        this.A03 = c21d;
        this.A01 = context;
        this.A00 = i;
        this.A02 = interfaceC88664Bi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C21D c21d = this.A03;
        Context context = this.A01;
        int i = this.A00;
        c21d.A03(context, this.A02, null, "PYMK_MESSENGER_STORY", i, !(c21d.A00 != null ? AbstractC22353AkE.A1Y(r0) : false), false, false);
    }
}
