package p000X;

import android.app.Activity;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.Ghv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34942Ghv implements L0J {
    public static final String __redex_internal_original_name = "ThreadViewVideoAttachmentView$requestPermissionSaveVideo$1$onPermissionsGranted$1";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ C138126dU A01;
    public final /* synthetic */ InterfaceC165107nL A02;

    public C34942Ghv(Activity activity, C138126dU c138126dU, InterfaceC165107nL interfaceC165107nL) {
        this.A01 = c138126dU;
        this.A00 = activity;
        this.A02 = interfaceC165107nL;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C133746Pz c133746Pz;
        C138126dU c138126dU = this.A01;
        CallerContext callerContext = C138126dU.A1h;
        if (c138126dU.A0S == null || (c133746Pz = c138126dU.A0z) == null) {
            return;
        }
        AbstractC165617oR.A1T(c133746Pz, 2132021818);
        ((C137366cA) C273418w.A0D(c138126dU.A1U)).A0B(this.A00, CallerContext.A0C(AbstractC93724aA.A00(865), "video_save_player_view"), c138126dU.A0S, this.A02, true);
    }
}
