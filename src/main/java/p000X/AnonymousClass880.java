package p000X;

import com.facebook.messaging.aibot.handlers.initparams.OnWelcomeMessageReceivedSendMessageParamsMetadata;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import kotlin.jvm.functions.Function0;

/* renamed from: X.880, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass880 extends C0RQ implements Function0 {
    public static final AnonymousClass880 A00 = new AnonymousClass880();

    public AnonymousClass880() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new InterfaceC22114Afw() { // from class: X.88M
            public final AnonymousClass289 A00 = OnWelcomeMessageReceivedSendMessageParamsMetadata.A01;

            @Override // p000X.InterfaceC22114Afw
            public AnonymousClass289 Auy() {
                return this.A00;
            }

            @Override // p000X.InterfaceC22114Afw
            public /* bridge */ /* synthetic */ ThreadInitParamsMetadata B08(ThreadViewParams threadViewParams) {
                C24750yX.A0G(threadViewParams, 0);
                String str = threadViewParams.A0Q;
                if (str == null) {
                    return null;
                }
                return new OnWelcomeMessageReceivedSendMessageParamsMetadata(str);
            }
        };
    }
}
