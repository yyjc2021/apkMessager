package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.xma.template.plugins.core.cta.url.UrlCtaHandler;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* loaded from: classes5.dex */
public final class ABC implements L0J {
    public static final String __redex_internal_original_name = "UrlCtaHandler$invoke$1$1";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ InterfaceC187018r0 A04;
    public final /* synthetic */ UrlCtaHandler A05;

    public ABC(Bundle bundle, View view, FbUserSession fbUserSession, Message message, InterfaceC187018r0 interfaceC187018r0, UrlCtaHandler urlCtaHandler) {
        this.A04 = interfaceC187018r0;
        this.A00 = bundle;
        this.A01 = view;
        this.A05 = urlCtaHandler;
        this.A02 = fbUserSession;
        this.A03 = message;
    }

    @Override // p000X.L0J
    public void Bt5() {
        ((C34421GQn) C273418w.A0D(this.A05.A03)).A03(C0RG.A09, this.A03.A1f, null, true);
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        this.A04.Ch1(this.A01, new C209359xQ(this.A00, null, AbstractC93724aA.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)));
    }
}
