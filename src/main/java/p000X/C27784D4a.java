package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.D4a */
/* loaded from: classes6.dex */
public final class C27784D4a {
    public final Map A00;
    public final Map A01;
    public final C0WC A02;
    public final C0WC A03;
    public final C0WF A04;
    public final C0WF A05;

    public C27784D4a() {
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A02 = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(null);
        this.A03 = c0vwA002;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        this.A00 = linkedHashMapA10;
        this.A04 = c0vwA00;
        this.A05 = c0vwA002;
        this.A01 = linkedHashMapA10;
    }

    public static BQ2 A00(C273418w c273418w) {
        return (BQ2) ((C27784D4a) c273418w.A00.get()).A04.getValue();
    }

    public final void A01() {
        C2D2 c2d2 = (C2D2) this.A05.getValue();
        if (c2d2 != null) {
            c2d2.close();
        }
        this.A03.D60(null);
    }
}
