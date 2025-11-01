package p000X;

import com.facebook.browser.liteclient.report.BrowserRapidReportingHostActivity;

/* renamed from: X.KQj */
/* loaded from: classes8.dex */
public final class RunnableC42905KQj implements Runnable {
    public static final String __redex_internal_original_name = "BrowserRapidReportingHostActivity$closeDialog$1";
    public final /* synthetic */ BrowserRapidReportingHostActivity A00;

    public RunnableC42905KQj(BrowserRapidReportingHostActivity browserRapidReportingHostActivity) {
        this.A00 = browserRapidReportingHostActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.finish();
    }
}
