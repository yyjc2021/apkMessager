package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import kotlin.jvm.functions.Function0;

/* renamed from: X.U1z, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59961U1z extends C0RQ implements Function0 {
    public static final C59961U1z A00 = new C59961U1z();

    public C59961U1z() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        return qPLInstance == null ? QuickPerformanceLoggerProvider.A01 : qPLInstance;
    }
}
