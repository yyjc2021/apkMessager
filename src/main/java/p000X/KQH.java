package p000X;

import com.facebook.common.util.TriState;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KQH implements Runnable {
    public static final String __redex_internal_original_name = "VariableSamplingLoggingStrategy$LoggingRunnable";
    public C42383K5l A00;

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        C42383K5l c42383K5l = this.A00;
        if (c42383K5l.A0B) {
            Map map = c42383K5l.A0A;
            if (map.isEmpty()) {
                C273418w.A0G(c42383K5l.A03);
                C1BN.A0A();
                String strA0k = C18O.A0k(C1CO.A08(), 36885123303802447L);
                if (!AbstractC18130li.A0Q(strA0k)) {
                    int iHashCode = strA0k.hashCode();
                    Integer num = c42383K5l.A00;
                    if (num == null || iHashCode != num.intValue()) {
                        try {
                            map.clear();
                            JSONObject jSONObjectA18 = C18N.A18(strA0k);
                            Iterator<String> itKeys = jSONObjectA18.keys();
                            C24750yX.A0C(itKeys);
                            while (itKeys.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(itKeys);
                                C18N.A1N(strA0h, map, jSONObjectA18.getInt(strA0h));
                            }
                            c42383K5l.A00 = Integer.valueOf(iHashCode);
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            C42383K5l c42383K5l2 = this.A00;
            Map map2 = c42383K5l2.A0A;
            C104964wA c104964wA = (C104964wA) C273418w.A0D(c42383K5l2.A03);
            C1BN.A0A();
            int iA0B = (int) (TriState.YES == C273418w.A0D(c104964wA.A00) ? 10L : C18N.A0B(C1CO.A08(), 36603648327228328L));
            if (!map2.isEmpty()) {
                C2TX c2tx = (C2TX) C273418w.A0D(c42383K5l2.A05);
                AbstractC22360AkL.A1B(c42383K5l2.A08, c2tx);
                C56022ep c56022ep = (C56022ep) c2tx.A00().orNull();
                if (c56022ep == null || (str = c56022ep.A01) == null) {
                    str = "(null)";
                }
                C56022ep c56022ep2 = (C56022ep) c2tx.A00().orNull();
                if (c56022ep2 == null || (str2 = c56022ep2.A02) == null) {
                    str2 = "(null)";
                }
                Number numberA0m = C18N.A0m(AbstractC10760Rg.A0b(str, str2, ':'), map2);
                if (numberA0m != null) {
                    iA0B = numberA0m.intValue();
                }
            }
            if (((Random) C273418w.A0D(this.A00.A06)).nextInt(iA0B) == 0) {
                C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c42383K5l.A04), "mobile_uitracker_events"), 153);
                if (C0JZ.A00(c56332fO)) {
                    AbstractC93754aD.A0I(c42383K5l.A07).post(new KW2(c56332fO, this, iA0B));
                }
            }
        }
    }
}
