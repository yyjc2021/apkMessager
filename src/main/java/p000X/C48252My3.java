package p000X;

import android.net.Uri;
import com.facebook.messaging.browser.MessengerBrowserLiteCallbackService;
import java.util.Set;

/* renamed from: X.My3, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48252My3 {
    public final /* synthetic */ MessengerBrowserLiteCallbackService A00;

    public C48252My3(MessengerBrowserLiteCallbackService messengerBrowserLiteCallbackService) {
        this.A00 = messengerBrowserLiteCallbackService;
    }

    public final String A00(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        Uri uriA01 = C0C4.A01(this.A00.A0I, str);
        if (uriA01 == null) {
            return "failed-to-parse";
        }
        Set set = NQ1.A05;
        String host = uriA01.getHost();
        String string = (host == null || host.length() == 0) ? uriA01.toString() : AnonymousClass089.A00(C0Ha.A00(uriA01, NQ1.A00));
        C24750yX.A0C(string);
        return string;
    }
}
