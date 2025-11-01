package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DhJ */
/* loaded from: classes6.dex */
public final class RunnableC28820DhJ implements Runnable {
    public static final String __redex_internal_original_name = "MessengerSyncAdapterService$SyncAdapter$onPerformSync$runnable$1";
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C5H4 A02;

    public RunnableC28820DhJ(C273418w c273418w, C273418w c273418w2, C5H4 c5h4) {
        this.A02 = c5h4;
        this.A01 = c273418w;
        this.A00 = c273418w2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA0D = C273418w.A0D(this.A01);
        C5H4 c5h4 = this.A02;
        FbUserSession fbUserSession = c5h4.A00;
        Context context = c5h4.getContext();
        C24750yX.A0C(context);
        Object objA0D2 = C273418w.A0D(this.A00);
        AbstractC93754aD.A1K(fbUserSession, objA0D2);
        AbstractC42681u7.A02(null, null, new C22684Apk(fbUserSession, objA0D, objA0D2, context, (InterfaceC09350Kg) null, 24, 42), AbstractC93754aD.A10(), 3);
    }
}
