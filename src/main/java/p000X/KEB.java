package p000X;

import android.view.View;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class KEB implements S2B {

    /* renamed from: $t */
    public final int f2403$t;
    public final Object A00;

    public KEB(Object obj, int i) {
        this.f2403$t = i;
        this.A00 = obj;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        switch (this.f2403$t) {
            case 0:
                Object obj = this.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16433);
                Executor executorA1F = AbstractC93734aB.A1F(16421);
                ListenableFuture listenableFutureSubmit = anonymousClass469.submit(new CallableC36777Hd7(0, C273518x.A00(131291), C273518x.A00(131280), obj));
                C24750yX.A0C(listenableFutureSubmit);
                C1E6.A0E(KJX.A01(obj, 1), listenableFutureSubmit, executorA1F);
                break;
            case 1:
                C40985JaF c40985JaF = (C40985JaF) this.A00;
                if (c40985JaF != null) {
                    c40985JaF.A03(C65K.A05, 0);
                    break;
                }
                break;
            case 2:
                C24750yX.A0G(view, 0);
                C4b5 c4b5 = new C4b5();
                c4b5.A00 = view;
                ((C41681s6) this.A00).A0E(ISO.class, "InboxAdsHeaderComponent", 226368390).A00(c4b5);
                break;
        }
    }
}
