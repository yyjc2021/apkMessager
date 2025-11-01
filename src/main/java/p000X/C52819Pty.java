package p000X;

import java.util.HashMap;

/* renamed from: X.Pty, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52819Pty {
    public CS7[] A00;
    public CS7[] A01;
    public CS7[] A02;

    public final HashMap A00() {
        HashMap mapA0w = AnonymousClass001.A0w();
        CS7[] cs7Arr = this.A00;
        if (cs7Arr != null && cs7Arr.length != 0) {
            C09U c09u = new C09U(cs7Arr);
            while (c09u.hasNext()) {
                mapA0w.putAll(((CS7) c09u.next()).A00);
            }
        }
        CS7[] cs7Arr2 = this.A02;
        if (cs7Arr2 != null && cs7Arr2.length != 0) {
            C09U c09u2 = new C09U(cs7Arr2);
            while (c09u2.hasNext()) {
                mapA0w.putAll(((CS7) c09u2.next()).A00);
            }
        }
        CS7[] cs7Arr3 = this.A01;
        if (cs7Arr3 != null && cs7Arr3.length != 0) {
            C09U c09u3 = new C09U(cs7Arr3);
            while (c09u3.hasNext()) {
                mapA0w.putAll(((CS7) c09u3.next()).A00);
            }
        }
        return mapA0w;
    }

    public final boolean A01() {
        CS7[] cs7Arr = this.A00;
        if (cs7Arr != null && cs7Arr.length != 0) {
            return false;
        }
        CS7[] cs7Arr2 = this.A02;
        if (cs7Arr2 != null && cs7Arr2.length != 0) {
            return false;
        }
        CS7[] cs7Arr3 = this.A01;
        return cs7Arr3 == null || cs7Arr3.length == 0;
    }
}
