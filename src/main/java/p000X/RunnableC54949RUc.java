package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Method;

/* renamed from: X.RUc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54949RUc implements Runnable {
    public static final String __redex_internal_original_name = "MediaSessionANRFixer$2$1";
    public final /* synthetic */ C50886OgN A00;
    public final /* synthetic */ C03F A01;
    public final /* synthetic */ Method A02;
    public final /* synthetic */ Object[] A03;

    @NeverInline
    public RunnableC54949RUc(C50886OgN c50886OgN, C03F c03f, Method method, Object[] objArr) {
        this.A00 = c50886OgN;
        this.A01 = c03f;
        this.A02 = method;
        this.A03 = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A01.A01(this.A02, this.A03);
        } catch (Throwable th) {
            ((AbstractC23570vN) this.A00.A00).A08(th);
            throw AnonymousClass001.A0U(th);
        }
    }
}
