package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.FileNotFoundException;

/* loaded from: classes8.dex */
public final class KCF implements InterfaceC44441Kwj {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C40821JTx A03;
    public final /* synthetic */ KD6 A04;
    public final /* synthetic */ EnumC131556Ha A05;
    public final /* synthetic */ MediaResource A06;
    public final /* synthetic */ boolean A07;

    public KCF(FbUserSession fbUserSession, C273418w c273418w, C40821JTx c40821JTx, KD6 kd6, EnumC131556Ha enumC131556Ha, MediaResource mediaResource, int i, boolean z) {
        this.A04 = kd6;
        this.A01 = fbUserSession;
        this.A06 = mediaResource;
        this.A00 = i;
        this.A05 = enumC131556Ha;
        this.A03 = c40821JTx;
        this.A07 = z;
        this.A02 = c273418w;
    }

    @Override // p000X.InterfaceC44441Kwj
    public void CUj(EFY efy, int i) throws FileNotFoundException {
        KD6 kd6 = this.A04;
        InterfaceC44557Kyd interfaceC44557Kyd = kd6.A08;
        FbUserSession fbUserSession = this.A01;
        MediaResource mediaResource = this.A06;
        int i2 = this.A00;
        interfaceC44557Kyd.DAl(fbUserSession, this.A03, this.A05, mediaResource, i2);
        C42041JuR c42041JuR = kd6.A05;
        Uri uri = mediaResource.A0G;
        boolean zBca = kd6.A09.Bca();
        if (this.A07) {
            i = ((InterfaceC44442Kwk) C273418w.A0D(this.A02)).Bj5(fbUserSession, kd6.A0A);
        }
        c42041JuR.A0m(uri, efy, i, zBca);
    }

    @Override // p000X.InterfaceC44441Kwj
    public void CUk(EFY efy) throws FileNotFoundException {
        KD6 kd6 = this.A04;
        InterfaceC44557Kyd interfaceC44557Kyd = kd6.A08;
        FbUserSession fbUserSession = this.A01;
        MediaResource mediaResource = this.A06;
        interfaceC44557Kyd.DAl(fbUserSession, this.A03, this.A05, mediaResource, this.A00);
        if (this.A07) {
            long j = efy.A0D;
            C0M4 c0m4 = this.A02.A00;
            if (j > ((InterfaceC44442Kwk) c0m4.get()).Bj5(fbUserSession, kd6.A0A)) {
                InterfaceC44442Kwk interfaceC44442Kwk = (InterfaceC44442Kwk) c0m4.get();
                C6HV c6hv = kd6.A0A;
                C24750yX.A0G(c6hv, 0);
                if (!C6HW.A07(c6hv)) {
                    kd6.A05.A0m(mediaResource.A0G, efy, interfaceC44442Kwk.Bj5(fbUserSession, c6hv), kd6.A09.Bca());
                    return;
                }
                C5VS c5vs = new C5VS();
                c5vs.A08(mediaResource);
                c5vs.A01 = interfaceC44442Kwk.Bj5(fbUserSession, c6hv);
                kd6.A05.A0t(AbstractC93734aB.A0p(c5vs), efy, interfaceC44442Kwk.Bj5(fbUserSession, c6hv), kd6.A09.Bca());
            }
        }
    }
}
