package p000X;

import java.io.StringWriter;
import java.util.HashMap;

/* renamed from: X.3D5, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3D5 {
    public static final HashMap A00(C06T c06t) {
        int i = c06t.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i2 = 0; i2 < i; i2++) {
            String strA0G = c06t.A0G(i2);
            C24750yX.A0C(strA0G);
            Object objA0E = c06t.A0E(i2);
            if (strA0G.equals("extra") && (objA0E instanceof C06T)) {
                StringWriter stringWriter = new StringWriter();
                C06U.A00().AQq((C0n4) objA0E, stringWriter);
                objA0E = stringWriter.toString();
            }
            mapA0w.put(strA0G, objA0E);
        }
        return mapA0w;
    }
}
