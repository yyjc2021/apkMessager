package p000X;

/* loaded from: classes5.dex */
public final class ATV implements Runnable {
    public static final String __redex_internal_original_name = "EffectInstructionSharedStateImpl$addListener$1$1";
    public final /* synthetic */ InterfaceC22164Ags A00;
    public final /* synthetic */ C91Z A01;
    public final /* synthetic */ String A02;

    public ATV(InterfaceC22164Ags interfaceC22164Ags, C91Z c91z, String str) {
        this.A01 = c91z;
        this.A02 = str;
        this.A00 = interfaceC22164Ags;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C91Z.A00(this.A00, this.A01, this.A02);
    }
}
