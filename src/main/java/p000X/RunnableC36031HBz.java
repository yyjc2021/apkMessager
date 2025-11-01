package p000X;

/* renamed from: X.HBz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36031HBz implements Runnable {
    public static final String __redex_internal_original_name = "IgnoreMessagesHandler$ignoreMessageThreadMsys$1$1";
    public final /* synthetic */ GCW A00;
    public final /* synthetic */ Boolean A01;

    public RunnableC36031HBz(GCW gcw, Boolean bool) {
        this.A01 = bool;
        this.A00 = gcw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue = this.A01.booleanValue();
        GCW gcw = this.A00;
        if (zBooleanValue) {
            gcw.A00();
        } else {
            gcw.A01(new Exception("Unable to ignore message"));
        }
    }
}
