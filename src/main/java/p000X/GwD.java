package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cowatch.intent.model.CowatchShareModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class GwD implements S2B {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ C35465Gsm A04;
    public final /* synthetic */ C32891FeB A05;
    public final /* synthetic */ boolean A06;

    public GwD(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, C35465Gsm c35465Gsm, C32891FeB c32891FeB, boolean z) {
        this.A04 = c35465Gsm;
        this.A03 = threadSummary;
        this.A02 = threadKey;
        this.A05 = c32891FeB;
        this.A01 = fbUserSession;
        this.A06 = z;
        this.A00 = context;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        C35465Gsm c35465Gsm = this.A04;
        CowatchShareModel cowatchShareModel = c35465Gsm.B0k().A02;
        C0X0 c0x0 = c35465Gsm.A09.A00;
        if (cowatchShareModel == null || c0x0 == null) {
            return;
        }
        ThreadSummary threadSummary = this.A03;
        if (threadSummary == null || ThreadKey.A0q(this.A02)) {
            FZ1 fz1 = (FZ1) C273418w.A0D(this.A05.A02);
            FbUserSession fbUserSession = this.A01;
            boolean z = this.A06;
            ThreadKey threadKey = this.A02;
            Context context = this.A00;
            C118295hQ.A01(fbUserSession, (C118295hQ) C273418w.A0D(fz1.A01), "cowatch_omnipicker_call_tapped", "p2p", null, null);
            AnonymousClass463 anonymousClass463 = (AnonymousClass463) AbstractC93754aD.A0m(fz1.A00, fbUserSession, 66124);
            long j = threadKey.A02;
            anonymousClass463.A0F(context, fbUserSession, new C9UY(threadKey, null, C18O.A0e(), "cowatch_omnipicker", null, AbstractC165597oP.A00(226), null, j, z, true, false, false));
        } else {
            FZ1 fz12 = (FZ1) C273418w.A0D(this.A05.A02);
            FbUserSession fbUserSession2 = this.A01;
            boolean z2 = this.A06;
            Context context2 = this.A00;
            C24750yX.A0G(threadSummary, 2);
            C118295hQ.A01(fbUserSession2, (C118295hQ) C273418w.A0D(fz12.A01), "cowatch_omnipicker_call_tapped", "group", null, null);
            ((C34209GCn) C273418w.A0D(fz12.A03)).A01(context2, fbUserSession2, AbstractC22352AkD.A0b(threadSummary), threadSummary, null, "cowatch_omnipicker", null, z2);
        }
        c35465Gsm.AGJ();
    }
}
