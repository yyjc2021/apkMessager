package p000X;

import androidx.work.impl.WorkerWrapper;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5Ka, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Ka extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $isTracingEnabled;
    public final /* synthetic */ String $traceTag;
    public final /* synthetic */ AbstractC44838L7w $worker;
    public final /* synthetic */ WorkerWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5Ka(AbstractC44838L7w abstractC44838L7w, WorkerWrapper workerWrapper, String str, boolean z) {
        super(1);
        this.$worker = abstractC44838L7w;
        this.$isTracingEnabled = z;
        this.$traceTag = str;
        this.this$0 = workerWrapper;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        String str;
        Throwable th = (Throwable) obj;
        if (th instanceof AnonymousClass460) {
            this.$worker.stop(((AnonymousClass460) th).reason);
        }
        if (this.$isTracingEnabled && (str = this.$traceTag) != null) {
            AbstractC12320Yq.A03(str, this.this$0.A04.hashCode());
        }
        return C0Es.A00;
    }
}
