package p000X;

import android.view.Choreographer;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Tj4 */
/* loaded from: classes11.dex */
public final class C59140Tj4 implements C49S {
    public final Choreographer.FrameCallback A00;
    public final int[] A01;
    public final C69713Ha A02;

    @NeverInline
    public C59140Tj4(C69713Ha c69713Ha) {
        this.A02 = c69713Ha;
        int[] iArr = new int[5];
        int i = 0;
        do {
            iArr[i] = 0;
            i++;
        } while (i < 5);
        this.A01 = iArr;
        this.A00 = new ChoreographerFrameCallbackC56304Rzw(this, 5);
    }
}
