package p000X;

import android.os.Looper;
import com.facebook.common.appchoreographer.USLTaskInstrumentation;
import java.util.concurrent.Callable;

/* renamed from: X.Oyi */
/* loaded from: classes10.dex */
public final class C51714Oyi extends C4JH {
    public final /* synthetic */ long A00;
    public final /* synthetic */ USLTaskInstrumentation A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ Object A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51714Oyi(USLTaskInstrumentation uSLTaskInstrumentation, Integer num, Object obj, Runnable runnable, String str, String str2, Callable callable, long j, boolean z, boolean z2) {
        super(runnable, callable);
        this.A01 = uSLTaskInstrumentation;
        this.A05 = str;
        this.A02 = num;
        this.A04 = str2;
        this.A03 = obj;
        this.A06 = z;
        this.A07 = z2;
        this.A00 = j;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        final USLTaskInstrumentation uSLTaskInstrumentation = this.A01;
        C0M4 c0m4 = uSLTaskInstrumentation.A03;
        final long jA0E = C18P.A0E(c0m4);
        final boolean zA1W = C18O.A1W(Looper.myLooper(), Looper.getMainLooper());
        final boolean zA0I = AbstractC93734aB.A0O(uSLTaskInstrumentation.A01).A0I();
        String str = this.A05;
        final Integer num = this.A02;
        final String str2 = this.A04;
        Object objA00 = A00(num, str, str2);
        final long jA0E2 = C18P.A0E(c0m4);
        final Object obj = this.A03;
        final boolean z = this.A06;
        final boolean z2 = this.A07;
        final long j = this.A00;
        synchronized (uSLTaskInstrumentation.A04) {
            if (uSLTaskInstrumentation.A00) {
                uSLTaskInstrumentation.A05.add(new Runnable() { // from class: X.RWD
                    public static final String __redex_internal_original_name = "USLTaskInstrumentation$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        USLTaskInstrumentation uSLTaskInstrumentation2 = uSLTaskInstrumentation;
                        Object obj2 = obj;
                        USLTaskInstrumentation.A00(uSLTaskInstrumentation2, num, obj2, str2, j, jA0E, jA0E2, z, z2, zA1W, zA0I);
                    }
                });
                return objA00;
            }
            USLTaskInstrumentation.A00(uSLTaskInstrumentation, num, obj, str2, j, jA0E, jA0E2, z, z2, zA1W, zA0I);
            return objA00;
        }
    }
}
