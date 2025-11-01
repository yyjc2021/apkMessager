package p000X;

import com.facebook.rsys.netobject.gen.NetObjectSession;

/* renamed from: X.KSm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42960KSm implements Runnable {
    public static final String __redex_internal_original_name = "LmsRtssController$sendSelfTookScreenShotShareAction$1";
    public final /* synthetic */ C36556HYj A00;

    public RunnableC42960KSm(C36556HYj c36556HYj) {
        this.A00 = c36556HYj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr = {(byte) JFD.A00(C0RG.A0N)};
        C36556HYj c36556HYj = this.A00;
        NetObjectSession netObjectSession = c36556HYj.A00;
        if (netObjectSession != null) {
            netObjectSession.sendRawData(2, AnonymousClass001.A0v(c36556HYj.A09), bArr);
        }
        NetObjectSession netObjectSession2 = c36556HYj.A00;
        if (netObjectSession2 != null) {
            netObjectSession2.publishUpdates();
        }
    }
}
