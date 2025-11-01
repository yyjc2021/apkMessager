package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.graphservice.interfaces.PaginableList;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gzk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35716Gzk implements InterfaceC163857lA {
    public final /* synthetic */ C40588JKe A00;
    public final /* synthetic */ C34819Gft A01;

    public C35716Gzk(C40588JKe c40588JKe, C34819Gft c34819Gft) {
        this.A01 = c34819Gft;
        this.A00 = c40588JKe;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0276  */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [X.2jc, X.HT4, java.lang.Object] */
    @Override // p000X.InterfaceC163857lA
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cpm(C41681s6 c41681s6, ENZ enz, ImmutableMap immutableMap) {
        TriState triState;
        ImmutableList immutableListM410of;
        HT4 ht4A0J;
        C30691EaQ c30691EaQA0w;
        C31627Epq c31627Epq;
        PaginableList paginableListA0w;
        ImmutableList immutableList;
        C30691EaQ c30691EaQA0w2;
        C31627Epq c31627Epq2;
        C30691EaQ c30691EaQA0w3;
        C31627Epq c31627Epq3;
        C31626Epp c31626EppA0w;
        C31625Epo c31625EpoA0w;
        PaginableList paginableListA0w2;
        ImmutableList immutableList2;
        HT4 ht4A0F;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, enz);
        C34819Gft c34819Gft = this.A01;
        HT4 ht4 = (HT4) ((C112265Nr) enz).A04;
        C31628Epr c31628Epr = (ht4 == null || (ht4A0F = AbstractC165607oQ.A0F(ht4, C58462jc.class, 1853301564)) == null) ? null : (C31628Epr) ht4A0F.A0K(155813381, C31628Epr.class, -1217535116);
        int i = ((C112265Nr) enz).A02;
        boolean zIsEmpty = true;
        if (i == 2 && c31628Epr != null && c31628Epr.A0w() != null && (c30691EaQA0w3 = c31628Epr.A0w()) != null && (c31627Epq3 = (C31627Epq) c30691EaQA0w3.A0N(C31627Epq.class, 332737198)) != null && (c31626EppA0w = c31627Epq3.A0w()) != null && c31626EppA0w.getBooleanValue(-1244194300) != zA0Q && c31626EppA0w.A0w() != null && (c31625EpoA0w = c31626EppA0w.A0w()) != null && (paginableListA0w2 = c31625EpoA0w.A0w()) != null && (immutableList2 = paginableListA0w2.list) != null) {
            zIsEmpty = immutableList2.isEmpty();
        }
        c34819Gft.A08 = zIsEmpty;
        if (c31628Epr == null || (c30691EaQA0w2 = c31628Epr.A0w()) == null || (c31627Epq2 = (C31627Epq) c30691EaQA0w2.A0N(C31627Epq.class, 332737198)) == null) {
            triState = TriState.UNSET;
        } else {
            C31626Epp c31626EppA0w2 = c31627Epq2.A0w();
            triState = (c31626EppA0w2 == null || c31626EppA0w2.getBooleanValue(-1244194300) || c31626EppA0w2.A0w() == null) ? TriState.NO : TriState.YES;
        }
        TriState triState2 = TriState.UNSET;
        if (triState == triState2) {
            C6XW c6xw = (C6XW) C273418w.A0D(c34819Gft.A05);
            FbUserSession fbUserSession = c34819Gft.A01;
            C24750yX.A0G(fbUserSession, 0);
            triState = !C64B.A00(C6XW.A00(c6xw)).BRj(C64B.A01(fbUserSession, C5U1.A0J)) ? TriState.UNSET : c6xw.A02() ? TriState.YES : TriState.NO;
        }
        if (i == 2 && !enz.A01()) {
            C6XW c6xw2 = (C6XW) C273418w.A0D(c34819Gft.A05);
            FbUserSession fbUserSession2 = c34819Gft.A01;
            C24750yX.A0G(fbUserSession2, 0);
            if (triState == triState2) {
                C64B c64bA00 = C6XW.A00(c6xw2);
                C28061Ce c28061Ce = C5U1.A0J;
                C48c c48cEdit = C64B.A00(c64bA00).edit();
                c48cEdit.Co4(C64B.A01(fbUserSession2, c28061Ce));
                c48cEdit.commit();
            } else {
                c6xw2.A01(C18O.A1W(triState, TriState.YES));
            }
        }
        C31626Epp c31626EppA0w3 = null;
        if (c31628Epr != null && (c30691EaQA0w = c31628Epr.A0w()) != null && (c31627Epq = (C31627Epq) c30691EaQA0w.A0N(C31627Epq.class, 332737198)) != null && (c31626EppA0w3 = c31627Epq.A0w()) != null) {
            HT4 ht4A0J2 = C18N.A0J(c31626EppA0w3, C30689EaO.class, -1529815771, 2123111255);
            if (ht4A0J2 != null) {
                ht4A0J2.A0t(116076);
            }
            J68 j68 = (J68) AbstractC29061Hl.A06(c34819Gft.A01, 115569);
            Integer num = C0RG.A00;
            C31625Epo c31625EpoA0w2 = c31626EppA0w3.A0w();
            int size = (c31625EpoA0w2 == null || (paginableListA0w = c31625EpoA0w2.A0w()) == null || (immutableList = paginableListA0w.list) == null) ? 0 : immutableList.size();
            C24750yX.A0G(num, zA0Q ? 1 : 0);
            ((C40973Ja3) C273418w.A0D(j68.A01)).A03(num, j68.A06, 0, size, zA0Q ? 1 : 0);
        }
        C40588JKe c40588JKe = this.A00;
        if (c31626EppA0w3 == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            C31625Epo c31625EpoA0w3 = c31626EppA0w3.A0w();
            PaginableList paginableListA0w3 = c31625EpoA0w3 != null ? c31625EpoA0w3.A0w() : null;
            if (!c31626EppA0w3.getBooleanValue(-1244194300) && paginableListA0w3 != null) {
                ImmutableList.Builder builderA0j = ECG.A0j(c34819Gft.A01, 0);
                C4GG c4ggA0e = C18N.A0e(paginableListA0w3.list);
                while (c4ggA0e.hasNext()) {
                    builderA0j.add((Object) AbstractC165607oQ.A0H(AbstractC93734aB.A0V(c4ggA0e), C58462jc.class, -1771191971, -993756025));
                }
                ImmutableList immutableListA01 = C1C4.A01(builderA0j);
                ImmutableList.Builder builder = ImmutableList.builder();
                if (immutableMap == null || immutableMap.isEmpty()) {
                    builder.addAll(immutableListA01);
                } else {
                    C4GG c4ggA0e2 = C18N.A0e(immutableListA01);
                    while (c4ggA0e2.hasNext()) {
                        Object objA0S = ECF.A0S(c4ggA0e2);
                        C24750yX.A0F(objA0S);
                        C58462jc c58462jcA0K = C18N.A0K(objA0S, 1634011452, 157289253);
                        if (c58462jcA0K != null) {
                            String strA0m = c58462jcA0K.A0m();
                            if (immutableMap.containsKey(strA0m)) {
                                objA0S = immutableMap.get(strA0m);
                            }
                        }
                        builder.add(objA0S);
                    }
                }
                ImmutableList immutableListA0d = C18N.A0d(PaginableList.withMetadata(C1C4.A01(builder), paginableListA0w3).list);
                ImmutableList.Builder builder2 = ImmutableList.builder();
                C4GG c4ggA0e3 = C18N.A0e(immutableListA0d);
                while (c4ggA0e3.hasNext()) {
                    C58462jc c58462jcA0S = ECF.A0S(c4ggA0e3);
                    C24750yX.A0F(c58462jcA0S);
                    C24750yX.A0G(c58462jcA0S, zA0Q ? 1 : 0);
                    FSJ fsj = new FSJ();
                    fsj.A00 = c58462jcA0S;
                    C58462jc c58462jcA14 = c58462jcA0S.A14();
                    if (c58462jcA14 != null && (ht4A0J = C18N.A0J(c58462jcA14, C58462jc.class, -1599248542, -322879063)) != null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        C4GG c4ggA0e4 = C18N.A0e(ht4A0J.A0Z(-2031017509));
                        while (c4ggA0e4.hasNext()) {
                            sbA0k.append(AnonymousClass001.A0h(c4ggA0e4));
                            sbA0k.append(";");
                        }
                        C24750yX.A0C(sbA0k.toString());
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder2.add((Object) fsj);
                }
                ImmutableList.m410of();
                ImmutableList.m410of();
                ImmutableList immutableListBuild = builder2.build();
                C2N6.A07(immutableListBuild, "avatarStickers");
                C32978FgW c32978FgW = new C32978FgW();
                C2N6.A07(immutableListBuild, "avatarStickers");
                c32978FgW.A00 = immutableListBuild;
                c32978FgW.A02 = "";
                c32978FgW.A03 = "NO_TABS_CATEGORY";
                c32978FgW.A04 = "";
                c32978FgW.A01 = immutableListA0d;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                immutableListM410of = ImmutableList.m411of((Object) c32978FgW);
            }
        }
        C24750yX.A0C(immutableListM410of);
        C145286qN c145286qN = ((C145246qI) C273418w.A0D(c34819Gft.A06)).A03;
        C37774HxE c37774HxE = c40588JKe.A00;
        if (c145286qN == null) {
            return new C479929i();
        }
        EnumC46569MFw enumC46569MFwA01 = AbstractC41114JcN.A01(enz);
        C24750yX.A0C(enumC46569MFwA01);
        C7KZ c7kzA05 = c145286qN.A05(c41681s6, new KAC(0, enumC46569MFwA01, triState, c37774HxE, immutableListM410of), enz);
        c7kzA05.A01.A07 = new C479929i().makeShallowCopy();
        c7kzA05.A01.A06 = new C479929i().makeShallowCopy();
        C59F c59f = new C59F();
        c59f.A01 = 3;
        C59H c59hACS = c59f.ACS();
        C38682IUx c38682IUx = c7kzA05.A01;
        c38682IUx.A0D = c59hACS;
        c38682IUx.A0J = zA0Q;
        C41731sB c41731sB = ((AbstractC88894Cm) c7kzA05).A02;
        c38682IUx.A04 = c41731sB.A01(6.0f);
        c7kzA05.A01.A00 = c41731sB.A01(6.0f);
        c7kzA05.A01.A01 = c41731sB.A01(6.0f);
        c7kzA05.A01.A03 = c41731sB.A01(6.0f);
        c7kzA05.A01.A0I = false;
        C38682IUx c38682IUxA2N = c7kzA05.A2N();
        C24750yX.A0C(c38682IUxA2N);
        return c38682IUxA2N;
    }

    @Override // p000X.InterfaceC163857lA
    public /* bridge */ /* synthetic */ C1GB Cq1(C41681s6 c41681s6, Object obj) {
        C24750yX.A0G(c41681s6, 0);
        return Cpm(c41681s6, ENZ.A00(), (ImmutableMap) obj);
    }
}
