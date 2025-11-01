package p000X;

import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.initparams.metadataprovider.navigationtrigger.model.NavigationTriggerMetadata;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import kotlin.jvm.functions.Function0;

/* renamed from: X.87q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1733987q extends C0RQ implements Function0 {
    public static final C1733987q A00 = new C1733987q();

    public C1733987q() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new InterfaceC22114Afw() { // from class: X.88I
            public final AnonymousClass289 A00 = NavigationTriggerMetadata.A01;

            @Override // p000X.InterfaceC22114Afw
            public AnonymousClass289 Auy() {
                return this.A00;
            }

            @Override // p000X.InterfaceC22114Afw
            public /* bridge */ /* synthetic */ ThreadInitParamsMetadata B08(ThreadViewParams threadViewParams) {
                C24750yX.A0G(threadViewParams, 0);
                NavigationTrigger navigationTrigger = threadViewParams.A09;
                if (navigationTrigger == null) {
                    return null;
                }
                return new NavigationTriggerMetadata(navigationTrigger);
            }
        };
    }
}
