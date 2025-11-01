package p000X;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2IQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2IQ extends C0RQ implements Function0 {
    public static final C2IQ A00 = new C2IQ();

    public C2IQ() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
