package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Dh9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28810Dh9 implements Runnable {
    public static final String __redex_internal_original_name = "MemoryPresendViewerFragment$setContentComponent$1$1$1$onReceiveMeasurements$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ MemoryPresendViewerFragment A02;

    public RunnableC28810Dh9(MemoryPresendViewerFragment memoryPresendViewerFragment, float f, float f2) {
        this.A02 = memoryPresendViewerFragment;
        this.A00 = f;
        this.A01 = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1GB c9of;
        MemoryPresendViewerFragment memoryPresendViewerFragment = this.A02;
        float f = this.A00;
        float f2 = this.A01;
        LithoView lithoView = memoryPresendViewerFragment.A04;
        if (lithoView != null) {
            MemoryViewModel memoryViewModel = memoryPresendViewerFragment.A06;
            C1GB c1gb = null;
            if (memoryViewModel != null) {
                EnumC198219Yb enumC198219YbA00 = AbstractC209829yd.A00(memoryViewModel.A03);
                if (memoryPresendViewerFragment.A00 != null) {
                    if (!AbstractC22361AkM.A1U() || enumC198219YbA00 == null) {
                        int i = C9OF.A06;
                        FbUserSession fbUserSession = memoryPresendViewerFragment.A00;
                        if (fbUserSession != null) {
                            c9of = new C9OF(fbUserSession, memoryViewModel, EnumC198219Yb.A04, AbstractC165627oS.A0o(memoryPresendViewerFragment.A0C), f, f2);
                            c1gb = c9of;
                        }
                    } else {
                        FbUserSession fbUserSession2 = memoryPresendViewerFragment.A00;
                        if (fbUserSession2 != null) {
                            C23144Axv c23144AxvA0d = AbstractC22353AkE.A0d(memoryPresendViewerFragment.A0M);
                            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(memoryPresendViewerFragment.A0C);
                            FbUserSession fbUserSession3 = memoryPresendViewerFragment.A00;
                            if (fbUserSession3 != null) {
                                c9of = new C9OM(fbUserSession2, null, memoryViewModel, enumC198219YbA00, c23144AxvA0d, migColorSchemeA0o, f, f2, AbstractC22355AkG.A06(fbUserSession3));
                                c1gb = c9of;
                            }
                        }
                    }
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            lithoView.A11(c1gb);
        }
        memoryPresendViewerFragment.A09 = true;
        MemoryPresendViewerFragment.A0C(memoryPresendViewerFragment);
    }
}
