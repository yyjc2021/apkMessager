package p000X;

/* loaded from: classes5.dex */
public final class AVK implements Runnable {
    public static final String __redex_internal_original_name = "AvatarInRtcPresetHelper$turnOnAvatarFetchingPresetsIfNeeded$2$1";
    public final /* synthetic */ C207029ru A00;
    public final /* synthetic */ A5W A01;
    public final /* synthetic */ Boolean A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public AVK(C207029ru c207029ru, A5W a5w, Boolean bool, boolean z, boolean z2, boolean z3) {
        this.A01 = a5w;
        this.A00 = c207029ru;
        this.A02 = bool;
        this.A04 = z;
        this.A05 = z2;
        this.A03 = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A5W.A02(this.A00, this.A01, this.A02, this.A04, this.A05, this.A03);
    }
}
