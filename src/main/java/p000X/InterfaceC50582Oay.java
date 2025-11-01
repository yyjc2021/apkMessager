package p000X;

import android.webkit.WebResourceRequest;

/* renamed from: X.Oay */
/* loaded from: classes9.dex */
public interface InterfaceC50582Oay extends OW1 {
    void doUpdateVisitedHistory(LVK lvk, String str, boolean z);

    void onPageFinished(LVK lvk, String str);

    void onPageStart(String str);

    void onUrlMayChange(String str);

    void shouldInterceptRequestInternal(LVK lvk, WebResourceRequest webResourceRequest);

    boolean shouldInterceptShouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2);

    void shouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2);
}
