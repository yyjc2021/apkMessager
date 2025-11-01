package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Tvy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59712Tvy implements Runnable {
    public static final String __redex_internal_original_name = "TamDeleteMessageController$globalDeleteMessage$1$1";
    public final /* synthetic */ InterfaceC60126U9q A00;
    public final /* synthetic */ C59271TlF A01;
    public final /* synthetic */ Boolean A02;

    @NeverInline
    public RunnableC59712Tvy(InterfaceC60126U9q interfaceC60126U9q, C59271TlF c59271TlF, Boolean bool) {
        this.A02 = bool;
        this.A00 = interfaceC60126U9q;
        this.A01 = c59271TlF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue = this.A02.booleanValue();
        InterfaceC60126U9q interfaceC60126U9q = this.A00;
        if (zBooleanValue) {
            interfaceC60126U9q.Bzt();
        } else {
            interfaceC60126U9q.Bzs(new Exception("Unsend via mailbox was not successful"));
        }
    }
}
