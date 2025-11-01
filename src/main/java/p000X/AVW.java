package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.xma.template.plugins.core.cta.url.UrlCtaHandler;

/* loaded from: classes5.dex */
public final class AVW implements Runnable {
    public static final String __redex_internal_original_name = "UrlCtaHandler$invoke$1";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C0X0 A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ InterfaceC187018r0 A05;
    public final /* synthetic */ UrlCtaHandler A06;

    public AVW(Bundle bundle, View view, C0X0 c0x0, FbUserSession fbUserSession, Message message, InterfaceC187018r0 interfaceC187018r0, UrlCtaHandler urlCtaHandler) {
        this.A03 = fbUserSession;
        this.A04 = message;
        this.A02 = c0x0;
        this.A05 = interfaceC187018r0;
        this.A00 = bundle;
        this.A01 = view;
        this.A06 = urlCtaHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSession = this.A03;
        C137946dB c137946dB = (C137946dB) AbstractC29061Hl.A06(fbUserSession, 49369);
        Message message = this.A04;
        ThreadKey threadKey = message.A0V;
        c137946dB.A02(this.A02, new ABC(this.A00, this.A01, fbUserSession, message, this.A05, this.A06), threadKey, null, "url_interstitial");
    }
}
