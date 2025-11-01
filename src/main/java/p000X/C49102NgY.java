package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.NgY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49102NgY implements OY0 {
    public final int A00;
    public final QuickPerformanceLogger A01 = new AnonymousClass053();

    public C49102NgY(int i) {
        this.A00 = i;
    }

    @Override // p000X.OY0
    public int Atq() {
        return this.A00;
    }

    @Override // p000X.OY0
    public QuickPerformanceLogger B8G() {
        return this.A01;
    }

    @Override // p000X.OY0
    public /* synthetic */ void Bg4(String str, boolean z) {
        this.A01.markerAnnotate(19801647, this.A00, str, z);
    }

    @Override // p000X.OY0
    public int getMarkerId() {
        return 19801647;
    }
}
