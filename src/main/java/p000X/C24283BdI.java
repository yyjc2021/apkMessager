package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.SimpleDateFormat;

/* renamed from: X.BdI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24283BdI extends C1H4 {
    public FbUserSession A00;
    public MediaItem A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC78183kB interfaceC78183kB = (InterfaceC78183kB) C2J4.A00(c479229a, new C22371AkX(10, c479229a, this), AbstractC22355AkG.A1b(c479229a));
        String str = this.A01.A0I;
        MigColorScheme migColorScheme = this.A02;
        C1083956z c1083956zA01 = AbstractC1083856y.A01(str, migColorScheme.BOd());
        if (!(c1083956zA01 instanceof InterfaceC162287iU)) {
            c1083956zA01 = null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMM d, yyyy", AbstractC22364AkP.A0E().A04());
        MediaItem mediaItem = this.A01;
        AnonymousClass571 anonymousClass571A01 = AnonymousClass570.A01(AbstractC22356AkH.A0t(c479229a, simpleDateFormat.format(Long.valueOf(mediaItem.A07)), AbstractC26518Cer.A00(mediaItem.A05), mediaItem.A0J ? 2132025376 : 2132025375), migColorScheme.BOd());
        C58H c58hA05 = C58G.A05(c479229a.A06);
        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
        c1083656wA0W.A08 = interfaceC78183kB;
        if (c1083956zA01 != null) {
            c1083656wA0W.A03(c1083956zA01);
        } else {
            c1083656wA0W.A08(str);
        }
        c1083656wA0W.A02 = anonymousClass571A01;
        AbstractC22354AkF.A1Q(c58hA05, c1083656wA0W);
        return c58hA05.A2N();
    }
}
