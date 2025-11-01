package p000X;

import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.3KU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3KU {
    public static C1084957q A00(AbstractC63372to abstractC63372to, C38381lL c38381lL, List list) {
        int i;
        C1084857o c1084857o;
        RuntimeException runtimeException = C3M8.A04;
        if (runtimeException != null) {
            throw runtimeException;
        }
        C3M8 c3m8 = C3M8.A03;
        Class cls = c38381lL.A05;
        Object[] objArrA00 = C3M8.A00(c3m8, cls);
        if (objArrA00 == null) {
            return null;
        }
        int length = objArrA00.length;
        C3BD[] c3bdArr = new C3BD[length];
        for (int i2 = 0; i2 < length; i2++) {
            try {
                String str = (String) c3m8.A00.invoke(objArrA00[i2], null);
                try {
                    Class cls2 = (Class) c3m8.A01.invoke(objArrA00[i2], null);
                    C3BD c3bd = new C3BD();
                    c3bd.A00 = cls2;
                    c3bd.A01 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c3bdArr[i2] = c3bd;
                } catch (Exception e) {
                    throw new IllegalArgumentException(String.format("Failed to access type of field #%d (of %d) of Record type %s", Integer.valueOf(i2), Integer.valueOf(length), C38991mN.A06(cls)), e);
                }
            } catch (Exception e2) {
                throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i2), Integer.valueOf(length), C38991mN.A06(cls)), e2);
            }
        }
        if (length == 0 && (c1084857o = C38381lL.A00(c38381lL).A00) != null) {
            return new C1084957q(null, c1084857o);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1084957q c1084957q = (C1084957q) it.next();
            AbstractC65052x4 abstractC65052x4 = c1084957q.A04;
            if (abstractC65052x4.A0F() == length) {
                while (i < length) {
                    i = abstractC65052x4.A0I(i).equals(c3bdArr[i].A00) ? i + 1 : 0;
                }
                C38981mM[] c38981mMArr = new C38981mM[length];
                for (int i3 = 0; i3 < length; i3++) {
                    c38981mMArr[i3] = C38981mM.A00(c3bdArr[i3].A01);
                }
                if (c1084957q.A03 != null) {
                    return c1084957q;
                }
                int iA0F = abstractC65052x4.A0F();
                if (iA0F == 0) {
                    C38981mM[] c38981mMArr2 = C1084957q.A06;
                    c1084957q.A02 = c38981mMArr2;
                    c1084957q.A03 = c38981mMArr2;
                    return c1084957q;
                }
                c1084957q.A02 = new C38981mM[iA0F];
                c1084957q.A03 = c38981mMArr;
                AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
                for (int i4 = 0; i4 < iA0F; i4++) {
                    C38981mM c38981mMA0H = abstractC72713VxA02.A0H(abstractC65052x4.A0H(i4));
                    if (c38981mMA0H != null && !c38981mMA0H.A02()) {
                        c1084957q.A02[i4] = c38981mMA0H;
                    }
                }
                return c1084957q;
            }
        }
        throw AbstractC10760Rg.A04("Failed to find the canonical Record constructor of type ", C38991mN.A04(c38381lL.A03));
    }
}
