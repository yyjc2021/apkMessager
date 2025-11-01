package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.orca.R;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.EEj */
/* loaded from: classes7.dex */
public final class C30237EEj {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C31768EsK A0G;
    public GIR A0H;
    public C32747Fak A0I;
    public GQF A0J;
    public DataSourceIdentifier A0K;
    public HPM A0L;
    public C32831Fcy A0M;
    public C34436GRv A0N;
    public PrivacyContext A0O;
    public String A0P;
    public String A0Q;
    public Map A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public Context A0W;
    public InterfaceC76223ei A0X;
    public InterfaceC76223ei A0Y;
    public InterfaceC76223ei A0Z;
    public InterfaceC76223ei A0a;
    public String A0b;
    public boolean A0c;

    public static int A00(C30237EEj c30237EEj) {
        A01(c30237EEj);
        return AbstractC066106z.A00().hashCode();
    }

    public static final GDB A01(C30237EEj c30237EEj) {
        return (GDB) C273418w.A0D(c30237EEj.A03);
    }

    private final C30246EEu A02(C31768EsK c31768EsK, C32836Fd3 c32836Fd3, int i, boolean z) {
        DataSourceIdentifier dataSourceIdentifier;
        C478028m c478028m = (C478028m) C273418w.A0D(this.A0F);
        FbUserSession fbUserSession = this.A00;
        User userA04 = c478028m.A04(fbUserSession, c32836Fd3);
        RankingLoggingItem rankingLoggingItem = null;
        C30246EEu c30246EEuA03 = null;
        if (z || !userA04.A17.equals(((FbUserSessionImpl) fbUserSession).A02)) {
            C51b c51bA0t = i == 25 ? C51b.A0E : ECF.A0t(userA04);
            if (z) {
                dataSourceIdentifier = ClientDataSourceIdentifier.A0K;
                ImmutableList immutableListM410of = ImmutableList.m410of();
                String str = c32836Fd3.A0W;
                Double d = c32836Fd3.A03;
                rankingLoggingItem = new RankingLoggingItem(immutableListM410of, str, (float) (d != null ? d.doubleValue() : 0.0d));
            } else {
                dataSourceIdentifier = this.A0K;
            }
            c30246EEuA03 = C30246EEu.A03(rankingLoggingItem, dataSourceIdentifier, c51bA0t, userA04);
            if (c31768EsK != null) {
                c30246EEuA03.A01 = c31768EsK;
                return c30246EEuA03;
            }
        }
        return c30246EEuA03;
    }

    private final C1070651d A03() {
        return (C1070651d) C273418w.A0D(this.A06);
    }

