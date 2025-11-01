package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import java.util.concurrent.ExecutorService;

/* renamed from: X.H8v */
/* loaded from: classes7.dex */
public final class C35957H8v implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ NavigationTrigger A04;
    public final /* synthetic */ NavigationTrigger A05;
    public final /* synthetic */ MessageDeepLinkInfo A06;
    public final /* synthetic */ ThreadViewMessagesInitParams A07;
    public final /* synthetic */ C83493uC A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ ExecutorService A0B;

    public C35957H8v(Context context, Intent intent, FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, NavigationTrigger navigationTrigger2, MessageDeepLinkInfo messageDeepLinkInfo, ThreadViewMessagesInitParams threadViewMessagesInitParams, C83493uC c83493uC, String str, String str2, ExecutorService executorService) {
        this.A08 = c83493uC;
        this.A02 = fbUserSession;
        this.A01 = intent;
        this.A00 = context;
        this.A09 = str;
        this.A03 = threadKey;
        this.A0A = str2;
        this.A07 = threadViewMessagesInitParams;
        this.A06 = messageDeepLinkInfo;
        this.A05 = navigationTrigger;
        this.A04 = navigationTrigger2;
        this.A0B = executorService;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C18960nH.A0Q(AbstractC76793hO.A00(121), th, "Failed to resolve m.me hash link from QR code");
        this.A08.A09(this.A00, this.A01);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object obj2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
            HT4 ht4 = (HT4) obj2;
            if (ht4.A0t(-1145874625) != null) {
                String strA0t = ht4.A0t(-1145874625);
                C83493uC c83493uC = this.A08;
                ((GLO) c83493uC.A0L.get()).A01(this.A09, strA0t);
                FbUserSession fbUserSession = this.A02;
                Context context = this.A00;
                Intent intent = this.A01;
                ThreadKey threadKey = this.A03;
                String str = this.A0A;
                C1E6.A0E(new H8G(strA0t, this, 6), C83493uC.A01(context, intent, fbUserSession, threadKey, this.A05, this.A04, this.A06, this.A07, c83493uC, str), this.A0B);
                return;
            }
        }
        C18960nH.A0E(AbstractC76793hO.A00(121), "Failed to resolve m.me hash link from QR code");
        C83493uC c83493uC2 = this.A08;
        c83493uC2.A0E.get();
        if (C18N.A1X(C1CO.A05(this.A02), 72341487081561056L)) {
            this.A01.putExtra("show_qr_code_error_dialog", true);
        }
        c83493uC2.A09(this.A00, this.A01);
    }
}
