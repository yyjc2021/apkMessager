package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes8.dex */
public final class KCC implements InterfaceC44441Kwj {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C37524HsJ A02;
    public final /* synthetic */ MediaResource A03;

    public KCC(FbUserSession fbUserSession, C37524HsJ c37524HsJ, MediaResource mediaResource, int i) {
        this.A02 = c37524HsJ;
        this.A01 = fbUserSession;
        this.A03 = mediaResource;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC44441Kwj
    public void CUj(EFY efy, int i) {
        C37524HsJ c37524HsJ = this.A02;
        ((C32993Fgs) C273418w.A0D(c37524HsJ.A0D)).A00(new KCG(c37524HsJ, this.A03, 1));
    }

    @Override // p000X.InterfaceC44441Kwj
    public void CUk(EFY efy) {
        C37524HsJ c37524HsJ = this.A02;
        MediaResource mediaResource = this.A03;
        C37524HsJ.A01(c37524HsJ, mediaResource);
        C37524HsJ.A02(c37524HsJ, mediaResource, this.A00);
    }
}
