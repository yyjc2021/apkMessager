package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;

/* renamed from: X.HEr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36101HEr implements Runnable {
    public static final String __redex_internal_original_name = "MessengerExtensionUriHandler$handleUri$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ DialogInterface.OnClickListener A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ CallToAction A03;
    public final /* synthetic */ C32156Ezz A04;

    public RunnableC36101HEr(Context context, DialogInterface.OnClickListener onClickListener, Uri uri, CallToAction callToAction, C32156Ezz c32156Ezz) {
        this.A04 = c32156Ezz;
        this.A00 = context;
        this.A02 = uri;
        this.A01 = onClickListener;
        this.A03 = callToAction;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C32156Ezz c32156Ezz = this.A04;
        C93784aG c93784aG = c32156Ezz.A08;
        Context context = this.A00;
        C23061AwO c23061AwOA04 = c93784aG.A04(context);
        AbstractC22354AkF.A12(context, c23061AwOA04, 2132035063);
        Uri uri = this.A02;
        c23061AwOA04.A0J(uri.toString());
        c23061AwOA04.A0G(this.A01, context.getString(2132035062));
        c23061AwOA04.A0E(DialogInterfaceOnClickListenerC34462GTr.A00, context.getString(2132035061));
        c23061AwOA04.A06(new NQU(4, uri, c32156Ezz, this.A03));
        c23061AwOA04.A03();
    }
}
