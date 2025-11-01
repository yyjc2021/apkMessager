package p000X;

import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebResourceRequest;

/* renamed from: X.Nh0, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49122Nh0 implements InterfaceC50583Oaz, InterfaceC50582Oay {
    @Override // p000X.OW1
    public void destroy() {
    }

    @Override // p000X.InterfaceC50582Oay
    public void doUpdateVisitedHistory(LVK lvk, String str, boolean z) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onFirstContentfulPaint(LVK lvk, long j) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onLargestContentfulPaint(LVK lvk, long j) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onLoadExternalUrl(LVK lvk, String str) {
    }

    @Override // p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onPageInteractive(LVK lvk, long j) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onTouchEvent(View view, MotionEvent motionEvent) {
    }

    @Override // p000X.InterfaceC50582Oay
    public void onUrlMayChange(String str) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public boolean shouldInterceptLoadUrl(LVK lvk, String str) {
        return false;
    }

    @Override // p000X.InterfaceC50582Oay
    public void shouldInterceptRequestInternal(LVK lvk, WebResourceRequest webResourceRequest) {
    }

    @Override // p000X.InterfaceC50582Oay
    public boolean shouldInterceptShouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        return false;
    }

    @Override // p000X.InterfaceC50582Oay
    public void shouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void webViewPopped(LVK lvk) {
    }
}
