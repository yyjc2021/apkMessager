package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bcp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24254Bcp extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public ENZ A02;

    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00eb  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        PaginableList paginableListA0E;
        ImmutableList immutableListM410of;
        GraphQLResult graphQLResult;
        HT4 ht4;
        HT4 ht42;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(16422);
        FbUserSession fbUserSession = this.A00;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 131257);
        Object objA06 = AbstractC29061Hl.A06(fbUserSession, 83000);
        Object objA062 = AbstractC29061Hl.A06(fbUserSession, 83034);
        ENZ enz = this.A02;
        if (enz != null && (graphQLResult = enz.A02) != null && (ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03) != null && (ht42 = (HT4) ht4.A0U(C23678BHn.class, -982871056)) != null) {
            paginableListA0E = ht42.A0E("business_comm_item_parts_paginating", C23677BHm.class, -380730636);
            if (paginableListA0E == null || (immutableListM410of = paginableListA0E.list) == null) {
            }
            C48022MsF c48022MsF = new C48022MsF();
            c48022MsF.A01 = 20;
            c48022MsF.A02 = new DJ3(1);
            if (!immutableListM410of.isEmpty()) {
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A01)), C0RG.A01, 1.0f, 1);
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C29T c29t = C29T.A08;
                C29V c29v = C29V.A0B;
                MigColorScheme migColorScheme = this.A01;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                String strA08 = AbstractC480029j.A08(c2h4A0V, 2132030994);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                return AbstractC165607oQ.A0a(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22363AkO.A0K(null, EnumC45451zD.A04, 0), null, enumC49722Gy, c29v, null, C29T.A04, this.A01, null, AbstractC480029j.A08(c2h4A0V, 2132030993), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V, c29xA00);
            }
            C27096Con c27096Con = new C27096Con(new C22368AkU(44, c273418wA00, paginableListA0E, c48022MsF, c273418wA02), 0);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s62 = c479229a.A06;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
            AnonymousClass655.A02(anonymousClass655A0Y, immutableListM410of, E0V.A00, new C22608AoS(22, objA062, this, objA06));
            if (paginableListA0E != null && (paginableListA0E.isLoadingNext || paginableListA0E.hasNextPage)) {
                C22876At8 c22876At8A05 = C22877At9.A05(anonymousClass655A0Y.A00);
                c22876At8A05.A2P(36.0f);
                c22876At8A05.A2Q(this.A01);
                AnonymousClass655.A00(c22876At8A05.A2N(), anonymousClass655A0Y, null, false);
            }
            return new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, c27096Con, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        }
        paginableListA0E = null;
        immutableListM410of = ImmutableList.m410of();
        C48022MsF c48022MsF2 = new C48022MsF();
        c48022MsF2.A01 = 20;
        c48022MsF2.A02 = new DJ3(1);
        if (!immutableListM410of.isEmpty()) {
        }
    }
}
