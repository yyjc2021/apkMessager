package p000X;

import android.graphics.RadialGradient;
import android.view.Choreographer;
import java.lang.ref.WeakReference;
import java.util.Random;

/* renamed from: X.Jyq */
/* loaded from: classes8.dex */
public final class ChoreographerFrameCallbackC42171Jyq implements Choreographer.FrameCallback {
    public WeakReference A00;

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        AbstractC37241HlX abstractC37241HlX = (AbstractC37241HlX) this.A00.get();
        if (abstractC37241HlX != null) {
            RadialGradient radialGradient = AbstractC37241HlX.A0R;
            long j2 = j - abstractC37241HlX.A07;
            abstractC37241HlX.A07 = j;
            int i = abstractC37241HlX.A05;
            int[] iArr = AbstractC37238Hl8.A0d;
            abstractC37241HlX.A05 = (int) AbstractC40481JGa.A00(abstractC37241HlX.A06, i, 2.0f, j2);
            abstractC37241HlX.A01 = AbstractC40481JGa.A00(abstractC37241HlX.A04, abstractC37241HlX.A01, 0.025f, j2);
            float f = abstractC37241HlX.A02;
            Random random = abstractC37241HlX.A0J;
            abstractC37241HlX.A02 = Math.min(Math.max((f + (random.nextFloat() * 0.05f)) - 0.025f, 0.7f), 1.8f);
            abstractC37241HlX.A00 = AbstractC36437HSs.A01((abstractC37241HlX.A00 + (random.nextFloat() * 0.05f)) - 0.025f, 0.7f, 1.8f);
            abstractC37241HlX.A03 = AbstractC36437HSs.A01((abstractC37241HlX.A03 + (random.nextFloat() * 0.05f)) - 0.025f, 0.7f, 1.8f);
            if (abstractC37241HlX.A05 != i || abstractC37241HlX.A01 != abstractC37241HlX.A04) {
                abstractC37241HlX.invalidate();
            }
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
