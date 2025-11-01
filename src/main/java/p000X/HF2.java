package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class HF2 implements Runnable {
    public static final String __redex_internal_original_name = "ProactiveWarningMsysBannerManager$launchAdditionalActionsPage$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C62082rd A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C142886mD A03;
    public final /* synthetic */ C32270F8v A04;

    public HF2(FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey, C142886mD c142886mD, C32270F8v c32270F8v) {
        this.A03 = c142886mD;
        this.A00 = fbUserSession;
        this.A01 = c62082rd;
        this.A02 = threadKey;
        this.A04 = c32270F8v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FUm fUm = (FUm) C273418w.A0D(this.A03.A01);
        FbUserSession fbUserSession = this.A00;
        C62082rd c62082rd = this.A01;
        ThreadKey threadKey = this.A02;
        EnumC113315Th enumC113315Th = EnumC113315Th.A0H;
        String string = this.A04.mResultSet.getString(0, 1);
        if (string != null) {
            C135276Vx c135276Vx = (C135276Vx) ECH.A0J(fUm.A01);
            if (c62082rd.isAdded()) {
                LiveData liveDataAU7 = AbstractC22359AkK.A0Z().AU7(threadKey);
                liveDataAU7.observe(c62082rd.getViewLifecycleOwner(), new C34566Gbd(liveDataAU7, fbUserSession, c62082rd, AbstractC165647oU.A0L(c135276Vx.A01, 67969), c135276Vx, threadKey, enumC113315Th, string));
            }
        }
    }
}
