package p000X;

import java.util.Map;

/* renamed from: X.Cw2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27492Cw2 {
    public final C0M4 A00 = AbstractC165607oQ.A0P();
    public final Map A01 = AnonymousClass001.A0w();

    public final boolean A00(String str) {
        Map map = this.A01;
        Number numberA0m = C18N.A0m(str, map);
        long jNow = ((C0Js) this.A00.get()).now();
        AnonymousClass001.A1B(str, jNow, map);
        return numberA0m == null || Math.abs(jNow - numberA0m.longValue()) > 2000;
    }
}
