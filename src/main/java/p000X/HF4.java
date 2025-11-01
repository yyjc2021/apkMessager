package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.Message;

/* loaded from: classes7.dex */
public final class HF4 implements Runnable {
    public static final String __redex_internal_original_name = "CallToActionInvoker$handleAction$2";
    public final /* synthetic */ DialogInterface.OnClickListener A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C34411GQb A03;
    public final /* synthetic */ CallToAction A04;
    public final /* synthetic */ Message A05;

    public HF4(DialogInterface.OnClickListener onClickListener, Uri uri, FbUserSession fbUserSession, C34411GQb c34411GQb, CallToAction callToAction, Message message) {
        this.A03 = c34411GQb;
        this.A01 = uri;
        this.A00 = onClickListener;
        this.A02 = fbUserSession;
        this.A05 = message;
        this.A04 = callToAction;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34411GQb c34411GQb = this.A03;
        C93784aG c93784aG = (C93784aG) C273418w.A0D(c34411GQb.A07);
        Context context = c34411GQb.A00;
        C23061AwO c23061AwOA04 = c93784aG.A04(context);
        AbstractC22354AkF.A12(context, c23061AwOA04, 2132035063);
        Uri uri = this.A01;
        c23061AwOA04.A0J(uri.toString());
        c23061AwOA04.A0G(this.A00, context.getString(2132035062));
        c23061AwOA04.A0E(new GTZ(0, this.A02, c34411GQb, this.A05), context.getString(2132035061));
        c23061AwOA04.A06(new NQU(3, uri, c34411GQb, this.A04));
        c23061AwOA04.A03();
    }
}
