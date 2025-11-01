package p000X;

import android.os.HandlerThread;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2IR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2IR extends C0RQ implements Function0 {
    public static final C2IR A00 = new C2IR();

    public C2IR() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        HandlerThread handlerThread = new HandlerThread("ThreadUtilsBackgroundHandler", 5);
        AbstractC11190Tg.A00(handlerThread);
        return AnonymousClass001.A0A(handlerThread);
    }
}
