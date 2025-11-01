package p000X;

import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import kotlin.jvm.functions.Function0;

/* renamed from: X.87y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1734487y extends C0RQ implements Function0 {
    public static final C1734487y A00 = new C1734487y();

    public C1734487y() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new InterfaceC22114Afw() { // from class: X.88L
            public final AnonymousClass289 A00 = OnThreadOpenSendMessageParamsMetadata.A0M;

            @Override // p000X.InterfaceC22114Afw
            public AnonymousClass289 Auy() {
                return this.A00;
            }

            @Override // p000X.InterfaceC22114Afw
            public /* bridge */ /* synthetic */ ThreadInitParamsMetadata B08(ThreadViewParams threadViewParams) {
                C24750yX.A0G(threadViewParams, 0);
                String str = threadViewParams.A0P;
                if (str == null) {
                    return null;
                }
                return new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            }
        };
    }
}
