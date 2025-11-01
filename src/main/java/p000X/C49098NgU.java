package p000X;

import com.facebook.browser.lite.chrome.container.defaultchrome.DefaultBrowserLiteChrome;
import java.util.HashMap;

/* renamed from: X.NgU, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49098NgU implements OTE {
    public final /* synthetic */ DefaultBrowserLiteChrome A00;

    public C49098NgU(DefaultBrowserLiteChrome defaultBrowserLiteChrome) {
        this.A00 = defaultBrowserLiteChrome;
    }

    @Override // p000X.OTE
    public void Buf(NLh nLh) throws Throwable {
        C45005LJk c45005LJk;
        String str;
        DefaultBrowserLiteChrome defaultBrowserLiteChrome = this.A00;
        C48328MzN c48328MzN = defaultBrowserLiteChrome.A0G;
        InterfaceC50561OYr interfaceC50561OYr = defaultBrowserLiteChrome.A0E;
        c48328MzN.A00(interfaceC50561OYr == null ? null : ((LLK) interfaceC50561OYr).A0A);
        String str2 = nLh.A02;
        if ("SHARE_TIMELINE".equals(str2)) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("action", "SHARE_TIMELINE");
            mapA0w.put("url", defaultBrowserLiteChrome.A0H.A0H());
            if (defaultBrowserLiteChrome.A0J) {
                mapA0w.put("session_id", defaultBrowserLiteChrome.A01.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID"));
            }
            defaultBrowserLiteChrome.A0C.A07(defaultBrowserLiteChrome.A03, mapA0w);
        } else {
            nLh.A02(defaultBrowserLiteChrome.A00, defaultBrowserLiteChrome.A03, defaultBrowserLiteChrome.A0E, defaultBrowserLiteChrome.A0F);
        }
        if (!"ACTION_GO_BACK".equals(str2)) {
            str = "ACTION_GO_FORWARD".equals(str2) ? "menu_forward_btn_press" : "menu_back_btn_press";
            c45005LJk = defaultBrowserLiteChrome.A0D;
            if (c45005LJk == null && c45005LJk.isShowing()) {
                defaultBrowserLiteChrome.A0D.dismiss();
                defaultBrowserLiteChrome.A0D = null;
                return;
            }
        }
        HashMap map = defaultBrowserLiteChrome.A0K;
        map.put(str, Integer.valueOf(map.containsKey(str) ? AnonymousClass001.A01(map.get(str)) + 1 : 1));
        c45005LJk = defaultBrowserLiteChrome.A0D;
        if (c45005LJk == null) {
        }
    }
}
