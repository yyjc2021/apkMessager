package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.List;

/* loaded from: classes7.dex */
public final class HEJ implements Runnable {
    public static final String __redex_internal_original_name = "VerifyRemoteUserBatchComponent$1";
    public final /* synthetic */ CallerContext A00;
    public final /* synthetic */ C34934Ghn A01;
    public final /* synthetic */ List A02;

    public HEJ(CallerContext callerContext, C34934Ghn c34934Ghn, List list) {
        this.A01 = c34934Ghn;
        this.A00 = callerContext;
        this.A02 = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ((C43M) this.A01.A01.get()).A00(this.A00, null, this.A02, "verifyLoggedIn");
        } catch (Exception e) {
            C18960nH.A0H(C34934Ghn.__redex_internal_original_name, "failed to verify account status", e);
        }
    }
}
