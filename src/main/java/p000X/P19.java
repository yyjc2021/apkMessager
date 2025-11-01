package p000X;

/* loaded from: classes10.dex */
public final class P19 extends C0JW {
    public long A00;
    public long A01;
    public long A02;
    public boolean A03;

    public P19() {
        long jNanoTime = System.nanoTime();
        this.A01 = -1L;
        this.A02 = -1L;
        this.A03 = false;
        this.A00 = jNanoTime;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P19) {
                P19 p19 = (P19) obj;
                if (this.A01 != p19.A01 || this.A02 != p19.A02 || this.A03 != p19.A03 || this.A00 != p19.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        return AnonymousClass002.A02(this.A00, AbstractC56782gY.A01(AnonymousClass002.A01(this.A02, ((int) (j ^ (j >>> 32))) * 31), this.A03));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FrameRenderedInfo(operationStartTimeNs=");
        sbA0k.append(this.A01);
        sbA0k.append(", operationStartTimeNsUsedForFirstFrame=");
        sbA0k.append(this.A02);
        sbA0k.append(", firstFrameRendered=");
        sbA0k.append(this.A03);
        sbA0k.append(", lastFrameRenderedTimeNsDuringSession=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
