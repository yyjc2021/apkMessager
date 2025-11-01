package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DND implements E9T {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C479229a A01;
    public final /* synthetic */ C24677Bje A02;

    public DND(C273418w c273418w, C479229a c479229a, C24677Bje c24677Bje) {
        this.A02 = c24677Bje;
        this.A01 = c479229a;
        this.A00 = c273418w;
    }

    @Override // p000X.E9T
    public void C8R(View view, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        C273418w c273418w = this.A00;
        C18N.A1I(C273418w.A0A(((C27754D2p) C273418w.A0D(c273418w)).A00), C27754D2p.A01, true);
        C24677Bje c24677Bje = this.A02;
        c24677Bje.A05.A02();
        C479229a c479229a = this.A01;
        ((C93834aM) AbstractC165607oQ.A13(c479229a.A06.A0C, 67082)).A01(DFI.A01(c273418w, c24677Bje, 33), view, migColorScheme, null, AbstractC480029j.A08(c479229a, 2132030343), AbstractC480029j.A08(c479229a, 2132030345), -1);
        C22833AsR c22833AsR = c24677Bje.A04;
        FbUserSession fbUserSession = c24677Bje.A03;
        C2KN c2kn = C2KN.A0F;
        C2KO c2ko = C2KO.A0z;
        C24750yX.A0G(fbUserSession, 0);
        c22833AsR.A05(EnumC81693qi.A0g, null, c2kn, c2ko);
    }

    @Override // p000X.E9T
    public void CSe() {
        C24677Bje c24677Bje = this.A02;
        C22833AsR c22833AsR = c24677Bje.A04;
        FbUserSession fbUserSession = c24677Bje.A03;
        C2KN c2kn = C2KN.A0F;
        C2KO c2ko = C2KO.A0z;
        C24750yX.A0G(fbUserSession, 0);
        c22833AsR.A05(EnumC81693qi.A1c, null, c2kn, c2ko);
    }
}
