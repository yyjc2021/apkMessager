package p000X;

import android.net.Uri;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.photo.RefreshableMedia;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.6SC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6SC {
    public static final C6SC A00 = new C6SC();
    public static final Set A01 = AbstractC061004r.A0G(new C6SD[]{C6SD.A05, C6SD.A03});
    public static final Set A03 = AbstractC061004r.A0G(new Integer[]{3, 2, 4});
    public static final Set A04 = AbstractC061004r.A0G(new Integer[]{5, 7});
    public static final Set A02 = AbstractC061004r.A0G(new Integer[]{4, 6});

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0199, code lost:
    
        if (p000X.AbstractC139826gX.A00(r4) != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ad, code lost:
    
        if (p000X.AbstractC12100Xa.A15(p000X.C6SC.A01, r1) != false) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC22064Af0 A00(C6DJ c6dj, InterfaceC165047nF interfaceC165047nF) {
        Uri uriAyj;
        String string;
        boolean z;
        int iIntValue;
        int iIntValue2;
        InterfaceC22064Af0 c139006fA;
        Integer nullableInteger;
        Uri uriA04;
        ECS ecs = (ECS) c6dj;
        Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 37);
        if ((nullableInteger2 == null || nullableInteger2.intValue() != 3048) && (uriAyj = interfaceC165047nF.Ayj(c6dj)) != null && (string = ecs.mResultSet.getString(0, 29)) != null) {
            Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(0, 178);
            int iIntValue3 = nullableInteger3 != null ? nullableInteger3.intValue() : 0;
            int iB3w = interfaceC165047nF.B3w(c6dj);
            String strB79 = interfaceC165047nF.B79(c6dj);
            Integer numAyJ = interfaceC165047nF.AyJ(c6dj);
            String strAjB = c6dj.AjB();
            Integer nullableInteger4 = ecs.mResultSet.getNullableInteger(0, 35);
            C6SD c6sdArG = interfaceC165047nF.ArG(c6dj);
            Integer nullableInteger5 = ecs.mResultSet.getNullableInteger(0, 153);
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            RefreshableMedia refreshableMediaB9B = interfaceC165047nF.B9B(c6dj);
            Set set = A04;
            Integer numValueOf = Integer.valueOf(iIntValue3);
            if (!set.contains(numValueOf) && !A02.contains(numValueOf)) {
                z = true;
                if (iIntValue3 == 0) {
                }
                if (z) {
                }
                return c139006fA;
            }
            z = false;
            if (z) {
                if (!A03.contains(Integer.valueOf(iB3w))) {
                    if (strAjB != null) {
                        try {
                            uriA04 = C0C4.A04(strAjB);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        if (uriA04 == null || (!AbstractC139826gX.A03(uriA04) && !AbstractC139826gX.A02(uriA04))) {
                            try {
                                Uri uriA042 = C0C4.A04(strAjB);
                                if (uriA042 != null) {
                                    if (!AbstractC139826gX.A05(uriA042)) {
                                    }
                                }
                            } catch (SecurityException | UnsupportedOperationException unused2) {
                            }
                        }
                    }
                    if (nullableInteger4 != null) {
                        if (nullableInteger4.intValue() == 9) {
                        }
                    }
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, 36322456817978249L) && strB79 != null && strB79.length() != 0) {
                        List listA0N = AbstractC18130li.A0N(strB79, new String[]{", "}, 0);
                        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0N, 10));
                        Iterator it = listA0N.iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            C130776Dg c130776Dg = new C130776Dg();
                            c130776Dg.A01(AbstractC93744aC.A0r(strA0h));
                            c130776Dg.A09 = Float.valueOf(1.0f);
                            arrayList.add(new Photo(c130776Dg));
                        }
                        c139006fA = new C140746iC(numAyJ, arrayList);
                    } else if (string.startsWith("image/")) {
                        C130776Dg c130776Dg2 = new C130776Dg();
                        c130776Dg2.A00(ecs.mResultSet.getString(0, 171));
                        String string2 = ecs.mResultSet.getString(0, 29);
                        if (string2 == null) {
                            string2 = "";
                        }
                        c130776Dg2.A0F = string2;
                        Integer nullableInteger6 = ecs.mResultSet.getNullableInteger(0, 33);
                        c130776Dg2.A02 = nullableInteger6 != null ? nullableInteger6.intValue() : 0;
                        Integer nullableInteger7 = ecs.mResultSet.getNullableInteger(0, 34);
                        c130776Dg2.A01 = nullableInteger7 != null ? nullableInteger7.intValue() : 0;
                        c130776Dg2.A01(uriAyj.toString());
                        c130776Dg2.A08 = refreshableMediaB9B;
                        c139006fA = new C139886ge(new Photo(c130776Dg2));
                    }
                }
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                if (mobileConfigUnsafeContext.Ac4(36321151147853143L)) {
                    Integer numA02 = A02(nullableInteger5, nullableInteger2, strAjB, iB3w);
                    if (mobileConfigUnsafeContext.Ac4(36321155444393307L)) {
                        Integer nullableInteger8 = ecs.mResultSet.getNullableInteger(0, 33);
                        if (nullableInteger8 == null || (iIntValue = nullableInteger8.intValue()) == 0) {
                            if (numA02 == C0RG.A0Y || numA02 == C0RG.A00) {
                                iIntValue = 240;
                            } else {
                                iIntValue = 0;
                                if (numA02 == C0RG.A0C) {
                                    iIntValue = 172;
                                }
                            }
                        }
                        if (mobileConfigUnsafeContext.Ac4(36321155444393307L) || (nullableInteger = ecs.mResultSet.getNullableInteger(0, 34)) == null || (iIntValue2 = nullableInteger.intValue()) == 0) {
                            if (numA02 == C0RG.A0Y) {
                                iIntValue2 = 306;
                                if (numA02 == C0RG.A00) {
                                    iIntValue2 = 200;
                                }
                            }
                        }
                        String strB5y = interfaceC165047nF.B5y(c6dj);
                        Uri uriA043 = strB5y != null ? C0C4.A04(strB5y) : null;
                        C130776Dg c130776Dg3 = new C130776Dg();
                        c130776Dg3.A00(ecs.mResultSet.getString(0, 171));
                        String string3 = ecs.mResultSet.getString(0, 29);
                        if (string3 == null) {
                            string3 = "";
                        }
                        c130776Dg3.A0F = string3;
                        c130776Dg3.A02 = iIntValue;
                        c130776Dg3.A01 = iIntValue2;
                        c130776Dg3.A01(uriAyj.toString());
                        c130776Dg3.A08 = refreshableMediaB9B;
                        Photo photo = new Photo(c130776Dg3);
                        Boolean boolD7v = interfaceC165047nF.D7v(c6dj);
                        c139006fA = new C139006fA(uriA043, photo, numA02, boolD7v != null ? boolD7v.booleanValue() : false);
                    } else {
                        if (numA02 != C0RG.A0Y && numA02 != C0RG.A00) {
                            if (numA02 != C0RG.A0C) {
                                Integer nullableInteger9 = ecs.mResultSet.getNullableInteger(0, 33);
                                iIntValue = nullableInteger9 != null ? nullableInteger9.intValue() : 0;
                            }
                        }
                        if (mobileConfigUnsafeContext.Ac4(36321155444393307L)) {
                            if (numA02 == C0RG.A0Y) {
                            }
                        }
                    }
                } else {
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, 36322456817978249L)) {
                    }
                    if (string.startsWith("image/")) {
                    }
                }
            } else {
                EnumC78663l7 enumC78663l7 = EnumC78663l7.A02;
                String string4 = ecs.mResultSet.getString(0, 180);
                if (string4 == null) {
                    string4 = "";
                }
                c139006fA = new C139916gh(enumC78663l7, string4);
            }
            return c139006fA;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer A01(InterfaceC114275Yq interfaceC114275Yq, C6DJ c6dj) {
        int i = 0;
        if (interfaceC114275Yq != 0 && interfaceC114275Yq.AgD() != null) {
            AbstractC187648sH abstractC187648sH = (AbstractC187648sH) interfaceC114275Yq;
            EnumC138776ej enumC138776ej = EnumC138776ej.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
            if (abstractC187648sH.A09("layout_type", enumC138776ej) != null) {
                EnumC138776ej enumC138776ej2 = (EnumC138776ej) abstractC187648sH.A09("layout_type", enumC138776ej);
                if (enumC138776ej2 == null) {
                    throw AnonymousClass001.A0O();
                }
                switch (enumC138776ej2.ordinal()) {
                    case 1:
                        i = 16;
                        break;
                    case 2:
                        i = 1;
                        break;
                    case 3:
                        i = 4;
                        break;
                    case 5:
                        i = 20;
                        break;
                    case 6:
                        i = 10;
                        break;
                }
                return Integer.valueOf(i);
            }
        }
        return ((ECS) c6dj).mResultSet.getNullableInteger(0, 38);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r1 == 2009) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A02(Integer num, Integer num2, String str, int i) {
        Object next;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    Iterator<E> it = C6SE.A00.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        int i2 = ((C6SE) next).type;
                        if (num != null && i2 == num.intValue()) {
                            break;
                        }
                    }
                    C6SE c6se = (C6SE) next;
                    if (c6se != null) {
                        int iOrdinal = c6se.ordinal();
                        if (iOrdinal != 2) {
                            if (iOrdinal != 7) {
                                if (iOrdinal != 8) {
                                }
                            }
                        }
                    }
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        if (iIntValue != 2004) {
                        }
                    }
                    boolean z = false;
                    if (str != null) {
                        try {
                            Uri uriA04 = C0C4.A04(str);
                            if (uriA04 != null && (AbstractC139826gX.A05(uriA04) || AbstractC139826gX.A00(uriA04) != null)) {
                                z = true;
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    if (z) {
                        return C0RG.A0j;
                    }
                    boolean z2 = false;
                    if (str != null) {
                        try {
                            Uri uriA042 = C0C4.A04(str);
                            if (uriA042 != null && (AbstractC139826gX.A03(uriA042) || AbstractC139826gX.A02(uriA042))) {
                                z2 = true;
                            }
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                    }
                    return z2 ? C0RG.A0N : C0RG.A01;
                }
                return C0RG.A0Y;
            }
            return C0RG.A0C;
        }
        return C0RG.A00;
    }
}
