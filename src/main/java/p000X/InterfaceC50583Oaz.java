package p000X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Oaz */
/* loaded from: classes9.dex */
public interface InterfaceC50583Oaz extends OW1 {
    void newWebViewCreated(LVK lvk);

    void onDomLoaded(LVK lvk);

    void onFirstContentfulPaint(LVK lvk, long j);

    void onLargestContentfulPaint(LVK lvk, long j);

    void onLoadExternalUrl(LVK lvk, String str);

    void onPageInteractive(LVK lvk, long j);

    void onTouchEvent(View view, MotionEvent motionEvent);

    boolean shouldInterceptLoadUrl(LVK lvk, String str);

    void webViewPopped(LVK lvk);
}
