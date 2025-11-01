package p000X;

/* renamed from: X.2iJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57762iJ extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "Utils$Companion$executeCommand$1";
    public final /* synthetic */ Runnable A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C57762iJ(Runnable runnable) {
        super("MqttXplatNativeClient");
        this.A00 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.A00;
        if (runnable != null) {
            runnable.run();
        }
    }
}
