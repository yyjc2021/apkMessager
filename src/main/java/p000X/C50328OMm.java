package p000X;

import android.os.HandlerThread;
import kotlin.jvm.functions.Function0;

/* renamed from: X.OMm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50328OMm extends C0RQ implements Function0 {
    public static final C50328OMm A00 = new C50328OMm();

    public C50328OMm() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        HandlerThread handlerThread = new HandlerThread("BloksScriptDispatchLowPriThread", 10);
        AbstractC11190Tg.A00(handlerThread);
        return AnonymousClass001.A0A(handlerThread);
    }
}
