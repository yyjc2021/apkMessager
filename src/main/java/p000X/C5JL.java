package p000X;

import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5JL */
/* loaded from: classes4.dex */
public final class C5JL extends C0RQ implements Function0 {
    public static final C5JL A00 = new C5JL();

    public C5JL() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return QuickPerformanceLoggerProvider.getQPLInstance();
    }
}
