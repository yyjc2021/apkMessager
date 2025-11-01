package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;

/* loaded from: classes8.dex */
public final class KJN implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ KD4 A02;
    public final /* synthetic */ MediaResource A03;
    public final /* synthetic */ String A04;

    public KJN(FbUserSession fbUserSession, KD4 kd4, MediaResource mediaResource, String str, int i) {
        this.A03 = mediaResource;
        this.A02 = kd4;
        this.A01 = fbUserSession;
        this.A04 = str;
        this.A00 = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0Q(C42349K4c.__redex_internal_original_name, th, "Failed to get transfer photo to local uri");
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        File file = (File) obj;
        C24750yX.A0G(file, 0);
        Uri uriFromFile = Uri.fromFile(file);
        if (uriFromFile == null) {
            uriFromFile = this.A03.A0G;
        }
        C2CD c2cdA04 = C2F8.A01(uriFromFile).A04();
        KD4 kd4 = this.A02;
        C183388k3 c183388k3 = (C183388k3) C273418w.A0D(kd4.A05);
        FbUserSession fbUserSession = this.A01;
        String str = this.A04;
        if (str == null) {
            str = "";
        }
        ListenableFuture listenableFutureA03 = c183388k3.A03(fbUserSession, kd4.A02, c2cdA04, str);
        C40820JTw c40820JTw = new C40820JTw();
        C6HV c6hvA01 = kd4.A0B.A01();
        if (c6hvA01 == C6HV.A05 || c6hvA01 == C6HV.A0x) {
            c40820JTw.A02 = this.A03.A0F;
        }
        C1E6.A0E(new C28523DcD(this.A00, 1, kd4, this.A03, c40820JTw), listenableFutureA03, kd4.A0J);
    }
}
