package p000X;

import com.facebook.messaging.threadview.initparams.metadataprovider.rtc.model.RtcMetadata;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import kotlin.jvm.functions.Function0;

/* renamed from: X.888, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass888 extends C0RQ implements Function0 {
    public static final AnonymousClass888 A00 = new AnonymousClass888();

    public AnonymousClass888() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new InterfaceC22114Afw() { // from class: X.88P
            public final AnonymousClass289 A00 = RtcMetadata.A06;

            @Override // p000X.InterfaceC22114Afw
            public AnonymousClass289 Auy() {
                return this.A00;
            }

            @Override // p000X.InterfaceC22114Afw
            public /* bridge */ /* synthetic */ ThreadInitParamsMetadata B08(ThreadViewParams threadViewParams) {
                C24750yX.A0G(threadViewParams, 0);
                ThreadViewMessagesInitParams threadViewMessagesInitParams = threadViewParams.A0C;
                return new RtcMetadata(threadViewParams.A0H, threadViewMessagesInitParams != null ? threadViewMessagesInitParams.A0M : false, threadViewParams.A0e, threadViewParams.A0i, threadViewParams.A0g, threadViewParams.A0V);
            }
        };
    }
}
