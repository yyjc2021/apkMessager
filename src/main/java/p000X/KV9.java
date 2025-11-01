package p000X;

import com.facebook.rsys.netobject.gen.NetObjectSession;

/* loaded from: classes8.dex */
public final class KV9 implements Runnable {
    public static final String __redex_internal_original_name = "LmsRtssController$sendImageReceivedAck$1";
    public final /* synthetic */ C23943BRu A00;
    public final /* synthetic */ C36556HYj A01;

    public KV9(C23943BRu c23943BRu, C36556HYj c36556HYj) {
        this.A01 = c36556HYj;
        this.A00 = c23943BRu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36556HYj c36556HYj = this.A01;
        byte[] bArrALL = c36556HYj.A01.ALL(this.A00.A00);
        NetObjectSession netObjectSession = c36556HYj.A00;
        if (netObjectSession != null) {
            netObjectSession.sendRawData(2, AnonymousClass001.A0v(c36556HYj.A09), bArrALL);
        }
        NetObjectSession netObjectSession2 = c36556HYj.A00;
        if (netObjectSession2 != null) {
            netObjectSession2.publishUpdates();
        }
    }
}
