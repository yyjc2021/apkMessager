package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.JkP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41609JkP {
    public String A00;
    public List A01;
    public List A02;

    public static C41609JkP A00(String str) {
        String strDDh;
        if (str == null) {
            return null;
        }
        try {
            C36524HXb c36524HXbA0g = AbstractC36439HSu.A0g(str);
            C41609JkP c41609JkP = new C41609JkP();
            if (c36524HXbA0g.A01 != C0RG.A0C) {
                c36524HXbA0g.DB9();
                return null;
            }
            while (c36524HXbA0g.BlV() != C0RG.A0N) {
                String str2 = c36524HXbA0g.A02;
                boolean zA1U = C18O.A1U(AbstractC36527HXe.A00(str2), 32);
                c36524HXbA0g.BlV();
                if (!zA1U) {
                    ArrayList arrayListA0t = null;
                    ArrayList arrayListA0t2 = null;
                    if ("path".equals(str2)) {
                        S1C s1c = c36524HXbA0g.A00;
                        c41609JkP.A00 = s1c.BZc() ? null : s1c.DDh();
                    } else if ("templates".equals(str2)) {
                        if (c36524HXbA0g.A01 == C0RG.A00) {
                            arrayListA0t2 = AnonymousClass001.A0t();
                            while (c36524HXbA0g.BlV() != C0RG.A01) {
                                C40748JQs c40748JQsA00 = AbstractC36700Hbn.A00(null, c36524HXbA0g, null);
                                if (c40748JQsA00 != null) {
                                    arrayListA0t2.add(c40748JQsA00);
                                }
                            }
                        }
                        c41609JkP.A02 = arrayListA0t2;
                    } else if ("children".equals(str2)) {
                        if (c36524HXbA0g.A01 == C0RG.A00) {
                            arrayListA0t = AnonymousClass001.A0t();
                            while (c36524HXbA0g.BlV() != C0RG.A01) {
                                S1C s1c2 = c36524HXbA0g.A00;
                                if (!s1c2.BZc() && (strDDh = s1c2.DDh()) != null) {
                                    arrayListA0t.add(strDDh);
                                }
                            }
                        }
                        c41609JkP.A01 = arrayListA0t;
                    }
                }
                c36524HXbA0g.DB9();
            }
            return c41609JkP;
        } catch (Exception e) {
            throw C18N.A0r("Failed to parse BloksStreamComponents", e);
        }
    }
}
