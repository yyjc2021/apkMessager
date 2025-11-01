package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class HFB implements Runnable {
    public static final String __redex_internal_original_name = "QRCodeDetectionHelper$onOpenThreadViewForUser$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C40829JUg A02;
    public final /* synthetic */ C1289265n A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public HFB(FbUserSession fbUserSession, ThreadKey threadKey, C40829JUg c40829JUg, C1289265n c1289265n, String str, String str2) {
        this.A03 = c1289265n;
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = c40829JUg;
        this.A04 = str;
        this.A05 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1289265n c1289265n = this.A03;
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKey = this.A01;
        boolean zA07 = c1289265n.A07(fbUserSession, threadKey, null, null, null, "qr_code_camera", false);
        GLO glo = (GLO) C273418w.A0D(this.A02.A05);
        if (zA07) {
            glo.A03(this.A04, this.A05, C18O.A0g(threadKey));
        } else {
            glo.A02(this.A04, this.A05, C18O.A0g(threadKey));
        }
    }
}
