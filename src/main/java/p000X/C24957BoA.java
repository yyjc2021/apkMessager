package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BoA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24957BoA extends C1H4 {
    public FbUserSession A00;
    public E8B A01;
    public CXp A02;
    public MigColorScheme A03;

    private final AnonymousClass271 A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, MediaItem mediaItem, long j, boolean z) {
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f19002f));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        MigColorScheme migColorScheme = this.A03;
        E8B e8b = this.A01;
        Integer num = z ? C0RG.A0N : C0RG.A0C;
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, mediaItem, e8b);
        C24750yX.A0G(num, 5);
        C25186Brr c25186Brr = new C25186Brr();
        c25186Brr.A02 = fbUserSession;
        c25186Brr.A05 = migColorScheme;
        c25186Brr.A04 = mediaItem;
        c25186Brr.A03 = e8b;
        c25186Brr.A06 = num;
        c25186Brr.A00 = 0;
        c25186Brr.A08 = false;
        c25186Brr.A01 = j;
        c25186Brr.A07 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(c25186Brr, c41681s6AgU, c2h4A0V, c29xA00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        CXp cXp = this.A02;
        List listA0f = AbstractC22364AkP.A0f(cXp.A01, c479229a);
        long jA0A = AbstractC93754aD.A0A((Number) AbstractC41083Jbs.A00(cXp.A02, c479229a));
        C29Y c29y = C29X.A02;
        C29X c29xA0Z = AbstractC22362AkN.A0Z(null, AbstractC165607oQ.A0s(C0RG.A0G, 0, C18O.A05(EnumC45451zD.A04)), 0, AbstractC22359AkK.A06());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s62, 0);
        c1287564uA0K.A02(10.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c1287564uA0K.A07(anonymousClass277, 5.0f);
        c1287564uA0K.A08(anonymousClass277, this.A03.BHB());
        C1287664v c1287664vA01 = c1287564uA0K.A01();
        Integer num = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(null, num, c1287664vA01, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int i = 0;
        for (Object obj : listA0f) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            MediaItem mediaItem = (MediaItem) obj;
            if (i == 3) {
                c2h4A0V2.A00(A05(this.A00, c2h4A0V2, mediaItem, jA0A, true));
            } else {
                c2h4A0V2.A00(A05(this.A00, c2h4A0V2, mediaItem, 0L, false));
            }
            i = i2;
        }
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(C2H5.A0f(c41681s62, c2h4A0V2, c29xA01), c41681s62, c2h4A0V);
        int size = 4 - listA0f.size();
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC22355AkG.A1K(c2h4A0P.A00, c2h4A0P, AbstractC165627oS.A0Y(AbstractC165647oU.A0Q(null, C0RG.A00, num, 100.0f, 0), C0RG.A0u, new C70173Jq(4)));
        }
        return AbstractC165617oR.A0J(C2H5.A0T(c41681s62, c2h4A0P), c41681s6, c2h4A0V, c29xA0Z);
    }
}
