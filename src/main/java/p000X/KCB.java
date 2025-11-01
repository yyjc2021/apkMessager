package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes8.dex */
public final class KCB implements InterfaceC44440Kwi {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC44441Kwj A01;
    public final /* synthetic */ JYD A02;
    public final /* synthetic */ MediaResource A03;
    public final /* synthetic */ boolean A04;

    public KCB(FbUserSession fbUserSession, InterfaceC44441Kwj interfaceC44441Kwj, JYD jyd, MediaResource mediaResource, boolean z) {
        this.A02 = jyd;
        this.A04 = z;
        this.A00 = fbUserSession;
        this.A03 = mediaResource;
        this.A01 = interfaceC44441Kwj;
    }

    @Override // p000X.InterfaceC44440Kwi
    public void CY2(EFY efy) {
        JYD jyd = this.A02;
        C273418w.A0G(((C54182bI) C273418w.A0D(jyd.A00)).A00);
        boolean z = this.A04;
        C34338GIu c34338GIu = jyd.A04;
        MediaResource mediaResource = this.A03;
        long jA00 = z ? C34338GIu.A00(c34338GIu, mediaResource, true) : C34338GIu.A00(c34338GIu, mediaResource, false);
        if (jA00 > EFZ.A00()) {
            this.A01.CUj(efy, (int) ((EFZ.A00() * efy.A0D) / jA00));
        } else {
            this.A01.CUk(efy);
        }
    }

    @Override // p000X.InterfaceC44440Kwi
    public void onFailure(Throwable th) {
        C273418w.A06(this.A02.A01).softReport("failed_video_length_retrieval", "Failed to get meta data for video", th);
    }
}
