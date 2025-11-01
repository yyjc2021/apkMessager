package p000X;

import android.os.Message;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes10.dex */
public final class RTJ implements Runnable {
    public static final String __redex_internal_original_name = "ActivityThreadProtector$1$1";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C09970Np A01;
    public final /* synthetic */ C50886OgN A02;

    @NeverInline
    public RTJ(Message message, C09970Np c09970Np, C50886OgN c50886OgN) {
        this.A02 = c50886OgN;
        this.A01 = c09970Np;
        this.A00 = message;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A01.A00(this.A00);
        } catch (Throwable unused) {
        }
    }
}
