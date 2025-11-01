package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerFocusOnLoad;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerShouldFocusOnLoadMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import kotlin.jvm.functions.Function0;

/* renamed from: X.886, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass886 extends C0RQ implements Function0 {
    public static final AnonymousClass886 A00 = new AnonymousClass886();

    public AnonymousClass886() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new InterfaceC22114Afw() { // from class: X.88O
            public final C273418w A00 = C273518x.A00(68544);
            public final AnonymousClass289 A01 = ComposerShouldFocusOnLoadMetadata.A01;

            @Override // p000X.InterfaceC22114Afw
            public AnonymousClass289 Auy() {
                return this.A01;
            }

            @Override // p000X.InterfaceC22114Afw
            public /* bridge */ /* synthetic */ ThreadInitParamsMetadata B08(ThreadViewParams threadViewParams) {
                C24750yX.A0G(threadViewParams, 0);
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                if (((C141896kN) this.A00.A00.get()).A04(C1BN.A06(interfaceC90234Iy), threadViewParams.A08)) {
                    return new ComposerShouldFocusOnLoadMetadata(ComposerFocusOnLoad.A02);
                }
                return null;
            }
        };
    }
}
