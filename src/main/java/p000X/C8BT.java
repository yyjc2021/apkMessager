package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8BT */
/* loaded from: classes5.dex */
public final class C8BT {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C1Ae A08;

    public C8BT(C1Ae c1Ae) {
        this.A08 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A00 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A03 = C273518x.A00(65663);
        this.A01 = C273518x.A00(131160);
        this.A07 = C273318u.A03(interfaceC76673fl, 66697);
        this.A06 = C273518x.A00(66506);
        this.A05 = C273318u.A03(interfaceC76673fl, 98641);
        this.A04 = C273318u.A03(interfaceC76673fl, 68171);
        this.A02 = C273318u.A03(interfaceC76673fl, 68401);
    }

    public static final List A00(C8BT c8bt, String str) {
        long jNow = ((InterfaceC17960lN) c8bt.A01.A00.get()).now();
        C4JC c4jcA06 = AbstractC103204s7.A0Z.A06(str);
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        C0M4 c0m4 = c8bt.A03.A00;
        String strBGH = ((FbSharedPreferences) c0m4.get()).BGH(c28051Cd);
        if (strBGH == null) {
            strBGH = "";
        }
        if (strBGH.length() == 0) {
            List listSingletonList = Collections.singletonList(Long.valueOf(jNow));
            C24750yX.A0C(listSingletonList);
            return listSingletonList;
        }
        try {
            List listA0N = AbstractC18130li.A0N(strBGH, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
            ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0N, 10));
            Iterator it = listA0N.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(Long.parseLong(AbstractC18130li.A0A((String) it.next()).toString())));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((Number) obj).longValue() > jNow - 300000) {
                    arrayList2.add(obj);
                }
            }
            return AbstractC12100Xa.A0f(Long.valueOf(jNow), arrayList2);
        } catch (NumberFormatException unused) {
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.Co4(c28051Cd);
            c48cA0U.commit();
            return C24750yX.A07(Long.valueOf(jNow));
        }
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey, C8BT c8bt, String str) throws NumberFormatException {
        boolean z;
        ThreadSummary threadSummaryA05;
        boolean zA12 = threadKey.A12();
        c8bt.A06.A00.get();
        if (zA12) {
            long j = Long.parseLong(str);
            String str2 = C1CL.A02(fbUserSession).mUserId;
            C24750yX.A0C(str2);
            ThreadKey threadKeyA0N = ThreadKey.A0N(j, Long.parseLong(str2));
            z = false;
            C24750yX.A0G(fbUserSession, 0);
            threadSummaryA05 = ((C36611i3) C1C7.A02(null, fbUserSession, 16671)).A05(threadKeyA0N);
            if (((C8BV) c8bt.A04.A00.get()).A01(fbUserSession, C0RG.A0C)) {
            }
            return true;
        }
        z = false;
        C24750yX.A0G(fbUserSession, 0);
        threadSummaryA05 = ((C36611i3) C1C7.A02(null, fbUserSession, 16671)).A05(threadKey);
        if (((AnonymousClass402) c8bt.A05.A00.get()).A01(threadSummaryA05).contains(EnumC84593wU.A06)) {
            return true;
        }
        return z;
    }

    @NeverInline
    public void A02(String str) {
        C4JC c4jcA06 = AbstractC103204s7.A0Z.A06(str);
        C24750yX.A0C(c4jcA06);
        C48c c48cEdit = ((FbSharedPreferences) this.A03.A00.get()).edit();
        c48cEdit.Co4((C28051Cd) c4jcA06);
        c48cEdit.commit();
    }
}
