package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.4vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104614vC {
    public final Map A00 = new LinkedHashMap();

    public void A00(OYk oYk) {
        C24750yX.A0G(oYk, 0);
        Map map = this.A00;
        map.put(oYk.BEN(), oYk);
        if (C24750yX.areEqual(oYk.BEN(), oYk.B3d())) {
            return;
        }
        map.put(oYk.B3d(), oYk);
    }
}
