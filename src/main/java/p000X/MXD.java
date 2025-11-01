package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.neue.nux.webview.NeueNuxWebViewActivity;

/* loaded from: classes9.dex */
public final class MXD {
    public Context A00;
    public C1Ae A01;
    public InterfaceC12750aj A02;

    public final void A00() {
        Context context = this.A00;
        String strA0t = C18N.A0t(context, 2132025082);
        Intent intentA0E = C18N.A0E(this.A00, NeueNuxWebViewActivity.class);
        intentA0E.putExtra("title_arg", strA0t);
        intentA0E.putExtra("uri_arg", this.A02.get().toString());
        AbstractC10200Or.A09(context, intentA0E);
    }
}
