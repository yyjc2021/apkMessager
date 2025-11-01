package p000X;

import android.os.Process;

/* renamed from: X.0c5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13580c5 implements InterfaceC13520by {
    public static C13580c5 A03;
    public final C13060bE A02 = new C13060bE(Process.myPid());
    public final C13060bE A01 = new C13060bE();
    public final C13090bH A00 = new C13090bH(Process.myPid());

    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
        abstractC13570c4.A0C = this.A02.A03();
        abstractC13570c4.A0B = this.A01.A03();
        abstractC13570c4.A0D = this.A00.A03();
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
        this.A02.A04();
        this.A01.A04();
        this.A00.A04();
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "procstat";
    }
}
