package p000X;

import android.webkit.ConsoleMessage;
import com.facebook.webview.BasicWebViewDoNotUse;

/* loaded from: classes9.dex */
public final class M14 extends C21480rj {
    public final /* synthetic */ BasicWebViewDoNotUse A00;

    public M14(BasicWebViewDoNotUse basicWebViewDoNotUse) {
        this.A00 = basicWebViewDoNotUse;
    }

    @Override // p000X.C21480rj
    public boolean A00(ConsoleMessage consoleMessage) {
        consoleMessage.message();
        consoleMessage.sourceId();
        consoleMessage.lineNumber();
        return true;
    }
}
