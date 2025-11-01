package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.OCb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50089OCb implements Runnable {
    public static final String __redex_internal_original_name = "zzz";
    public final /* synthetic */ AnonymousClass416 A00;
    public final /* synthetic */ Callable A01;

    public RunnableC50089OCb(AnonymousClass416 anonymousClass416, Callable callable) {
        this.A00 = anonymousClass416;
        this.A01 = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A00.A0D(this.A01.call());
        } catch (Exception e) {
            this.A00.A0C(e);
        } catch (Throwable th) {
            this.A00.A0C(AnonymousClass001.A0U(th));
        }
    }
}
