package p000X;

/* renamed from: X.0cJ */
/* loaded from: classes.dex */
public final class C13720cJ implements InterfaceC13520by {
    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
        if (abstractC13570c4 instanceof C13620c9) {
            C13620c9 c13620c9 = (C13620c9) abstractC13570c4;
            C03A.A00();
            long[] jArr = C03A.A01;
            c13620c9.A02 = jArr[23];
            c13620c9.A01 = jArr[24];
            c13620c9.A00 = jArr[14];
            long[] jArr2 = new long[8];
            AbstractC17930lJ.A02("/proc/self/status", jArr2, C03Q.A00);
            c13620c9.A03 = jArr2[7];
        }
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "swap";
    }
}
