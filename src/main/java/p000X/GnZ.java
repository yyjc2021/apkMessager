package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class GnZ implements InterfaceC36376HQb {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C39A A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ EnumC28011By A03;
    public final /* synthetic */ InterfaceC36376HQb A04;
    public final /* synthetic */ C34103G5k A05;
    public final /* synthetic */ GAN A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public GnZ(C39A c39a, FbUserSession fbUserSession, EnumC28011By enumC28011By, InterfaceC36376HQb interfaceC36376HQb, C34103G5k c34103G5k, GAN gan, String str, String str2, int i) {
        this.A04 = interfaceC36376HQb;
        this.A06 = gan;
        this.A02 = fbUserSession;
        this.A01 = c39a;
        this.A03 = enumC28011By;
        this.A05 = c34103G5k;
        this.A00 = i;
        this.A07 = str;
        this.A08 = str2;
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzi() throws JSONException {
        GQQ gqq = (GQQ) C273418w.A0D(this.A06.A00);
        ImmutableList immutableList = this.A05.A00;
        String str = this.A08;
        EnumC28011By enumC28011By = this.A03;
        C24750yX.A0G(immutableList, 1);
        GQQ.A01(enumC28011By, gqq, immutableList, "message_requests_delete_cancel_multiple", str);
        this.A04.Bzi();
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzm() {
        this.A04.Bzm();
        ((EN0) C273418w.A0D(this.A06.A01)).A01(this.A01, this.A03, this.A05.A00, this.A07, this.A00);
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzo() {
        this.A04.Bzo();
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzu() throws JSONException {
        GQQ gqq = (GQQ) C273418w.A0D(this.A06.A00);
        ImmutableList immutableList = this.A05.A00;
        String str = this.A08;
        EnumC28011By enumC28011By = this.A03;
        C24750yX.A0G(immutableList, 1);
        GQQ.A01(enumC28011By, gqq, immutableList, C18M.A00(1578), str);
        this.A04.Bzu();
    }
}
