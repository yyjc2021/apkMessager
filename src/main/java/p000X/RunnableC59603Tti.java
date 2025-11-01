package p000X;

/* renamed from: X.Tti, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59603Tti implements Runnable {
    public static final String __redex_internal_original_name = "FailedUploadRetryTask$start$1";
    public final /* synthetic */ U8K A00;

    public RunnableC59603Tti(U8K u8k) {
        this.A00 = u8k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U8K u8k = this.A00;
        if (u8k == null) {
            throw AnonymousClass001.A0O();
        }
        u8k.Cu1("Scheduled retry");
    }
}
