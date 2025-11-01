package p000X;

/* loaded from: classes10.dex */
public final class RU8 implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaCompositionPlayer$setPlaybackState$1";
    public final /* synthetic */ InterfaceC55734RnZ A00;
    public final /* synthetic */ EnumC52188Pet A01;
    public final /* synthetic */ EnumC52188Pet A02;

    public RU8(InterfaceC55734RnZ interfaceC55734RnZ, EnumC52188Pet enumC52188Pet, EnumC52188Pet enumC52188Pet2) {
        this.A00 = interfaceC55734RnZ;
        this.A01 = enumC52188Pet;
        this.A02 = enumC52188Pet2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.CKq(this.A01, this.A02);
    }
}
