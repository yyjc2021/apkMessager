package p000X;

/* loaded from: classes10.dex */
public final class RU7 implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaCompositionPlayer$setPlaybackPositionListener$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ RBW A01;
    public final /* synthetic */ InterfaceC55733RnY A02;

    public RU7(RBW rbw, InterfaceC55733RnY interfaceC55733RnY, long j) {
        this.A01 = rbw;
        this.A02 = interfaceC55733RnY;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RBW rbw = this.A01;
        rbw.A0J = this.A02;
        rbw.A0E = new P69(new C54542RAd(), rbw, this.A00);
    }
}
