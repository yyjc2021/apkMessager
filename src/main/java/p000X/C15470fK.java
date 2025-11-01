package p000X;

import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0fK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15470fK {
    public final List A00 = AnonymousClass001.A0v(Arrays.asList("BrowserLiteIntent.JS_BRIDGE", "BrowserLiteIntent.EXTRA_WEB_SHARE_COMPLETION_MESSAGE", "BrowserLiteIntent.EXTRA_EXECUTE_ADS_PREVIEW_JS", "BrowserLiteIntent.EXTRA_LOGCAT", "BrowserLiteIntent.EXTRA_REFERRER", "BrowserLiteIntent.EXTRA_OPEN_WITH_URL"));
    public final List A01 = AnonymousClass001.A0v(Arrays.asList(2, 1));

    public C15460fJ A00() {
        List list = this.A00;
        List list2 = this.A01;
        C15460fJ c15460fJ = new C15460fJ();
        c15460fJ.A00 = list;
        c15460fJ.A01 = list2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c15460fJ;
    }
}
