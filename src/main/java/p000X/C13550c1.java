package p000X;

/* renamed from: X.0c1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13550c1 implements InterfaceC13520by {
    @Override // p000X.InterfaceC13520by
    public void DHL() {
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "heap";
    }

    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
        abstractC13570c4.A08 = Runtime.getRuntime().totalMemory();
        abstractC13570c4.A03 = Runtime.getRuntime().freeMemory();
        abstractC13570c4.A07 = Runtime.getRuntime().maxMemory();
    }
}
