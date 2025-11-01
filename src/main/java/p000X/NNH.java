package p000X;

import android.content.Context;
import android.net.wifi.WifiInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NNH {
    public static final Pattern A0A = Pattern.compile("mobile", 2);
    public final Context A00;
    public final C104884vo A01;
    public final InterfaceC88614Az A02;
    public final InterfaceC17960lN A03;
    public final C273418w A04;
    public final FbSharedPreferences A05;
    public final C28051Cd A06;
    public final C28051Cd A07;
    public final FbNetworkManager A08;
    public final InterfaceC50553OYf A09;

    public NNH() {
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(15L, TimeUnit.DAYS);
        c31701Wa.A03(1000L);
        this.A09 = c31701Wa.A02();
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        this.A07 = C18O.A0K(c28051Cd, "network_bandwidth/");
        this.A06 = C18O.A0K(c28051Cd, "networks");
        this.A00 = C18N.A0D();
        this.A03 = C18P.A0P();
        this.A08 = (FbNetworkManager) C272118f.A01(65824);
        this.A05 = C18P.A0W();
        this.A01 = (C104884vo) C272118f.A01(66244);
        this.A02 = (InterfaceC88614Az) C272118f.A01(147528);
        this.A04 = AbstractC165607oQ.A0O();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.NNH) */
    public static final synchronized C1P1 A00(NNH nnh, String str) {
        C1P1 c1p1;
        List listA0t;
        synchronized (nnh) {
            InterfaceC50553OYf interfaceC50553OYf = nnh.A09;
            c1p1 = (C1P1) interfaceC50553OYf.AsH(str);
            if (c1p1 == null) {
                c1p1 = new C1P1(15);
                FbSharedPreferences fbSharedPreferences = nnh.A05;
                C28051Cd c28051Cd = nnh.A07;
                if (fbSharedPreferences.BRj(C18O.A0K(c28051Cd, str))) {
                    List listA04 = AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(AbstractC93754aD.A0q(fbSharedPreferences, C18O.A0K(c28051Cd, str)), 0);
                    if (!listA04.isEmpty()) {
                        ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                        while (listIteratorA0z.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z) != 0) {
                                listA0t = C18P.A0t(listA04, listIteratorA0z);
                                break;
                            }
                        }
                    }
                    listA0t = C17700kr.A00;
                    String[] strArrA1b = C18N.A1b(listA0t, 0);
                    int length = strArrA1b.length;
                    for (int i = 0; i < length; i++) {
                        c1p1.A04(MGY.values()[AbstractC93734aB.A01(i, strArrA1b)]);
                    }
                }
                interfaceC50553OYf.Cju(str, c1p1);
            }
        }
        return c1p1;
    }

    public static final String A01(NNH nnh) {
        StringBuilder sbA0k;
        String strA0L;
        FbNetworkManager fbNetworkManager = nnh.A08;
        String strA0J = fbNetworkManager.A0J();
        if (strA0J.equalsIgnoreCase("WIFI")) {
            WifiInfo wifiInfoA0C = fbNetworkManager.A0C();
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append('W');
            if (wifiInfoA0C == null || (strA0L = wifiInfoA0C.getSSID()) == null) {
                strA0L = "";
            }
        } else {
            if (!C18O.A1V(strA0J, A0A)) {
                return "N";
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append('M');
            strA0L = fbNetworkManager.A0L();
        }
        return AnonymousClass001.A0e(strA0L, sbA0k);
    }

    public final C46799MQm A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        String strA01 = A01(this);
        synchronized (this) {
            C1P1 c1p1A00 = A00(this, strA01);
            if (c1p1A00.A00() == 0) {
                MGY mgy = MGY.A07;
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 2);
                C46799MQm c46799MQm = new C46799MQm();
                c46799MQm.A00 = mgy;
                c46799MQm.A01 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c46799MQm;
            }
            List listA0l = AbstractC12100Xa.A0l(c1p1A00.A03());
            Integer num2 = C0RG.A01;
            MGY mgy2 = (MGY) listA0l.get(listA0l.size() / 2);
            Iterator it = listA0l.iterator();
            int iAbs = 0;
            while (it.hasNext()) {
                iAbs += Math.abs(mgy2.ordinal() - ((MGY) it.next()).ordinal());
            }
            if (listA0l.size() > 1 && (iAbs * 1.0d) / listA0l.size() <= 1.0d) {
                num2 = C0RG.A0C;
            }
            C24750yX.A0H(mgy2, 1, num2);
            C46799MQm c46799MQm2 = new C46799MQm();
            c46799MQm2.A00 = mgy2;
            c46799MQm2.A01 = num2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46799MQm2;
        }
    }
}
