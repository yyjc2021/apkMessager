package p000X;

import android.view.ViewParent;
import java.util.List;

/* renamed from: X.1x4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1x4 {
    public static final int A00(List list, boolean z) {
        int size;
        C24750yX.A0G(list, 0);
        if (!z) {
            int size2 = list.size();
            size = 0;
            while (size < size2) {
                Object obj = list.get(size);
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (((C51612Qg) obj).A02().Cq6()) {
                    return size;
                }
                size++;
            }
            return -1;
        }
        size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                Object obj2 = list.get(size);
                if (obj2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (!((C51612Qg) obj2).A02().Cq6()) {
                    if (i < 0) {
                        break;
                    }
                    size = i;
                } else {
                    break;
                }
            }
        }
        return -1;
    }

    public static final String A01(ViewParent viewParent, C1x4 c1x4, List list) {
        if (viewParent != null) {
            list.add(viewParent);
            return A01(viewParent.getParent(), c1x4, list);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int iA05 = AnonymousClass001.A05(list);
        if (iA05 >= 0) {
            int i = 0;
            while (true) {
                int i2 = iA05 - 1;
                Object obj = list.get(iA05);
                for (int i3 = 0; i3 < i; i3++) {
                    sbA0k.append("  ");
                }
                sbA0k.append(obj);
                sbA0k.append("\n");
                i++;
                if (i2 < 0) {
                    break;
                }
                iA05 = i2;
            }
        }
        return C24750yX.A03(sbA0k);
    }

    public static final void A02(C4Ln c4Ln, String str, int i, int i2, boolean z) {
        String name;
        if (z) {
            if (i2 >= 0 && i2 <= i) {
                return;
            }
        } else if (i2 >= 0 && i2 < i) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Trying to [");
        sbA0k.append(str);
        sbA0k.append("] while index is out of bounds (index=");
        sbA0k.append(i2);
        sbA0k.append(", size=");
        sbA0k.append(i);
        sbA0k.append("). This likely means data passed to the section had duplicates or a mutable data model. Component involved in the error whose backing data model may have duplicates: ");
        if (c4Ln == null || (name = c4Ln.getName()) == null) {
            name = "NULL";
        }
        sbA0k.append(name);
        String strA0e = AnonymousClass001.A0e(". Read more here: https://fblitho.com/docs/sections/best-practices/#avoiding-indexoutofboundsexception", sbA0k);
        C24750yX.A0G(strA0e, 1);
        throw new C74413b7(strA0e, null);
    }

    public static final boolean A03(C51612Qg c51612Qg) {
        boolean z;
        Boolean bool;
        synchronized (c51612Qg) {
            z = c51612Qg.A07;
        }
        if (!z) {
            return false;
        }
        Object objAiD = c51612Qg.A02().AiD("prevent_release");
        return (((objAiD instanceof Boolean) && (bool = (Boolean) objAiD) != null && bool.booleanValue()) || c51612Qg.A02().BbU() || c51612Qg.A01() == null) ? false : true;
    }
}
