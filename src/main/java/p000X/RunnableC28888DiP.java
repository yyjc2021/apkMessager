package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.DiP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28888DiP implements Runnable {
    public static final String __redex_internal_original_name = "SharedAlbumAddToAlbumRepository$uploadMediaToExistingSharedAlbum$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C27358CtM A03;
    public final /* synthetic */ List A04;

    public RunnableC28888DiP(C27358CtM c27358CtM, List list, long j, long j2, long j3) {
        this.A03 = c27358CtM;
        this.A00 = j;
        this.A02 = j2;
        this.A04 = list;
        this.A01 = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CBE cbe = (CBE) C273418w.A0D(this.A03.A03);
        long j = this.A00;
        long j2 = this.A02;
        List list = this.A04;
        long j3 = this.A01;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cbe.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new DTG(mailboxFutureImplA04, cbe, list, 1, j, j2, j3))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
