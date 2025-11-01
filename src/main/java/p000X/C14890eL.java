package p000X;

/* renamed from: X.0eL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14890eL implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C0Ij c0Ij = (C0Ij) abstractC14600ds;
        long j = c0Ij.cameraOpenTimeMs;
        if (j != 0) {
            interfaceC14920eO.A53("camera_open_time_ms", j);
        }
        long j2 = c0Ij.cameraPreviewTimeMs;
        if (j2 != 0) {
            interfaceC14920eO.A53("camera_preview_time_ms", j2);
        }
    }
}
