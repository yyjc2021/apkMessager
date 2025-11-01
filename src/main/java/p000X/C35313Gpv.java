package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.Name;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.Gpv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35313Gpv implements InterfaceC36393HQs {
    public Context A00;
    public FbUserSession A01;

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0130 A[Catch: Exception -> 0x0151, Exception -> 0x0159, Exception -> 0x0166, TryCatch #1 {Exception -> 0x0159, blocks: (B:11:0x0042, B:15:0x0087, B:18:0x008c, B:20:0x0090, B:22:0x0096, B:24:0x00a6, B:25:0x00b3, B:27:0x00b9, B:30:0x00ce, B:32:0x00de, B:34:0x00e7, B:36:0x00f7, B:38:0x00fd, B:40:0x0105, B:42:0x010e, B:46:0x011e, B:48:0x0130, B:49:0x0140, B:50:0x014c, B:44:0x0114, B:52:0x0152, B:14:0x0082), top: B:64:0x0042, outer: #2 }] */
    @Override // p000X.InterfaceC36393HQs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        ImmutableList immutableListM410of;
        Object c0ak;
        C30980Ef7 c30980Ef7;
        C30979Ef6 c30979Ef6;
        String strA0t;
        C30976Ef3 c30976Ef3;
        String strA0l;
        Uri uriA04;
        String strA0t2;
        C34222GDf c34222GDf = (C34222GDf) obj;
        if (c34222GDf == null) {
            return ECI.A0U();
        }
        G4C g4cA00 = ((C32961Fg5) AbstractC29061Hl.A04(this.A00, this.A01, 99156)).A00(c34222GDf, "SuggestedAIsSectionDataSource");
        if (g4cA00 != null) {
            ImmutableList immutableList = g4cA00.A01;
            if (C0DB.A00(immutableList)) {
                EMV emv = EMV.A03;
                return new EMV(ImmutableList.m411of((Object) g4cA00), C0RG.A01, immutableList.size());
            }
        }
        try {
            Context context = this.A00;
            FbUserSession fbUserSession = this.A01;
            C18P.A1I(context, fbUserSession);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            try {
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A05(AbstractC22351AkC.A00(59), AbstractC165607oQ.A11());
                try {
                    c0ak = (GraphQLResult) AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30980Ef7.class, null, "AiGroupChatSuggestedQuery", null, "fbandroid", null, 1508215902, 0, 1736581638L, 1736581638L, false, true))).get();
                } catch (Throwable th) {
                    c0ak = new C0AK(th);
                }
                if (c0ak instanceof C0AK) {
                    c0ak = null;
                }
                GraphQLResult graphQLResult = (GraphQLResult) c0ak;
                if (graphQLResult != null && (c30980Ef7 = (C30980Ef7) ((AbstractC1519679d) graphQLResult).A03) != null && (c30979Ef6 = (C30979Ef6) c30980Ef7.A0L(-739557251, C30979Ef6.class, 1149067541)) != null) {
                    Iterator<E> it = AbstractC22354AkF.A0q(c30979Ef6, C30978Ef5.class, 1803995941).iterator();
                    while (it.hasNext()) {
                        C30977Ef4 c30977Ef4 = (C30977Ef4) ((C30978Ef5) it.next()).A0T(C30977Ef4.class, 1896875348);
                        if (c30977Ef4 != null) {
                            try {
                                C30975Ef2 c30975Ef2 = (C30975Ef2) c30977Ef4.A0L(-28707597, C30975Ef2.class, 583017939);
                                if (c30975Ef2 != null && (strA0t = c30975Ef2.A0t(-1383249261)) != null && (c30976Ef3 = (C30976Ef3) c30977Ef4.A0L(-2045132926, C30976Ef3.class, 1849253905)) != null && (strA0l = c30976Ef3.A0l()) != null) {
                                    C30976Ef3 c30976Ef32 = (C30976Ef3) c30977Ef4.A0L(-2045132926, C30976Ef3.class, 1849253905);
                                    if (c30976Ef32 == null || (strA0t2 = c30976Ef32.A0t(-174080651)) == null) {
                                        uriA04 = null;
                                        C1CP c1cpA0g = AbstractC22352AkD.A0g();
                                        c1cpA0g.A04(strA0t);
                                        c1cpA0g.A0S = new Name(strA0l);
                                        c1cpA0g.A20 = true;
                                        if (uriA04 != null) {
                                            ECI.A1S(c1cpA0g, uriA04.toString(), new C56662gH().A01());
                                        }
                                        builderA0x.add((Object) C30246EEu.A03(null, ClientDataSourceIdentifier.A0t, C51b.A0f, ECF.A11(c1cpA0g)));
                                    } else {
                                        try {
                                            uriA04 = C0C4.A04(strA0t2);
                                        } catch (Exception e) {
                                            C18960nH.A0I("AiSuggestionLoader", AbstractC10760Rg.A0Z("Failed to parse profile image URL: ", strA0t2), e);
                                        }
                                        C1CP c1cpA0g2 = AbstractC22352AkD.A0g();
                                        c1cpA0g2.A04(strA0t);
                                        c1cpA0g2.A0S = new Name(strA0l);
                                        c1cpA0g2.A20 = true;
                                        if (uriA04 != null) {
                                        }
                                        builderA0x.add((Object) C30246EEu.A03(null, ClientDataSourceIdentifier.A0t, C51b.A0f, ECF.A11(c1cpA0g2)));
                                    }
                                }
                            } catch (Exception e2) {
                                C18960nH.A0Q("AiSuggestionLoader", e2, "Error converting AI bot node to search result item");
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                C18960nH.A0Q("AiSuggestionLoader", e3, "Exception while loading AI suggestions");
            }
            immutableListM410of = C1C4.A01(builderA0x);
        } catch (Exception e4) {
            C18960nH.A0H("SuggestedAIsSectionDataSource", "Failure to fetch ai bots throws exception ", e4);
            immutableListM410of = ImmutableList.m410of();
        }
        G4C g4c = new G4C(EL0.A0W, immutableListM410of, null, "Suggested AIs", false);
        ((C32961Fg5) AbstractC29061Hl.A04(this.A00, this.A01, 99156)).A01(c34222GDf, g4c, "SuggestedAIsSectionDataSource");
        EMV emvA0Z = ECG.A0Z(ImmutableList.m411of((Object) g4c));
        C24750yX.A0F(emvA0Z);
        return emvA0Z;
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "SuggestedAIsSectionDataSource";
    }
}
