package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import redex.C$StoreFenceHelper;

/* renamed from: X.HbX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36684HbX {
    public static final ThreadLocal A01 = new ThreadLocal();
    public static final ThreadLocal A00 = new ThreadLocal();

    public static double A00(double d) {
        return d > 0.0d ? Math.floor(d) : Math.ceil(d);
    }

    public static double A01(Object obj) {
        if (obj != null) {
            return obj instanceof Boolean ? ((Boolean) obj).booleanValue() ? 1.0d : 0.0d : ((Number) obj).doubleValue();
        }
        throw AnonymousClass001.A0R("null cannot be cast to number");
    }

    public static int A02(Object obj) {
        return (int) A01(obj);
    }

    public static int A03(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Boolean) {
            return 1;
        }
        if (obj instanceof Long) {
            return 3;
        }
        if (obj instanceof Number) {
            return 4;
        }
        if (obj instanceof String) {
            return 2;
        }
        if (obj instanceof List) {
            return 6;
        }
        if (obj instanceof Map) {
            return 7;
        }
        return obj instanceof LDQ ? 8 : 5;
    }

    public static long A04(C36682HbV c36682HbV, Integer num, Object obj) {
        return A07(c36682HbV, num, obj, true).longValue();
    }

    public static C39383Io4 A05(C36682HbV c36682HbV, Exception exc, Integer num, String str) {
        String str2;
        int iIntValue = num.intValue();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = c36682HbV.A00;
        int size = list.size();
        while (true) {
            size--;
            if (-1 >= size) {
                C39383Io4 c39383Io4 = new C39383Io4(exc.getMessage(), exc);
                c39383Io4.category = str;
                c39383Io4.lispyStackTrace = arrayListA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c39383Io4;
            }
            C36686HbZ c36686HbZ = (C36686HbZ) list.get(size);
            InterfaceC44570Kyq hXn = c36686HbZ.A02;
            String str3 = "(unsymbolicated)";
            if (hXn == null) {
                arrayListA0t.add("(unsymbolicated)");
            } else {
                if (iIntValue >= 0) {
                    hXn = new HXn(hXn, C24750yX.A07(Integer.valueOf(iIntValue)));
                }
                J95 j95Abx = hXn.Abx();
                if (j95Abx != null && (str2 = j95Abx.A01) != null) {
                    str3 = str2;
                }
                arrayListA0t.add(str3);
                iIntValue = c36686HbZ.A01;
            }
        }
    }

    public static Exception A06(String str, Object[] objArr) {
        return new Exception(String.format(str, objArr));
    }

    public static Long A07(C36682HbV c36682HbV, Integer num, Object obj, boolean z) {
        Exception classCastException;
        long jA07;
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Boolean) {
            jA07 = AnonymousClass001.A1U(obj) ? 1L : 0L;
        } else {
            if (!(obj instanceof Number)) {
                if (!z) {
                    return null;
                }
                if (obj == null) {
                    classCastException = AnonymousClass001.A0R("null cannot be cast to i64");
                } else {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Cannot cast ");
                    sbA0k.append(obj.getClass());
                    classCastException = new ClassCastException(AnonymousClass001.A0e(" to i64", sbA0k));
                }
                throw A05(c36682HbV, classCastException, num, "Invalid Arg Type");
            }
            jA07 = AnonymousClass001.A07(obj);
        }
        return Long.valueOf(jA07);
    }

    public static Number A08(C36682HbV c36682HbV, Integer num, Object obj, boolean z) {
        int i;
        long j;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Long) {
            return (Number) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf((long) ((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            return A07(c36682HbV, num, obj, false);
        }
        String str = (String) obj;
        if (!A0R(str)) {
            String strTrim = str.trim();
            try {
                int length = strTrim.length();
                if (length != 0) {
                    char cCharAt = strTrim.charAt(0);
                    boolean z2 = true;
                    if (cCharAt == '-') {
                        i = 1;
                        j = Long.MIN_VALUE;
                    } else {
                        i = cCharAt == '+' ? 1 : 0;
                        j = -9223372036854775807L;
                        z2 = false;
                    }
                    if (i != length) {
                        long j2 = j / 10;
                        long j3 = 0;
                        while (i < length) {
                            int iCharAt = strTrim.charAt(i) - '0';
                            if (iCharAt >= 0 && iCharAt <= 9) {
                                if (j3 >= j2) {
                                    long j4 = j3 * 10;
                                    if (j4 >= iCharAt + j) {
                                        j3 = j4 - iCharAt;
                                    }
                                    i++;
                                }
                                if (z) {
                                    j3 = j;
                                    i++;
                                }
                            }
                        }
                        if (!z2) {
                            j3 = -j3;
                        }
                        return Long.valueOf(j3);
                    }
                }
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return null;
    }

    public static Object A09(C36624HaZ c36624HaZ, C44871L9k c44871L9k, C36682HbV c36682HbV, S1S s1s) throws NumberFormatException {
        List list;
        int i = 1;
        C36443HSz c36443HSz = new C36443HSz();
        while (true) {
            list = s1s.A01;
            if (i >= list.size()) {
                break;
            }
            c36443HSz.A04(A0G(c36624HaZ, c44871L9k, c36682HbV, list, i), i - 1);
            i++;
        }
        C36624HaZ c36624HaZA01 = c36624HaZ.A01(C36443HSz.A00(c36443HSz));
        Object obj = list.get(0);
        if (!(obj instanceof S1S)) {
            A0K(c36682HbV, Integer.valueOf(s1s.A00), obj, "lambda", "lambda");
            throw C0RU.createAndThrow();
        }
        C24750yX.A0F(c36624HaZA01);
        Object objA0D = A0D(c36624HaZA01, c44871L9k, c36682HbV, obj);
        if (objA0D == null) {
            throw C18N.A0j();
        }
        InterfaceC44543KyP interfaceC44543KyPA01 = ((LDQ) objA0D).A00;
        C24750yX.A0C(interfaceC44543KyPA01);
        if (interfaceC44543KyPA01 instanceof HY9) {
            interfaceC44543KyPA01 = ((HY9) interfaceC44543KyPA01).A01();
            C24750yX.A0C(interfaceC44543KyPA01);
        }
        return A0A(c36624HaZA01, c44871L9k, c36682HbV, (C36685HbY) interfaceC44543KyPA01, s1s.A00);
    }

    public static final Object A0A(C36624HaZ c36624HaZ, C44871L9k c44871L9k, C36682HbV c36682HbV, C36685HbY c36685HbY, int i) throws NumberFormatException {
        List list = c36685HbY.A03;
        if (list != null) {
            ArrayList arrayList = new ArrayList(list);
            arrayList.addAll(Collections.unmodifiableList(c44871L9k.A00));
            c44871L9k = new C44871L9k(arrayList);
        }
        C44871L9k c44871L9k2 = c36685HbY.A00;
        if (c44871L9k2 != null) {
            c36624HaZ = c36624HaZ.A01(c44871L9k2);
        }
        HYF hyf = c36685HbY.A01;
        if (hyf != null) {
            List list2 = hyf.A01;
            InterfaceC44570Kyq interfaceC44570Kyq = hyf.A00;
            if ((list2 != null && !list2.equals(c36624HaZ.A0D) && !list2.isEmpty()) || (interfaceC44570Kyq != null && interfaceC44570Kyq != c36624HaZ.A02)) {
                c36624HaZ = C36624HaZ.A00(interfaceC44570Kyq, c36624HaZ, list2);
            }
        }
        try {
            InterfaceC44570Kyq interfaceC44570Kyq2 = c36624HaZ.A02;
            List list3 = c36682HbV.A00;
            list3.add(new C36686HbZ(interfaceC44570Kyq2, c44871L9k, i));
            try {
                Object objA0D = A0D(c36624HaZ, c44871L9k, c36682HbV, c36685HbY.A02);
                list3.remove(list3.size() - 1);
                return objA0D;
            } catch (C43276Kc6 e) {
                throw new C43276Kc6(c36685HbY.BEt(), e);
            }
        } catch (C43276Kc6 e2) {
            throw AnonymousClass001.A0U(e2);
        }
    }

    public static Object A0B(C36624HaZ c36624HaZ, C44871L9k c44871L9k, C36682HbV c36682HbV, UBH ubh, Integer num, List list, int i) {
        try {
            C36443HSz c36443HSz = new C36443HSz();
            for (int i2 = 0; i2 < list.size(); i2++) {
                c36443HSz.A04(A0G(c36624HaZ, c44871L9k, c36682HbV, list, i2), i2);
            }
            C44871L9k c44871L9kA00 = C36443HSz.A00(c36443HSz);
            try {
                if (ubh instanceof C36804HdY) {
                    HY9 hy9A01 = AbstractC36699Hbm.A01(c36624HaZ, ((C36804HdY) ubh).A00);
                    C24750yX.A0K(hy9A01, "null cannot be cast to non-null type com.instagram.common.lispy.lang.Expression");
                    return AbstractC36680HbT.A01(c36624HaZ, c44871L9kA00, hy9A01, C0RG.A00);
                }
                InterfaceC44380Kvi interfaceC44380Kvi = c36624HaZ.A08;
                if (interfaceC44380Kvi != null) {
                    return interfaceC44380Kvi.ASD(c36624HaZ, c44871L9kA00, ubh);
                }
                return null;
            } catch (RuntimeException e) {
                while (c36624HaZ.A00 > 0) {
                    AbstractC40851qU.A00();
                    c36624HaZ.A00--;
                }
                throw e;
            }
        } catch (C39383Io4 e2) {
            throw e2;
        } catch (Exception e3) {
            String strA00 = i != 0 ? HY5.A01.A00(((C36683HbW) ubh).A00) : ubh instanceof C36804HdY ? AbstractC10760Rg.A0Z("#", ((C36804HdY) ubh).A00) : null;
            if (strA00 == null) {
                strA00 = XplatRemoteAsset.UNKNOWN;
            }
            throw A05(c36682HbV, new IllegalArgumentException(AbstractC10760Rg.A0x("extension '", strA00, "' threw an exception: ", e3.getMessage()), e3), num, strA00);
        }
    }

    public static Object A0C(C36624HaZ c36624HaZ, C44871L9k c44871L9k, C36682HbV c36682HbV, UBH ubh, Integer num, List list, int i, int i2) {
        Object objA0E;
        Object objA0F;
        long jA04;
        switch (i2) {
            case 19238:
                Object objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list);
                if (A0N(objA0E2)) {
                    return A07(c36682HbV, num, objA0E2, true);
                }
                A0K(c36682HbV, num, objA0E2, "value", "number");
                throw C0RU.createAndThrow();
            case 19239:
                objA0E = A0E(c36624HaZ, c44871L9k, c36682HbV, list);
                objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list);
                if (A0N(objA0E)) {
                    if (A0N(objA0F)) {
                        long jA042 = A04(c36682HbV, num, objA0F);
                        if (jA042 == 0) {
                            throw A05(c36682HbV, new Exception("Division by 0"), num, "Division by Zero");
                        }
                        jA04 = A04(c36682HbV, num, objA0E) / jA042;
                        return Long.valueOf(jA04);
                    }
                    A0K(c36682HbV, num, objA0F, "rhs", "number");
                    throw C0RU.createAndThrow();
                }
                A0K(c36682HbV, num, objA0E, "lhs", "number");
                throw C0RU.createAndThrow();
            case 19240:
            case 19241:
            case 19242:
            default:
                return A0B(c36624HaZ, c44871L9k, c36682HbV, ubh, num, list, i);
            case 19243:
                objA0E = A0E(c36624HaZ, c44871L9k, c36682HbV, list);
                objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list);
                if (A0N(objA0E)) {
                    if (A0N(objA0F)) {
                        jA04 = A04(c36682HbV, num, objA0E) * A04(c36682HbV, num, objA0F);
                        return Long.valueOf(jA04);
                    }
                    A0K(c36682HbV, num, objA0F, "rhs", "number");
                    throw C0RU.createAndThrow();
                }
                A0K(c36682HbV, num, objA0E, "lhs", "number");
                throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0a25, code lost:
    
        if (r3 != 3) goto L566;
     */
    /* JADX WARN: Code restructure failed: missing block: B:671:0x0c43, code lost:
    
        if (r5 >= r3.size()) goto L672;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0a91  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0ada  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0b0d  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x0b96  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x0c75  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017e  */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.AbstractMap, java.util.HashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A0D(C36624HaZ c36624HaZ, C44871L9k c44871L9k, C36682HbV c36682HbV, Object obj) throws NumberFormatException {
        Object objA0E;
        Object objA0r;
        Object objA0E2;
        Object objA0F;
        boolean z;
        int i;
        Object objA0F2;
        int iA02;
        List list;
        int i2;
        Object objA0I;
        Object objA0E3;
        Object objA0E4;
        int size;
        Exception excA06;
        String str;
        String str2;
        Object objA0E5;
        Object objA0E6;
        String str3;
        Object objA0F3;
        int i3;
        Object objA0E7;
        String str4;
        Object objA0G;
        int iA01;
        String str5;
        String str6;
        Object objA0E8;
        Object objA0F4;
        String str7;
        String str8;
        Object objA0G2;
        String str9;
        int i4;
        Object obj2;
        String str10;
        Object objA0D;
        Integer numValueOf;
        Exception excA062;
        String str11;
        Object obj3;
        Integer numValueOf2;
        String str12;
        if (!(obj instanceof S1S)) {
            return obj;
        }
        S1S s1s = (S1S) obj;
        UBH ubhA03 = s1s.A03();
        if (ubhA03 instanceof C36683HbW) {
            int i5 = ((C36683HbW) ubhA03).A00;
            Object objA0D2 = null;
            if (i5 != 17800) {
                int i6 = 0;
                if (i5 == 18212) {
                    C36443HSz c36443HSz = new C36443HSz();
                    int i7 = 0;
                    while (true) {
                        List list2 = s1s.A01;
                        if (i7 >= list2.size()) {
                            break;
                        }
                        c36443HSz.A04(A0D(c36624HaZ, c44871L9k, c36682HbV, list2.get(i7)), i7);
                        i7++;
                    }
                    ArrayList arrayList = c36443HSz.A00;
                    Object obj4 = arrayList.get(0);
                    if (obj4 instanceof LDQ) {
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type com.instagram.common.lispy.lang.Function");
                        InterfaceC44543KyP interfaceC44543KyPA01 = ((LDQ) obj4).A00;
                        C24750yX.A0C(interfaceC44543KyPA01);
                        if (interfaceC44543KyPA01 instanceof HY9) {
                            interfaceC44543KyPA01 = ((HY9) interfaceC44543KyPA01).A01();
                            C24750yX.A0C(interfaceC44543KyPA01);
                        }
                        return A0A(c36624HaZ, new C44871L9k(arrayList.subList(1, arrayList.size())), c36682HbV, (C36685HbY) interfaceC44543KyPA01, s1s.A00);
                    }
                    A0K(c36682HbV, Integer.valueOf(s1s.A00), obj4, "lambda", "lambda");
                } else if (i5 == 18215) {
                    while (true) {
                        List list3 = s1s.A01;
                        if (i6 >= list3.size()) {
                            break;
                        }
                        Object objA0D3 = A0D(c36624HaZ, c44871L9k, c36682HbV, list3.get(i6));
                        if (objA0D3 != null) {
                            return objA0D3;
                        }
                        i6++;
                    }
                } else {
                    if (i5 == 18218) {
                        obj2 = s1s.A01.get(0);
                        str10 = "null cannot be cast to non-null type com.instagram.common.lispy.lang.LispyCall";
                        if (obj2 != null) {
                            return new JP2(((S1S) obj2).A01.get(0));
                        }
                    } else if (i5 == 18234) {
                        List list4 = s1s.A01;
                        Object obj5 = list4.get(0);
                        if (obj5 != null) {
                            Object obj6 = ((S1S) obj5).A01.get(0);
                            obj5 = list4.get(1);
                            if (obj5 != null) {
                                Object obj7 = ((S1S) obj5).A01.get(0);
                                while (A0O(A0D(c36624HaZ, c44871L9k, c36682HbV, obj6))) {
                                    A0D(c36624HaZ, c44871L9k, c36682HbV, obj7);
                                }
                            }
                        }
                        C24750yX.A0K(obj5, "null cannot be cast to non-null type com.instagram.common.lispy.lang.LispyCall");
                    } else {
                        if (i5 == 19671) {
                            return AbstractC36437HSs.A0y(c44871L9k.A00);
                        }
                        if (i5 == 20200) {
                            return A09(c36624HaZ, c44871L9k, c36682HbV, s1s);
                        }
                        if (i5 == 18220) {
                            return new LDQ(new C36685HbY(c36624HaZ.A07, new HYF(c36624HaZ.A02, c36624HaZ.A0D), s1s.A01.get(0), null));
                        }
                        if (i5 == 18221) {
                            objA0D = A0D(c36624HaZ, c44871L9k, c36682HbV, s1s.A01.get(0));
                            Integer num = (Integer) objA0D;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                if (iIntValue < 0) {
                                    numValueOf = Integer.valueOf(s1s.A00);
                                    excA062 = A06("Tried to read a non-existant arg at index %d", new Object[]{num});
                                    str11 = "Invalid Get Arg Index";
                                    throw A05(c36682HbV, excA062, numValueOf, str11);
                                }
                                C44871L9k c44871L9k2 = ((C36686HbZ) c36682HbV.A00.get(r1.size() - 1)).A00;
                                if (iIntValue < c44871L9k2.A00.size()) {
                                    return c44871L9k2.A00.get(iIntValue);
                                }
                            }
                            A0K(c36682HbV, Integer.valueOf(s1s.A00), objA0D, "index", "number");
                        } else if (i5 == 18230) {
                            List list5 = s1s.A01;
                            objA0D = A0D(c36624HaZ, c44871L9k, c36682HbV, list5.get(0));
                            Integer num2 = (Integer) objA0D;
                            if (num2 != null) {
                                int iIntValue2 = num2.intValue();
                                if (iIntValue2 < 0) {
                                    numValueOf = Integer.valueOf(s1s.A00);
                                    excA062 = A06("Tried to store and arg at index %d, which is an invalid index", new Object[]{num2});
                                    str11 = "Invalid Set Arg Index";
                                    throw A05(c36682HbV, excA062, numValueOf, str11);
                                }
                                Object objA0D4 = A0D(c36624HaZ, c44871L9k, c36682HbV, list5.get(1));
                                List list6 = c36682HbV.A00;
                                C44871L9k c44871L9kA00 = ((C36686HbZ) list6.get(list6.size() - 1)).A00;
                                if (c44871L9kA00 == C44871L9k.A01) {
                                    c44871L9kA00 = C36443HSz.A00(new C36443HSz());
                                    ((C36686HbZ) list6.get(AnonymousClass001.A05(list6))).A00 = c44871L9kA00;
                                }
                                List list7 = c44871L9kA00.A00;
                                if (iIntValue2 < list7.size()) {
                                    list7.set(iIntValue2, objA0D4);
                                    return null;
                                }
                                while (iIntValue2 > list7.size()) {
                                    list7.add(null);
                                }
                                list7.add(objA0D4);
                                return null;
                            }
                            A0K(c36682HbV, Integer.valueOf(s1s.A00), objA0D, "index", "number");
                        } else if (i5 != 18231) {
                            switch (i5) {
                                case 18226:
                                    List list8 = s1s.A01;
                                    obj3 = A0O(A0D(c36624HaZ, c44871L9k, c36682HbV, list8.get(0))) ? list8.get(1) : list8.get(2);
                                    return A0D(c36624HaZ, c44871L9k, c36682HbV, obj3);
                                case 18227:
                                    List list9 = s1s.A01;
                                    Object objA0D5 = A0D(c36624HaZ, c44871L9k, c36682HbV, list9.get(0));
                                    Object objA0D6 = A0D(c36624HaZ, c44871L9k, c36682HbV, list9.get(1));
                                    if (objA0D6 instanceof List) {
                                        Iterator it = ((List) objA0D6).iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                Object objA0G3 = A0G(c36624HaZ, c44871L9k, c36682HbV, list9, 2);
                                                if (objA0G3 instanceof JP2) {
                                                    obj3 = ((JP2) objA0G3).A00;
                                                    break;
                                                } else {
                                                    numValueOf2 = Integer.valueOf(s1s.A00);
                                                    str12 = "fallback";
                                                }
                                            } else {
                                                Object next = it.next();
                                                if (next instanceof C36893Hf3) {
                                                    C36893Hf3 c36893Hf3 = (C36893Hf3) next;
                                                    if (A0Q(c36893Hf3.A01, objA0D5)) {
                                                        obj3 = c36893Hf3.A00;
                                                        break;
                                                    }
                                                } else {
                                                    numValueOf2 = Integer.valueOf(s1s.A00);
                                                    str12 = "pattern";
                                                }
                                            }
                                        }
                                        A0K(c36682HbV, numValueOf2, objA0D6, str12, "lambda");
                                        break;
                                    } else {
                                        A0K(c36682HbV, Integer.valueOf(s1s.A00), objA0D6, "patterns", "array");
                                        break;
                                    }
                                case 18228:
                                    List list10 = s1s.A01;
                                    Object objA0D7 = A0D(c36624HaZ, c44871L9k, c36682HbV, list10.get(0));
                                    obj2 = list10.get(1);
                                    str10 = "null cannot be cast to non-null type com.instagram.common.lispy.lang.LispyCall";
                                    if (obj2 != null) {
                                        return new C36893Hf3(objA0D7, ((S1S) obj2).A01.get(0));
                                    }
                                    break;
                                default:
                                    Integer numValueOf3 = Integer.valueOf(s1s.A00);
                                    UBH ubhA032 = s1s.A03();
                                    List list11 = s1s.A01;
                                    boolean z2 = ubhA032 instanceof C36683HbW;
                                    if (!z2) {
                                        return A0B(c36624HaZ, c44871L9k, c36682HbV, ubhA032, numValueOf3, list11, z2 ? 1 : 0);
                                    }
                                    int i8 = ((C36683HbW) ubhA032).A00;
                                    Object objA0E9 = "container";
                                    if (i8 != 17579) {
                                        if (i8 == 17580) {
                                            objA0r = C18O.A0r(list11);
                                            for (int i9 = 0; i9 < list11.size(); i9++) {
                                                objA0r.add(A0G(c36624HaZ, c44871L9k, c36682HbV, list11, i9));
                                            }
                                        } else {
                                            if (i8 == 17811) {
                                                return AbstractC22353AkE.A0q(A0O(A0E(c36624HaZ, c44871L9k, c36682HbV, list11)));
                                            }
                                            if (i8 != 17812) {
                                                if (i8 != 18333) {
                                                    if (i8 == 18334) {
                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                        if (A0N(objA0E2)) {
                                                            if (A0N(objA0F)) {
                                                                return AbstractC36807Hdb.A00(A01(objA0E2) * A01(objA0F));
                                                            }
                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                            break;
                                                        }
                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                        break;
                                                    } else if (i8 == 19220) {
                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                        if ((objA0E2 instanceof String) && (objA0F instanceof String)) {
                                                            return AbstractC10760Rg.A0Z((String) objA0E2, (String) objA0F);
                                                        }
                                                        if (A0N(objA0E2)) {
                                                            if (A0N(objA0F)) {
                                                                return AbstractC36807Hdb.A00(A01(objA0E2) + A01(objA0F));
                                                            }
                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                        }
                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                    } else if (i8 == 19221) {
                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                        if (A0N(objA0E2)) {
                                                            if (A0N(objA0F)) {
                                                                return AbstractC36807Hdb.A00(A00(A02(objA0F) & A02(objA0E2)));
                                                            }
                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                        }
                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                    } else if (i8 == 19235) {
                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                        if (A0N(objA0E2)) {
                                                            if (A0N(objA0F)) {
                                                                return AbstractC36807Hdb.A00(A01(objA0E2) - A01(objA0F));
                                                            }
                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                        }
                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                    } else if (i8 != 19236) {
                                                        String str13 = "map";
                                                        try {
                                                            try {
                                                                switch (i8) {
                                                                    case 17569:
                                                                        objA0E9 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        Object objA0F5 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0E9 instanceof List) {
                                                                            ArrayList arrayListA0v = AnonymousClass001.A0v((Collection) objA0E9);
                                                                            arrayListA0v.add(objA0F5);
                                                                            return arrayListA0v;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E9, "array", "array");
                                                                        break;
                                                                    case 17576:
                                                                        objA0E = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F3 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0E instanceof String) {
                                                                            if (A0P(objA0F3)) {
                                                                                String str14 = (String) objA0E;
                                                                                int iA022 = A02(objA0F3);
                                                                                if (iA022 < str14.length()) {
                                                                                    return AbstractC36807Hdb.A00(str14.charAt(iA022));
                                                                                }
                                                                                A0M(c36682HbV, numValueOf3, str14, iA022);
                                                                                break;
                                                                            } else {
                                                                                A0M(c36682HbV, numValueOf3, (String) objA0E, objA0F3 instanceof Number ? AnonymousClass001.A01(objA0F3) : -1);
                                                                                break;
                                                                            }
                                                                        } else if (objA0E instanceof List) {
                                                                            if (A0P(objA0F3)) {
                                                                                List list12 = (List) objA0E;
                                                                                int iA023 = A02(objA0F3);
                                                                                if (iA023 < list12.size()) {
                                                                                    return list12.get(iA023);
                                                                                }
                                                                                A0L(c36682HbV, numValueOf3, Integer.valueOf(iA023), list12);
                                                                                break;
                                                                            } else {
                                                                                A0L(c36682HbV, numValueOf3, objA0F3, (List) objA0E);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            if (objA0E instanceof Map) {
                                                                                Map map = (Map) objA0E;
                                                                                Object obj8 = map.get(objA0F3);
                                                                                if (obj8 != null || map.containsKey(objA0F3)) {
                                                                                    return obj8;
                                                                                }
                                                                                excA06 = A06("key `%s` was not found in map", new Object[]{objA0F3 == null ? StrictModeDI.empty : objA0F3.toString()});
                                                                                str = "Out of Bounds Map index";
                                                                                throw A05(c36682HbV, excA06, numValueOf3, str);
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0E, "container", "array, map, or string");
                                                                            break;
                                                                        }
                                                                    case 17583:
                                                                    case 19698:
                                                                        Object objA0E10 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        Object objA0F6 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        Object objA0G4 = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 2);
                                                                        try {
                                                                            if (objA0E10 instanceof List) {
                                                                                List list13 = (List) objA0E10;
                                                                                int size2 = list13.size();
                                                                                if (A0P(objA0F6)) {
                                                                                    int iA024 = A02(objA0F6);
                                                                                    if (iA024 <= size2) {
                                                                                        if (iA024 == size2) {
                                                                                            list13.add(objA0G4);
                                                                                            return null;
                                                                                        }
                                                                                        list13.set(iA024, objA0G4);
                                                                                        return null;
                                                                                    }
                                                                                    objA0F6 = Integer.valueOf(iA024);
                                                                                }
                                                                                A0L(c36682HbV, numValueOf3, objA0F6, list13);
                                                                            } else {
                                                                                if (objA0E10 instanceof Map) {
                                                                                    ((Map) objA0E10).put(objA0F6, objA0G4);
                                                                                    return null;
                                                                                }
                                                                                A0K(c36682HbV, numValueOf3, objA0E10, "container", "array or map");
                                                                            }
                                                                            throw C0RU.createAndThrow();
                                                                        } catch (UnsupportedOperationException unused) {
                                                                            if (i8 != 19698) {
                                                                                return null;
                                                                            }
                                                                            A0J(c36682HbV, numValueOf3, objA0E10);
                                                                            break;
                                                                        }
                                                                    case 17586:
                                                                        objA0G2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        Object objA0F7 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (!(objA0G2 instanceof List)) {
                                                                            str9 = "arg1";
                                                                            A0K(c36682HbV, numValueOf3, objA0G2, str9, "array");
                                                                            break;
                                                                        } else {
                                                                            if (A0P(objA0F7)) {
                                                                                int iA025 = A02(objA0F7);
                                                                                List list14 = (List) objA0G2;
                                                                                if (iA025 >= list14.size()) {
                                                                                    return null;
                                                                                }
                                                                                list14.remove(iA025);
                                                                                return null;
                                                                            }
                                                                            A0L(c36682HbV, numValueOf3, objA0F7, (List) objA0G2);
                                                                            break;
                                                                        }
                                                                    case 17592:
                                                                        Object objA0E11 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0E8 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0G2 = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 2);
                                                                        if (!(objA0E8 instanceof List)) {
                                                                            str8 = "indices";
                                                                            A0K(c36682HbV, numValueOf3, objA0E8, str8, "array");
                                                                            break;
                                                                        } else {
                                                                            if (objA0G2 instanceof List) {
                                                                                List list15 = (List) objA0E8;
                                                                                List list16 = (List) objA0G2;
                                                                                if (list15.size() != list16.size()) {
                                                                                    str4 = "Number of indices and values must be the same";
                                                                                    excA06 = new Exception(str4);
                                                                                    str = "Malformatted Lispy";
                                                                                    throw A05(c36682HbV, excA06, numValueOf3, str);
                                                                                }
                                                                                if (objA0E11 instanceof List) {
                                                                                    List list17 = (List) objA0E11;
                                                                                    for (int i10 = 0; i10 < list15.size(); i10++) {
                                                                                        int size3 = list17.size();
                                                                                        Object objValueOf = list15.get(i10);
                                                                                        if (objValueOf instanceof Number) {
                                                                                            if (A0P(objValueOf)) {
                                                                                                int iA026 = A02(objValueOf);
                                                                                                if (iA026 > size3) {
                                                                                                    objValueOf = Integer.valueOf(iA026);
                                                                                                } else {
                                                                                                    if (iA026 == size3) {
                                                                                                        list17.add(list16.get(i10));
                                                                                                    } else {
                                                                                                        list17.set(iA026, list16.get(i10));
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            A0L(c36682HbV, numValueOf3, objValueOf, list17);
                                                                                        } else {
                                                                                            A0K(c36682HbV, numValueOf3, objValueOf, "index", "number");
                                                                                        }
                                                                                    }
                                                                                    return null;
                                                                                }
                                                                                if (objA0E11 instanceof Map) {
                                                                                    Map map2 = (Map) objA0E11;
                                                                                    for (int i11 = 0; i11 < list15.size(); i11++) {
                                                                                        map2.put(list15.get(i11), list16.get(i11));
                                                                                    }
                                                                                    return null;
                                                                                }
                                                                                A0K(c36682HbV, numValueOf3, objA0E11, "lhs", "array or map");
                                                                                throw C0RU.createAndThrow();
                                                                            }
                                                                            str9 = "values";
                                                                            A0K(c36682HbV, numValueOf3, objA0G2, str9, "array");
                                                                            break;
                                                                        }
                                                                    case 17808:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Boolean.valueOf(A0O(AbstractC36807Hdb.A00(A00(A02(objA0F) & A02(objA0E2)))));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 18326:
                                                                    case 20228:
                                                                        break;
                                                                    case 18337:
                                                                        break;
                                                                    case 19175:
                                                                        objA0I = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F4 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0I instanceof LDQ) {
                                                                            if (objA0F4 != null) {
                                                                                if (!(objA0F4 instanceof List)) {
                                                                                    str7 = "args";
                                                                                    A0K(c36682HbV, numValueOf3, objA0F4, str7, "array");
                                                                                    break;
                                                                                } else {
                                                                                    List list18 = (List) objA0F4;
                                                                                    if (!list18.isEmpty()) {
                                                                                        return new LDQ(((LDQ) objA0I).A00.ABV(list18));
                                                                                    }
                                                                                }
                                                                            }
                                                                            return objA0I;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0I, "lambda", "lambda");
                                                                        break;
                                                                    case 19246:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Long.valueOf(A04(c36682HbV, numValueOf3, objA0E2) - A04(c36682HbV, numValueOf3, objA0F));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19600:
                                                                        objA0E = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F2 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0E instanceof List) {
                                                                            if (A0P(objA0F2)) {
                                                                                int iA027 = A02(objA0F2);
                                                                                List list19 = (List) objA0E;
                                                                                if (iA027 < list19.size()) {
                                                                                    return list19.get(iA027);
                                                                                }
                                                                                return null;
                                                                            }
                                                                            A0L(c36682HbV, numValueOf3, objA0F2, (List) objA0E);
                                                                            break;
                                                                        } else {
                                                                            if (objA0E instanceof Map) {
                                                                                return ((Map) objA0E).get(objA0F2);
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0E, "container", "array or map");
                                                                            break;
                                                                        }
                                                                    case 19602:
                                                                        objA0I = AnonymousClass001.A0w();
                                                                        objA0E8 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F4 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (!(objA0E8 instanceof List)) {
                                                                            str8 = PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE;
                                                                            A0K(c36682HbV, numValueOf3, objA0E8, str8, "array");
                                                                            break;
                                                                        } else {
                                                                            if (objA0F4 instanceof List) {
                                                                                List list20 = (List) objA0E8;
                                                                                List list21 = (List) objA0F4;
                                                                                if (list20.size() != list21.size()) {
                                                                                    str4 = "Number of keys and values must be the same";
                                                                                    excA06 = new Exception(str4);
                                                                                    str = "Malformatted Lispy";
                                                                                    throw A05(c36682HbV, excA06, numValueOf3, str);
                                                                                }
                                                                                for (int i12 = 0; i12 < list20.size(); i12++) {
                                                                                    objA0I.put(list20.get(i12), list21.get(i12));
                                                                                }
                                                                                return objA0I;
                                                                            }
                                                                            str7 = "values";
                                                                            A0K(c36682HbV, numValueOf3, objA0F4, str7, "array");
                                                                            break;
                                                                        }
                                                                    case 19605:
                                                                        objA0E9 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        Object objA0F8 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0E9 instanceof Map) {
                                                                            ((Map) objA0E9).remove(objA0F8);
                                                                            return null;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E9, "map", "map");
                                                                        break;
                                                                    case 19607:
                                                                        objA0G = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0E6 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (!(objA0G instanceof Map)) {
                                                                            str5 = "target";
                                                                            A0K(c36682HbV, numValueOf3, objA0G, str5, str13);
                                                                            break;
                                                                        } else {
                                                                            if (objA0E6 instanceof Map) {
                                                                                ((Map) objA0G).putAll((Map) objA0E6);
                                                                                return null;
                                                                            }
                                                                            str3 = Property.SYMBOL_Z_ORDER_SOURCE;
                                                                            A0K(c36682HbV, numValueOf3, objA0E6, str3, str13);
                                                                            break;
                                                                        }
                                                                    case 19672:
                                                                        objA0I = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0E4 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E4)) {
                                                                            int iA028 = A02(objA0E4);
                                                                            int iA03 = A03(objA0I);
                                                                            if (iA028 == 100) {
                                                                                if (iA03 != 4) {
                                                                                }
                                                                                return objA0I;
                                                                            }
                                                                            if (iA028 == iA03) {
                                                                                return objA0I;
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0I, "value", A0H(iA028, XplatRemoteAsset.UNKNOWN));
                                                                            break;
                                                                        } else {
                                                                            str2 = "expected_type";
                                                                            A0K(c36682HbV, numValueOf3, objA0E4, str2, "number");
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 19673:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Integer.valueOf(A02(objA0E2) >> (A02(objA0F) & 31));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19674:
                                                                        objA0E5 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E5)) {
                                                                            return AbstractC36807Hdb.A00(A02(objA0E5) ^ (-1));
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E5, "value", "number");
                                                                        break;
                                                                    case 19675:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Integer.valueOf(A02(objA0E2) << (A02(objA0F) & 31));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19676:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return AbstractC36807Hdb.A00((A02(objA0E2) >>> (A02(objA0F) & 31)) & KeyPairVersion.UINT32MAX);
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19677:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Integer.valueOf(A02(objA0F) ^ A02(objA0E2));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19678:
                                                                        objA0E7 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E7)) {
                                                                            int iA029 = A02(objA0E7);
                                                                            if (iA029 == 2) {
                                                                                Object objA0F9 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                if (objA0F9 == null) {
                                                                                    return null;
                                                                                }
                                                                                if (objA0F9 instanceof Long) {
                                                                                    return AbstractC36841HeB.A00(AnonymousClass001.A07(objA0F9));
                                                                                }
                                                                                if (objA0F9 instanceof Number) {
                                                                                    return objA0F9;
                                                                                }
                                                                                if (!(objA0F9 instanceof String)) {
                                                                                    return Double.valueOf(A01(objA0F9));
                                                                                }
                                                                                String str15 = (String) objA0F9;
                                                                                if (A0R(str15)) {
                                                                                    return null;
                                                                                }
                                                                                try {
                                                                                    return AbstractC36841HeB.A00(Double.parseDouble(str15));
                                                                                } catch (NumberFormatException unused2) {
                                                                                    return null;
                                                                                }
                                                                            }
                                                                            if (iA029 == 6) {
                                                                                int iA05 = AbstractC22353AkE.A05(list11, 1);
                                                                                if (iA05 % 2 == 0) {
                                                                                    int i13 = iA05 / 2;
                                                                                    objA0I = new HashMap(i13 / 2);
                                                                                    int i14 = 0;
                                                                                    while (i14 < i13) {
                                                                                        int i15 = i14 + 1;
                                                                                        objA0I.put(A0G(c36624HaZ, c44871L9k, c36682HbV, list11, i15), A0G(c36624HaZ, c44871L9k, c36682HbV, list11, i13 + 1 + i14));
                                                                                        i14 = i15;
                                                                                    }
                                                                                    return objA0I;
                                                                                }
                                                                                str4 = "MakeSmallMap requires an event number of arguments";
                                                                            } else {
                                                                                if (iA029 == 8) {
                                                                                    return A08(c36682HbV, numValueOf3, A0F(c36624HaZ, c44871L9k, c36682HbV, list11), A0O(A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 2)));
                                                                                }
                                                                                if (iA029 == 10) {
                                                                                    Object objA0F10 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                    objA0G = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 2);
                                                                                    Object objA0G5 = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 3);
                                                                                    if (objA0F10 instanceof String) {
                                                                                        if (objA0G instanceof Integer) {
                                                                                            if (objA0G5 != null && !(objA0G5 instanceof Integer)) {
                                                                                                A0K(c36682HbV, numValueOf3, objA0G5, "length", "integer");
                                                                                                break;
                                                                                            } else {
                                                                                                String str16 = (String) objA0F10;
                                                                                                int iA012 = AnonymousClass001.A01(objA0G);
                                                                                                int length = str16.length();
                                                                                                if (iA012 < 0) {
                                                                                                    iA012 += length;
                                                                                                }
                                                                                                if (iA012 >= 0 && iA012 <= length) {
                                                                                                    if (objA0G5 != null) {
                                                                                                        iA01 = AnonymousClass001.A01(objA0G5);
                                                                                                        if (iA01 < 0 || iA012 + iA01 > length) {
                                                                                                            A0M(c36682HbV, numValueOf3, str16, iA01);
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        iA01 = length - iA012;
                                                                                                    }
                                                                                                    return (iA012 == 0 && iA01 == length) ? str16 : str16.substring(iA012, iA01 + iA012);
                                                                                                }
                                                                                                A0M(c36682HbV, numValueOf3, str16, iA012);
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            str5 = "offset";
                                                                                            str13 = "integer";
                                                                                            A0K(c36682HbV, numValueOf3, objA0G, str5, str13);
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        A0K(c36682HbV, numValueOf3, objA0F10, "base_string", "string");
                                                                                        break;
                                                                                    }
                                                                                } else if (iA029 != 17) {
                                                                                    str4 = String.format("Unknown runtime function: %d", AnonymousClass001.A1Z(iA029));
                                                                                } else {
                                                                                    int size4 = list11.size() - 1;
                                                                                    if (size4 % 2 == 0) {
                                                                                        HashMap map3 = new HashMap(size4 / 2);
                                                                                        for (int i16 = 1; i16 < list11.size(); i16 += 2) {
                                                                                            map3.put(A0G(c36624HaZ, c44871L9k, c36682HbV, list11, i16), A0G(c36624HaZ, c44871L9k, c36682HbV, list11, i16 + 1));
                                                                                        }
                                                                                        return map3;
                                                                                    }
                                                                                    str4 = "MakeSmallMapKV requires an even number of arguments";
                                                                                }
                                                                            }
                                                                            excA06 = new Exception(str4);
                                                                            str = "Malformatted Lispy";
                                                                            throw A05(c36682HbV, excA06, numValueOf3, str);
                                                                        }
                                                                        str6 = "name";
                                                                        A0K(c36682HbV, numValueOf3, objA0E7, str6, "number");
                                                                        break;
                                                                    case 19680:
                                                                        objA0E = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0E instanceof List) {
                                                                            return AnonymousClass001.A0v((Collection) objA0E);
                                                                        }
                                                                        if (objA0E instanceof Map) {
                                                                            return new HashMap((Map) objA0E);
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E, "container", "array or map");
                                                                        break;
                                                                    case 19681:
                                                                        objA0E9 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0E9 instanceof Map) {
                                                                            ((Map) objA0E9).remove(A0F(c36624HaZ, c44871L9k, c36682HbV, list11));
                                                                            return null;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E9, "map", "map");
                                                                        break;
                                                                    case 19683:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        z = true;
                                                                        objA0F = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 1);
                                                                        if ((objA0E2 instanceof Long) && (objA0F instanceof Long)) {
                                                                            i3 = (AnonymousClass001.A07(objA0E2) > AnonymousClass001.A07(objA0F) ? 1 : (AnonymousClass001.A07(objA0E2) == AnonymousClass001.A07(objA0F) ? 0 : -1));
                                                                        } else if (!(objA0E2 instanceof String) || !(objA0F instanceof String)) {
                                                                            if (A0N(objA0E2)) {
                                                                                if (A0N(objA0F)) {
                                                                                    i3 = (A01(objA0E2) > A01(objA0F) ? 1 : (A01(objA0E2) == A01(objA0F) ? 0 : -1));
                                                                                }
                                                                                A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                                break;
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                            break;
                                                                        } else {
                                                                            if (((String) objA0E2).compareTo((String) objA0F) < 0) {
                                                                                z = false;
                                                                            }
                                                                            return Boolean.valueOf(z);
                                                                        }
                                                                        if (i3 >= 0) {
                                                                            z = true;
                                                                        }
                                                                        return Boolean.valueOf(z);
                                                                    case 19685:
                                                                        objA0E = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F2 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0r = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 2);
                                                                        if (objA0E instanceof List) {
                                                                            if (A0P(objA0F2)) {
                                                                                iA02 = A02(objA0F2);
                                                                                list = (List) objA0E;
                                                                                break;
                                                                            }
                                                                            A0L(c36682HbV, numValueOf3, objA0F2, (List) objA0E);
                                                                            break;
                                                                        } else {
                                                                            if (objA0E instanceof Map) {
                                                                                Map map4 = (Map) objA0E;
                                                                                Object obj9 = map4.get(objA0F2);
                                                                                return (obj9 != null || map4.containsKey(objA0F2)) ? obj9 : objA0r;
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0E, "container", "array or map");
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 19686:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Integer.valueOf(A02(objA0E2) * A02(objA0F));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19687:
                                                                        Object objA0E12 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        return objA0E12 instanceof List ? Collections.unmodifiableList((List) objA0E12) : objA0E12 instanceof Map ? Collections.unmodifiableMap((Map) objA0E12) : objA0E12;
                                                                    case 19688:
                                                                        objA0E = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F3 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0E instanceof List) {
                                                                            if (A0P(objA0F3)) {
                                                                                if (A02(objA0F3) < ((List) objA0E).size()) {
                                                                                }
                                                                                return Boolean.valueOf(z);
                                                                            }
                                                                            A0L(c36682HbV, numValueOf3, objA0F3, (List) objA0E);
                                                                            break;
                                                                        } else {
                                                                            if (objA0E instanceof Map) {
                                                                                return Boolean.valueOf(((Map) objA0E).containsKey(objA0F3));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0E, "container", "array or map");
                                                                            break;
                                                                        }
                                                                    case 19689:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Long.valueOf(A04(c36682HbV, numValueOf3, objA0E2) & A04(c36682HbV, numValueOf3, objA0F));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19690:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Long.valueOf(A04(c36682HbV, numValueOf3, objA0E2) >> ((int) (A04(c36682HbV, numValueOf3, objA0F) & 63)));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19691:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                long jA04 = A04(c36682HbV, numValueOf3, objA0F);
                                                                                if (jA04 != 0) {
                                                                                    return Long.valueOf(A04(c36682HbV, numValueOf3, objA0E2) % jA04);
                                                                                }
                                                                                excA06 = new Exception("Division by 0");
                                                                                str = "Division by Zero";
                                                                                throw A05(c36682HbV, excA06, numValueOf3, str);
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19692:
                                                                        objA0E5 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E5)) {
                                                                            return Long.valueOf(A04(c36682HbV, numValueOf3, objA0E5) ^ (-1));
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E5, "value", "number");
                                                                        break;
                                                                    case 19693:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Long.valueOf(A04(c36682HbV, numValueOf3, objA0E2) | A04(c36682HbV, numValueOf3, objA0F));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19694:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Long.valueOf(A04(c36682HbV, numValueOf3, objA0E2) << ((int) (A04(c36682HbV, numValueOf3, objA0F) & 63)));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19695:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Long.valueOf(A04(c36682HbV, numValueOf3, objA0E2) >>> ((int) (A04(c36682HbV, numValueOf3, objA0F) & 63)));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19696:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E2)) {
                                                                            if (A0N(objA0F)) {
                                                                                return Long.valueOf(A04(c36682HbV, numValueOf3, objA0E2) ^ A04(c36682HbV, numValueOf3, objA0F));
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                            break;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                        break;
                                                                    case 19697:
                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        z = true;
                                                                        objA0F = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 1);
                                                                        if ((objA0E2 instanceof Long) && (objA0F instanceof Long)) {
                                                                            i2 = (AnonymousClass001.A07(objA0E2) > AnonymousClass001.A07(objA0F) ? 1 : (AnonymousClass001.A07(objA0E2) == AnonymousClass001.A07(objA0F) ? 0 : -1));
                                                                        } else if (!(objA0E2 instanceof String) || !(objA0F instanceof String)) {
                                                                            if (A0N(objA0E2)) {
                                                                                if (A0N(objA0F)) {
                                                                                    i2 = (A01(objA0E2) > A01(objA0F) ? 1 : (A01(objA0E2) == A01(objA0F) ? 0 : -1));
                                                                                }
                                                                                A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                                break;
                                                                            }
                                                                            A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                            break;
                                                                        } else {
                                                                            if (((String) objA0E2).compareTo((String) objA0F) > 0) {
                                                                            }
                                                                            return Boolean.valueOf(z);
                                                                        }
                                                                        if (i2 <= 0) {
                                                                        }
                                                                        return Boolean.valueOf(z);
                                                                    case 19699:
                                                                        objA0E6 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0E6 instanceof String) {
                                                                            excA06 = new Exception((String) objA0E6);
                                                                            str = "User Error";
                                                                            throw A05(c36682HbV, excA06, numValueOf3, str);
                                                                        }
                                                                        str3 = "message";
                                                                        str13 = "string";
                                                                        A0K(c36682HbV, numValueOf3, objA0E6, str3, str13);
                                                                        break;
                                                                    case 19704:
                                                                        objA0E5 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (A0N(objA0E5)) {
                                                                            return AbstractC36807Hdb.A00(A00(A01(objA0E5)));
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E5, "value", "number");
                                                                        break;
                                                                    case 19705:
                                                                        return Integer.valueOf(A03(A0E(c36624HaZ, c44871L9k, c36682HbV, list11)));
                                                                    case 19706:
                                                                        objA0E9 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        Object objA0F11 = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0E9 instanceof List) {
                                                                            ((List) objA0E9).add(objA0F11);
                                                                            return null;
                                                                        }
                                                                        A0K(c36682HbV, numValueOf3, objA0E9, "array", "array");
                                                                        break;
                                                                    case 20201:
                                                                        objA0E4 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                        if (objA0E4 instanceof Integer) {
                                                                            Integer num3 = (Integer) objA0E4;
                                                                            iA02 = num3.intValue();
                                                                            list = c36624HaZ.A07.A00;
                                                                            if (list.size() >= 0) {
                                                                                size = (iA02 < 0 || list.size() < iA02) ? list.size() : 0;
                                                                                return list.get(iA02);
                                                                            }
                                                                            excA06 = A06("Tried to read a splice at index %d, but only found %lu splice values", AnonymousClass001.A1a(num3, size));
                                                                            str = "Invalid Splice Index";
                                                                            throw A05(c36682HbV, excA06, numValueOf3, str);
                                                                        }
                                                                        str2 = "index";
                                                                        A0K(c36682HbV, numValueOf3, objA0E4, str2, "number");
                                                                        break;
                                                                    case 20226:
                                                                        Object objA0G6 = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 0);
                                                                        if (objA0G6 instanceof Double) {
                                                                            objA0E3 = objA0G6;
                                                                        } else {
                                                                            if (objA0G6 instanceof String) {
                                                                                String str17 = (String) objA0G6;
                                                                                Number numberA00 = null;
                                                                                if (A0R(str17)) {
                                                                                    objA0G6 = numberA00;
                                                                                } else {
                                                                                    try {
                                                                                        numberA00 = AbstractC36841HeB.A00(Double.parseDouble(str17));
                                                                                        objA0G6 = numberA00;
                                                                                    } catch (NumberFormatException unused3) {
                                                                                        objA0G6 = numberA00;
                                                                                    }
                                                                                }
                                                                                return Integer.valueOf(A02(objA0E3));
                                                                            }
                                                                            if (!(objA0G6 instanceof Number)) {
                                                                                objA0G6 = objA0G6 instanceof Boolean ? Integer.valueOf(AnonymousClass001.A1U(objA0G6) ? 1 : 0) : null;
                                                                            }
                                                                            objA0E3 = objA0G6;
                                                                        }
                                                                        if (objA0G6 == null) {
                                                                            return 0;
                                                                        }
                                                                        return Integer.valueOf(A02(objA0E3));
                                                                    case 20227:
                                                                        Number numberA08 = A08(c36682HbV, numValueOf3, A0E(c36624HaZ, c44871L9k, c36682HbV, list11), true);
                                                                        if (numberA08 == null) {
                                                                            return 0L;
                                                                        }
                                                                        return Long.valueOf(A04(c36682HbV, numValueOf3, numberA08));
                                                                    case 20246:
                                                                        break;
                                                                    case 20251:
                                                                        String strA0I = A0I(c36682HbV, numValueOf3, A0E(c36624HaZ, c44871L9k, c36682HbV, list11), "base_string");
                                                                        String strA0I2 = A0I(c36682HbV, numValueOf3, A0F(c36624HaZ, c44871L9k, c36682HbV, list11), "pattern");
                                                                        String strA0I3 = A0I(c36682HbV, numValueOf3, A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 2), "replacement");
                                                                        return A0O(A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 3)) ? strA0I.replaceFirst(strA0I2, strA0I3) : strA0I.replaceAll(strA0I2, strA0I3);
                                                                    case 20252:
                                                                        objA0I = A0I(c36682HbV, numValueOf3, A0E(c36624HaZ, c44871L9k, c36682HbV, list11), "base_string");
                                                                        String strA0I4 = A0I(c36682HbV, numValueOf3, A0F(c36624HaZ, c44871L9k, c36682HbV, list11), "pattern");
                                                                        String strA0I5 = A0I(c36682HbV, numValueOf3, A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 2), "replacement");
                                                                        if (!strA0I4.isEmpty()) {
                                                                            return objA0I.replace(strA0I4, strA0I5);
                                                                        }
                                                                        return objA0I;
                                                                    case 20262:
                                                                        return A0I(c36682HbV, numValueOf3, A0E(c36624HaZ, c44871L9k, c36682HbV, list11), "value");
                                                                    default:
                                                                        switch (i8) {
                                                                            case 18328:
                                                                                objA0E5 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                if (A0N(objA0E5)) {
                                                                                    return AbstractC36807Hdb.A00(A01(objA0E5));
                                                                                }
                                                                                A0K(c36682HbV, numValueOf3, objA0E5, "value", "number");
                                                                                break;
                                                                            case 18329:
                                                                                objA0E2 = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 0);
                                                                                objA0F = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 1);
                                                                                if (A0N(objA0E2)) {
                                                                                    if (A0N(objA0F)) {
                                                                                        return AbstractC36807Hdb.A00(A01(objA0E2) / A01(objA0F));
                                                                                    }
                                                                                    A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                                    break;
                                                                                }
                                                                                A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                                break;
                                                                            case 18330:
                                                                                return Boolean.valueOf(A0Q(A0E(c36624HaZ, c44871L9k, c36682HbV, list11), A0F(c36624HaZ, c44871L9k, c36682HbV, list11)));
                                                                            case 18331:
                                                                                objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                z = true;
                                                                                objA0F = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 1);
                                                                                if ((objA0E2 instanceof Long) && (objA0F instanceof Long)) {
                                                                                    i4 = (AnonymousClass001.A07(objA0E2) > AnonymousClass001.A07(objA0F) ? 1 : (AnonymousClass001.A07(objA0E2) == AnonymousClass001.A07(objA0F) ? 0 : -1));
                                                                                } else if (!(objA0E2 instanceof String) || !(objA0F instanceof String)) {
                                                                                    if (A0N(objA0E2)) {
                                                                                        if (A0N(objA0F)) {
                                                                                            i4 = (A01(objA0E2) > A01(objA0F) ? 1 : (A01(objA0E2) == A01(objA0F) ? 0 : -1));
                                                                                        }
                                                                                        A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                                        break;
                                                                                    }
                                                                                    A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                                    break;
                                                                                } else {
                                                                                    if (((String) objA0E2).compareTo((String) objA0F) <= 0) {
                                                                                    }
                                                                                    return Boolean.valueOf(z);
                                                                                }
                                                                                if (i4 > 0) {
                                                                                }
                                                                                return Boolean.valueOf(z);
                                                                            default:
                                                                                switch (i8) {
                                                                                    case 19223:
                                                                                        objA0E3 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                        if (!A0N(objA0E3)) {
                                                                                            A0K(c36682HbV, numValueOf3, objA0E3, "lhs", "number");
                                                                                            break;
                                                                                        }
                                                                                        return Integer.valueOf(A02(objA0E3));
                                                                                    case 19224:
                                                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                        if (A0N(objA0E2)) {
                                                                                            if (A0N(objA0F)) {
                                                                                                return AbstractC36807Hdb.A00(A00(A01(objA0E2) / A01(objA0F)));
                                                                                            }
                                                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                                            break;
                                                                                        }
                                                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                                        break;
                                                                                    case 19225:
                                                                                        break;
                                                                                    case 19226:
                                                                                        break;
                                                                                    default:
                                                                                        switch (i8) {
                                                                                            case 19229:
                                                                                                break;
                                                                                            case 19230:
                                                                                                objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                                objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                                if (A0N(objA0E2)) {
                                                                                                    if (A0N(objA0F)) {
                                                                                                        return AbstractC36807Hdb.A00(A00(A01(objA0E2) % A01(objA0F)));
                                                                                                    }
                                                                                                    A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                                                    break;
                                                                                                }
                                                                                                A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                                                break;
                                                                                            case 19231:
                                                                                                break;
                                                                                            case 19232:
                                                                                                objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                                objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                                                                if (A0N(objA0E2)) {
                                                                                                    if (A0N(objA0F)) {
                                                                                                        return AbstractC36807Hdb.A00(A00(A02(objA0F) | A02(objA0E2)));
                                                                                                    }
                                                                                                    A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                                                                    break;
                                                                                                }
                                                                                                A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                                                                break;
                                                                                            case 19233:
                                                                                                objA0E7 = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 0);
                                                                                                objA0E4 = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 1);
                                                                                                if (!A0N(objA0E7)) {
                                                                                                    str6 = "min";
                                                                                                    A0K(c36682HbV, numValueOf3, objA0E7, str6, "number");
                                                                                                    break;
                                                                                                } else {
                                                                                                    if (A0N(objA0E4)) {
                                                                                                        double dA01 = A01(objA0E7);
                                                                                                        return AbstractC36807Hdb.A00(A00(((A01(objA0E4) - dA01) * ThreadLocalRandom.current().nextDouble()) + dA01));
                                                                                                    }
                                                                                                    str2 = "max";
                                                                                                    A0K(c36682HbV, numValueOf3, objA0E4, str2, "number");
                                                                                                    break;
                                                                                                }
                                                                                            default:
                                                                                                switch (i8) {
                                                                                                    case 19240:
                                                                                                        break;
                                                                                                    case 19241:
                                                                                                        break;
                                                                                                    case 19242:
                                                                                                        break;
                                                                                                    default:
                                                                                                        return A0C(c36624HaZ, c44871L9k, c36682HbV, ubhA032, numValueOf3, list11, z2 ? 1 : 0, i8);
                                                                                                }
                                                                                        }
                                                                                }
                                                                        }
                                                                }
                                                            } catch (UnsupportedOperationException unused4) {
                                                                return null;
                                                            }
                                                        } catch (UnsupportedOperationException unused5) {
                                                            A0J(c36682HbV, numValueOf3, objA0E9);
                                                            throw C0RU.createAndThrow();
                                                        }
                                                    } else {
                                                        objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                        objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                        if (A0N(objA0E2)) {
                                                            if (A0N(objA0F)) {
                                                                return Long.valueOf(A04(c36682HbV, numValueOf3, objA0E2) + A04(c36682HbV, numValueOf3, objA0F));
                                                            }
                                                            A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                        }
                                                        A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                    }
                                                }
                                                objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                                z = true;
                                                objA0F = A0G(c36624HaZ, c44871L9k, c36682HbV, list11, 1);
                                                if ((objA0E2 instanceof Long) && (objA0F instanceof Long)) {
                                                    i = (AnonymousClass001.A07(objA0E2) > AnonymousClass001.A07(objA0F) ? 1 : (AnonymousClass001.A07(objA0E2) == AnonymousClass001.A07(objA0F) ? 0 : -1));
                                                } else {
                                                    if ((objA0E2 instanceof String) && (objA0F instanceof String)) {
                                                        if (((String) objA0E2).compareTo((String) objA0F) >= 0) {
                                                        }
                                                        return Boolean.valueOf(z);
                                                    }
                                                    if (A0N(objA0E2)) {
                                                        if (A0N(objA0F)) {
                                                            i = (A01(objA0E2) > A01(objA0F) ? 1 : (A01(objA0E2) == A01(objA0F) ? 0 : -1));
                                                        }
                                                        A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                                    }
                                                    A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                                }
                                                if (i < 0) {
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                            objA0E2 = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                            objA0F = A0F(c36624HaZ, c44871L9k, c36682HbV, list11);
                                            if (A0N(objA0E2)) {
                                                if (A0N(objA0F)) {
                                                    return Boolean.valueOf(A0O(AbstractC36807Hdb.A00(A00(A02(objA0F) | A02(objA0E2)))));
                                                }
                                                A0K(c36682HbV, numValueOf3, objA0F, "rhs", "number");
                                            }
                                            A0K(c36682HbV, numValueOf3, objA0E2, "lhs", "number");
                                        }
                                        return objA0r;
                                    }
                                    objA0E = A0E(c36624HaZ, c44871L9k, c36682HbV, list11);
                                    if (objA0E instanceof String) {
                                        return Integer.valueOf(((String) objA0E).length());
                                    }
                                    if (objA0E instanceof List) {
                                        return AbstractC36437HSs.A0y((List) objA0E);
                                    }
                                    if (objA0E instanceof Map) {
                                        return Integer.valueOf(((Map) objA0E).size());
                                    }
                                    A0K(c36682HbV, numValueOf3, objA0E, "container", "array, map, or string");
                                    break;
                                    break;
                            }
                        } else {
                            List list22 = s1s.A01;
                            if (list22.size() != 0) {
                                int size5 = list22.size();
                                while (i6 < size5) {
                                    objA0D2 = A0D(c36624HaZ, c44871L9k, c36682HbV, list22.get(i6));
                                    i6++;
                                }
                            }
                        }
                    }
                    C24750yX.A0K(obj2, str10);
                }
            }
            return objA0D2;
        }
        throw C0RU.createAndThrow();
    }

    public static Object A0E(C36624HaZ c36624HaZ, C44871L9k c44871L9k, C36682HbV c36682HbV, List list) {
        return A0D(c36624HaZ, c44871L9k, c36682HbV, list.get(0));
    }

    public static Object A0F(C36624HaZ c36624HaZ, C44871L9k c44871L9k, C36682HbV c36682HbV, List list) {
        return A0D(c36624HaZ, c44871L9k, c36682HbV, list.get(1));
    }

    public static Object A0G(C36624HaZ c36624HaZ, C44871L9k c44871L9k, C36682HbV c36682HbV, List list, int i) {
        return A0D(c36624HaZ, c44871L9k, c36682HbV, list.get(i));
    }

    public static String A0H(int i, String str) {
        return i == 0 ? StrictModeDI.empty : i == 1 ? "bool" : i == 3 ? "int64" : i == 4 ? AnonymousClass000.A00(126) : i == 2 ? "string" : i == 6 ? "array" : i == 7 ? "map" : i == 8 ? "lambda" : i == 100 ? "num" : str;
    }

    public static String A0I(C36682HbV c36682HbV, Integer num, Object obj, String str) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof Boolean) || (obj instanceof Long)) {
            return obj.toString();
        }
        if (!(obj instanceof Number)) {
            A0K(c36682HbV, num, obj, str, "string");
            throw C0RU.createAndThrow();
        }
        double dDoubleValue = ((Number) obj).doubleValue();
        int i = (int) dDoubleValue;
        if (i == dDoubleValue) {
            return Integer.toString(i);
        }
        String string = Double.toString(dDoubleValue);
        int iIndexOf = string.indexOf(69);
        if (iIndexOf < 0) {
            return string;
        }
        int length = string.length();
        int i2 = length + 1;
        char[] cArr = new char[i2];
        string.getChars(0, iIndexOf, cArr, 0);
        cArr[iIndexOf] = 'e';
        int i3 = iIndexOf + 1;
        if (string.charAt(i3) == '-') {
            string.getChars(i3, length, cArr, i3);
        } else {
            cArr[i3] = '+';
            string.getChars(i3, length, cArr, iIndexOf + 2);
            length = i2;
        }
        return new String(cArr, 0, length);
    }

    public static void A0J(C36682HbV c36682HbV, Integer num, Object obj) {
        String str;
        String str2;
        if (obj instanceof List) {
            str = "Invalid Array Operation";
            str2 = "array";
        } else {
            str = "Invalid Map Operation";
            str2 = "map";
        }
        throw A05(c36682HbV, A06("Tried to insert a value into an immutable %s", new Object[]{str2}), num, str);
    }

    public static void A0K(C36682HbV c36682HbV, Integer num, Object obj, String str, String str2) {
        throw A05(c36682HbV, A06("Arg %s expected to be %s, got %s", new Object[]{str, str2, A0H(A03(obj), obj != null ? AnonymousClass001.A0Y(obj) : XplatRemoteAsset.UNKNOWN)}), num, obj == null ? "Unexpected Null" : "Invalid Arg Type");
    }

    public static void A0L(C36682HbV c36682HbV, Integer num, Object obj, List list) {
        throw A05(c36682HbV, A06("%s is an invalid index into an array of size %d", AnonymousClass001.A1a(obj, list.size())), num, "Out of Bounds Array index");
    }

    public static void A0M(C36682HbV c36682HbV, Integer num, String str, int i) {
        throw A05(c36682HbV, A06("%d is an invalid index into a string of size %d", AnonymousClass001.A1a(Integer.valueOf(i), str.length())), num, "Out of Bounds String index");
    }

    public static boolean A0N(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof Number);
    }

    public static boolean A0O(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return !((String) obj).isEmpty();
        }
        if (obj instanceof Long) {
            if (AnonymousClass001.A07(obj) == 0) {
                return false;
            }
        } else if (obj instanceof Number) {
            double dDoubleValue = ((Number) obj).doubleValue();
            return (dDoubleValue == 0.0d || Double.isNaN(dDoubleValue)) ? false : true;
        }
        return true;
    }

    public static boolean A0P(Object obj) {
        if (obj == null || !(obj instanceof Number)) {
            return false;
        }
        double dA01 = A01(obj);
        int i = (int) dA01;
        return ((double) i) == dA01 && i >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0Q(Object obj, Object obj2) {
        double dDoubleValue;
        Number numberValueOf;
        int i;
        Double dValueOf;
        double dDoubleValue2;
        double dDoubleValue3;
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
        } else if (obj2 != null) {
            boolean z = obj instanceof Boolean;
            if (!z) {
                if (obj instanceof Long) {
                    if (obj2 instanceof Long) {
                        i = (AnonymousClass001.A07(obj) > AnonymousClass001.A07(obj2) ? 1 : (AnonymousClass001.A07(obj) == AnonymousClass001.A07(obj2) ? 0 : -1));
                    }
                } else if (obj instanceof Number) {
                    if (obj2 instanceof Number) {
                        dDoubleValue = ((Number) obj).doubleValue();
                        numberValueOf = (Number) obj2;
                    }
                    i = (dDoubleValue > numberValueOf.doubleValue() ? 1 : (dDoubleValue == numberValueOf.doubleValue() ? 0 : -1));
                } else if (obj instanceof String) {
                    if ((obj2 instanceof String) && ((String) obj).equals(obj2)) {
                        return true;
                    }
                } else {
                    if (!(obj instanceof List) && !(obj instanceof Map) && !(obj instanceof LDQ)) {
                        return obj.equals(obj2);
                    }
                    if (obj == obj2) {
                        return true;
                    }
                }
                if (!z) {
                }
                dValueOf = Double.valueOf(dDoubleValue2);
                if (obj2 instanceof Boolean) {
                }
                numberValueOf = Double.valueOf(dDoubleValue3);
                if (dValueOf != null) {
                }
            } else if (!(obj2 instanceof Boolean)) {
                if (!z) {
                    dDoubleValue2 = AbstractC36438HSt.A00(AnonymousClass001.A1U(obj) ? 1 : 0);
                } else if (obj instanceof Number) {
                    dDoubleValue2 = ((Number) obj).doubleValue();
                } else {
                    dValueOf = null;
                    if (obj2 instanceof Boolean) {
                        dDoubleValue3 = AbstractC36438HSt.A00(AnonymousClass001.A1U(obj2) ? 1 : 0);
                    } else if (obj2 instanceof Number) {
                        dDoubleValue3 = ((Number) obj2).doubleValue();
                    } else {
                        numberValueOf = null;
                        if (dValueOf != null && numberValueOf != null) {
                            dDoubleValue = dValueOf.doubleValue();
                            i = (dDoubleValue > numberValueOf.doubleValue() ? 1 : (dDoubleValue == numberValueOf.doubleValue() ? 0 : -1));
                        }
                    }
                    numberValueOf = Double.valueOf(dDoubleValue3);
                    if (dValueOf != null) {
                        dDoubleValue = dValueOf.doubleValue();
                        i = (dDoubleValue > numberValueOf.doubleValue() ? 1 : (dDoubleValue == numberValueOf.doubleValue() ? 0 : -1));
                    }
                }
                dValueOf = Double.valueOf(dDoubleValue2);
                if (obj2 instanceof Boolean) {
                }
                numberValueOf = Double.valueOf(dDoubleValue3);
                if (dValueOf != null) {
                }
            } else if (((Boolean) obj).booleanValue() == ((Boolean) obj2).booleanValue()) {
                return true;
            }
            if (i == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0R(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == 'x' || cCharAt < '\t' || (cCharAt > '\r' && (cCharAt < ' ' || cCharAt > '~'))) {
                return true;
            }
        }
        return false;
    }
}
