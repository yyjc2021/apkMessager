package p000X;

import android.content.Context;

/* renamed from: X.Dgw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28797Dgw implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingReceiver$showDeclineToast$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ boolean A02;

    public RunnableC28797Dgw(Context context, C273418w c273418w, boolean z) {
        this.A02 = z;
        this.A00 = context;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC22355AkG.A1V((C133746Pz) C273418w.A0D(this.A01), AbstractC22353AkE.A0v(this.A00, this.A02 ? 2132020324 : 2132020323));
    }
}
