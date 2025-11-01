package p000X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class HFU implements Runnable {
    public static final String __redex_internal_original_name = "ForwardRateLimitListener$maybeObserveForwardLimitChanges$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ LifecycleOwner A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ BroadcastFlowIntentModel A03;
    public final /* synthetic */ GQT A04;
    public final /* synthetic */ C32808FcS A05;
    public final /* synthetic */ MigColorScheme A06;
    public final /* synthetic */ String A07;

    public HFU(View view, LifecycleOwner lifecycleOwner, ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, GQT gqt, C32808FcS c32808FcS, MigColorScheme migColorScheme, String str) {
        this.A05 = c32808FcS;
        this.A07 = str;
        this.A01 = lifecycleOwner;
        this.A04 = gqt;
        this.A03 = broadcastFlowIntentModel;
        this.A02 = threadKey;
        this.A00 = view;
        this.A06 = migColorScheme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C32808FcS c32808FcS = this.A05;
        C33963Fyw c33963Fyw = (C33963Fyw) C273418w.A0D(c32808FcS.A04);
        String str = this.A07;
        C25731CAv c25731CAv = c33963Fyw.A00;
        int iA00 = C33963Fyw.A00(str);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c25731CAv, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C28285DTf(iA00, 2, c25731CAv, mailboxFutureImplA04), false);
        LifecycleOwner lifecycleOwner = this.A01;
        GQT gqt = this.A04;
        BroadcastFlowIntentModel broadcastFlowIntentModel = this.A03;
        ThreadKey threadKey = this.A02;
        mailboxFutureImplA04.addResultCallback(new C49661Nsv(broadcastFlowIntentModel, this.A06, gqt, lifecycleOwner, this.A00, threadKey, c32808FcS, str, 1));
    }
}
