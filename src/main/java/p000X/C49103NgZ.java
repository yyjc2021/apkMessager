package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.NgZ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49103NgZ implements OY0 {
    public final int A00;
    public final int A01;
    public final QuickPerformanceLogger A02 = AbstractC22359AkK.A0m();

    public C49103NgZ(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.OY0
    public int Atq() {
        return this.A00;
    }

    @Override // p000X.OY0
    public QuickPerformanceLogger B8G() {
        return this.A02;
    }

    @Override // p000X.OY0
    public /* synthetic */ void Bg4(String str, boolean z) {
        this.A02.markerAnnotate(this.A01, this.A00, str, z);
    }

    @Override // p000X.OY0
    public int getMarkerId() {
        return this.A01;
    }
}
