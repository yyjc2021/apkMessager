package p000X;

import com.facebook.messaging.montage.composer.analytics.perf.MontageQuickPerformanceLogger;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.montage.composer.analytics.perf.MontageQuickPerformanceLogger", m489f = "MontageQuickPerformanceLogger.kt", i = {0, 0, 0}, m490l = {36}, m491m = "scheduleCancellation", n = {"this", "markerId", "instanceKey"}, s = {"L$0", "I$0", "I$1"})
/* loaded from: classes7.dex */
public final class HIU extends C0M7 {
    public int I$0;
    public int I$1;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MontageQuickPerformanceLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HIU(MontageQuickPerformanceLogger montageQuickPerformanceLogger, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = montageQuickPerformanceLogger;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MontageQuickPerformanceLogger.A01(null, this.this$0, this, 0, 0);
    }
}
