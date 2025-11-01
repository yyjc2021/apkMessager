package p000X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.3LS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3LS {
    public static C3LS A01;
    public final C47P A00 = C37991kY.A00();

    public static HashMap A00(C3LS c3ls, AbstractC38141kx abstractC38141kx) {
        try {
            Iterator itA0Q = c3ls.A00.A0F(abstractC38141kx.toString().contains("\\") ? abstractC38141kx.A0L() : abstractC38141kx.toString()).A0Q();
            HashMap mapA0w = AnonymousClass001.A0w();
            while (itA0Q.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
                mapA0w.put(entryA13.getKey(), ((AbstractC38141kx) entryA13.getValue()).A0L());
            }
            return mapA0w;
        } catch (AbstractC79203mA | IOException unused) {
            return null;
        }
    }

    public String A01(AbstractC38141kx abstractC38141kx) {
        try {
            return abstractC38141kx instanceof C2R9 ? abstractC38141kx.A0K() : this.A00.A0T(abstractC38141kx);
        } catch (AbstractC79203mA unused) {
            return null;
        }
    }

    public ArrayList A02(AbstractC38141kx abstractC38141kx) {
        if (abstractC38141kx == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (!abstractC38141kx.A0U()) {
            arrayListA0t.add(A01(abstractC38141kx));
            return arrayListA0t;
        }
        Iterator it = abstractC38141kx.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(A01((AbstractC38141kx) it.next()));
        }
        return arrayListA0t;
    }
}
