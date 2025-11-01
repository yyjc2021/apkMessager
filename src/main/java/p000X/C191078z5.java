package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableMap;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* renamed from: X.8z5 */
/* loaded from: classes5.dex */
public final class C191078z5 {
    public ImmutableMap A00;
    public final C273418w A01 = AbstractC93734aB.A0b();
    public final C273418w A02 = C273318u.A00(131137);

    public final String A00(String str) throws NumberFormatException {
        ImmutableMap.Builder builder;
        ImmutableMap immutableMapA0R = this.A00;
        if (immutableMapA0R == null) {
            String strA19 = AbstractC165607oQ.A19(C1DO.A0A, AbstractC93744aC.A0L(this.A01), 36873608496873631L);
            C24750yX.A0C(strA19);
            if (strA19.length() == 0) {
                builder = new ImmutableMap.Builder(4);
            } else {
                builder = new ImmutableMap.Builder(4);
                for (String str2 : C18N.A1b(new C03L(";").A04(strA19, 0), 0)) {
                    if (str2 != null && str2.length() != 0) {
                        String[] strArrA1M = AbstractC93764aE.A1M(str2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                        if (strArrA1M.length >= 3) {
                            String str3 = strArrA1M[0];
                            String str4 = strArrA1M[1];
                            try {
                                double d = Double.parseDouble(strArrA1M[2]);
                                int length = str3.length() - 1;
                                int i = 0;
                                boolean z = false;
                                while (i <= length) {
                                    int i2 = length;
                                    if (!z) {
                                        i2 = i;
                                    }
                                    boolean zA1K = AbstractC93764aE.A1K(str3, i2);
                                    if (z) {
                                        if (!zA1K) {
                                            break;
                                        }
                                        length--;
                                    } else if (zA1K) {
                                        i++;
                                    } else {
                                        z = true;
                                    }
                                }
                                String strA0o = AbstractC93754aD.A0o(length, i, str3);
                                C24750yX.A0G(str4, 1);
                                C199819cR c199819cR = new C199819cR();
                                if (d < 0.0d) {
                                    throw C18N.A0k();
                                }
                                c199819cR.A01 = str4;
                                c199819cR.A00 = d;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder.put(strA0o, c199819cR);
                            } catch (NumberFormatException unused) {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            immutableMapA0R = AbstractC93744aC.A0R(builder);
            this.A00 = immutableMapA0R;
        }
        C199819cR c199819cR2 = null;
        C199819cR c199819cR3 = (C199819cR) immutableMapA0R.get(str);
        if (c199819cR3 == null) {
            ImmutableMap immutableMap = this.A00;
            if (immutableMap != null) {
                c199819cR2 = (C199819cR) immutableMap.get("*");
            }
        } else {
            c199819cR2 = c199819cR3;
        }
        if (c199819cR2 == null) {
            return "";
        }
        double d2 = c199819cR2.A00;
        boolean z2 = false;
        if (d2 > 0.0d && (d2 >= 1.0d || ((Random) C273418w.A0D(this.A02)).nextDouble() < d2)) {
            z2 = true;
        }
        return z2 ? c199819cR2.A01 : "";
    }
}
