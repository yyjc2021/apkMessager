package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2xF */
/* loaded from: classes2.dex */
public final class C65152xF extends C0RQ implements Function0 {
    public static final C65152xF A00 = new C65152xF();

    public C65152xF() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        HandlerThread handlerThreadA02 = ((C1BC) C272118f.A01(16458)).A02("LmsRtssControllerThread", EnumC275419y.A05.androidThreadPriority);
        C24750yX.A0C(handlerThreadA02);
        handlerThreadA02.start();
        Looper looper = handlerThreadA02.getLooper();
        if (looper == null) {
            throw AnonymousClass001.A0O();
        }
        Handler handler = new Handler(looper);
        C78333kU.A00.A03("LmsRtssController", "Using background executor");
        return handler;
    }
}
