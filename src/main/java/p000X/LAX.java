package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.rtgql.graphqlsubscriptionssdk.GraphQLSubscriptionsSDKProvider;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class LAX {
    public final GraphQLSubscriptionsSDKProvider A00;
    public final C202109iP A01;
    public final C5FK A02;
    public final C5FH A03;
    public final InterfaceC873644t A04;

    public LAX(final FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        C5FK c5fk = (C5FK) C1C7.A05(fbUserSession, 69562);
        this.A02 = c5fk;
        C5FH c5fh = (C5FH) C1C7.A05(fbUserSession, 49639);
        this.A03 = c5fh;
        this.A01 = (C202109iP) AbstractC272018e.A05(69247);
        InterfaceC873644t interfaceC873644t = (InterfaceC873644t) AbstractC272018e.A05(66224);
        this.A04 = interfaceC873644t;
        MdM mdM = GraphQLSubscriptionsSDKProvider.Companion;
        this.A00 = new GraphQLSubscriptionsSDKProvider("Android", c5fk.A00, c5fh, new InterfaceC50848OfK(fbUserSession) { // from class: X.8z2
            public final FbUserSession A03;
            public final C273418w A01 = C273318u.A00(69244);
            public final C273418w A02 = C273318u.A00(69245);
            public final C273418w A00 = C273518x.A00(65635);

            {
                this.A03 = fbUserSession;
            }

            @Override // p000X.InterfaceC93444Ze
            public boolean Ac3(String str, String str2, boolean z) {
                return z;
            }

            @Override // p000X.InterfaceC93444Ze
            public double AkP(String str, String str2, double d) {
                return d;
            }

            @Override // p000X.InterfaceC93444Ze
            public boolean AqI(String str, boolean z) {
                long j;
                C24750yX.A0G(str, 0);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                int iHashCode = str.hashCode();
                if (iHashCode == -292270978) {
                    if (str.equals("graphQLSubscriptionsHideRoutingHint")) {
                        return false;
                    }
                    return z;
                }
                if (iHashCode != 166273376) {
                    if (iHashCode != 972558912 || !str.equals("logGraphQLSubscriptionODSCounter")) {
                        return z;
                    }
                    interfaceC90164IoA08 = (InterfaceC90164Io) ((C191078z5) this.A01.A00.get()).A01.A00.get();
                    j = 36314481063633376L;
                } else {
                    if (!str.equals("graphQLSubscriptionsDisableRetryStrategy")) {
                        return z;
                    }
                    j = 2342157490277458402L;
                }
                return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j);
            }

            @Override // p000X.InterfaceC93444Ze
            public int AqJ(String str, int i) {
                return i;
            }

            @Override // p000X.InterfaceC93444Ze
            public String AqK(String str, String str2) {
                boolean zA0V = C24750yX.A0V(str, str2);
                if (!str.equals("graphQLSubscriptionsSandboxUrl")) {
                    return str2;
                }
                C191068z4 c191068z4 = (C191068z4) C273418w.A0D(this.A02);
                C1BN.A0A();
                String strBGH = C273418w.A0B(c191068z4.A00).BGH(C1E9.A04);
                if (strBGH != null && (strBGH.length() == 0 || C24750yX.A0W("www.", zA0V ? 1 : 0, strBGH) || (strBGH = AbstractC10760Rg.A0Z("www.", strBGH)) != null)) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    hashSetA0x.add(AbstractC93724aA.A00(212));
                    hashSetA0x.add("www.intern.facebook.com");
                    hashSetA0x.add("www.prod.facebook.com");
                    hashSetA0x.add("www.workplace.com");
                    if (!hashSetA0x.contains(strBGH)) {
                        if (!AbstractC12100Xa.A15(new C03L(";").A04(C18O.A0k(C1CO.A08(), 36877658650313530L), 0), strBGH)) {
                            return strBGH;
                        }
                    }
                }
                return "";
            }

            @Override // p000X.InterfaceC93444Ze
            public int Att(String str, String str2, int i) {
                return i;
            }

            @Override // p000X.InterfaceC93444Ze
            public String BGN(final String str, String str2, String str3) {
                AbstractC93764aE.A13(str, str2, str3);
                if (str2.equals("logGraphQLSubscriptionEvents")) {
                    C0M4 c0m4 = this.A01.A00;
                    return C18N.A1X(AbstractC93744aC.A0L(((C191078z5) c0m4.get()).A01), 36314481063698913L) ? ((C191078z5) c0m4.get()).A00(str) : "";
                }
                if (!str2.equals("requestStreamLoggingContext")) {
                    return str3;
                }
                String strA19 = AbstractC165607oQ.A19(C1DO.A0A, C1CO.A08(), 36877431017243438L);
                C24750yX.A0C(strA19);
                C49082Ek c49082Ek = (C49082Ek) C273418w.A0D(this.A00);
                C49182Eu c49182EuA00 = C49202Ew.A00(C49082Ek.A00(c49082Ek.A00.A00(36878290011095933L), new InterfaceC162097iB() { // from class: X.8z3
                    @Override // p000X.InterfaceC162097iB
                    public final C49182Eu AgY(String str4) {
                        if ("subscription_migration_id".equals(str4)) {
                            return new C49182Eu(str);
                        }
                        return null;
                    }
                }, c49082Ek), "group");
                String string = c49182EuA00 != null ? c49182EuA00.toString() : "default";
                C24750yX.A0C(string);
                return ((C24750yX.A0W("group", 1, string) || "default".equals(string)) && strA19.length() != 0) ? AbstractC10760Rg.A0b(strA19, string, '_') : "";
            }
        }, interfaceC873644t);
    }
}
