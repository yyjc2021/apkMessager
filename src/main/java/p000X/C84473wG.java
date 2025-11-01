package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.3wG */
/* loaded from: classes3.dex */
public final class C84473wG {
    public C69583Gk A00;

    public final void A00(String str) {
        C69583Gk c69583Gk = this.A00;
        if (c69583Gk != null) {
            C64492w3 c64492w3 = c69583Gk.A00;
            C273418w c273418wA00 = AbstractC29061Hl.A00(c64492w3.A01, c64492w3.A03, 49281);
            boolean zAreEqual = C24750yX.areEqual(str, "SEARCH_AI_PROMPT");
            C5TV c5tv = (C5TV) c273418wA00.A00.get();
            if (zAreEqual) {
                EFF eff = (EFF) c5tv.A0F.get();
                Long lA02 = c5tv.A0I.A02(c5tv.A09);
                eff.A06 = true;
                if (lA02 != null) {
                    eff.A03 = ImmutableList.m411of((Object) lA02.toString());
                }
                EFF.A00(eff);
                return;
            }
            FN5 fn5 = c64492w3.A0E;
            if (c5tv.A0R()) {
                C5UK.A08(C4SM.DWELL, (C5UK) c5tv.A0E.get(), fn5, null, null);
            }
            boolean z = false;
            c5tv.A04 = false;
            c5tv.A05 = false;
            c64492w3.A0J = true;
            if (str != null && (str.equals("SEARCH_AI_TYPEAHEAD") || str.equals("SEARCH_AI_TYPEAHEAD_AIRPLANE_SEND") || str.equals("SEARCH_AI_TYPEAHEAD_KEYBOARD_SEND"))) {
                z = true;
            }
            C64492w3.A06(c64492w3, !z);
        }
    }
}
