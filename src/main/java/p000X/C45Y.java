package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function3;

/* renamed from: X.45Y, reason: invalid class name */
/* loaded from: classes3.dex */
public final /* synthetic */ class C45Y extends C0L1 implements Function3 {
    public static final C45Y A00 = new C45Y();

    public C45Y() {
        super(3, C90744Li.class, "<init>", "<init>(Lcom/facebook/quicklog/QuickPerformanceLogger;ILcom/facebook/xapp/messaging/threadpre/tltv/utils/ThreadPREErrorReporter;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) obj;
        int iIntValue = ((Number) obj2).intValue();
        InterfaceC22294AjH interfaceC22294AjH = (InterfaceC22294AjH) obj3;
        C24750yX.A0G(quickPerformanceLogger, 0);
        C24750yX.A0G(interfaceC22294AjH, 2);
        return new C90744Li(quickPerformanceLogger, iIntValue, interfaceC22294AjH);
    }
}
