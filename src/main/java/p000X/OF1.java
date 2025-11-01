package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class OF1 implements Runnable {
    public static final String __redex_internal_original_name = "InstantGamesFileUploadHelper$uploadFile$1";
    public final /* synthetic */ InterfaceC55860RrE A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ File A02;
    public final /* synthetic */ String A03;

    public OF1(InterfaceC55860RrE interfaceC55860RrE, SettableFuture settableFuture, File file, String str) {
        this.A02 = file;
        this.A03 = str;
        this.A00 = interfaceC55860RrE;
        this.A01 = settableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA00;
        try {
            strA00 = C53W.A00(AbstractC44811L6q.A0e(this.A02));
        } catch (IOException unused) {
            strA00 = null;
        }
        File file = this.A02;
        if (strA00 == null) {
            strA00 = "text/plain";
        }
        try {
            this.A00.DBu(AbstractC44812L6r.A0Q(), new C44926LCt(file, strA00, this.A03), new C49342NmS(this.A01, 3));
        } catch (C52312PkR e) {
            this.A01.setException(e);
        }
    }
}
