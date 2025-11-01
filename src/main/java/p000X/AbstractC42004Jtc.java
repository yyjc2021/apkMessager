package p000X;

import android.content.Context;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jtc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC42004Jtc {
    /* JADX WARN: Multi-variable type inference failed */
    public static int A00(I8G i8g) {
        String strA0m;
        if (i8g == null) {
            return 0;
        }
        int iA04 = AbstractC93734aB.A04(i8g.A0k()) + 31;
        C4GG it = i8g.B8R().iterator();
        while (it.hasNext()) {
            L0S l0s = (L0S) it.next();
            C58462jc c58462jcAmP = l0s.AmP();
            if (c58462jcAmP != null && (strA0m = c58462jcAmP.A0m()) != null) {
                iA04 = AbstractC93734aB.A05(strA0m, iA04 * 31);
            }
            TreeJNI treeJNI = (TreeJNI) l0s;
            iA04 = (((iA04 * 31) + ECG.A01(treeJNI)) * 31) + ECG.A02(treeJNI);
        }
        return iA04;
    }

    public static C40227J5q A01(Context context) {
        EnumC41571rt enumC41571rt = EnumC41571rt.A0B;
        C41611rx c41611rx = C41601rw.A02;
        int iA03 = c41611rx.A03(context, enumC41571rt);
        int iA032 = c41611rx.A03(context, EnumC41571rt.A2S);
        Integer num = C0RG.A01;
        C40227J5q c40227J5q = new C40227J5q();
        c40227J5q.A01 = iA03;
        c40227J5q.A00 = iA032;
        c40227J5q.A03 = num;
        c40227J5q.A02 = num;
        c40227J5q.A04 = true;
        c40227J5q.A05 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40227J5q;
    }

    public static ImmutableList A02(I8G i8g, ImmutableSet immutableSet) {
        ImmutableList immutableListB8R = i8g.B8R();
        if (immutableListB8R == null) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableListB8R.iterator();
        while (it.hasNext()) {
            C58462jc c58462jcAmP = ((L0S) it.next()).AmP();
            if (c58462jcAmP != null && A05(c58462jcAmP, immutableSet)) {
                builder.add((Object) C18O.A0c(c58462jcAmP.A0m()));
            }
        }
        return builder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String A03(L0T l0t) throws J08 {
        String strA0k;
        if (l0t == 0 || (strA0k = ((HT4) l0t).A0k()) == null) {
            return null;
        }
        ImmutableList immutableListB8R = l0t.B8R();
        if (immutableListB8R == null) {
            return strA0k;
        }
        StringBuilder sb = new StringBuilder(strA0k);
        ArrayList arrayListA02 = AbstractC29301Ir.A02(immutableListB8R);
        Collections.sort(arrayListA02, new HZX(7));
        Iterator it = arrayListA02.iterator();
        while (it.hasNext()) {
            L0S l0s = (L0S) it.next();
            C58462jc c58462jcAmP = l0s.AmP();
            if (c58462jcAmP != null && A05(c58462jcAmP, null)) {
                try {
                    TreeJNI treeJNI = (TreeJNI) l0s;
                    int iA02 = ECG.A02(treeJNI);
                    int iA01 = ECG.A01(treeJNI);
                    try {
                        int iOffsetByCodePoints = Character.offsetByCodePoints(strA0k, 0, iA02);
                        int iOffsetByCodePoints2 = Character.offsetByCodePoints(strA0k, iOffsetByCodePoints, iA01) - iOffsetByCodePoints;
                        if (c58462jcAmP.getTypeName() != null ? "DelightAtRange".equals(c58462jcAmP.getTypeName()) : false) {
                            int i = iOffsetByCodePoints2 + iOffsetByCodePoints;
                            sb.replace(iOffsetByCodePoints, i, AbstractC10760Rg.A0M(strA0k.substring(iOffsetByCodePoints, i), '\ufeff'));
                        } else {
                            int i2 = iOffsetByCodePoints + iOffsetByCodePoints2;
                            sb.replace(iOffsetByCodePoints, i2, AbstractC10760Rg.A12("@[", c58462jcAmP.A0m(), ":", strA0k.substring(iOffsetByCodePoints, i2), "]"));
                        }
                    } catch (IndexOutOfBoundsException unused) {
                        throw new J08();
                    }
                } catch (J08 e) {
                    C18960nH.A0J("MentionsUtils", e.getMessage(), e);
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean A04(I8G i8g, I8G i8g2) {
        if (i8g != null || i8g2 != null) {
            if (i8g != null && i8g2 != null && AbstractC29281Ij.A0B(i8g.A0k(), i8g2.A0k())) {
                ImmutableList immutableListB8R = i8g.B8R();
                ImmutableList immutableListB8R2 = i8g2.B8R();
                if (immutableListB8R.size() == immutableListB8R2.size()) {
                    for (int i = 0; i < immutableListB8R.size(); i++) {
                        L0S l0s = (L0S) immutableListB8R.get(i);
                        L0S l0s2 = (L0S) immutableListB8R2.get(i);
                        if ((l0s.AmP() == null && l0s2.AmP() == null) || (l0s.AmP() != null && l0s2.AmP() != null && AbstractC29281Ij.A0B(l0s.AmP().A0m(), l0s2.AmP().A0m()) && ((TreeJNI) l0s).getIntValue(-1106363674) == ((TreeJNI) l0s2).getIntValue(-1106363674) && ((TreeJNI) l0s).getIntValue(-1019779949) == ((TreeJNI) l0s2).getIntValue(-1019779949))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean A05(C58462jc c58462jc, ImmutableSet immutableSet) throws NumberFormatException {
        String str;
        if (c58462jc.getTypeName() != null && c58462jc.getTypeName() != null && (immutableSet == null || immutableSet.contains(c58462jc.getTypeName()))) {
            String typeName = c58462jc.getTypeName();
            switch (typeName.hashCode()) {
                case 2479791:
                    str = "Page";
                    break;
                case 2645995:
                    str = "User";
                    break;
                case 69076575:
                    str = "Group";
                    break;
                case 970236405:
                    str = "DelightAtRange";
                    break;
                default:
                    return false;
            }
            if (typeName.equals(str)) {
                try {
                    Long.parseLong(c58462jc.A0m());
                    return true;
                } catch (NumberFormatException e) {
                    AbstractC19000nL.A04("MentionsUtils", "Failed to parse entity ID as long", e);
                    return false;
                }
            }
        }
        return false;
    }
}
