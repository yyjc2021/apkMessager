package p000X;

import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.Gmq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35205Gmq implements HPD {
    public final /* synthetic */ MontageViewerFragment A00;
    public final /* synthetic */ C34382GKx A01;

    public C35205Gmq(MontageViewerFragment montageViewerFragment, C34382GKx c34382GKx) {
        this.A00 = montageViewerFragment;
        this.A01 = c34382GKx;
    }

    @Override // p000X.HPD
    public void C4R() {
        C18N.A14(this.A00.A1R).execute(new Runnable() { // from class: X.HAL
            public static final String __redex_internal_original_name = "MontageViewerFragment$7$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                MontageViewerFragment.A0R(this.A00.A00);
            }
        });
    }

    @Override // p000X.HPD
    public void onSuccess() {
        Executor executorA14 = C18N.A14(this.A00.A1R);
        final C34382GKx c34382GKx = this.A01;
        executorA14.execute(new Runnable() { // from class: X.HCQ
            public static final String __redex_internal_original_name = "MontageViewerFragment$7$$ExternalSyntheticLambda1";

            /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                C35205Gmq c35205Gmq = this.A00;
                boolean z = !((List) c34382GKx.A00().A02).isEmpty();
                MontageViewerFragment montageViewerFragment = c35205Gmq.A00;
                if (!z) {
                    MontageViewerFragment.A0R(montageViewerFragment);
                    return;
                }
                int iA05 = ECF.A05(montageViewerFragment);
                if (montageViewerFragment.A0M != null && montageViewerFragment.A0r && MontageViewerFragment.A0n(montageViewerFragment)) {
                    if (C18N.A1X(C1CO.A05(ECF.A0K(montageViewerFragment)), 72340842837710810L)) {
                        if (C18P.A0D(montageViewerFragment.A1B) - C18O.A06(C18N.A0Q(montageViewerFragment.A1G), GI1.A09) >= 86400000) {
                            montageViewerFragment.A0M.A0B(new C30294EGz(10), MontageViewerFragment.A06(montageViewerFragment, iA05));
                            montageViewerFragment.A0i = true;
                            FGB fgb = montageViewerFragment.A0I;
                            if (fgb != null) {
                                fgb.A06();
                            }
                        }
                    }
                }
                MontageViewerFragment.A0Q(montageViewerFragment);
                montageViewerFragment.A0j = true;
            }
        });
    }
}
