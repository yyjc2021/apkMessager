package p000X;

import android.webkit.JavascriptInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.securewebview.SecureWebView;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.JnY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41787JnY {
    public final SecureWebView A00;
    public final InterfaceC30143EAd A01;
    public final FbUserSession A02;

    public C41787JnY(FbUserSession fbUserSession, SecureWebView secureWebView, InterfaceC30143EAd interfaceC30143EAd) {
        C18P.A1J(fbUserSession, interfaceC30143EAd);
        this.A02 = fbUserSession;
        this.A00 = secureWebView;
        this.A01 = interfaceC30143EAd;
    }

    private final void A00(String str, Function0 function0) {
        ((ScheduledExecutorService) C272118f.A01(16426)).schedule(new KX7(this, str, function0), 0L, TimeUnit.MILLISECONDS);
    }

    @JavascriptInterface
    public final void onPlayerAPILoadErrorSentFromJs(String str) {
        C24750yX.A0G(str, 0);
        A00(str, new C187658sI(this, 33));
    }

    @JavascriptInterface
    public final void onPlayerAPILoadSuccessSentFromJS(String str) {
        C24750yX.A0G(str, 0);
        A00(str, new C187658sI(this, 34));
    }

    @JavascriptInterface
    public final void onPlayerStateChangeSentFromJs(String str, String str2) {
        C24750yX.A0I(str, str2);
        A00(str, new C22410AlA(str2, this, 48));
    }

    @JavascriptInterface
    public final void onPlayerTimestampSentFromJs(String str, String str2) {
        C24750yX.A0I(str, str2);
        A00(str, new C22410AlA(str2, this, 49));
    }
}
