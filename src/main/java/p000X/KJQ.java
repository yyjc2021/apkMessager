package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.File;

/* loaded from: classes8.dex */
public final class KJQ implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C40821JTx A02;
    public final /* synthetic */ KD4 A03;
    public final /* synthetic */ MediaResource A04;
    public final /* synthetic */ boolean A05;

    public KJQ(FbUserSession fbUserSession, C40821JTx c40821JTx, KD4 kd4, MediaResource mediaResource, int i, boolean z) {
        this.A04 = mediaResource;
        this.A03 = kd4;
        this.A01 = fbUserSession;
        this.A00 = i;
        this.A02 = c40821JTx;
        this.A05 = z;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0Q(C42349K4c.__redex_internal_original_name, th, "Failed to get transfer video to local uri");
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        File file = (File) obj;
        C24750yX.A0G(file, 0);
        Uri uriFromFile = Uri.fromFile(file);
        if (uriFromFile != null) {
            C5VS c5vsA00 = C5VS.A00();
            c5vsA00.A08(this.A04);
            c5vsA00.A0G = uriFromFile;
            this.A03.A02(this.A01, this.A02, null, AbstractC93734aB.A0p(c5vsA00), this.A00, this.A05);
        }
    }
}
