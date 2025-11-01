package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.rsys.call.gen.CallModel;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AVS implements Runnable {
    public static final String __redex_internal_original_name = "PeerEffectUpdateListener$onDataReceived$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C8CE A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public AVS(FbUserSession fbUserSession, C8CE c8ce, String str, String str2, int i, long j, long j2) {
        this.A03 = fbUserSession;
        this.A04 = c8ce;
        this.A06 = str;
        this.A05 = str2;
        this.A02 = j;
        this.A01 = j2;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSession = this.A03;
        InterfaceC76673fl interfaceC76673fl = this.A04.A00.A00.A00;
        C175558Hj c175558Hj = (C175558Hj) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 66438);
        C175468Ha c175468Ha = (C175468Ha) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 66472);
        String str = this.A06;
        int iHashCode = str.hashCode();
        if (iHashCode == -41932892) {
            if (str.equals("rtc_effect_changed")) {
                String str2 = this.A05;
                long j = this.A02;
                long j2 = this.A01;
                int i = this.A00;
                long jA09 = AbstractC93754aD.A09((Number) c175468Ha.A0G.get(str2));
                if (j != -1) {
                    jA09 = j;
                }
                C175468Ha.A02(c175468Ha, str2, i, jA09, j2);
                return;
            }
            return;
        }
        if (iHashCode == 283905024) {
            if (str.equals("rtc_effect_download_complete")) {
                long j3 = this.A01;
                String str3 = this.A05;
                C1919793a c1919793a = (C1919793a) C273418w.A0D(c175558Hj.A08);
                synchronized (c1919793a) {
                    Map map = c1919793a.A03;
                    Long lValueOf = Long.valueOf(j3);
                    Set set = (Set) map.get(lValueOf);
                    if (set != null) {
                        set.remove(str3);
                        if (set.isEmpty()) {
                            map.remove(lValueOf);
                            C1919793a.A00(c1919793a, j3);
                        }
                    }
                    if (map.isEmpty()) {
                        ((InterfaceC89804Gu) C273418w.A0D(c1919793a.A01)).Coy(c1919793a.A02);
                        c1919793a.A04.clear();
                    }
                }
                EffectItem effectItemA04 = AbstractC165627oS.A0O(c175558Hj.A09).A04(String.valueOf(j3));
                if (effectItemA04 == null || !effectItemA04.A05()) {
                    return;
                }
                Iterator it = c175558Hj.A0C.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                return;
            }
            return;
        }
        if (iHashCode == 1750873851 && str.equals("rtc_effect_download_start")) {
            long j4 = this.A01;
            String str4 = this.A05;
            C1919793a c1919793a2 = (C1919793a) C273418w.A0D(c175558Hj.A08);
            synchronized (c1919793a2) {
                Map map2 = c1919793a2.A03;
                Long lValueOf2 = Long.valueOf(j4);
                if (map2.containsKey(lValueOf2)) {
                    Set set2 = (Set) map2.get(lValueOf2);
                    if (set2 != null) {
                        set2.add(str4);
                    }
                } else {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    hashSetA0x.add(str4);
                    map2.put(lValueOf2, hashSetA0x);
                }
                CallModel callModelA00 = AbstractC186988qx.A00(c1919793a2.A00.A00);
                if (map2.size() == 1) {
                    c1919793a2.A04.addAll(C8R2.A09(callModelA00));
                    ((InterfaceC89804Gu) C273418w.A0D(c1919793a2.A01)).A6Q(c1919793a2.A02);
                }
            }
            C8HU c8huA0O = AbstractC165627oS.A0O(c175558Hj.A09);
            String strValueOf = String.valueOf(j4);
            EffectItem effectItemA042 = c8huA0O.A04(strValueOf);
            if (effectItemA042 == null || !effectItemA042.A05()) {
                return;
            }
            for (C9a6 c9a6 : c175558Hj.A0C) {
                if (c9a6 instanceof C191388zb) {
                    C191388zb c191388zb = (C191388zb) c9a6;
                    if (c191388zb.f603$t == 0) {
                        C175488Hc c175488Hc = (C175488Hc) c191388zb.A00;
                        EffectItem effectItemA043 = C175488Hc.A00(c175488Hc).A04(strValueOf);
                        if (effectItemA043 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c175488Hc.A0A(C8I5.A08, effectItemA043, false);
                    } else {
                        continue;
                    }
                }
            }
        }
    }
}
