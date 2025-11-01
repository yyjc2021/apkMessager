package p000X;

import java.io.Serializable;
import java.util.Collections;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC72673Vr implements Serializable {
    public static final long serialVersionUID = 1;

    public C36s A00(AbstractC63372to abstractC63372to, C38381lL c38381lL) {
        Set setA0y;
        C36s c36s = new C36s(abstractC63372to, c38381lL, null, "get", "is");
        Class cls = c38381lL.A05;
        RuntimeException runtimeException = C3M8.A04;
        if (runtimeException != null) {
            throw runtimeException;
        }
        C3M8 c3m8 = C3M8.A03;
        Object[] objArrA00 = C3M8.A00(c3m8, cls);
        if (objArrA00 == null) {
            setA0y = Collections.emptySet();
        } else {
            int length = objArrA00.length;
            String[] strArr = new String[length];
            int i = 0;
            while (i < length) {
                try {
                    strArr[i] = (String) c3m8.A00.invoke(objArrA00[i], null);
                    i++;
                } catch (Exception e) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i), Integer.valueOf(length), C38991mN.A06(cls)), e);
                }
            }
            setA0y = AnonymousClass001.A0y(strArr);
        }
        c36s.A00 = setA0y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c36s;
    }
}
