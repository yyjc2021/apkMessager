package p000X;

import android.content.res.Resources;

/* renamed from: X.79k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1520379k {
    public static final String A00(HT1 ht1, InterfaceC164647mX interfaceC164647mX) throws Resources.NotFoundException {
        String strA0l;
        C24750yX.A0G(ht1, 1);
        if (interfaceC164647mX instanceof C6EL) {
            return ((C6EL) interfaceC164647mX).A07;
        }
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        if (abstractC187088rA.A0F) {
            strA0l = ht1.getString(2132025868);
        } else {
            C5W0 c5w0 = abstractC187088rA.A05;
            String str = c5w0.A0A;
            if (str == null) {
                str = c5w0.A07;
                C24750yX.A0C(str);
            }
            strA0l = AbstractC93744aC.A0l(ht1, str, 2132025867);
        }
        C24750yX.A0C(strA0l);
        return strA0l;
    }
}
