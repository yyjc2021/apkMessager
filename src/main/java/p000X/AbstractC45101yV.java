package p000X;

import java.util.Map;

/* renamed from: X.1yV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC45101yV {
    public static final C45111yW A00(C45111yW c45111yW) {
        C45111yW c45111yW2 = new C45111yW();
        if (c45111yW != null) {
            Map map = c45111yW.A00;
            C24750yX.A0C(map);
            synchronized (map) {
                c45111yW2.A00.putAll(map);
            }
        }
        return c45111yW2;
    }
}
