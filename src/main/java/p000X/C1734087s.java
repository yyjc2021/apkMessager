package p000X;

import com.facebook.messaging.threadview.initparams.metadataprovider.threadviewsource.model.ThreadViewSourceMetadata;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import kotlin.jvm.functions.Function0;

/* renamed from: X.87s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1734087s extends C0RQ implements Function0 {
    public static final C1734087s A00 = new C1734087s();

    public C1734087s() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new InterfaceC22114Afw() { // from class: X.88J
            public final AnonymousClass289 A00 = ThreadViewSourceMetadata.A01;

            @Override // p000X.InterfaceC22114Afw
            public AnonymousClass289 Auy() {
                return this.A00;
            }

            @Override // p000X.InterfaceC22114Afw
            public /* bridge */ /* synthetic */ ThreadInitParamsMetadata B08(ThreadViewParams threadViewParams) {
                C24750yX.A0G(threadViewParams, 0);
                return new ThreadViewSourceMetadata(threadViewParams.A0E);
            }
        };
    }
}
