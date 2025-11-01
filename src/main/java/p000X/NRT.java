package p000X;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes9.dex */
public final /* synthetic */ class NRT implements IBinder.DeathRecipient {
    public /* synthetic */ NFT A00;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        NFT nft = this.A00;
        C48297Myp c48297Myp = nft.A05;
        c48297Myp.A00("reportBinderDeath", C18N.A1Z());
        nft.A08.get();
        c48297Myp.A00("%s : Binder has died.", "com.google.android.finsky.inappreviewservice.InAppReviewService");
        List<O9L> list = nft.A09;
        for (O9L o9l : list) {
            RemoteException remoteExceptionA08 = AbstractC44813L6s.A08("com.google.android.finsky.inappreviewservice.InAppReviewService");
            AnonymousClass415 anonymousClass415 = o9l.A00;
            if (anonymousClass415 != null) {
                anonymousClass415.A04(remoteExceptionA08);
            }
        }
        list.clear();
        NFT.A00(nft);
    }
}
