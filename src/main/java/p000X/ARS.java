package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class ARS implements Runnable {
    public static final String __redex_internal_original_name = "EffectApplicationDelegate$maybeShowMultipeerEffectNuxDialog$1";
    public final /* synthetic */ C8HY A00;
    public final /* synthetic */ Function0 A01;

    public ARS(C8HY c8hy, Function0 function0) {
        this.A00 = c8hy;
        this.A01 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18N.A1I(C273418w.A0A(this.A00.A04), AbstractC103204s7.A0E, true);
        this.A01.invoke();
    }
}
