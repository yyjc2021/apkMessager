package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;

/* loaded from: classes8.dex */
public final class KJR implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C40820JTw A02;
    public final /* synthetic */ KD4 A03;
    public final /* synthetic */ MediaResource A04;
    public final /* synthetic */ ListenableFuture A05;
    public final /* synthetic */ boolean A06;

    public KJR(FbUserSession fbUserSession, C40820JTw c40820JTw, KD4 kd4, MediaResource mediaResource, ListenableFuture listenableFuture, int i, boolean z) {
        this.A02 = c40820JTw;
        this.A03 = kd4;
        this.A01 = fbUserSession;
        this.A04 = mediaResource;
        this.A00 = i;
        this.A05 = listenableFuture;
        this.A06 = z;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0R(C42349K4c.__redex_internal_original_name, th, "Failed to get transfer thumbnail to local uri");
        KD4 kd4 = this.A03;
        FbUserSession fbUserSession = this.A01;
        MediaResource mediaResource = this.A04;
        int i = this.A00;
        C40821JTx c40821JTx = new C40821JTx(this.A02);
        C1E6.A0E(new KJQ(fbUserSession, c40821JTx, kd4, mediaResource, i, this.A06), this.A05, kd4.A0J);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Uri uriFromFile = Uri.fromFile((File) obj);
        if (uriFromFile != null) {
            this.A02.A02 = uriFromFile;
        }
        KD4 kd4 = this.A03;
        FbUserSession fbUserSession = this.A01;
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A08(this.A04);
        c5vsA00.A0F = uriFromFile;
        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
        int i = this.A00;
        C40821JTx c40821JTx = new C40821JTx(this.A02);
        C1E6.A0E(new KJQ(fbUserSession, c40821JTx, kd4, mediaResourceA0p, i, this.A06), this.A05, kd4.A0J);
    }
}
