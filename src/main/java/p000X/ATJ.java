package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class ATJ implements Runnable {
    public static final String __redex_internal_original_name = "SoundUtil$playSound$2";
    public final /* synthetic */ InterfaceC22144AgU A00;
    public final /* synthetic */ AnonymousClass806 A01;

    @NeverInline
    public ATJ(InterfaceC22144AgU interfaceC22144AgU, AnonymousClass806 anonymousClass806) {
        this.A01 = anonymousClass806;
        this.A00 = interfaceC22144AgU;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass806 anonymousClass806 = this.A01;
        InterfaceC22144AgU interfaceC22144AgU = this.A00;
        anonymousClass806.A08(interfaceC22144AgU.BEn(), interfaceC22144AgU.BOO(), 0);
    }
}
