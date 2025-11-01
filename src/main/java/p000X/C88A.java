package p000X;

import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.threadview.initparams.metadataprovider.metaaithreadsummary.model.MetaAiThreadSummaryMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import kotlin.jvm.functions.Function0;

/* renamed from: X.88A, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C88A extends C0RQ implements Function0 {
    public static final C88A A00 = new C88A();

    public C88A() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new InterfaceC22114Afw() { // from class: X.88Q
            public final AnonymousClass289 A00 = MetaAiThreadSummaryMetadata.A02;

            @Override // p000X.InterfaceC22114Afw
            public AnonymousClass289 Auy() {
                return this.A00;
            }

            @Override // p000X.InterfaceC22114Afw
            public /* bridge */ /* synthetic */ ThreadInitParamsMetadata B08(ThreadViewParams threadViewParams) {
                C24750yX.A0G(threadViewParams, 0);
                if (threadViewParams.A0d) {
                    return new MetaAiThreadSummaryMetadata(threadViewParams.A06, (int) threadViewParams.A07);
                }
                return null;
            }
        };
    }
}
