package p000X;

import android.hardware.Camera;
import java.util.concurrent.Callable;

/* renamed from: X.AVt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class CallableC21673AVt implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C175088Ff A01;

    public CallableC21673AVt(C175088Ff c175088Ff, int i) {
        this.A01 = c175088Ff;
        this.A00 = i;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        Camera.Size previewSize;
        C175088Ff c175088Ff = this.A01;
        c175088Ff.A00 = this.A00;
        if (c175088Ff.A0J == null) {
            return null;
        }
        c175088Ff.A0J.setDisplayOrientation(C175088Ff.A00(c175088Ff.A05, c175088Ff.A00));
        C54057QnH c54057QnH = c175088Ff.A07;
        synchronized (c54057QnH) {
            previewSize = c54057QnH.A00.getPreviewSize();
        }
        return new C53992Qki(previewSize);
    }
}
