package p000X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0lx */
/* loaded from: classes.dex */
public abstract class AbstractC18280lx extends AbstractC18320m2 {
    public static final String A0l(String str) throws IOException {
        C24750yX.A0G(str, 0);
        C09P c09pA0A = C09O.A0A(new C254111d(0), new C18160ll(str, 3));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "");
        C09S c09s = new C09S(c09pA0A);
        int i = 0;
        while (c09s.hasNext()) {
            Object next = c09s.next();
            i++;
            if (i > 1) {
                sbA0k.append((CharSequence) "\n");
            }
            AbstractC18320m2.A0o(sbA0k, next, null);
        }
        sbA0k.append((CharSequence) "");
        return sbA0k.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0055, code lost:
    
        r2 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A0m(String str) {
        C24750yX.A0G(str, 0);
        List listA03 = C09O.A03(new C18160ll(str, 3));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA03) {
            if (!AbstractC18130li.A0Q((String) obj)) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            int length = strA0h.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (!C05B.A00(strA0h.charAt(i))) {
                    if (i == -1) {
                        break;
                    }
                } else {
                    i++;
                }
            }
            AnonymousClass001.A1J(arrayListA1R, i);
        }
        Number number = (Number) AbstractC12100Xa.A0K(arrayListA1R);
        int i2 = 0;
        int iIntValue = number != null ? number.intValue() : 0;
        int length2 = str.length();
        int length3 = "".length();
        int size = length2 + (listA03.size() * length3);
        C254111d c254111d = new C254111d(length3 == 0 ? 1 : 2);
        int iA05 = AnonymousClass001.A05(listA03);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj2 : listA03) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            String str2 = (String) obj2;
            if ((i2 != 0 && i2 != iA05) || !AbstractC18130li.A0Q(str2)) {
                C24750yX.A0G(str2, 0);
                if (iIntValue < 0) {
                    throw AbstractC10760Rg.A05("Requested character count ", " is less than zero.", iIntValue);
                }
                int length4 = str2.length();
                int i4 = iIntValue;
                if (iIntValue > length4) {
                    i4 = length4;
                }
                String strSubstring = str2.substring(i4);
                C24750yX.A0C(strSubstring);
                Object objInvoke = c254111d.invoke(strSubstring);
                Object obj3 = str2;
                if (objInvoke != null) {
                    obj3 = objInvoke;
                }
                arrayListA0t2.add(obj3);
            }
            i2 = i3;
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(size);
        AbstractC12100Xa.A12(sbA0l, "\n", "", "", arrayListA0t2, null, -1);
        return sbA0l.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public static final String A0n(String str) {
        C24750yX.A0G(str, 0);
        if (AbstractC18130li.A0Q("|")) {
            throw AnonymousClass001.A0L("marginPrefix must be non-blank string.");
        }
        List listA03 = C09O.A03(new C18160ll(str, 3));
        int length = str.length();
        int length2 = "".length();
        int size = length + (listA03.size() * length2);
        C254111d c254111d = new C254111d(length2 == 0 ? 1 : 2);
        int iA05 = AnonymousClass001.A05(listA03);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        for (Object obj : listA03) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            ?? r6 = (String) obj;
            if ((i != 0 && i != iA05) || !AbstractC18130li.A0Q(r6)) {
                int length3 = r6.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length3) {
                        break;
                    }
                    if (C05B.A00(r6.charAt(i3))) {
                        i3++;
                    } else if (i3 != -1 && r6.startsWith("|", i3)) {
                        String strSubstring = r6.substring(i3 + "|".length());
                        C24750yX.A0C(strSubstring);
                        Object objInvoke = c254111d.invoke(strSubstring);
                        if (objInvoke != null) {
                            r6 = objInvoke;
                        }
                    }
                }
                arrayListA0t.add(r6);
            }
            i = i2;
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(size);
        AbstractC12100Xa.A12(sbA0l, "\n", "", "", arrayListA0t, null, -1);
        return sbA0l.toString();
    }
}
