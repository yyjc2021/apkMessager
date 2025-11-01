package p000X;

import android.os.Looper;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kf2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43411Kf2 extends C0RQ implements Function0 {
    public static final C43411Kf2 A00 = new C43411Kf2();

    public C43411Kf2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        return AnonymousClass001.A09();
    }
}
