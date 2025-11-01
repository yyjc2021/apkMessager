package p000X;

import android.os.HandlerThread;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KoO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43971KoO extends C0RQ implements Function1 {
    public static final C43971KoO A00 = new C43971KoO();

    public C43971KoO() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        HandlerThread handlerThread = new HandlerThread(AbstractC22356AkH.A0v(obj));
        AbstractC11190Tg.A00(handlerThread);
        return handlerThread;
    }
}
