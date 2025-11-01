package p000X;

import android.animation.TimeAnimator;
import android.os.SystemClock;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Jub, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42050Jub implements TimeAnimator.TimeListener {
    public final /* synthetic */ IPP A00;
    public final /* synthetic */ C45441zC A01;

    @NeverInline
    public C42050Jub(IPP ipp, C45441zC c45441zC) {
        this.A01 = c45441zC;
        this.A00 = ipp;
    }

    @Override // android.animation.TimeAnimator.TimeListener
    public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
        C45441zC c45441zC = this.A01;
        J7O j7o = this.A00.A02;
        c45441zC.A00(Long.valueOf(j7o.A00() ? SystemClock.uptimeMillis() - j7o.A00.B10() : j7o.A00.Akm()));
    }
}
