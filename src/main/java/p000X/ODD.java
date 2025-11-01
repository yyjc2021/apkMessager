package p000X;

import com.facebook.browser.lite.views.BrowserLiteWrapperView;

/* loaded from: classes9.dex */
public final class ODD implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteWrapperView$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ BrowserLiteWrapperView A01;
    public final /* synthetic */ String A02;

    public ODD(BrowserLiteWrapperView browserLiteWrapperView, String str, int i) {
        this.A01 = browserLiteWrapperView;
        this.A00 = i;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A07.AGK(this.A00, this.A02);
    }
}
