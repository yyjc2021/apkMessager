package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KgW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43503KgW extends C0RQ implements Function0 {
    public static final C43503KgW A00 = new C43503KgW();

    public C43503KgW() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        return qPLInstance == null ? new AnonymousClass053() : qPLInstance;
    }
}
