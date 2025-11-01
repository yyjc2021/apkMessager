package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BiY */
/* loaded from: classes6.dex */
public final class C24609BiY extends C1H4 {
    public FbUserSession A00;
    public BTS A01;
    public MigColorScheme A02;
    public String A03;
    public Function0 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        HT4 ht4A0J;
        PaginableList paginableListA0E;
        HT4 ht4;
        HT4 ht4A0J2;
        C24750yX.A0G(c479229a, 0);
        BTS bts = this.A01;
        ENZ enz = (ENZ) bts.A01;
        HT4 ht42 = (HT4) ((C112265Nr) enz).A04;
        if (ht42 == null || (ht4A0J = C18N.A0J(ht42, BCP.class, -1264809462, -129022500)) == null || (paginableListA0E = ht4A0J.A0E("apps_paginated", BOL.class, 1789544164)) == null) {
            C29Y c29y = C29X.A02;
            C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A01, 0);
            C41681s6 c41681s6 = c479229a.A06;
            return AbstractC165607oQ.A0Y(new C24887Bn2(this.A00, 3), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0P);
        }
        ImmutableList immutableList = paginableListA0E.list;
        C112265Nr c112265Nr = (C112265Nr) bts.A00;
        PaginableList paginableListA0E2 = (c112265Nr == null || (ht4 = (HT4) c112265Nr.A04) == null || (ht4A0J2 = C18N.A0J(ht4, BCP.class, -1264809462, -129022500)) == null) ? null : ht4A0J2.A0E("apps_paginated", BOL.class, 1789544164);
        int size = paginableListA0E.hasNextPage ? immutableList.size() + 3 : 0;
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, E3Z.A00(this, 48));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, E3Z.A00(this, 49));
        C27096Con c27096Con = new C27096Con(new C22368AkU(33, paginableListA0E2, c479229a, this, paginableListA0E), size);
        C29Y c29y2 = C29X.A02;
        C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(null, C0RG.A0C, function1A01), C0RG.A0N, function1A012), 12.0d, 0);
        C29979E3u c29979E3uA00 = C29979E3u.A00(paginableListA0E2, paginableListA0E, this, immutableList, 31);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s62);
        c29979E3uA00.invoke(c120895ms);
        C120985n1 c120985n1A01 = AnonymousClass657.A01(c41681s62, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z);
        C120905mt c120905mt = c120895ms.A01;
        C24750yX.A0G(enz, 29);
        C24750yX.A0G(c120905mt, 41);
        C38493INm c38493INm = new C38493INm();
        c38493INm.A01 = c120985n1A01;
        c38493INm.A00 = c29xA0I;
        c38493INm.A03 = c27096Con;
        c38493INm.A04 = enz;
        c38493INm.A05 = true;
        c38493INm.A07 = true;
        c38493INm.A08 = true;
        c38493INm.A09 = true;
        c38493INm.A06 = true;
        c38493INm.A02 = c120905mt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38493INm;
    }
}
