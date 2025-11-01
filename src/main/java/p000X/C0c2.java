package p000X;

import android.os.Debug;

/* renamed from: X.0c2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0c2 implements InterfaceC13520by {
    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        abstractC13570c4.A09 = memoryInfo;
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "memory";
    }
}
