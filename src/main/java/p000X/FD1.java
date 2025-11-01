package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class FD1 extends AbstractC1519779e {
    public final C273418w A01 = C273518x.A00(99093);
    public final C273418w A00 = C273318u.A00(66756);
    public final C273418w A02 = C273318u.A00(99742);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws JSONException, NumberFormatException, FQ5 {
        Integer num;
        C1BN.A0A();
        boolean z = false;
        try {
            try {
                try {
                    JSONObject jSONObjectA18 = C18N.A18(C18O.A0k(C1CO.A08(), 36875399497581080L));
                    String string = jSONObjectA18.getString("new_locale");
                    String string2 = jSONObjectA18.getString("current_locale");
                    boolean z2 = jSONObjectA18.getBoolean("bypass_current_locale");
                    long j = -1;
                    try {
                        String string3 = jSONObjectA18.getString("trigger_time");
                        if (string3 != null && string3.length() != 0) {
                            j = Long.parseLong(string3);
                        }
                    } catch (NumberFormatException | JSONException unused) {
                    }
                    String string4 = jSONObjectA18.getString("switch_type");
                    C24750yX.A0C(string4);
                    String strA0t = AbstractC93754aD.A0t(string4);
                    if (strA0t.equals("FORCED_SWITCH_MULTI")) {
                        num = C0RG.A00;
                    } else {
                        if (!strA0t.equals("PROMPTED_SWITCH_MULTI")) {
                            throw AnonymousClass001.A0L(strA0t);
                        }
                        num = C0RG.A01;
                    }
                    if (num == C0RG.A01) {
                        G1z g1z = (G1z) C273418w.A0D(this.A01);
                        long jAxM = C273418w.A0B(g1z.A00).AxM(AbstractC33633Fss.A01, -1L);
                        if (jAxM == -1 || j > jAxM) {
                            if (((C4Cr) C273418w.A0D(g1z.A01)).A00().contains(C05D.A00(AbstractC33061bF.A00(string))) && (z2 || C24750yX.areEqual(((C1D3) C273418w.A0D(g1z.A02)).A03().toString(), AbstractC33061bF.A00(string2)))) {
                                try {
                                    if (ECI.A1b(((C34214GCw) C273418w.A0D(this.A00)).A00(AbstractC33061bF.A00(string)))) {
                                        C273418w.A0G(this.A02);
                                        z = true;
                                        return true;
                                    }
                                } catch (InterruptedException | ExecutionException e) {
                                    C18960nH.A05(FD1.class, "Exception while checking if resources are cached.", e);
                                }
                            }
                        }
                    }
                    C273418w.A0G(this.A02);
                    return z;
                } catch (IllegalArgumentException e2) {
                    throw new FQ5(e2);
                }
            } catch (JSONException e3) {
                throw new FQ5(e3);
            }
        } catch (FQ5 e4) {
            C18960nH.A05(FD1.class, "Failure decoding override info", e4);
            return z;
        }
    }
}
