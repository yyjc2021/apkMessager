package p000X;

import com.facebook.stash.core.FileStash;
import java.io.IOException;

/* renamed from: X.QNt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53553QNt {
    public final /* synthetic */ InterfaceC55799Rpt A00;
    public final /* synthetic */ Qm2 A01;
    public final /* synthetic */ FileStash A02;
    public final /* synthetic */ String A03;

    public C53553QNt(InterfaceC55799Rpt interfaceC55799Rpt, Qm2 qm2, FileStash fileStash, String str) {
        this.A01 = qm2;
        this.A00 = interfaceC55799Rpt;
        this.A03 = str;
        this.A02 = fileStash;
    }

    public void A00(IOException iOException) {
        C18960nH.A0H("MusicLibraryDownloadHelper", "Fail to download music", iOException);
        Qm2 qm2 = this.A01;
        AbstractC93754aD.A0I(qm2.A04).post(new RTT(this.A00, qm2, this.A03));
    }
}
