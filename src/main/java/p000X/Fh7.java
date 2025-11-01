package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Fh7 {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public final C33738Fun A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        GDQ gdq = (GDQ) C273418w.A0D(this.A02);
        Context context = this.A00;
        C30629EYo c30629EYo = new C30629EYo(context, AbstractC93744aC.A0k(context.getResources(), 2132023201));
        c30629EYo.A00 = AnonymousClass001.A09();
        c30629EYo.A01 = new H9Q(c30629EYo);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GDQ.A00(c30629EYo, gdq, false);
        return new C33738Fun(c30629EYo);
    }

    public final void A01(Context context, View view) {
        C24750yX.A0G(context, 0);
        ((C93834aM) C273418w.A0D(this.A03)).A03(view, AbstractC165627oS.A0o(this.A01), AbstractC93744aC.A0k(context.getResources(), 2132023194));
    }

    public final void A02(FbUserSession fbUserSession, InterfaceC36339HOo interfaceC36339HOo, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        ThreadSummary threadSummaryA00 = ((C178718ai) C273418w.A0D(this.A06)).A00(threadKey);
        if (threadSummaryA00 != null) {
            interfaceC36339HOo.CCp(threadSummaryA00);
            return;
        }
        C03G c03g = new C03G();
        C0BN c0bn = new C0BN();
        LifecycleOwner lifecycleOwner = (LifecycleOwner) AnonymousClass039.A00(this.A00, LifecycleOwner.class);
        C42701u9 c42701u9A02 = AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new C22684Apk(c03g, this, fbUserSession, interfaceC36339HOo, c0bn, (InterfaceC09350Kg) null, 16), lifecycleOwner != null ? AbstractC43061un.A00(lifecycleOwner, AbstractC43031uk.A01()) : AbstractC93754aD.A10(), 2);
        c03g.element = ((C2S9) C1C7.A02(null, fbUserSession, 65705)).A01(new C30259EFm(1, c0bn, interfaceC36339HOo, c42701u9A02, this, threadKey), Integer.valueOf(ThreadKey.A00(threadKey.A06)), threadKey.A0x());
    }
}
