package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.FileNotFoundException;

/* loaded from: classes8.dex */
public final class KCH implements InterfaceC44278Ktz {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ KD6 A02;
    public final /* synthetic */ MediaResource A03;
    public final /* synthetic */ EFY A04;

    public KCH(FbUserSession fbUserSession, KD6 kd6, MediaResource mediaResource, EFY efy, int i) {
        this.A02 = kd6;
        this.A03 = mediaResource;
        this.A01 = fbUserSession;
        this.A04 = efy;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC44278Ktz
    public void CIF() throws FileNotFoundException {
        KD6 kd6 = this.A02;
        InterfaceC44557Kyd interfaceC44557Kyd = kd6.A08;
        FbUserSession fbUserSession = this.A01;
        MediaResource mediaResource = this.A03;
        interfaceC44557Kyd.DAl(fbUserSession, null, EnumC131556Ha.A04, mediaResource, 3);
        kd6.A05.A0m(mediaResource.A0G, this.A04, this.A00, kd6.A09.Bca());
        kd6.A06.A00.A0T();
    }
}
