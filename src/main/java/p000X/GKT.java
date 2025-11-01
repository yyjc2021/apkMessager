package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes7.dex */
public final class GKT {
    public InterfaceC36299HNa A00;
    public List A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C48212Al A07;
    public final FbUserSession A08;
    public final GJ3 A09;
    public final ScheduledExecutorService A0A;

    public GKT(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 2);
        this.A08 = fbUserSession;
        this.A03 = ECG.A0H();
        this.A06 = C273318u.A00(83290);
        this.A05 = C273518x.A00(99218);
        this.A07 = (C48212Al) AbstractC272018e.A05(99197);
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        C24750yX.A0C(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        this.A0A = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.A02 = AbstractC93734aB.A0d();
        this.A04 = C18N.A0L();
        this.A01 = C17700kr.A00;
        AbstractC272018e.A05(164204);
        this.A09 = new GJ3(fbUserSession, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C31768EsK c31768EsK, G65 g65, GKT gkt, ImmutableList immutableList, String str, int i) {
        EL0 el0;
        G8Y g8y = g65.A01;
        if (g8y == null || !g8y.A00(str)) {
            if (c31768EsK != null) {
                c31768EsK.A00 = immutableList.size();
            }
            if (!immutableList.isEmpty() && c31768EsK != null) {
                ((C30246EEu) C18N.A0p(immutableList)).A01 = c31768EsK;
            }
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                C30246EEu c30246EEu = (C30246EEu) c4ggA0e.next();
                ThreadSummary threadSummary = (ThreadSummary) c30246EEu.A08(C30248EEx.A00);
                if (threadSummary != null) {
                    ThreadKey threadKey = threadSummary.A0i;
                    el0 = threadKey.A15() ? EL0.A0P : threadKey.A1C() ? EL0.A0M : EL0.A0L;
                }
                builderA0x.add((Object) EEv.A00(el0, EnumC32535FOl.A04, c30246EEu));
            }
            if (c31768EsK != null) {
                gkt.A07.A01(c31768EsK, "search ended");
            }
            ((GDB) C273418w.A0D(gkt.A05)).A01(i);
            InterfaceC36299HNa interfaceC36299HNa = gkt.A00;
            if (interfaceC36299HNa != null) {
                interfaceC36299HNa.CD9(g65, C1C4.A01(builderA0x), str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(C31768EsK c31768EsK, C2B8 c2b8, G65 g65, String str, int i, boolean z, boolean z2) {
        boolean z3;
        List listA0t;
        C1070751e c1070751eA01;
        C35684Gyh c35684Gyh;
        List listA0t2;
        G8Y g8y = g65.A01;
        if (g8y == null || !g8y.A00(str)) {
            int iA00 = c2b8.A00();
            boolean zA01 = AbstractC34258GFc.A01(iA00);
            if (zA01) {
                C273418w.A0G(this.A03);
            }
            GJ3 gj3 = this.A09;
            boolean z4 = g65.A09;
            C118565i9 c118565i9 = (C118565i9) C273418w.A0D(this.A06);
            FbUserSession fbUserSession = this.A08;
            if (c118565i9.A00(fbUserSession)) {
                C0M4 c0m4 = this.A04.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                long jAxM = fbSharedPreferencesA0R.AxM(AbstractC122935qb.A00(str2), 0L);
                DateFormat.getDateInstance(3, Locale.US).format(Long.valueOf(jAxM));
                C0M4 c0m42 = this.A03.A00;
                long jA0B = C18N.A0B(C1CO.A04(c0m42), 72622919108396222L) * C18N.A08(C1CO.A04(c0m42), 72622919109182660L) * 86400000;
                C0M4 c0m43 = this.A02.A00;
                if (C18P.A0F(c0m43) - jAxM > jA0B || ((int) C18N.A0R(c0m4).AkL(AbstractC122935qb.A04(str2), 0.0d)) < C18N.A08(C1CO.A04(c0m42), 72622919109051587L)) {
                    z3 = false;
                } else {
                    z3 = true;
                    if (C18P.A0F(c0m43) - C18N.A0R(c0m4).AxM(AbstractC122935qb.A03(str2), 0L) > C18N.A0B(C1CO.A04(c0m42), 72622919108920514L) * C18N.A08(C1CO.A04(c0m42), 72622919109182660L) * 86400000) {
                    }
                }
            }
            G8Y g8y2 = g65.A01;
            boolean zA1X = C18N.A1X(AbstractC165617oR.A0Q(this.A03), 72341444133854123L);
            G4A g4a = new G4A(c31768EsK, g65, this, str, i);
            if (g8y2 == null || !g8y2.A00(str)) {
                List listA0x = AbstractC93744aC.A0x(str, "\\s+", 0);
                if (listA0x.isEmpty()) {
                    listA0t = C17700kr.A00;
                } else {
                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                    while (listIteratorA0z.hasPrevious()) {
                        if (C18P.A09(listIteratorA0z) != 0) {
                            listA0t = C18P.A0t(listA0x, listIteratorA0z);
                            break;
                        }
                    }
                    listA0t = C17700kr.A00;
                }
                String[] strArrA1b = C18N.A1b(listA0t, 0);
                FbUserSession fbUserSession2 = gj3.A01;
                Context context = gj3.A00;
                C1070651d c1070651d = (C1070651d) AbstractC29061Hl.A04(context, fbUserSession2, 99116);
                if (!zA01) {
                    if (iA00 == 5 || iA00 == 11) {
                        C273418w.A0D(gj3.A02);
                        int iA002 = ECG.A00();
                        ((GDB) C273418w.A0D(gj3.A02)).A02("MsysSearchThreadFetcher", AbstractC93724aA.A00(1282), iA002);
                        List listA1H = AbstractC16250gj.A1H(Arrays.copyOf(strArrA1b, strArrA1b.length));
                        C41321rL c41321rLA0R = ECH.A0R(gj3.A03);
                        C24750yX.A0G(c41321rLA0R, 1);
                        int iOrdinal = c2b8.ordinal();
                        boolean zA1a = true;
                        if (iOrdinal == 12) {
                            zA1a = false;
                        } else if (iOrdinal == 0) {
                            zA1a = ECG.A1a(C41321rL.A01(c41321rLA0R), 36322972214644288L);
                        }
                        ECH.A0R(gj3.A03);
                        boolean zA00 = AbstractC33311FnR.A00(c2b8);
                        if (c2b8 != C2B8.A0H) {
                            ECH.A0R(gj3.A03);
                            boolean z5 = zA00;
                            c1070751eA01 = c1070651d.A01(null, listA1H, str, zA1a, zA00, z5, ECH.A0R(gj3.A03).A06(), true, false, z4, ECJ.A1a(ECH.A0R(gj3.A03)));
                            c35684Gyh = new C35684Gyh(g4a, g8y2, gj3, str, iA002, 1);
                        }
                    } else {
                        if (c2b8 != C2B8.A03) {
                            return;
                        }
                        C273418w.A0D(gj3.A02);
                        int iA003 = ECG.A00();
                        ((GDB) C273418w.A0D(gj3.A02)).A02("MsysSearchThreadFetcher", AbstractC93724aA.A00(1281), iA003);
                        List listA1H2 = AbstractC16250gj.A1H(Arrays.copyOf(strArrA1b, strArrA1b.length));
                        ECH.A0R(gj3.A03);
                        c1070751eA01 = c1070651d.A00(null, listA1H2, str, true, false, AbstractC33311FnR.A00(c2b8), ECJ.A1a(ECH.A0R(gj3.A03)));
                        c35684Gyh = new C35684Gyh(g4a, g8y2, gj3, str, iA003, 2);
                    }
                    c1070751eA01.addResultCallback(c35684Gyh);
                    return;
                }
                C273418w.A0D(gj3.A02);
                int iA004 = ECG.A00();
                ((GDB) C273418w.A0D(gj3.A02)).A02("MsysSearchThreadFetcher", "loadSdkQuerySearchAndroidMessengerUniversal", iA004);
                C35684Gyh c35684Gyh2 = new C35684Gyh(g4a, g8y2, gj3, str, iA004, 0);
                List listA0x2 = AbstractC93744aC.A0x(str, "\\s+", 0);
                if (listA0x2.isEmpty()) {
                    listA0t2 = C17700kr.A00;
                } else {
                    ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(listA0x2);
                    while (listIteratorA0z2.hasPrevious()) {
                        if (C18P.A09(listIteratorA0z2) != 0) {
                            listA0t2 = C18P.A0t(listA0x2, listIteratorA0z2);
                            break;
                        }
                    }
                    listA0t2 = C17700kr.A00;
                }
                String[] strArr = (String[]) listA0t2.toArray(new String[0]);
                C1070651d c1070651d2 = (C1070651d) AbstractC29061Hl.A04(context, fbUserSession2, 99116);
                List listA1H3 = AbstractC16250gj.A1H(Arrays.copyOf(strArr, strArr.length));
                ImmutableList immutableListM410of = ImmutableList.m410of();
                C41321rL c41321rLA0R2 = ECH.A0R(gj3.A03);
                C24750yX.A0G(c41321rLA0R2, 1);
                int iOrdinal2 = c2b8.ordinal();
                boolean zA1a2 = true;
                if (iOrdinal2 == 12) {
                    zA1a2 = false;
                } else if (iOrdinal2 == 0) {
                    zA1a2 = ECG.A1a(C41321rL.A01(c41321rLA0R2), 36322972214644288L);
                }
                ECH.A0R(gj3.A03);
                boolean zA002 = AbstractC33311FnR.A00(c2b8);
                boolean zA06 = ECH.A0R(gj3.A03).A06();
                Integer numValueOf = Integer.valueOf(iA00);
                ECH.A0R(gj3.A03);
                ECH.A0R(gj3.A03);
                boolean zA1X2 = C18N.A1X(C1CO.A03(), 72341444133133219L);
                boolean zA08 = ECH.A0R(gj3.A03).A08();
                boolean zA1X3 = C18N.A1X(C41321rL.A01(ECH.A0R(gj3.A03)), 36324149036668169L);
                boolean zA1X4 = C18N.A1X(C41321rL.A01(ECH.A0R(gj3.A03)), 36324149036930315L);
                boolean zA1a3 = ECJ.A1a(ECH.A0R(gj3.A03));
                boolean zA1X5 = C18N.A1X(C41321rL.A01(ECH.A0R(gj3.A03)), 36324149037389071L);
                ECH.A0R(gj3.A03);
                boolean z6 = C18N.A1X(C1CO.A03(), 72342058311884968L) && !C18N.A1X(C1CO.A03(), 72342058312605870L);
                ECH.A0R(gj3.A03);
                double dAkJ = ((MobileConfigUnsafeContext) C1CO.A03()).AkJ(73186040861688071L);
                ECH.A0R(gj3.A03);
                boolean zA1X6 = C18N.A1X(C1CO.A03(), 72341615931694394L);
                ECH.A0R(gj3.A03);
                int iA08 = C18N.A08(C1CO.A03(), 72623090908333322L);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1070651d2, 0);
                C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                int iA005 = AbstractC62092re.A00(c35684Gyh2, c1070751eA07, "loadSdkQuerySearchAndroidMessengerUniversal");
                C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C59110TiN(c1070751eA07, c1070651d2, numValueOf, listA1H3, str, null, immutableListM410of, dAkJ, iA005, iA08, zA1a2, zA002, zA06, true, false, false, false, false, z3, zA1X2, zA08, zA1X3, zA1X4, zA1a3, zA1X5, z6, z2, z, zA1X6, false, zA1X), false), iA005);
            }
        }
    }
}
