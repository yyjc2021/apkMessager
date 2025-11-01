package p000X;

import com.facebook.rsys.netobject.gen.NetObjectSession;

/* loaded from: classes8.dex */
public final class KVA implements Runnable {
    public static final String __redex_internal_original_name = "LmsRtssController$sendMediaShareAction$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C36556HYj A01;

    public KVA(C36556HYj c36556HYj, int i) {
        this.A00 = i;
        this.A01 = c36556HYj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr = {(byte) JFD.A00(C0RG.A0C), (byte) this.A00, 0};
        C36556HYj c36556HYj = this.A01;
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
