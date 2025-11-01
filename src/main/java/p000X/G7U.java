package p000X;

/* loaded from: classes7.dex */
public final class G7U {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(SXx sXx, String str) {
        String string;
        if (sXx.equals(SXx.A05) || sXx.equals(SXx.A03)) {
            return;
        }
        if (sXx.ordinal() == 218) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(sXx);
            string = AnonymousClass001.A0e("_UPSELL", sbA0k);
        } else {
            string = sXx.toString();
        }
        EnumC56831SXt enumC56831SXtValueOf = EnumC56831SXt.valueOf(string);
        if (C18N.A1X(C1CO.A08(), 36320605687005804L)) {
            return;
        }
        C24750yX.A0G(enumC56831SXtValueOf, 1);
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A04, C273418w.A03(this.A00), C18M.A00(1350));
        if (c62112rgA0K.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA0K, str);
            c62112rgA0K.A5q(enumC56831SXtValueOf, "upsell_flow_entry_point");
            c62112rgA0K.A0I("upsell_type");
            c62112rgA0K.Beo();
        }
    }
}
