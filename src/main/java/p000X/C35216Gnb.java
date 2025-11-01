package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gnb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35216Gnb implements HNI {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ Integer A03;

    public C35216Gnb(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, Integer num) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = threadSummary;
        this.A03 = num;
    }

    @Override // p000X.HNI
    public final void CH7() {
        AbstractC272018e.A05(100438);
        Context context = this.A00;
        FbUserSession fbUserSession = this.A01;
        Ff1 ff1A00 = GFT.A00(context, fbUserSession, "delete_thread_dialog");
        ThreadSummary threadSummary = this.A02;
        ff1A00.A00(context, threadSummary);
        Integer num = this.A03;
        ECI.A0S().A0J(fbUserSession, num.intValue() != 1 ? "long_press_menu" : "thread_details", "channel_delete_dialog", threadSummary.A0i.A04);
    }
}
