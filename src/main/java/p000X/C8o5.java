package p000X;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8o5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8o5 extends C0RQ implements Function0 {
    public static final C8o5 A00 = new C8o5();

    public C8o5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}
