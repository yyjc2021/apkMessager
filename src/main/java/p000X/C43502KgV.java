package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KgV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43502KgV extends C0RQ implements Function0 {
    public static final C43502KgV A00 = new C43502KgV();

    public C43502KgV() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        return qPLInstance == null ? new AnonymousClass053() : qPLInstance;
    }
}
