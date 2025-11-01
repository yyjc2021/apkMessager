package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes8.dex */
public final class KCE implements InterfaceC44441Kwj {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ KD6 A02;
    public final /* synthetic */ MediaResource A03;
    public final /* synthetic */ boolean A04;

    public KCE(FbUserSession fbUserSession, C273418w c273418w, KD6 kd6, MediaResource mediaResource, boolean z) {
        this.A02 = kd6;
        this.A03 = mediaResource;
        this.A00 = fbUserSession;
        this.A04 = z;
        this.A01 = c273418w;
    }

    @Override // p000X.InterfaceC44441Kwj
    public void CUj(EFY efy, int i) {
        KD6 kd6 = this.A02;
        if (kd6.A0B != null) {
            JVV jvv = kd6.A07;
            MediaResource mediaResource = this.A03;
            jvv.A00(mediaResource);
            kd6.A02(mediaResource);
            return;
        }
        FbUserSession fbUserSession = this.A00;
        MediaResource mediaResource2 = this.A03;
        if (this.A04) {
            i = ((InterfaceC44442Kwk) C273418w.A0D(this.A01)).Bj5(fbUserSession, kd6.A0A);
        }
        KD6.A00(fbUserSession, kd6, mediaResource2, efy, i);
        kd6.A0B = mediaResource2;
    }

    @Override // p000X.InterfaceC44441Kwj
    public void CUk(EFY efy) {
        if (this.A04) {
            long j = efy.A0D;
            C0M4 c0m4 = this.A01.A00;
            InterfaceC44442Kwk interfaceC44442Kwk = (InterfaceC44442Kwk) c0m4.get();
            FbUserSession fbUserSession = this.A00;
            KD6 kd6 = this.A02;
            C6HV c6hv = kd6.A0A;
            if (j > interfaceC44442Kwk.Bj5(fbUserSession, c6hv)) {
                MediaResource mediaResource = this.A03;
                KD6.A00(fbUserSession, kd6, mediaResource, efy, ((InterfaceC44442Kwk) c0m4.get()).Bj5(fbUserSession, c6hv));
                kd6.A0B = mediaResource;
            }
        }
    }
}
