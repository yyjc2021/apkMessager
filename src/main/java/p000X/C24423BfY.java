package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumsViewState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BfY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24423BfY extends C1H4 {
    public FbUserSession A00;
    public C27000CnC A01;
    public SharedAlbumsViewState A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C22446Alm(this, 26));
        SharedAlbumsViewState sharedAlbumsViewState = this.A02;
        Integer num = sharedAlbumsViewState.A00;
        Integer num2 = C0RG.A00;
        boolean zA1W = C18O.A1W(num, num2);
        C29Y c29y = C29X.A02;
        Integer num3 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0t(num3, false, 2), num2, 0), num3, 1.0f, 1);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0Q(c29xA00, num2, migColorScheme.BHB(), 2), num2, C22540AnK.A01(this, 36));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132022421);
        c2h4A0V.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, C28260DSg.A00(this, 41), null, strA08, null, 0, true, false, false, true));
        C22964Aub c22964Aub = new C22964Aub(3, this, zA1W);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        AnonymousClass655.A02(anonymousClass655A0Y, sharedAlbumsViewState.A01, E1P.A00, new C22449Alp(14, function2A02, this));
        if (zA1W) {
            AnonymousClass655.A00(new C24870Bml(), anonymousClass655A0Y, "all_album_list_tail", false);
        }
        return AbstractC165607oQ.A0Y(new C120995n2(c4fk, null, null, c22964Aub, null, null, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29xA0Y);
    }
}
