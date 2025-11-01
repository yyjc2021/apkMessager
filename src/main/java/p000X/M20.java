package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.ExifOrientation;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M20 extends AbstractC54560RAv {
    public AbstractC46705MMl A00;
    public final FbUserSession A01;
    public final MediaResource A02;

    public M20(FbUserSession fbUserSession, MediaResource mediaResource) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = mediaResource;
        C46243Lub c46243Lub = new C46243Lub();
        c46243Lub.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46243Lub;
    }

    @Override // p000X.AbstractC54560RAv, p000X.InterfaceC55970RtT
    public void BtL(C53926Qj3 c53926Qj3) {
        C24750yX.A0G(c53926Qj3, 0);
        this.A00 = new P1o("media_transcode_cancelled", null);
    }

    @Override // p000X.InterfaceC55970RtT
    public void Bwa(List list) {
        AbstractC46705MMl p1o;
        C24750yX.A0G(list, 0);
        C53774Qan c53774Qan = (C53774Qan) AbstractC12100Xa.A0a(list, 0);
        if (c53774Qan == null) {
            p1o = new P1o("empty_transcoding_result", null);
        } else {
            C5VS c5vs = new C5VS();
            MediaResource mediaResource = this.A02;
            c5vs.A08(mediaResource);
            c5vs.A0S = mediaResource;
            Uri uriFromFile = Uri.fromFile(c53774Qan.A0M);
            C24750yX.A0C(uriFromFile);
            c5vs.A0G = uriFromFile;
            c5vs.A0x = "video/mp4";
            c5vs.A04(ExifOrientation.A0A);
            c5vs.A0E = null;
            c5vs.A17 = false;
            c5vs.A07 = c53774Qan.A0G;
            c5vs.A02 = -1;
            c5vs.A01 = -2;
            c5vs.A0C = MediaResource.A1G;
            c5vs.A15 = true;
            new MediaResource(c5vs);
            MediaResource mediaResource2 = new MediaResource(c5vs);
            C46244Luc c46244Luc = new C46244Luc();
            c46244Luc.A00 = mediaResource2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            p1o = c46244Luc;
        }
        this.A00 = p1o;
    }

    @Override // p000X.InterfaceC55970RtT
    public /* bridge */ /* synthetic */ void C3p(C53926Qj3 c53926Qj3, Throwable th) {
        C24750yX.A0I(th, c53926Qj3);
        this.A00 = new P1o("media_transcode_error", th);
    }

    @Override // p000X.AbstractC54560RAv, p000X.InterfaceC55970RtT
    public void onStart() {
        C46243Lub c46243Lub = new C46243Lub();
        c46243Lub.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46243Lub;
    }
}
