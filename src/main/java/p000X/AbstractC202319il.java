package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202319il {
    public static final C9HF A00(C194199El c194199El) {
        String strA0n;
        HT4 ht4A0J = C18N.A0J(c194199El, C194189Ek.class, 103308861, -852588313);
        if (ht4A0J == null) {
            return null;
        }
        String strA0q = ht4A0J.A0q();
        if (strA0q == null) {
            strA0q = "";
        }
        String strA0t = ht4A0J.A0t(3029410);
        if (strA0t == null) {
            strA0t = "";
        }
        HT4 ht4A0J2 = C18N.A0J(ht4A0J, C194179Ej.class, -163755499, 1290083388);
        if (ht4A0J2 == null || (strA0n = ht4A0J2.A0n()) == null) {
            strA0n = "";
        }
        String strA0t2 = ht4A0J.A0t(-1271256724);
        if (strA0t2 == null) {
            strA0t2 = "";
        }
        String strA0t3 = ht4A0J.A0t(1759868518);
        if (strA0t3 == null) {
            strA0t3 = "";
        }
        String strA0t4 = ht4A0J.A0t(-1200003490);
        if (strA0t4 == null) {
            strA0t4 = "";
        }
        String strA0t5 = ht4A0J.A0t(238146356);
        if (strA0t5 == null) {
            strA0t5 = "";
        }
        boolean booleanValue = ht4A0J.getBooleanValue(1375792975);
        C9HF c9hf = new C9HF();
        c9hf.A00 = strA0t;
        c9hf.A06 = strA0q;
        c9hf.A01 = strA0n;
        c9hf.A03 = strA0t2;
        c9hf.A02 = strA0t3;
        c9hf.A05 = strA0t4;
        c9hf.A04 = strA0t5;
        c9hf.A07 = booleanValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9hf;
    }
}
