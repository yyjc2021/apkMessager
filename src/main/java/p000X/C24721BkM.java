package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.BkM */
/* loaded from: classes6.dex */
public final class C24721BkM extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public C4O A03;
    public C27303CsI A04;
    public MigColorScheme A05;
    public boolean A06;
    public boolean A07;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24668BjV c24668BjV;
        C24668BjV c24668BjV2;
        C24750yX.A0G(c479229a, 0);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C22608AoS(13, c479229a, this, C273318u.A00(82427)));
        List list = this.A03.A04;
        if (list.isEmpty()) {
            return null;
        }
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC22359AkK.A07();
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, jA07), 0, AbstractC22359AkK.A06());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BSe bSe = (BSe) list.get(0);
        int iOrdinal = bSe.A02.ordinal();
        if (iOrdinal != 1 && iOrdinal != 3) {
            c24668BjV2 = null;
            c24668BjV2 = null;
            if (iOrdinal != 2) {
                if (iOrdinal != 0) {
                    throw C18N.A16();
                }
            } else if (this.A06) {
                FbUserSession fbUserSession = this.A01;
                MigColorScheme migColorScheme = this.A05;
                boolean z = this.A07;
                C0X0 c0x0 = this.A00;
                C27303CsI c27303CsI = this.A04;
                AbstractC22357AkI.A1T(fbUserSession, migColorScheme, 2);
                AbstractC93764aE.A14(c0x0, c27303CsI, function2A02);
                C24669BjW c24669BjW = new C24669BjW();
                c24669BjW.A01 = fbUserSession;
                c24669BjW.A04 = migColorScheme;
                c24669BjW.A02 = bSe;
                c24669BjW.A06 = z;
                c24669BjW.A00 = c0x0;
                c24669BjW.A03 = c27303CsI;
                c24669BjW.A05 = function2A02;
                c24668BjV = c24669BjW;
            }
            return AbstractC165607oQ.A0Y(c24668BjV2, c41681s6, c2h4A0V, c29xA0L);
        }
        FbUserSession fbUserSession2 = this.A01;
        MigColorScheme migColorScheme2 = this.A05;
        InterfaceC875145m interfaceC875145m = this.A02;
        C4O c4o = this.A03;
        long j = c4o.A00;
        String str = c4o.A03;
        AbstractC165637oT.A1P(fbUserSession2, migColorScheme2, interfaceC875145m);
        C24750yX.A0G(function2A02, 7);
        C24668BjV c24668BjV3 = new C24668BjV();
        c24668BjV3.A01 = fbUserSession2;
        c24668BjV3.A04 = migColorScheme2;
        c24668BjV3.A03 = bSe;
        c24668BjV3.A02 = interfaceC875145m;
        c24668BjV3.A00 = j;
        c24668BjV3.A05 = str;
        c24668BjV3.A06 = function2A02;
        c24668BjV = c24668BjV3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c24668BjV2 = c24668BjV;
        return AbstractC165607oQ.A0Y(c24668BjV2, c41681s6, c2h4A0V, c29xA0L);
    }
}
