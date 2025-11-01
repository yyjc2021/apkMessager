package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.3k2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C3k2 {
    public final int A00;
    public final C83093tF[] A01;

    public C3k2(C49I c49i) {
        ConcurrentMapC38041kn concurrentMapC38041kn = ((C38031km) c49i).A00;
        int size = concurrentMapC38041kn.size();
        int i = 8;
        while (i < (size > 64 ? (size >> 2) + size : size + size)) {
            i += i;
        }
        this.A00 = i - 1;
        C83093tF[] c83093tFArr = new C83093tF[i];
        Iterator it = concurrentMapC38041kn.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            C83123tI c83123tI = (C83123tI) entry.getKey();
            JsonSerializer jsonSerializer = (JsonSerializer) entry.getValue();
            int iHashCode = c83123tI.hashCode() & this.A00;
            c83093tFArr[iHashCode] = new C83093tF(jsonSerializer, c83093tFArr[iHashCode], c83123tI);
        }
        this.A01 = c83093tFArr;
    }

    public JsonSerializer A00(AbstractC38111ku abstractC38111ku) {
        C83093tF c83093tF = this.A01[(abstractC38111ku.hashCode() - 1) & this.A00];
        if (c83093tF != null) {
            do {
                if (!c83093tF.A04 && abstractC38111ku.equals(c83093tF.A00)) {
                    return c83093tF.A01;
                }
                c83093tF = c83093tF.A02;
            } while (c83093tF != null);
        }
        return null;
    }

    public JsonSerializer A01(Class cls) {
        C83093tF c83093tF = this.A01[cls.getName().hashCode() & this.A00];
        if (c83093tF != null) {
            do {
                if (c83093tF.A03 == cls && !c83093tF.A04) {
                    return c83093tF.A01;
                }
                c83093tF = c83093tF.A02;
            } while (c83093tF != null);
        }
        return null;
    }
}
