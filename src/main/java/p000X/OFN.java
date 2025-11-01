package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.io.File;

/* loaded from: classes9.dex */
public final class OFN implements Runnable {
    public static final String __redex_internal_original_name = "CloakingProactiveGraphQL$uploadFile$1";
    public final /* synthetic */ InterfaceC55860RrE A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ File A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public OFN(InterfaceC55860RrE interfaceC55860RrE, SettableFuture settableFuture, File file, String str, String str2) {
        this.A02 = file;
        this.A04 = str;
        this.A00 = interfaceC55860RrE;
        this.A01 = settableFuture;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C44926LCt c44926LCt = new C44926LCt(this.A02, this.A04);
        try {
            this.A00.DBu(AbstractC44812L6r.A0Q(), c44926LCt, new C49341NmR(this.A01, this.A03));
        } catch (Exception e) {
            this.A01.setException(e);
        }
    }
}
