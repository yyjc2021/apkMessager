package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.io.File;

/* loaded from: classes9.dex */
public final class OFT implements Runnable {
    public static final String __redex_internal_original_name = "PaymentsIdvProtocol$2";
    public final /* synthetic */ InterfaceC55860RrE A00;
    public final /* synthetic */ C49190Nix A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ File A03;
    public final /* synthetic */ String A04;

    public OFT(InterfaceC55860RrE interfaceC55860RrE, C49190Nix c49190Nix, SettableFuture settableFuture, File file, String str) {
        this.A01 = c49190Nix;
        this.A03 = file;
        this.A04 = str;
        this.A00 = interfaceC55860RrE;
        this.A02 = settableFuture;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A00.DBu(AbstractC44812L6r.A0Q(), new C44926LCt(this.A03, this.A04), new C49342NmS(this, 2));
        } catch (C52312PkR e) {
            this.A02.setException(e);
        }
    }
}
