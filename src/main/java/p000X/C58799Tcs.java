package p000X;

import com.facebook.cameracore.mediapipeline.services.touch.interfaces.TouchGesturesListener$HitTestCallback;

/* renamed from: X.Tcs */
/* loaded from: classes11.dex */
public final class C58799Tcs implements TouchGesturesListener$HitTestCallback {
    public final /* synthetic */ TVk A00;

    public C58799Tcs(TVk tVk) {
        this.A00 = tVk;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.touch.interfaces.TouchGesturesListener$HitTestCallback
    public void hitTestResult(long j, boolean z) {
        this.A00.A04.post(new RunnableC59681TvS(this, j, z));
    }
}