    public static C1070651d A04(GDB gdb, C30237EEj c30237EEj, String str, int i) {
        gdb.A02("msys_srv", str, i);
        A07(c30237EEj);
        return c30237EEj.A03();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C31768EsK c31768EsK, C30237EEj c30237EEj, C32831Fcy c32831Fcy, boolean z, boolean z2, boolean z3, boolean z4) {
        List listA0x;
        ListIterator listIteratorA0z;
        List listA0t;
        C1070651d c1070651dA03;
        boolean z5;
        C1070651d c1070651dA032;
        ECH.A0R(c30237EEj.A0B);
        FbUserSession fbUserSession = c30237EEj.A00;
        boolean zA1X = C18N.A1X(C41321rL.A01(ECH.A0R(c30237EEj.A0B)), 36324149037323534L);
        String str = c32831Fcy.A02;
        if (zA1X) {
            listA0x = AbstractC93744aC.A0x(str, ",\\s+", 0);
            if (!listA0x.isEmpty()) {
                listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA0x, listIteratorA0z);
                        break;
                    }
                }
            }
            listA0t = C17700kr.A00;
        } else {
            listA0x = AbstractC93744aC.A0x(str, "\\s+", 0);
            if (!listA0x.isEmpty()) {
                listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA0x, listIteratorA0z);
                        break;
                    }
                }
            }
            listA0t = C17700kr.A00;
        }
        String[] strArrA1b = C18N.A1b(listA0t, 0);
        int i = c32831Fcy.A00;
        if (AbstractC34258GFc.A01(i)) {
            List list = c32831Fcy.A05;
            String strA0j = list != null ? C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list, null) : null;
            if (z || z2) {
                z5 = true;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C273418w.A0G(c30237EEj.A0D);
                int iA00 = A00(c30237EEj);
                A01(c30237EEj).A02("msys_srv", "load_sdk_universal", iA00);
                A07(c30237EEj);
                if (!c30237EEj.A0S) {
                    c30237EEj.A0V = ((C118565i9) C273418w.A0D(c30237EEj.A09)).A00(c30237EEj.A00);
                    c30237EEj.A0S = true;
                }
                c1070651dA032 = c30237EEj.A03();
                if (c1070651dA032 == null) {
                    int length = strArrA1b.length;
                    List listAsList = Arrays.asList(Arrays.copyOf(strArrA1b, length));
                    boolean z6 = c32831Fcy.A0D;
                    boolean z7 = c32831Fcy.A08;
                    boolean z8 = c32831Fcy.A06;
                    Integer numValueOf = AbstractC93754aD.A1Y(ECH.A0R(c30237EEj.A0B).A04) ^ true ? Integer.valueOf(i) : null;
                    ECH.A0R(c30237EEj.A0B);
                    boolean z9 = z2;
                    if (c32831Fcy.A00 != C2B8.A0S.A00()) {
                        z9 = true;
                    }
                    boolean z10 = c32831Fcy.A0G;
                    boolean z11 = c30237EEj.A0V;
                    ECH.A0R(c30237EEj.A0B);
                    boolean zA1X2 = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341444133133219L);
                    boolean zA08 = ECH.A0R(c30237EEj.A0B).A08();
                    boolean zA1X3 = C18N.A1X(C41321rL.A01(ECH.A0R(c30237EEj.A0B)), 36324149036668169L);
                    boolean zA1X4 = C18N.A1X(C41321rL.A01(ECH.A0R(c30237EEj.A0B)), 36324149036930315L);
                    boolean zA1a = ECJ.A1a(ECH.A0R(c30237EEj.A0B));
                    boolean zA1X5 = C18N.A1X(C41321rL.A01(ECH.A0R(c30237EEj.A0B)), 36324149037389071L);
                    ECH.A0R(c30237EEj.A0B);
                    boolean z12 = C18N.A1X(C1CO.A03(), 72342058311884968L) && !C18N.A1X(C1CO.A03(), 72342058312605870L);
                    ECH.A0R(c30237EEj.A0B);
                    if (C18N.A1X(C1CO.A03(), 72341615931039031L)) {
                        ECH.A0R(c30237EEj.A0B);
                        boolean z13 = length >= C18N.A08(C1CO.A03(), 72623090908071176L);
                        ECH.A0R(c30237EEj.A0B);
                        double dAkJ = ((MobileConfigUnsafeContext) C1CO.A03()).AkJ(73186040861688071L);
                        ECH.A0R(c30237EEj.A0B);
                        boolean zA1X6 = C18N.A1X(C1CO.A03(), 72341615931694394L);
                        ECH.A0R(c30237EEj.A0B);
                        int iA08 = C18N.A08(C1CO.A03(), 72623090908333322L);
                        ECH.A0R(c30237EEj.A0B);
                        boolean zA1X7 = C18N.A1X(C1CO.A03(), 72341615931825468L);
                        boolean z14 = ((C118565i9) C273418w.A0D(c30237EEj.A09)).A04;
                        C43383KeV c43383KeV = new C43383KeV(c30237EEj, c32831Fcy, "load_sdk_universal", iA00, 1);
                        if (c30237EEj.A0M != null) {
                            C35651Gxa c35651Gxa = new C35651Gxa(c31768EsK, c30237EEj, str, c43383KeV, z4, z, z2, z3);
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1070651dA032, 0);
                            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                            int iA002 = AbstractC62092re.A00(c35651Gxa, c1070751eA07, "loadSdkQuerySearchAndroidMessengerUniversal");
                            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C59110TiN(c1070751eA07, c1070651dA032, numValueOf, listAsList, str, strA0j, arrayListA0t, dAkJ, iA002, iA08, z6, z7, z8, false, z5, z9, true, z10, z11, zA1X2, zA08, zA1X3, zA1X4, zA1a, zA1X5, z12, z13, false, zA1X6, zA1X7, z14), false), iA002);
                            int iA003 = A00(c30237EEj);
                            A01(c30237EEj).A02("msys_srv", "load_ranking", iA003);
                            c1070651dA03 = c30237EEj.A03();
                            if (c1070651dA03 != null) {
                                return;
                            }
                            C32831Fcy c32831Fcy2 = c30237EEj.A0M;
                            if (c32831Fcy2 != null) {
                                String str2 = c32831Fcy2.A02;
                                C35632Gwh c35632Gwh = new C35632Gwh(iA003, 2, c30237EEj);
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c1070651dA03, 0);
                                C1070751e c1070751eA072 = AbstractC62092re.A07(interfaceExecutorC879147rA0P2);
                                int iA004 = AbstractC62092re.A00(c35632Gwh, c1070751eA072, "loadMessageSearchQuerySectionRanking");
                                C18N.A1U(C18P.A1V(c1070751eA072, interfaceExecutorC879147rA0P2, new C35648Gwx(c1070651dA03, c1070751eA072, str2, iA004, 2), false), iA004);
                                return;
                            }
                        }
                    }
                } else {
                    int iA0032 = A00(c30237EEj);
                    A01(c30237EEj).A02("msys_srv", "load_ranking", iA0032);
                    c1070651dA03 = c30237EEj.A03();
                    if (c1070651dA03 != null) {
                    }
                }
            } else {
                z5 = false;
                if (z3) {
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                C273418w.A0G(c30237EEj.A0D);
                int iA005 = A00(c30237EEj);
                A01(c30237EEj).A02("msys_srv", "load_sdk_universal", iA005);
                A07(c30237EEj);
                if (!c30237EEj.A0S) {
                }
                c1070651dA032 = c30237EEj.A03();
                if (c1070651dA032 == null) {
                }
            }
        } else if (i == 5 || i == 11) {
            int iA006 = A00(c30237EEj);
            A01(c30237EEj).A02("msys_srv", "load_sdk_omnipicker", iA006);
            C1070651d c1070651dA033 = c30237EEj.A03();
            if (c1070651dA033 != null) {
                List listAsList2 = Arrays.asList(Arrays.copyOf(strArrA1b, strArrA1b.length));
                boolean z15 = c32831Fcy.A0D;
                boolean z16 = c32831Fcy.A08;
                boolean z17 = c32831Fcy.A07;
                boolean z18 = c32831Fcy.A06;
                boolean zA082 = ECH.A0R(c30237EEj.A0B).A08();
                boolean zA1a2 = ECJ.A1a(ECH.A0R(c30237EEj.A0B));
                if (c30237EEj.A0M != null) {
                    c1070651dA033.A01(new C35654Gxd(c31768EsK, c30237EEj, str, iA006, 1, z2, z3, z4), listAsList2, str, z15, z16, z17, z18, false, true, zA082, zA1a2);
                    int iA00322 = A00(c30237EEj);
                    A01(c30237EEj).A02("msys_srv", "load_ranking", iA00322);
                    c1070651dA03 = c30237EEj.A03();
                    if (c1070651dA03 != null) {
                    }
                }
            }
        } else {
            C2B8 c2b8 = c32831Fcy.A01;
            if (c2b8 == C2B8.A03) {
                int iA007 = A00(c30237EEj);
                A01(c30237EEj).A02("msys_srv", "load_sdk_bcf", iA007);
                C1070651d c1070651dA034 = c30237EEj.A03();
                if (c1070651dA034 != null) {
                    List listAsList3 = Arrays.asList(Arrays.copyOf(strArrA1b, strArrA1b.length));
                    ECH.A0R(c30237EEj.A0B);
                    boolean zA00 = AbstractC33311FnR.A00(c2b8);
                    boolean zA1a3 = ECJ.A1a(ECH.A0R(c30237EEj.A0B));
                    if (c30237EEj.A0M != null) {
                        c1070651dA034.A00(new C35654Gxd(c31768EsK, c30237EEj, str, iA007, 0, z2, z3, z4), listAsList3, str, false, true, zA00, zA1a3);
                        int iA003222 = A00(c30237EEj);
                        A01(c30237EEj).A02("msys_srv", "load_ranking", iA003222);
                        c1070651dA03 = c30237EEj.A03();
                        if (c1070651dA03 != null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O("param");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:747:0x0710, code lost:
    
        p000X.C24750yX.A0O("param");
     */
    /* JADX WARN: Code restructure failed: missing block: B:748:0x0714, code lost:
    
        p000X.C24750yX.A0O(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:767:0x0199, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:422:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0576 A[PHI: r2 r3
      0x0576: PHI (r2v21 ??) = (r2v20 ??), (r2v27 ??), (r2v31 ??), (r2v16 ??), (r2v16 ??), (r2v16 ??), (r2v16 ??) binds: [B:672:0x0574, B:660:0x054b, B:625:0x04d3, B:538:0x02ee, B:539:0x02f0, B:496:0x01d5, B:497:0x01d7] A[DONT_GENERATE, DONT_INLINE]
      0x0576: PHI (r3v17 X.EEu) = (r3v16 X.EEu), (r3v31 X.EEu), (r3v43 X.EEu), (r3v121 X.EEu), (r3v121 X.EEu), (r3v142 X.EEu), (r3v142 X.EEu) binds: [B:672:0x0574, B:660:0x054b, B:625:0x04d3, B:538:0x02ee, B:539:0x02f0, B:496:0x01d5, B:497:0x01d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:689:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x0710 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:776:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v16, types: [X.ELV] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [X.HSd] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27, types: [X.HSd] */
    /* JADX WARN: Type inference failed for: r2v28, types: [X.EL0] */
    /* JADX WARN: Type inference failed for: r2v29, types: [X.EL0] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [X.HSd] */
    /* JADX WARN: Type inference failed for: r2v32, types: [X.EL0] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(C31768EsK c31768EsK, C30237EEj c30237EEj, ImmutableList immutableList, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) throws NumberFormatException {
        Integer numValueOf;
        C1070651d c1070651dA03;
        String str2;
        PrivacyContext privacyContext;
        MailboxCallback gx6;
        EEv eEv;
        boolean z6;
        C31768EsK c31768EsK2;
        String str3;
        EnumC32535FOl enumC32535FOlValueOf;
        int i;
        C30246EEu c30246EEuA02;
        DataSourceIdentifier dataSourceIdentifier;
        RankingLoggingItem rankingLoggingItem;
        ImmutableList.Builder builder;
        Integer numA0e;
        Integer numA0e2;
        String str4;
        C32831Fcy c32831Fcy;
        boolean zA02;
        EEv eEv2;
        C32714FZv c32714FZv;
        boolean z7 = c30237EEj.A0U;
        ImmutableList.Builder builder2 = ImmutableList.builder();
        int size = immutableList.size();
        int i2 = 0;
        String str5 = null;
        while (true) {
            int i3 = i2;
            if (i3 < size) {
                C32836Fd3 c32836Fd3 = (C32836Fd3) immutableList.get(i3);
                String str6 = c32836Fd3.A0b;
                String strA00 = AbstractC33301FnH.A00(str6);
                if (strA00 == null) {
                    strA00 = "";
                }
                ?? elv = new ELV(strA00);
                if (c32836Fd3.A01 == -1) {
                    z6 = true;
                    if (c31768EsK != null) {
                        ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A0K;
                        String str7 = c31768EsK.A07;
                        String str8 = c31768EsK.A05;
                        int i4 = c31768EsK.A03;
                        String str9 = c31768EsK.A06;
                        int i5 = c31768EsK.A00;
                        List list = c31768EsK.A01;
                        boolean z8 = c31768EsK.A02;
                        AbstractC22360AkL.A0x(0, 1, str7, str8, str9);
                        C24750yX.A0G(list, 6);
                        c31768EsK2 = new C31768EsK(clientDataSourceIdentifier, str7, str8, str9, list, i4, i5, z8);
                    } else {
                        c31768EsK2 = null;
                    }
                } else {
                    z6 = false;
                    c31768EsK2 = c31768EsK;
                }
                if (c30237EEj.A0M != null) {
                    FbUserSession fbUserSession = c30237EEj.A00;
                    if (i2 == 0 && c32836Fd3.A0a != null && z2) {
                        C41321rL c41321rLA0R = ECH.A0R(c30237EEj.A0B);
                        C24750yX.A0G(fbUserSession, 0);
                        if (C41321rL.A00(c41321rLA0R).A0p() && C18N.A1X(C1CO.A08(), 36321052374615176L)) {
                            if (!z6) {
                                boolean z9 = c32836Fd3.A0a != null;
                                C32831Fcy c32831Fcy2 = c30237EEj.A0M;
                                if (c32831Fcy2 != null) {
                                    if (c32831Fcy2.A01 == C2B8.A0S && (c32714FZv = (C32714FZv) C273418w.A0D(c30237EEj.A0C)) != null) {
                                        C32831Fcy c32831Fcy3 = c30237EEj.A0M;
                                        if (c32831Fcy3 != null) {
                                            String str10 = c32831Fcy3.A02;
                                            C24750yX.A0G(str10, 0);
                                            c32714FZv.A02.postValue(new C23941BRs(str10, z9 ? 268435460 : 268435459, 3));
                                            str3 = c32836Fd3.A0b;
                                            if (str3 == null) {
                                            }
                                            enumC32535FOlValueOf = EnumC32535FOl.valueOf(AbstractC93754aD.A0t(str3));
                                            if (c32836Fd3.A0a != null) {
                                                str4 = c32836Fd3.A0e;
                                                if (str4 == null) {
                                                }
                                                c32831Fcy = c30237EEj.A0M;
                                                if (c32831Fcy != null) {
                                                }
                                            }
                                            i = c32836Fd3.A00;
                                            if (i != 1) {
                                                c30246EEuA02 = c30237EEj.A02(c31768EsK2, c32836Fd3, c32836Fd3.A00, z6);
                                                EL0 el0 = elv;
                                                if (z6) {
                                                }
                                                elv = el0;
                                                if (c30246EEuA02 == null) {
                                                }
                                            }
                                            i2++;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        str3 = c32836Fd3.A0b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        try {
                            enumC32535FOlValueOf = EnumC32535FOl.valueOf(AbstractC93754aD.A0t(str3));
                        } catch (IllegalArgumentException e) {
                            AbstractC19000nL.A04("msys_srv", "Failed to parse server section analytics name", e);
                            enumC32535FOlValueOf = null;
                        }
                        if (c32836Fd3.A0a != null && c32836Fd3.A0e != null) {
                            str4 = c32836Fd3.A0e;
                            if (str4 == null) {
                                str4 = "";
                            }
                            c32831Fcy = c30237EEj.A0M;
                            if (c32831Fcy != null) {
                                String str11 = !c32831Fcy.A0J ? c32836Fd3.A0Z : null;
                                if (C24750yX.areEqual(str5, EnumC32532FOi.A04._loggingName)) {
                                    boolean zA01 = AbstractC123785sD.A01(fbUserSession, z7);
                                    C32831Fcy c32831Fcy4 = c30237EEj.A0M;
                                    if (c32831Fcy4 != null) {
                                        if (c32831Fcy4.A00 != AbstractC33070FjS.A00(C0RG.A04)) {
                                            if (zA01) {
                                                eEv2 = HRS.A01;
                                            } else if (z5) {
                                                eEv2 = HRS.A00;
                                            }
                                            builder2.add((Object) eEv2);
                                        } else {
                                            if (zA01) {
                                                C34436GRv c34436GRv = c30237EEj.A0N;
                                                if (C18N.A1X(C41321rL.A01(ECH.A0R(c34436GRv.A00)), 36320652933677701L) || C34436GRv.A01(c34436GRv)) {
                                                    if (C18N.A1X(C41321rL.A01(ECH.A0R(c34436GRv.A00)), 36320652933677701L) && !C34436GRv.A01(c34436GRv)) {
                                                        zA02 = C34436GRv.A03(c34436GRv);
                                                    } else if (!C34436GRv.A01(c34436GRv) || C18N.A1X(C41321rL.A01(ECH.A0R(c34436GRv.A00)), 36320652933677701L)) {
                                                        if (!C34436GRv.A03(c34436GRv) || !C34436GRv.A02(c34436GRv)) {
                                                        }
                                                        builder2.add((Object) eEv2);
                                                    } else {
                                                        zA02 = C34436GRv.A02(c34436GRv);
                                                    }
                                                    if (!zA02) {
                                                    }
                                                    builder2.add((Object) eEv2);
                                                }
                                                eEv2 = HRS.A01;
                                                builder2.add((Object) eEv2);
                                            }
                                            if (z5) {
                                            }
                                        }
                                    }
                                }
                                String str12 = elv.A00;
                                EL0 el02 = AbstractC18130li.A0V(str12, "media", false) ? EL0.A0t : elv;
                                String str13 = c32836Fd3.A0e;
                                if (str13 == null) {
                                    str13 = "";
                                }
                                builder2.add((Object) new EEv(el02, enumC32535FOlValueOf, G3Q.A00(AbstractC18130li.A0V(str12, "media", false) ? EL0.A0t : elv, AbstractC33314FnU.A00(str12), str13, str11), null, null));
                                str5 = str4;
                            }
                        }
                        i = c32836Fd3.A00;
                        if (i != 1 || i == 2) {
                            c30246EEuA02 = c30237EEj.A02(c31768EsK2, c32836Fd3, c32836Fd3.A00, z6);
                            EL0 el03 = elv;
                            if (z6) {
                                el03 = EL0.A0L;
                            }
                            elv = el03;
                            if (c30246EEuA02 == null) {
                                builder2.add((Object) EEv.A00(elv, enumC32535FOlValueOf, c30246EEuA02));
                            }
                        } else {
                            String str14 = "threadTranscription";
                            if (i == 3) {
                                Integer num = c32836Fd3.A08;
                                if (num != null && num.intValue() != 0) {
                                    C2M9 c2m9A00 = ((C2M8) C273418w.A0D(c30237EEj.A0E)).A00(num.intValue());
                                    if ((c2m9A00 == C2M9.A02 || c2m9A00 == C2M9.A0L) && c32836Fd3.A0g && c32836Fd3.A0d != null) {
                                        c30246EEuA02 = c30237EEj.A02(c31768EsK2, c32836Fd3, c32836Fd3.A00, z6);
                                        EL0 el04 = elv;
                                        if (z6) {
                                            el04 = EL0.A0L;
                                        }
                                        elv = el04;
                                        if (c30246EEuA02 == null) {
                                        }
                                    } else {
                                        GQF gqf = c30237EEj.A0J;
                                        if (gqf != null) {
                                            ThreadSummary threadSummaryA02 = gqf.A02(c32836Fd3);
                                            if (threadSummaryA02 != null) {
                                                C51b c51bA01 = C1070551c.A01(threadSummaryA02);
                                                if (z6) {
                                                    dataSourceIdentifier = ClientDataSourceIdentifier.A0K;
                                                    ImmutableList immutableListM410of = ImmutableList.m410of();
                                                    String str15 = c32836Fd3.A0W;
                                                    Double d = c32836Fd3.A03;
                                                    rankingLoggingItem = new RankingLoggingItem(immutableListM410of, str15, (float) (d != null ? d.doubleValue() : 0.0d));
                                                } else {
                                                    dataSourceIdentifier = c30237EEj.A0K;
                                                    rankingLoggingItem = null;
                                                }
                                                c30246EEuA02 = C30246EEu.A00(rankingLoggingItem, threadSummaryA02, dataSourceIdentifier, c51bA01);
                                                if (c31768EsK2 != null) {
                                                    c30246EEuA02.A01 = c31768EsK2;
                                                }
                                                if (z6) {
                                                    elv = threadSummaryA02.A0i.A15() ? EL0.A0P : EL0.A0M;
                                                }
                                                elv = (InterfaceC36423HSd) elv;
                                                builder2.add((Object) EEv.A00(elv, enumC32535FOlValueOf, c30246EEuA02));
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (i == 4) {
                                    c30246EEuA02 = C30246EEu.A03(null, z6 ? ClientDataSourceIdentifier.A0K : c30237EEj.A0K, C51b.A0U, ((C478028m) C273418w.A0D(c30237EEj.A0F)).A04(fbUserSession, c32836Fd3));
                                    if (c31768EsK2 != null) {
                                        c30246EEuA02.A01 = c31768EsK2;
                                    }
                                    if (z6) {
                                        elv = EL0.A0O;
                                    }
                                    elv = (InterfaceC36423HSd) elv;
                                } else if (i == 5) {
                                    Long l = c32836Fd3.A0E;
                                    long jLongValue = l != null ? l.longValue() : 0L;
                                    String str16 = c32836Fd3.A0S;
                                    str14 = "messageTranscription";
                                    if (str16 == null || str16.length() == 0) {
                                        C32747Fak c32747Fak = c30237EEj.A0I;
                                        if (c32747Fak != null) {
                                            ThreadSummary threadSummaryA022 = c32747Fak.A04.A02(c32836Fd3);
                                            if (threadSummaryA022 != null) {
                                                int iA0A = (int) AbstractC93754aD.A0A(c32836Fd3.A0E);
                                                String strA0r = AbstractC22360AkL.A0r(AbstractC93744aC.A06(c32747Fak.A01), iA0A, R.plurals._name_removed__res_0x7f12007f);
                                                C24750yX.A0C(strA0r);
                                                if (iA0A > 1) {
                                                    C273418w.A0G(c32747Fak.A03);
                                                    if (!C18N.A1X(AbstractC93734aB.A0o(c32747Fak.A00, 0), 72341615931825468L)) {
                                                        strA0r = c32836Fd3.A0c;
                                                    }
                                                    G60 g60 = new G60();
                                                    g60.A00 = 0;
                                                    C51b c51bA012 = ECH.A0R(c32747Fak.A03).A0F(c32747Fak.A00) ? C51b.A0K : C1070551c.A01(threadSummaryA022);
                                                    g60.A03 = c51bA012;
                                                    C2N6.A07(c51bA012, "resultType");
                                                    g60.A02 = threadSummaryA022;
                                                    g60.A05 = Integer.valueOf(i2);
                                                    g60.A08 = strA0r;
                                                    c30246EEuA02 = C30246EEu.A02(null, z6 ? ClientDataSourceIdentifier.A0K : c30237EEj.A0K, C51b.A0K, new MessageSearchThreadModel(g60));
                                                    if (c31768EsK2 != null) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (jLongValue > 1) {
                                            ECH.A0R(c30237EEj.A0B);
                                            if (C18N.A1X(C1CO.A05(fbUserSession), 72341615931825468L)) {
                                            }
                                        }
                                        C32747Fak c32747Fak2 = c30237EEj.A0I;
                                        if (c32747Fak2 != null) {
                                            C24750yX.A0G(str, 1);
                                            ThreadSummary threadSummaryA023 = c32747Fak2.A04.A02(c32836Fd3);
                                            if (threadSummaryA023 != null) {
                                                ThreadKey threadKey = threadSummaryA023.A0i;
                                                String strA03 = C24750yX.A03(threadKey);
                                                List listA0w = C18O.A0w(strA03, ":", 0);
                                                if (listA0w.size() == 2 && AbstractC18180ln.A0g(C18N.A0w(listA0w, 1)) != null) {
                                                    strA03 = C18N.A0w(listA0w, 1);
                                                }
                                                String str17 = c32836Fd3.A0c;
                                                String str18 = c32836Fd3.A0M;
                                                if ((str18 == null || !AbstractC18130li.A0V(str18, "fts message search", false)) && !threadKey.A15()) {
                                                    String str19 = c32836Fd3.A0R;
                                                    String str20 = c32836Fd3.A0Q;
                                                    builder = ImmutableList.builder();
                                                    if (str19 != null && str19.length() != 0 && str20 != null && str20.length() != 0) {
                                                        String[] strArrA1b = C18N.A1b(C18O.A0w(AbstractC93744aC.A0r(str19), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0), 0);
                                                        String[] strArrA1b2 = C18N.A1b(C18O.A0w(AbstractC93744aC.A0r(str20), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0), 0);
                                                        int length = strArrA1b.length;
                                                        for (int i6 = 0; i6 < length; i6++) {
                                                            if (i6 < strArrA1b2.length && (numA0e = AbstractC18180ln.A0e(strArrA1b2[i6])) != null) {
                                                                int iIntValue = numA0e.intValue();
                                                                Integer numA0e3 = AbstractC18180ln.A0e(strArrA1b[i6]);
                                                                if (numA0e3 != null) {
                                                                    builder.add((Object) new MessageSearchMatchRangesModel(iIntValue, numA0e3.intValue()));
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    String str21 = c32836Fd3.A0R;
                                                    builder = ImmutableList.builder();
                                                    if (str21 != null && str21.length() != 0) {
                                                        int i7 = 0;
                                                        String[] strArrA1b3 = C18N.A1b(C18O.A0w(AbstractC93744aC.A0r(str21), " ", 0), 0);
                                                        int length2 = strArrA1b3.length;
                                                        int iA00 = AbstractC066407c.A00(0, length2 - 1, 3);
                                                        if (iA00 >= 0) {
                                                            while (true) {
                                                                Integer numA0e4 = AbstractC18180ln.A0e(strArrA1b3[i7]);
                                                                if (numA0e4 != null && numA0e4.intValue() == 5 && i7 + 3 < length2 && (numA0e2 = AbstractC18180ln.A0e(strArrA1b3[i7 + 3])) != null) {
                                                                    int iIntValue2 = numA0e2.intValue();
                                                                    Integer numA0e5 = AbstractC18180ln.A0e(strArrA1b3[i7 + 2]);
                                                                    if (numA0e5 != null) {
                                                                        builder.add((Object) new MessageSearchMatchRangesModel(iIntValue2, numA0e5.intValue()));
                                                                    }
                                                                }
                                                                if (i7 != iA00) {
                                                                    i7 += 3;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                ImmutableList immutableListA01 = C1C4.A01(builder);
                                                if (immutableListA01.size() == 0) {
                                                    ImmutableList.Builder builder3 = ImmutableList.builder();
                                                    if (str17 != null) {
                                                        String strA1B = AbstractC93734aB.A1B(AbstractC165637oT.A0y(c32747Fak2.A02.A00), str17);
                                                        String strA1B2 = AbstractC93734aB.A1B(AbstractC165637oT.A0y(c32747Fak2.A02.A00), str);
                                                        int i8 = 0;
                                                        do {
                                                            int iA08 = AbstractC18130li.A08(strA1B, strA1B2, i8, false);
                                                            if (iA08 != -1) {
                                                                builder3.add((Object) new MessageSearchMatchRangesModel(strA1B2.length(), iA08));
                                                                i8 = iA08 + 1;
                                                            }
                                                        } while (i8 != -1);
                                                    }
                                                    immutableListA01 = C1C4.A01(builder3);
                                                }
                                                Boolean bool = Boolean.FALSE;
                                                String str22 = c32836Fd3.A0S;
                                                String str23 = str22 != null ? str22 : "";
                                                C51b c51bA013 = C1070551c.A01(threadSummaryA023);
                                                C2N6.A07(c51bA013, "resultType");
                                                C2N6.A07(strA03, "threadKey");
                                                Long l2 = c32836Fd3.A0F;
                                                c30246EEuA02 = C30246EEu.A01(null, z6 ? ClientDataSourceIdentifier.A0K : c30237EEj.A0K, C51b.A0K, new MessageSearchMessageModel(threadSummaryA023, c51bA013, immutableListA01, bool, null, null, str17, "", str23, null, null, null, null, null, strA03, l2 != null ? AbstractC93734aB.A07(l2.longValue()) : 0L, false));
                                                if (c31768EsK2 != null) {
                                                }
                                            }
                                        }
                                    }
                                } else if (i != 16) {
                                    if (i != 17) {
                                        switch (i) {
                                            case 12:
                                            case 13:
                                            case 14:
                                                break;
                                            default:
                                                switch (i) {
                                                    case 22:
                                                        if (c30237EEj.A0J != null) {
                                                            String str24 = c32836Fd3.A0e;
                                                            C24750yX.A0K(str24, "null cannot be cast to non-null type kotlin.String");
                                                            String str25 = c32836Fd3.A0d;
                                                            if (str25 != null) {
                                                                long j = Long.parseLong(str25);
                                                                if (Long.valueOf(j) != null) {
                                                                    Integer num2 = C0RG.A01;
                                                                    C18P.A1I(str24, num2);
                                                                    G3O g3o = new G3O();
                                                                    g3o.A03 = str24;
                                                                    g3o.A01 = num2;
                                                                    g3o.A02 = "";
                                                                    g3o.A00 = j;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    c30246EEuA02 = C30246EEu.A04(g3o, c30237EEj.A0K, C51b.A03);
                                                                    if (c31768EsK2 != null) {
                                                                        ClientDataSourceIdentifier clientDataSourceIdentifier2 = ClientDataSourceIdentifier.A0v;
                                                                        String str26 = c31768EsK2.A07;
                                                                        String str27 = c31768EsK2.A05;
                                                                        int i9 = c31768EsK2.A03;
                                                                        String str28 = c31768EsK2.A06;
                                                                        int i10 = c31768EsK2.A00;
                                                                        List list2 = c31768EsK2.A01;
                                                                        boolean z10 = c31768EsK2.A02;
                                                                        C24750yX.A0I(str26, str27);
                                                                        C18O.A1O(str28, 3, list2);
                                                                        c30246EEuA02.A01 = new C31768EsK(clientDataSourceIdentifier2, str26, str27, str28, list2, i9, i10, z10);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    break;
                                                                }
                                                            } else {
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                    case 24:
                                                        c30246EEuA02 = c30237EEj.A02(c31768EsK2, c32836Fd3, c32836Fd3.A00, z6);
                                                        if (str6 == null) {
                                                            str6 = "";
                                                        }
                                                        elv = new ELV(str6);
                                                        if (c30246EEuA02 == null) {
                                                        }
                                                        break;
                                                }
                                        }
                                    } else if (str6 != null) {
                                        boolean z11 = AbstractC18130li.A0V(str6, "unjoined", false) ^ true;
                                        String str29 = c32836Fd3.A0K;
                                        if (str29 != null) {
                                            C2MQ c2mqA0U = ECG.A0U(ThreadKey.A09(Long.parseLong(str29)));
                                            c2mqA0U.A2W = z11;
                                            Long l3 = c32836Fd3.A0B;
                                            c2mqA0U.A06 = l3 != null ? l3.longValue() : 0L;
                                            c2mqA0U.A1s = c32836Fd3.A0e;
                                            c2mqA0U.A0c = EnumC28011By.A0F;
                                            String str30 = c32836Fd3.A0V;
                                            if (str30 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            Uri uriA04 = null;
                                            try {
                                                uriA04 = C0C4.A04(str30);
                                            } catch (SecurityException | UnsupportedOperationException unused) {
                                            }
                                            c2mqA0U.A0S = uriA04;
                                            c2mqA0U.A1k = c32836Fd3.A0c;
                                            ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0U);
                                            c30246EEuA02 = C30246EEu.A00(null, threadSummaryA0q, c30237EEj.A0K, C1070551c.A01(threadSummaryA0q));
                                            if (c31768EsK2 != null) {
                                                c30246EEuA02.A01 = c31768EsK2;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                builder2.add((Object) EEv.A00(elv, enumC32535FOlValueOf, c30246EEuA02));
                            }
                        }
                        i2++;
                    }
                    throw C0RU.createAndThrow();
                }
            } else {
                C32831Fcy c32831Fcy5 = c30237EEj.A0M;
                if (c32831Fcy5 != null) {
                    if (c32831Fcy5.A00 == AbstractC33070FjS.A00(C0RG.A08)) {
                        if (AbstractC123785sD.A01(c30237EEj.A00, z7)) {
                            eEv = HRS.A01;
                        } else if (z5) {
                            eEv = HRS.A00;
                        }
                        builder2.add((Object) eEv);
                    }
                    ImmutableList immutableListA012 = C1C4.A01(builder2);
                    ImmutableList immutableListA013 = C1C4.A01(AbstractC93734aB.A0x());
                    ImmutableList.Builder builder4 = ImmutableList.builder();
                    builder4.addAll(immutableListA012);
                    ImmutableList immutableListA02 = C1C4.A02(builder4, immutableListA013);
                    C272118f.A01(68360);
                    if (C18N.A1X(C1CO.A0A(c30237EEj.A00), 36324385258296852L)) {
                        C24750yX.A0F(immutableListA02);
                        int iA002 = A00(c30237EEj);
                        C32831Fcy c32831Fcy6 = c30237EEj.A0M;
                        if (c32831Fcy6 != null) {
                            int i11 = c32831Fcy6.A00;
                            numValueOf = AbstractC34258GFc.A01(i11) ? Integer.valueOf(i11) : null;
                            A01(c30237EEj).A02("msys_srv", "load_hrd_state", iA002);
                            A07(c30237EEj);
                            if (c30237EEj.A0M != null) {
                                c1070651dA03 = c30237EEj.A03();
                                if (c1070651dA03 == null) {
                                    return;
                                }
                                C32831Fcy c32831Fcy7 = c30237EEj.A0M;
                                if (c32831Fcy7 != null) {
                                    str2 = c32831Fcy7.A02;
                                    privacyContext = c30237EEj.A0O;
                                    gx6 = new GxQ(c30237EEj, immutableListA02, iA002, z, z2, z3, z4);
                                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1070651dA03.mMailboxApiHandleMetaProvider.ARm(0);
                                    C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                                    int iA003 = AbstractC62092re.A00(gx6, c1070751eA07, "loadGetSearchErrorStateInfo");
                                    C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new EGC(c1070751eA07, privacyContext, c1070651dA03, numValueOf, str2, iA003, 0), false), iA003);
                                    return;
                                }
                            }
                        }
                    } else {
                        if (!immutableListA02.isEmpty()) {
                            HPM hpm = c30237EEj.A0L;
                            if (hpm != null) {
                                hpm.C5n(immutableListA02, z, z2, z3, z4);
                                return;
                            }
                            return;
                        }
                        int iA004 = A00(c30237EEj);
                        A01(c30237EEj).A02("msys_srv", "load_csame_state", iA004);
                        A07(c30237EEj);
                        C32831Fcy c32831Fcy8 = c30237EEj.A0M;
                        if (c32831Fcy8 != null) {
                            int i12 = c32831Fcy8.A00;
                            numValueOf = AbstractC34258GFc.A01(i12) ? Integer.valueOf(i12) : null;
                            c1070651dA03 = c30237EEj.A03();
                            if (c1070651dA03 == null) {
                                return;
                            }
                            C32831Fcy c32831Fcy9 = c30237EEj.A0M;
                            if (c32831Fcy9 != null) {
                                str2 = c32831Fcy9.A02;
                                privacyContext = c30237EEj.A0O;
                                gx6 = new Gx6(c30237EEj, iA004, z, z2, z3, z4);
                                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c1070651dA03.mMailboxApiHandleMetaProvider.ARm(0);
                                C1070751e c1070751eA072 = AbstractC62092re.A07(interfaceExecutorC879147rARm2);
                                int iA0032 = AbstractC62092re.A00(gx6, c1070751eA072, "loadGetSearchErrorStateInfo");
                                C18N.A1U(C18P.A1V(c1070751eA072, interfaceExecutorC879147rARm2, new EGC(c1070751eA072, privacyContext, c1070651dA03, numValueOf, str2, iA0032, 0), false), iA0032);
                                return;
                            }
                        }
                    }
                    throw C0RU.createAndThrow();
                }
            }
        }
    }

    public static final void A07(C30237EEj c30237EEj) {
        C273418w.A0G(c30237EEj.A04);
    }

    public static final void A08(C30237EEj c30237EEj, String str) {
        int iA00 = A00(c30237EEj);
        C32831Fcy c32831Fcy = c30237EEj.A0M;
        if (c32831Fcy == null) {
            C24750yX.A0O("param");
            throw C0RU.createAndThrow();
        }
        int i = c32831Fcy.A00;
        C1070651d c1070651dA04 = A04(A01(c30237EEj), c30237EEj, "load_filtered_sproc", iA00);
        Integer numValueOf = Integer.valueOf(i);
        String str2 = c30237EEj.A0Q;
        if (str2 == null) {
            str2 = "";
        }
        c1070651dA04.A0B(EDK.A01(new C36192HIu(c30237EEj, iA00, 0), c30237EEj, 53), c30237EEj.A0O, numValueOf, str, str2);
    }

    public static final void A09(C30237EEj c30237EEj, String str) {
        int iA00 = A00(c30237EEj);
        C32831Fcy c32831Fcy = c30237EEj.A0M;
        if (c32831Fcy == null) {
            C24750yX.A0O("param");
            throw C0RU.createAndThrow();
        }
        int i = c32831Fcy.A00;
        C1070651d c1070651dA04 = A04(A01(c30237EEj), c30237EEj, "load_sts_sproc", iA00);
        if (c1070651dA04 != null) {
            c1070651dA04.A0A(new C35639Gwo(1, c30237EEj, new C36192HIu(c30237EEj, iA00, 1), false), c30237EEj.A0O, AbstractC93754aD.A1Y(ECH.A0R(c30237EEj.A0B).A04) ^ true ? Integer.valueOf(i) : null, str);
        }
    }

    public static final void A0A(C30237EEj c30237EEj, String str) {
        if (AbstractC22357AkI.A0P(c30237EEj.A01).A0p()) {
            int iA00 = A00(c30237EEj);
            C32831Fcy c32831Fcy = c30237EEj.A0M;
            if (c32831Fcy != null) {
                int i = c32831Fcy.A00;
                C1070651d c1070651dA04 = A04(A01(c30237EEj), c30237EEj, "load_ai_sproc", iA00);
                if (c1070651dA04 == null) {
                    return;
                }
                Integer numValueOf = Integer.valueOf(i);
                if (c30237EEj.A0M != null) {
                    EDK edkA01 = EDK.A01(new C36192HIu(c30237EEj, iA00, 2), c30237EEj, 54);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1070651dA04.mMailboxApiHandleMetaProvider.ARm(0);
                    C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                    int iA002 = AbstractC62092re.A00(edkA01, c1070751eA07, "loadMetaAITypeaheadStatusForQuery");
                    C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C35684Gyh(c1070651dA04, c1070751eA07, numValueOf, str, iA002, 11), false), iA002);
                    return;
                }
            }
            C24750yX.A0O("param");
            throw C0RU.createAndThrow();
        }
    }

    public final void A0B() {
        A03().A05();
        C1070651d c1070651dA03 = A03();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1070651dA03.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runClearSearchQueriesWithFiltersTable", "direct_db_procedures");
        c1070751eA07.A00 = iA00;
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new EEI(c1070751eA07, c1070651dA03, iA00, 10), false), iA00);
        ECH.A0R(this.A0B);
        if (C18N.A1X(AbstractC93734aB.A0o(this.A00, 0), 72342084081950930L)) {
            C1070651d c1070651dA032 = A03();
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1070651dA032, 0);
            C1070751e c1070751eA072 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
            int iA002 = AbstractC1070851f.A00("runClearMetaAITypeaheadResults", "direct_db_procedures");
            c1070751eA072.A00 = iA002;
            C18N.A1U(C18P.A1V(c1070751eA072, interfaceExecutorC879147rA0P, new EEI(c1070751eA072, c1070651dA032, iA002, 9), false), iA002);
        }
        InterfaceC76223ei interfaceC76223ei = this.A0Z;
        if (interfaceC76223ei != null) {
            ECH.A0k(this.A0A).A01(interfaceC76223ei);
        }
        this.A0Z = null;
        InterfaceC76223ei interfaceC76223ei2 = this.A0X;
        if (interfaceC76223ei2 != null) {
            ECH.A0k(this.A0A).A01(interfaceC76223ei2);
        }
        InterfaceC76223ei interfaceC76223ei3 = this.A0a;
        if (interfaceC76223ei3 != null) {
            ECH.A0k(this.A0A).A01(interfaceC76223ei3);
        }
        InterfaceC76223ei interfaceC76223ei4 = this.A0Y;
        if (interfaceC76223ei4 != null) {
            ECH.A0k(this.A0A).A01(interfaceC76223ei4);
        }
        this.A0X = null;
        this.A0a = null;
        this.A0Y = null;
        this.A0c = false;
        GIR gir = this.A0H;
        if (gir != null) {
            HashMap map = gir.A01;
            Set setEntrySet = map.entrySet();
            C24750yX.A0C(setEntrySet);
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                C0M4 c0m4 = gir.A02.A00;
                QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                Object value = entryA13.getValue();
                C24750yX.A0C(value);
                quickPerformanceLoggerA0W.markerAnnotate(136984601, AnonymousClass001.A01(value), "end_status", "exited_search");
                QuickPerformanceLogger quickPerformanceLoggerA0W2 = C18N.A0W(c0m4);
                Object value2 = entryA13.getValue();
                C24750yX.A0C(value2);
                quickPerformanceLoggerA0W2.markerEnd(136984601, AnonymousClass001.A01(value2), (short) 4);
            }
            map.clear();
        }
    }

    public final void A0C(Context context) {
        this.A0W = context;
        AbstractC272018e.A05(164201);
        FbUserSession fbUserSession = this.A00;
        this.A0J = new GQF(fbUserSession, context);
        AbstractC272018e.A05(164205);
        C24750yX.A0G(fbUserSession, 2);
        C32747Fak c32747Fak = new C32747Fak();
        c32747Fak.A00 = fbUserSession;
        c32747Fak.A02 = C273518x.A00(16469);
        c32747Fak.A01 = AbstractC165607oQ.A0N();
        c32747Fak.A03 = ECG.A0H();
        AbstractC22352AkD.A0J(context, 164201).get();
        c32747Fak.A04 = new GQF(fbUserSession, context);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0I = c32747Fak;
        this.A0H = (GIR) AbstractC272018e.A05(99199);
        A0B();
        ((C32944Ffe) C273418w.A0D(this.A02)).A00(fbUserSession, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0D(C31768EsK c31768EsK, HPM hpm, C32831Fcy c32831Fcy) {
        String str;
        String str2;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        C1070751e c1070751eA07;
        int iA03;
        MailboxCallback gy2;
        C24750yX.A0G(c32831Fcy, 0);
        GIR gir = this.A0H;
        if (gir != null) {
            String str3 = this.A0P;
            if (str3 != null) {
                String str4 = c32831Fcy.A02;
                C24750yX.A0G(str4, 1);
                int length = str3.length();
                int length2 = str4.length();
                GIR.A00(gir, str3, length > length2 ? "query_deleted" : length < length2 ? "query_changed" : "duplicate_query", (short) 4);
            }
            GIR gir2 = this.A0H;
            if (gir2 != null) {
                String str5 = c32831Fcy.A02;
                String str6 = c32831Fcy.A03;
                String str7 = c31768EsK != null ? c31768EsK.A05 : null;
                int i = c32831Fcy.A00;
                C24750yX.A0G(str5, 1);
                C0M4 c0m4 = gir2.A02.A00;
                C18N.A0W(c0m4).markerStart(136984601, gir2.A00);
                C18N.A0W(c0m4).markerAnnotate(136984601, gir2.A00, "start_status", "issue_server_query_start");
                C18N.A0W(c0m4).markerAnnotate(136984601, gir2.A00, "session_id", str6);
                C18N.A0W(c0m4).markerAnnotate(136984601, gir2.A00, "query_id", str7);
                C18N.A0W(c0m4).markerAnnotate(136984601, gir2.A00, "surface", AbstractC34258GFc.A00(i));
                QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                int i2 = gir2.A00;
                int length3 = str5.length();
                quickPerformanceLoggerA0W.markerAnnotate(136984601, i2, "query_length", length3);
                HashMap map = gir2.A01;
                if (map.containsKey(str5)) {
                    GIR.A00(gir2, str5, length3 > length3 ? "query_deleted" : length3 < length3 ? "query_changed" : "duplicate_query", (short) 4);
                }
                AnonymousClass001.A1E(str5, map, gir2.A00);
                gir2.A00++;
            }
        }
        this.A0G = c31768EsK;
        String str8 = c32831Fcy.A02;
        this.A0P = str8;
        this.A0M = c32831Fcy;
        List list = c32831Fcy.A05;
        this.A0Q = list != null ? C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list, null) : null;
        ECH.A0R(this.A0B);
        if (C18N.A1X(AbstractC93734aB.A0o(this.A00, 0), 72342084081885393L)) {
            if (!this.A0c) {
                GwX gwX = new GwX(this);
                this.A0X = gwX;
                this.A0a = new GwY(this);
                this.A0Y = new GwW(this);
                ECH.A0k(this.A0A).A00(gwX);
                InterfaceC76223ei interfaceC76223ei = this.A0a;
                if (interfaceC76223ei != null) {
                    ECH.A0k(this.A0A).A00(interfaceC76223ei);
                }
                InterfaceC76223ei interfaceC76223ei2 = this.A0Y;
                if (interfaceC76223ei2 != null) {
                    ECH.A0k(this.A0A).A00(interfaceC76223ei2);
                }
                this.A0c = true;
            }
        } else if (this.A0Z == null) {
            C30268EFw c30268EFw = new C30268EFw(this);
            this.A0Z = c30268EFw;
            ECH.A0k(this.A0A).A00(c30268EFw);
        }
        boolean z = c32831Fcy.A0E;
        if (z) {
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A05);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeatureA0Z, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P2, new C35640Gwp(mailboxFeatureA0Z, mailboxFutureImplA04, str8, 2), false);
        }
        this.A0L = hpm;
        int iA00 = A00(this);
        C32831Fcy c32831Fcy2 = this.A0M;
        if (c32831Fcy2 != null) {
            String str9 = c32831Fcy2.A02;
            String str10 = this.A0Q;
            int i3 = c32831Fcy2.A00;
            GDB gdbA01 = A01(this);
            if (str10 == null) {
                C1070651d c1070651dA04 = A04(gdbA01, this, "load_s_qry", iA00);
                if (c1070651dA04 != null) {
                    c1070651dA04.A0A(new C35639Gwo(1, this, new C36192HIu(this, iA00, 3), true), this.A0O, AbstractC93754aD.A1Y(ECH.A0R(this.A0B).A04) ^ true ? Integer.valueOf(i3) : null, str9);
                }
            } else {
                C1070651d c1070651dA042 = A04(gdbA01, this, "load_s_filtered_qry", iA00);
                Integer numValueOf = Integer.valueOf(i3);
                String str11 = this.A0Q;
                if (str11 == null) {
                    str11 = "";
                }
                c1070651dA042.A0B(EDK.A01(new C36192HIu(this, iA00, 4), this, 53), this.A0O, numValueOf, str9, str11);
            }
            if (!c32831Fcy.A0G) {
                C273418w.A0G(this.A0D);
                str = this.A0b;
                str2 = c32831Fcy.A03;
                if (!C24750yX.areEqual(str, str2)) {
                    this.A0b = str2;
                    C273418w.A0G(this.A08);
                    boolean zA0A = C41331rM.A0A();
                    this.A0U = zA0A;
                    if (!zA0A) {
                        C273418w.A0G(this.A08);
                        C41331rM.A08(this.A00, new GnB(this, 0));
                    }
                }
                if (list != null || list.isEmpty()) {
                    if (this.A0M != null) {
                        C1070651d c1070651dA043 = A04(A01(this), this, "issue_sple_qry", iA00);
                        if (c1070651dA043 != null) {
                            boolean z2 = c32831Fcy.A0B;
                            boolean z3 = c32831Fcy.A0H;
                            boolean z4 = c32831Fcy.A0D;
                            boolean z5 = c32831Fcy.A0I;
                            boolean z6 = c32831Fcy.A09;
                            boolean z7 = c32831Fcy.A0F;
                            boolean z8 = c32831Fcy.A0A;
                            boolean z9 = c32831Fcy.A06;
                            boolean z10 = c32831Fcy.A0C;
                            List list2 = c32831Fcy.A04;
                            String str12 = c31768EsK != null ? c31768EsK.A05 : null;
                            Integer numValueOf2 = Integer.valueOf(c32831Fcy.A00);
                            PrivacyContext privacyContext = this.A0O;
                            EEI eei = new EEI(iA00, 6, this, c32831Fcy);
                            interfaceExecutorC879147rA0P = C18N.A0P(c1070651dA043, 0);
                            c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                            iA03 = AbstractC62092re.A03(c1070751eA07, "issueSimpleSearchQuery");
                            c1070751eA07.D4A(eei);
                            gy2 = new Gy2(c1070751eA07, privacyContext, c1070651dA043, numValueOf2, null, null, null, str8, str2, str12, list2, list, iA03, z2, z3, z4, z5, z, z6, z7, z8, z9, z10, true);
                            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, gy2, false), iA03);
                            return;
                        }
                        return;
                    }
                } else if (this.A0M != null) {
                    C1070651d c1070651dA044 = A04(A01(this), this, "issue_filter_qry", iA00);
                    ImmutableList immutableListM412of = ImmutableList.m412of((Object) 1, (Object) AbstractC22354AkF.A0s());
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) list);
                    C24750yX.A0C(immutableListCopyOf);
                    String str13 = c31768EsK != null ? c31768EsK.A05 : null;
                    String str14 = this.A0Q;
                    if (str14 == null) {
                        str14 = "";
                    }
                    int i4 = c32831Fcy.A00;
                    PrivacyContext privacyContext2 = this.A0O;
                    EEI eei2 = new EEI(iA00, 4, this, c32831Fcy);
                    interfaceExecutorC879147rA0P = C18N.A0P(c1070651dA044, 0);
                    c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                    iA03 = AbstractC62092re.A03(c1070751eA07, "filteredSearchIssueSearchQueryWithFilters");
                    c1070751eA07.D4A(eei2);
                    gy2 = new C35662Gxl(c1070751eA07, privacyContext2, c1070651dA044, str8, str2, str13, str14, immutableListM412of, immutableListCopyOf, iA03, i4);
                    C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, gy2, false), iA03);
                    return;
                }
            } else if (this.A0M != null) {
                A01(this).A02("msys_srv", "issue_ai_qry", iA00);
                A07(this);
                MailboxFeature mailboxFeatureA0Z2 = AbstractC22357AkI.A0Z(this.A07);
                if (mailboxFeatureA0Z2 != null) {
                    int i5 = c32831Fcy.A00;
                    PrivacyContext privacyContext3 = this.A0O;
                    EEI eei3 = new EEI(iA00, 5, this, c32831Fcy);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P3 = C18N.A0P(mailboxFeatureA0Z2, 0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P3, eei3);
                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P3, new C35684Gyh(mailboxFeatureA0Z2, mailboxFutureImplA06, privacyContext3, str8, i5, 12), false);
                }
                C273418w.A0G(this.A0D);
                str = this.A0b;
                str2 = c32831Fcy.A03;
                if (!C24750yX.areEqual(str, str2)) {
                }
                if (list != null) {
                }
                if (this.A0M != null) {
                }
            }
        }
        C24750yX.A0O("param");
        throw C0RU.createAndThrow();
    }
}
