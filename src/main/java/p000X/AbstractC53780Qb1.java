package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qb1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53780Qb1 {
    public static final Map A05 = C18N.A10();
    public C51513OuY A00;
    public CharSequence A01;
    public final C0AF A02;
    public final C52677PrV A03;
    public final String A04;

    public AbstractC53780Qb1(AbstractC53762QaX abstractC53762QaX) {
        this.A04 = QZP.A01.A00(abstractC53762QaX.getClass());
        C52677PrV c52677PrV = new C52677PrV();
        c52677PrV.A01 = this;
        c52677PrV.A04 = AnonymousClass001.A0t();
        c52677PrV.A05 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c52677PrV;
        this.A02 = new C0AF(10);
    }

    public final Bundle A00(Bundle bundle) {
        boolean z;
        Object obj;
        C52677PrV c52677PrV = this.A03;
        if (bundle == null && c52677PrV.A05.isEmpty()) {
            return null;
        }
        Bundle bundleA0O = AbstractC50865Og0.A0O(0);
        Map map = c52677PrV.A05;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            C52863Puj c52863Puj = (C52863Puj) entryA13.getValue();
            C24750yX.A0G(strA0j, 0);
            if (c52863Puj.A02 && (obj = c52863Puj.A01) != null) {
                c52863Puj.A00.A04(bundleA0O, obj, strA0j);
            }
        }
        if (bundle == null) {
            return bundleA0O;
        }
        bundleA0O.putAll(bundle);
        Iterator itA122 = AnonymousClass001.A12(map);
        while (itA122.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
            String strA0j2 = AnonymousClass001.A0j(entryA132);
            C52863Puj c52863Puj2 = (C52863Puj) entryA132.getValue();
            C24750yX.A0G(strA0j2, 0);
            if (!c52863Puj2.A03 && bundleA0O.containsKey(strA0j2) && AbstractC33741cf.A01(strA0j2, bundleA0O)) {
                z = false;
            } else {
                try {
                    c52863Puj2.A00.A01(bundleA0O, strA0j2);
                    z = true;
                } catch (IllegalStateException unused) {
                    z = false;
                }
            }
            if (!z) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Wrong argument type for '", strA0j2, "' in argument savedState. ", c52863Puj2.A00.A03(), " expected."));
            }
        }
        return bundleA0O;
    }

    public final C53593QQi A01() {
        C53593QQi c53593QQi;
        C0AF c0af = this.A02;
        if (!AnonymousClass001.A1O(c0af.A00()) && (c53593QQi = (C53593QQi) AbstractC07690Bw.A00(c0af, R.id._name_removed__res_0x7f0b0895)) != null) {
            return c53593QQi;
        }
        C51513OuY c51513OuY = this.A00;
        if (c51513OuY != null) {
            return c51513OuY.A01();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x017f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RKD A02(C52763Psy c52763Psy) {
        Bundle bundleA0O;
        int size;
        String str;
        int iA02;
        RKD rkd;
        C03L c03l;
        C10610Qo c10610QoA06;
        List listA0t;
        List listA0x;
        List listA0t2;
        Object obj;
        String str2;
        C10610Qo c10610QoA062;
        C10610Qo c10610QoA063;
        String strDecode;
        String str3;
        C52677PrV c52677PrV = this.A03;
        List<C54050Qn6> list = c52677PrV.A04;
        if (list.isEmpty()) {
            return null;
        }
        RKD rkd2 = null;
        for (C54050Qn6 c54050Qn6 : list) {
            Uri uri = c52763Psy.A00;
            C0K4 c0k4 = c54050Qn6.A0E;
            if (c0k4.getValue() != null) {
                if (uri != null) {
                    C03L c03l2 = (C03L) c0k4.getValue();
                    C24750yX.A0F(c03l2);
                    if (!c03l2.A08(uri.toString())) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            String str4 = c52763Psy.A01;
            String str5 = c54050Qn6.A04;
            if (str5 == null || (str4 != null && str5.equals(str4))) {
                String str6 = c52763Psy.A02;
                String str7 = c54050Qn6.A05;
                if (str7 != null) {
                    if (str6 != null) {
                        C03L c03l3 = (C03L) c54050Qn6.A0D.getValue();
                        C24750yX.A0F(c03l3);
                        if (!c03l3.A08(str6)) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                if (uri != null) {
                    Map map = c52677PrV.A05;
                    boolean zA1W = AbstractC93744aC.A1W(map);
                    C03L c03l4 = (C03L) c0k4.getValue();
                    if (c03l4 == null || (c10610QoA062 = c03l4.A06(uri.toString())) == null) {
                        bundleA0O = null;
                        str2 = c54050Qn6.A06;
                        if (str2 == null) {
                            List<String> pathSegments = uri.getPathSegments();
                            Uri uri2 = Uri.parse(str2);
                            C24750yX.A0C(uri2);
                            size = AbstractC12100Xa.A0y(pathSegments, uri2.getPathSegments()).size();
                        }
                        str = c52763Psy.A01;
                        if (str != null) {
                            boolean z = str.equals(str5);
                            String str8 = c52763Psy.A02;
                            if (str8 == null || str7 == null) {
                                iA02 = -1;
                                if (bundleA0O == null) {
                                    if (z || iA02 > -1) {
                                        Map map2 = c52677PrV.A05;
                                        C24750yX.A0G(map2, 1);
                                        Bundle bundleA0O2 = AbstractC50865Og0.A0O(0);
                                        if (uri != null && (c03l = (C03L) c0k4.getValue()) != null && (c10610QoA06 = c03l.A06(uri.toString())) != null) {
                                            C54050Qn6.A04(bundleA0O2, c54050Qn6, map2, c10610QoA06);
                                            if (C18P.A1Z(c54050Qn6.A0C)) {
                                                C54050Qn6.A03(uri, bundleA0O2, c54050Qn6, map2);
                                            }
                                        }
                                        if (AbstractC52906PvU.A00(map2, new C55046RYj(bundleA0O2, 6)).isEmpty()) {
                                        }
                                    }
                                }
                                AbstractC53780Qb1 abstractC53780Qb1 = c52677PrV.A01;
                                boolean z2 = c54050Qn6.A02;
                                C24750yX.A0G(abstractC53780Qb1, 1);
                                rkd = new RKD();
                                rkd.A03 = abstractC53780Qb1;
                                rkd.A02 = bundleA0O;
                                rkd.A05 = z2;
                                rkd.A00 = size;
                                rkd.A04 = z;
                                rkd.A01 = iA02;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (rkd2 != null || rkd.compareTo(rkd2) > 0) {
                                    rkd2 = rkd;
                                }
                            } else {
                                C03L c03l5 = (C03L) c54050Qn6.A0D.getValue();
                                C24750yX.A0F(c03l5);
                                if (c03l5.A08(str8)) {
                                    List listA0x2 = AbstractC93744aC.A0x(str7, "/", 0);
                                    if (listA0x2.isEmpty()) {
                                        listA0t = C17700kr.A00;
                                        Object obj2 = listA0t.get(0);
                                        Object obj3 = listA0t.get(1);
                                        listA0x = AbstractC93744aC.A0x(str8, "/", 0);
                                        if (listA0x.isEmpty()) {
                                        }
                                    } else {
                                        ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x2);
                                        while (listIteratorA0z.hasPrevious()) {
                                            if (C18P.A09(listIteratorA0z) != 0) {
                                                listA0t = C18P.A0t(listA0x2, listIteratorA0z);
                                                break;
                                            }
                                        }
                                        listA0t = C17700kr.A00;
                                        Object obj22 = listA0t.get(0);
                                        Object obj32 = listA0t.get(1);
                                        listA0x = AbstractC93744aC.A0x(str8, "/", 0);
                                        if (listA0x.isEmpty()) {
                                            ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(listA0x);
                                            while (listIteratorA0z2.hasPrevious()) {
                                                if (C18P.A09(listIteratorA0z2) != 0) {
                                                    listA0t2 = C18P.A0t(listA0x, listIteratorA0z2);
                                                    break;
                                                }
                                            }
                                            listA0t2 = C17700kr.A00;
                                            Object obj4 = listA0t2.get(0);
                                            obj = listA0t2.get(1);
                                            iA02 = AbstractC36437HSs.A02(C24750yX.areEqual(obj22, obj4) ? 1 : 0);
                                            if (C24750yX.areEqual(obj32, obj)) {
                                                iA02++;
                                            }
                                        } else {
                                            listA0t2 = C17700kr.A00;
                                            Object obj42 = listA0t2.get(0);
                                            obj = listA0t2.get(1);
                                            iA02 = AbstractC36437HSs.A02(C24750yX.areEqual(obj22, obj42) ? 1 : 0);
                                            if (C24750yX.areEqual(obj32, obj)) {
                                            }
                                        }
                                    }
                                }
                                if (bundleA0O == null) {
                                }
                                AbstractC53780Qb1 abstractC53780Qb12 = c52677PrV.A01;
                                boolean z22 = c54050Qn6.A02;
                                C24750yX.A0G(abstractC53780Qb12, 1);
                                rkd = new RKD();
                                rkd.A03 = abstractC53780Qb12;
                                rkd.A02 = bundleA0O;
                                rkd.A05 = z22;
                                rkd.A00 = size;
                                rkd.A04 = z;
                                rkd.A01 = iA02;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (rkd2 != null) {
                                }
                                rkd2 = rkd;
                            }
                        }
                    } else {
                        bundleA0O = AbstractC50865Og0.A0O(zA1W ? 1 : 0);
                        if (C54050Qn6.A04(bundleA0O, c54050Qn6, map, c10610QoA062) && (!C18P.A1Z(c54050Qn6.A0C) || C54050Qn6.A03(uri, bundleA0O, c54050Qn6, map))) {
                            String fragment = uri.getFragment();
                            C03L c03l6 = (C03L) c54050Qn6.A0A.getValue();
                            if (c03l6 != null && (c10610QoA063 = c03l6.A06(String.valueOf(fragment))) != null) {
                                List list2 = (List) c54050Qn6.A08.getValue();
                                ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                                int i = 0;
                                for (Object obj5 : list2) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        AbstractC16250gj.A1L();
                                        throw C0RU.createAndThrow();
                                    }
                                    String str9 = (String) obj5;
                                    C18610mX c18610mXA09 = c10610QoA063.A02.A09(i + 1);
                                    if (c18610mXA09 == null || (str3 = c18610mXA09.A00) == null) {
                                        strDecode = "";
                                    } else {
                                        strDecode = Uri.decode(str3);
                                        C24750yX.A0C(strDecode);
                                    }
                                    try {
                                        C54050Qn6.A01(bundleA0O, (C52863Puj) map.get(str9), str9, strDecode);
                                        arrayListA1R.add(C0Es.A00);
                                        i = i2;
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }
                            }
                            if (!AbstractC52906PvU.A00(map, new C55046RYj(bundleA0O, zA1W ? 1 : 0)).isEmpty()) {
                            }
                            str2 = c54050Qn6.A06;
                            if (str2 == null) {
                            }
                            str = c52763Psy.A01;
                            if (str != null) {
                            }
                        }
                    }
                } else {
                    bundleA0O = null;
                }
                size = 0;
                str = c52763Psy.A01;
                if (str != null) {
                }
            }
        }
        return rkd2;
    }

    public void A03(Context context, AttributeSet attributeSet) {
        int iHashCode;
        boolean zA0Q = C24750yX.A0Q(0, context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, QDZ.A04);
        C24750yX.A0C(typedArrayObtainAttributes);
        String string = typedArrayObtainAttributes.getString(2);
        C52677PrV c52677PrV = this.A03;
        if (string == null) {
            iHashCode = 0;
        } else {
            if (AbstractC18130li.A0Q(string)) {
                throw AnonymousClass001.A0L("Cannot have an empty route");
            }
            final String strA0Z = AbstractC10760Rg.A0Z("android-app://androidx.navigation/", string);
            C24750yX.A0G(strA0Z, 0);
            List listA00 = AbstractC52906PvU.A00(c52677PrV.A05, new C55046RYj(new C54050Qn6(strA0Z, null, null), 5));
            if (!listA00.isEmpty()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Cannot set route \"");
                sbA0k.append(string);
                sbA0k.append("\" for destination ");
                sbA0k.append(c52677PrV.A01);
                throw AnonymousClass002.A05(listA00, ". Following required arguments are missing: ", sbA0k);
            }
            c52677PrV.A06 = AnonymousClass016.A01(new Function0() { // from class: X.RYm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new C54050Qn6(strA0Z, null, null);
                }
            });
            iHashCode = strA0Z.hashCode();
        }
        c52677PrV.A00 = iHashCode;
        c52677PrV.A02 = null;
        c52677PrV.A03 = string;
        if (typedArrayObtainAttributes.hasValue(zA0Q ? 1 : 0)) {
            int resourceId = typedArrayObtainAttributes.getResourceId(zA0Q ? 1 : 0, 0);
            c52677PrV.A00 = resourceId;
            c52677PrV.A02 = null;
            C52360Ply c52360Ply = new C52360Ply();
            c52360Ply.A00 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52677PrV.A02 = AbstractC52907PvV.A00(c52360Ply, resourceId);
        }
        this.A01 = typedArrayObtainAttributes.getText(0);
        typedArrayObtainAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa A[EDGE_INSN: B:28:0x00aa->B:29:0x00ab BREAK  A[LOOP:1: B:19:0x0073->B:45:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof AbstractC53780Qb1)) {
            C52677PrV c52677PrV = this.A03;
            List list = c52677PrV.A04;
            AbstractC53780Qb1 abstractC53780Qb1 = (AbstractC53780Qb1) obj;
            C52677PrV c52677PrV2 = abstractC53780Qb1.A03;
            boolean zAreEqual = C24750yX.areEqual(list, c52677PrV2.A04);
            final C0AF c0af = this.A02;
            int iA00 = c0af.A00();
            C0AF c0af2 = abstractC53780Qb1.A02;
            if (iA00 == c0af2.A00()) {
                Iterator it = C0K9.A0C(new AbstractC09700Me() { // from class: X.0SY
                    public int A00;

                    @Override // p000X.AbstractC09700Me
                    public int A00() {
                        C0AF c0af3 = c0af;
                        int i = this.A00;
                        this.A00 = i + 1;
                        return c0af3.A02(i);
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.A00 < c0af.A00();
                    }
                }).iterator();
                while (it.hasNext()) {
                    int iA08 = C18P.A08(it);
                    if (!C24750yX.areEqual(AbstractC07690Bw.A00(c0af, iA08), AbstractC07690Bw.A00(c0af2, iA08))) {
                        z = false;
                        break;
                    }
                }
                z = true;
                if (C05A.A0A(c52677PrV.A05).size() != C05A.A0A(c52677PrV2.A05).size()) {
                    Set setEntrySet = C05A.A0A(c52677PrV.A05).entrySet();
                    C24750yX.A0G(setEntrySet, 0);
                    Iterator it2 = setEntrySet.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it2);
                        if (!C05A.A0A(c52677PrV2.A05).containsKey(entryA13.getKey()) || !C24750yX.areEqual(C05A.A0A(c52677PrV2.A05).get(entryA13.getKey()), entryA13.getValue())) {
                            z2 = false;
                            break;
                        }
                    }
                    z2 = true;
                    if (c52677PrV.A00 != c52677PrV2.A00 && C24750yX.areEqual(c52677PrV.A03, c52677PrV2.A03) && zAreEqual && z && z2) {
                        return true;
                    }
                } else {
                    z2 = false;
                    if (c52677PrV.A00 != c52677PrV2.A00) {
                    }
                }
            } else {
                z = false;
                if (C05A.A0A(c52677PrV.A05).size() != C05A.A0A(c52677PrV2.A05).size()) {
                }
            }
        }
        return false;
    }

    public int hashCode() {
        C52677PrV c52677PrV = this.A03;
        int iA06 = (c52677PrV.A00 * 31) + C18P.A06(c52677PrV.A03);
        for (C54050Qn6 c54050Qn6 : c52677PrV.A04) {
            iA06 = (((((iA06 * 31) + C18P.A06(c54050Qn6.A06)) * 31) + C18P.A06(c54050Qn6.A04)) * 31) + C18P.A06(c54050Qn6.A05);
        }
        C0AF c0af = this.A02;
        C24750yX.A0G(c0af, 0);
        C24530xz c24530xz = new C24530xz(c0af);
        while (c24530xz.hasNext()) {
            C53593QQi c53593QQi = (C53593QQi) c24530xz.next();
            iA06 = (((iA06 * 31) + c53593QQi.A00) * 31) + AnonymousClass001.A03(c53593QQi.A02);
            Bundle bundle = c53593QQi.A01;
            if (bundle != null) {
                iA06 = (iA06 * 31) + AbstractC155947Tg.A00(bundle);
            }
        }
        Iterator itA0v = C18O.A0v(C05A.A0A(c52677PrV.A05));
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            iA06 = AnonymousClass001.A04(strA0h, iA06 * 31) + AnonymousClass001.A03(C05A.A0A(c52677PrV.A05).get(strA0h));
        }
        return iA06;
    }

    public String toString() {
        StringBuilder sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append("(");
        C52677PrV c52677PrV = this.A03;
        String hexString = c52677PrV.A02;
        if (hexString == null) {
            sbA0p.append("0x");
            hexString = Integer.toHexString(c52677PrV.A00);
        }
        sbA0p.append(hexString);
        sbA0p.append(")");
        String str = c52677PrV.A03;
        if (str != null && !AbstractC18130li.A0Q(str)) {
            sbA0p.append(" route=");
            sbA0p.append(c52677PrV.A03);
        }
        CharSequence charSequence = this.A01;
        if (charSequence != null) {
            sbA0p.append(" label=");
            sbA0p.append(charSequence);
        }
        return C24750yX.A03(sbA0p);
    }
}
