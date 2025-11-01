package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.ABp, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21185ABp implements InterfaceC36287HMn {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ ThreadKey A04;

    public C21185ABp(Activity activity, Context context, C273418w c273418w, C273418w c273418w2, ThreadKey threadKey) {
        this.A01 = context;
        this.A04 = threadKey;
        this.A00 = activity;
        this.A03 = c273418w;
        this.A02 = c273418w2;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) throws NumberFormatException {
        if (threadSummary == null || threadSummary.A2X) {
            return;
        }
        ((C82J) C273418w.A0D(this.A03)).A04(this.A00, this.A01, Long.parseLong(AbstractC93744aC.A0n(this.A04)), true);
        C45401z8 c45401z8 = (C45401z8) C273418w.A0D(this.A02);
        C18N.A1I(C45401z8.A03(c45401z8).edit(), C45401z8.A05(c45401z8).A00("meta_ai_thread_has_auto_pinned"), true);
    }
}
