package p000X;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Haz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36650Haz {
    public final C36626Hab A00;
    public final C36704Hbr A01;
    public final List A02;
    public final Map A03;
    public final Set A04 = AbstractC165607oQ.A1B();

    public C36650Haz(C36626Hab c36626Hab, C36704Hbr c36704Hbr, List list, Map map) {
        this.A00 = c36626Hab;
        this.A01 = c36704Hbr;
        this.A02 = AbstractC12100Xa.A0g(list);
        this.A03 = new LinkedHashMap(map);
    }
}
