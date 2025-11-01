package p000X;

/* renamed from: X.0Ij, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Ij extends AbstractC14600ds {
    public long cameraOpenTimeMs;
    public long cameraPreviewTimeMs;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0Ij c0Ij = (C0Ij) obj;
                if (this.cameraPreviewTimeMs != c0Ij.cameraPreviewTimeMs || this.cameraOpenTimeMs != c0Ij.cameraOpenTimeMs) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        long j;
        C0Ij c0Ij = (C0Ij) abstractC14600ds;
        C0Ij c0Ij2 = (C0Ij) abstractC14600ds2;
        if (c0Ij2 == null) {
            c0Ij2 = new C0Ij();
        }
        if (c0Ij == null) {
            c0Ij2.cameraPreviewTimeMs = this.cameraPreviewTimeMs;
            j = this.cameraOpenTimeMs;
        } else {
            c0Ij2.cameraPreviewTimeMs = this.cameraPreviewTimeMs - c0Ij.cameraPreviewTimeMs;
            j = this.cameraOpenTimeMs - c0Ij.cameraOpenTimeMs;
        }
        c0Ij2.cameraOpenTimeMs = j;
        return c0Ij2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        long j;
        C0Ij c0Ij = (C0Ij) abstractC14600ds;
        C0Ij c0Ij2 = (C0Ij) abstractC14600ds2;
        if (c0Ij2 == null) {
            c0Ij2 = new C0Ij();
        }
        if (c0Ij == null) {
            c0Ij2.cameraPreviewTimeMs = this.cameraPreviewTimeMs;
            j = this.cameraOpenTimeMs;
        } else {
            c0Ij2.cameraPreviewTimeMs = this.cameraPreviewTimeMs + c0Ij.cameraPreviewTimeMs;
            j = this.cameraOpenTimeMs + c0Ij.cameraOpenTimeMs;
        }
        c0Ij2.cameraOpenTimeMs = j;
        return c0Ij2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ void A0A(AbstractC14600ds abstractC14600ds) {
        C0Ij c0Ij = (C0Ij) abstractC14600ds;
        this.cameraPreviewTimeMs = c0Ij.cameraPreviewTimeMs;
        this.cameraOpenTimeMs = c0Ij.cameraOpenTimeMs;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.cameraOpenTimeMs, AnonymousClass002.A00(this.cameraPreviewTimeMs));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CameraMetrics{cameraPreviewTimeMs=");
        sbA0k.append(this.cameraPreviewTimeMs);
        sbA0k.append(", cameraOpenTimeMs=");
        return AnonymousClass002.A09(sbA0k, this.cameraOpenTimeMs);
    }
}
