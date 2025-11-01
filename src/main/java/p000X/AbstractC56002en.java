package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2en, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC56002en {
    public static final void A00(C066006y c066006y, C77173i9 c77173i9, String str) {
        Object objValueOf;
        C24750yX.A0G(c77173i9, 0);
        int size = c77173i9._children.size();
        for (int i = 0; i < size; i++) {
            AbstractC38141kx abstractC38141kxA0E = c77173i9.A0E(i);
            if (abstractC38141kxA0E == null || abstractC38141kxA0E.A0a()) {
                objValueOf = null;
            } else if (abstractC38141kxA0E.A0c()) {
                objValueOf = abstractC38141kxA0E.A0K();
            } else if (abstractC38141kxA0E.A0b()) {
                objValueOf = abstractC38141kxA0E.A0J();
            } else if (abstractC38141kxA0E.A0Z()) {
                objValueOf = Boolean.valueOf(abstractC38141kxA0E.A0S());
            } else {
                if (abstractC38141kxA0E.A0Y()) {
                    A02(c066006y.A0D(), (C2L6) abstractC38141kxA0E);
                } else {
                    if (!abstractC38141kxA0E.A0U()) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unsupported JSON type for '");
                        sbA0k.append(str);
                        sbA0k.append("': ");
                        sbA0k.append(abstractC38141kxA0E.A0I());
                        throw C18O.A0R(sbA0k);
                    }
                    A00(c066006y.A0C(), (C77173i9) abstractC38141kxA0E, str);
                }
            }
            C066006y.A00(c066006y, objValueOf);
        }
    }

    public static final void A01(C06T c06t, AbstractC38141kx abstractC38141kx, String str) {
        Object objValueOf;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(c06t, 2);
        if (abstractC38141kx == null || abstractC38141kx.A0a()) {
            objValueOf = null;
        } else if (abstractC38141kx.A0c()) {
            objValueOf = abstractC38141kx.A0K();
        } else if (abstractC38141kx.A0b()) {
            objValueOf = abstractC38141kx.A0J();
        } else {
            if (!abstractC38141kx.A0Z()) {
                if (abstractC38141kx.A0Y()) {
                    A02(c06t.A0D(str), (C2L6) abstractC38141kx);
                    return;
                } else if (abstractC38141kx.A0U()) {
                    A00(c06t.A0C(str), (C77173i9) abstractC38141kx, str);
                    return;
                } else {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Unsupported JSON type: ");
                    sbA0k.append(abstractC38141kx.A0I());
                    throw C18O.A0R(sbA0k);
                }
            }
            objValueOf = Boolean.valueOf(abstractC38141kx.A0S());
        }
        C06T.A00(c06t, objValueOf, str);
    }

    public static final void A02(C06T c06t, C2L6 c2l6) {
        Object objA0K;
        C24750yX.A0G(c2l6, 0);
        C24750yX.A0G(c06t, 1);
        Iterator itA0Q = c2l6.A0Q();
        while (itA0Q.hasNext()) {
            Map.Entry entry = (Map.Entry) itA0Q.next();
            C24750yX.A0F(entry);
            String str = (String) entry.getKey();
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) entry.getValue();
            if (abstractC38141kx.A0a()) {
                objA0K = null;
            } else if (abstractC38141kx.A0c()) {
                objA0K = abstractC38141kx.A0K();
            } else if (abstractC38141kx.A0b()) {
                objA0K = abstractC38141kx.A0J();
            } else if (abstractC38141kx.A0Z()) {
                objA0K = Boolean.valueOf(abstractC38141kx.A0S());
            } else if (abstractC38141kx.A0Y()) {
                A02(c06t.A0D(str), (C2L6) abstractC38141kx);
            } else {
                if (!abstractC38141kx.A0U()) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Unsupported JSON type for '");
                    sbA0k.append(str);
                    sbA0k.append("': ");
                    sbA0k.append(abstractC38141kx.A0I());
                    throw C18O.A0R(sbA0k);
                }
                A00(c06t.A0C(str), (C77173i9) abstractC38141kx, str);
            }
            C06T.A00(c06t, objA0K, str);
        }
    }
}
