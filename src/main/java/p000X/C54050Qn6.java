package p000X;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: X.Qn6 */
/* loaded from: classes10.dex */
public final class C54050Qn6 {
    public String A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0D;
    public final C0K4 A0F;
    public static final C03L A0J = AbstractC22352AkD.A0y("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final C03L A0G = AbstractC22352AkD.A0y("\\{(.+?)\\}");
    public static final C03L A0K = AbstractC22352AkD.A0y("http[s]?://");
    public static final C03L A0L = AbstractC22352AkD.A0y(".*");
    public static final C03L A0H = AbstractC22352AkD.A0y("([^/]*?|)");
    public static final C03L A0I = AbstractC22352AkD.A0y("^[^?#]+\\?([^#]*).*");
    public final List A07 = AnonymousClass001.A0t();
    public final C0K4 A0E = C55043RYg.A00(this, 3);
    public final C0K4 A0C = C55043RYg.A00(this, 4);

    public C54050Qn6(String str, String str2, String str3) {
        List listA0t;
        this.A06 = str;
        this.A04 = str2;
        this.A05 = str3;
        Integer num = C0RG.A0C;
        this.A0F = AnonymousClass016.A00(num, new C55043RYg(this, 5));
        this.A09 = AnonymousClass016.A00(num, new C55043RYg(this, 6));
        this.A08 = AnonymousClass016.A00(num, new C55043RYg(this, 7));
        this.A0B = AnonymousClass016.A00(num, new C55043RYg(this, 8));
        this.A0A = C55043RYg.A00(this, 9);
        this.A0D = C55043RYg.A00(this, 10);
        String str4 = this.A06;
        if (str4 != null) {
            StringBuilder sbA0o = AnonymousClass001.A0o("^");
            if (!A0J.A07(str4)) {
                String strPattern = A0K.nativePattern.pattern();
                C24750yX.A0C(strPattern);
                sbA0o.append(strPattern);
            }
            boolean z = false;
            C10610Qo c10610QoA00 = C03L.A00(str4, AbstractC22352AkD.A0y("(\\?|#|$)"));
            if (c10610QoA00 != null) {
                A02(C24750yX.A05(str4, 0, c10610QoA00.A02().A00), sbA0o, this.A07);
                if (!A0L.A07(sbA0o) && !A0H.A07(sbA0o)) {
                    z = true;
                }
                this.A02 = z;
                sbA0o.append("($|(\\?(.)*)|(#(.)*))");
            }
            this.A01 = A00(C24750yX.A03(sbA0o));
        }
        String str5 = this.A05;
        if (str5 != null) {
            if (!AbstractC22352AkD.A0y("^[\\s\\S]+/[\\s\\S]+$").A08(str5)) {
                throw C18O.A0S("The given mimeType ", str5, " does not match to required \"type/subtype\" format");
            }
            List listA04 = AbstractC22352AkD.A0y("/").A04(str5, 0);
            if (listA04.isEmpty()) {
                listA0t = C17700kr.A00;
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA04, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
            }
            this.A00 = AbstractC18140lj.A0Y(AbstractC10760Rg.A12("^(", C18N.A0w(listA0t, 0), "|[*]+)/(", C18N.A0w(listA0t, 1), "|[*]+)$"), "*|[*]", "[\\s\\S]");
        }
    }

    public static final String A00(String str) {
        String str2;
        String str3;
        if (AbstractC18130li.A0V(str, "\\Q", false) && AbstractC18130li.A0V(str, "\\E", false)) {
            str2 = ".*";
            str3 = "\\E.*\\Q";
        } else {
            str2 = "\\.\\*";
            if (!AbstractC18130li.A0V(str, "\\.\\*", false)) {
                return str;
            }
            str3 = ".*";
        }
        return AbstractC18140lj.A0Y(str, str2, str3);
    }

    public static final void A01(Bundle bundle, C52863Puj c52863Puj, String str, String str2) {
        if (c52863Puj == null) {
            C18P.A1I(str, str2);
            bundle.putString(str, str2);
        } else {
            AbstractC53932QjC abstractC53932QjC = c52863Puj.A00;
            C24750yX.A0G(str, 1);
            abstractC53932QjC.A04(bundle, abstractC53932QjC.A02(str2), str);
        }
    }

    public static final void A02(String str, StringBuilder sb, List list) {
        int i = 0;
        for (C10610Qo c10610QoA00 = C03L.A00(str, A0G); c10610QoA00 != null; c10610QoA00 = c10610QoA00.A03()) {
            C18610mX c18610mXA09 = c10610QoA00.A02.A09(1);
            C24750yX.A0F(c18610mXA09);
            list.add(c18610mXA09.A00);
            if (c10610QoA00.A02().A00 > i) {
                String strQuote = Pattern.quote(C24750yX.A05(str, i, c10610QoA00.A02().A00));
                C24750yX.A0C(strQuote);
                sb.append(strQuote);
            }
            String strPattern = A0H.nativePattern.pattern();
            C24750yX.A0C(strPattern);
            sb.append(strPattern);
            i = c10610QoA00.A02().A01 + 1;
        }
        if (i < str.length()) {
            String strQuote2 = Pattern.quote(AbstractC93734aB.A18(str, i));
            C24750yX.A0C(strQuote2);
            sb.append(strQuote2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0143 A[Catch: IllegalArgumentException -> 0x0274, TryCatch #0 {IllegalArgumentException -> 0x0274, blocks: (B:226:0x00f8, B:228:0x0102, B:229:0x0109, B:291:0x026f, B:233:0x0114, B:236:0x0122, B:238:0x0126, B:239:0x012c, B:240:0x0131, B:242:0x0135, B:244:0x0139, B:246:0x0143, B:247:0x0148, B:249:0x014c, B:250:0x0159, B:252:0x015d, B:254:0x0161, B:256:0x017e, B:257:0x018d, B:259:0x0191, B:260:0x019e, B:262:0x01a2, B:264:0x01a6, B:266:0x01c3, B:267:0x01d3, B:269:0x01d7, B:270:0x01e5, B:272:0x01e9, B:274:0x01ed, B:276:0x020a, B:277:0x021a, B:279:0x021e, B:280:0x022c, B:282:0x0230, B:284:0x0234, B:286:0x0251, B:287:0x0261, B:288:0x0267, B:289:0x026d), top: B:297:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x017e A[Catch: IllegalArgumentException -> 0x0274, TryCatch #0 {IllegalArgumentException -> 0x0274, blocks: (B:226:0x00f8, B:228:0x0102, B:229:0x0109, B:291:0x026f, B:233:0x0114, B:236:0x0122, B:238:0x0126, B:239:0x012c, B:240:0x0131, B:242:0x0135, B:244:0x0139, B:246:0x0143, B:247:0x0148, B:249:0x014c, B:250:0x0159, B:252:0x015d, B:254:0x0161, B:256:0x017e, B:257:0x018d, B:259:0x0191, B:260:0x019e, B:262:0x01a2, B:264:0x01a6, B:266:0x01c3, B:267:0x01d3, B:269:0x01d7, B:270:0x01e5, B:272:0x01e9, B:274:0x01ed, B:276:0x020a, B:277:0x021a, B:279:0x021e, B:280:0x022c, B:282:0x0230, B:284:0x0234, B:286:0x0251, B:287:0x0261, B:288:0x0267, B:289:0x026d), top: B:297:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x01c3 A[Catch: IllegalArgumentException -> 0x0274, TryCatch #0 {IllegalArgumentException -> 0x0274, blocks: (B:226:0x00f8, B:228:0x0102, B:229:0x0109, B:291:0x026f, B:233:0x0114, B:236:0x0122, B:238:0x0126, B:239:0x012c, B:240:0x0131, B:242:0x0135, B:244:0x0139, B:246:0x0143, B:247:0x0148, B:249:0x014c, B:250:0x0159, B:252:0x015d, B:254:0x0161, B:256:0x017e, B:257:0x018d, B:259:0x0191, B:260:0x019e, B:262:0x01a2, B:264:0x01a6, B:266:0x01c3, B:267:0x01d3, B:269:0x01d7, B:270:0x01e5, B:272:0x01e9, B:274:0x01ed, B:276:0x020a, B:277:0x021a, B:279:0x021e, B:280:0x022c, B:282:0x0230, B:284:0x0234, B:286:0x0251, B:287:0x0261, B:288:0x0267, B:289:0x026d), top: B:297:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x020a A[Catch: IllegalArgumentException -> 0x0274, TryCatch #0 {IllegalArgumentException -> 0x0274, blocks: (B:226:0x00f8, B:228:0x0102, B:229:0x0109, B:291:0x026f, B:233:0x0114, B:236:0x0122, B:238:0x0126, B:239:0x012c, B:240:0x0131, B:242:0x0135, B:244:0x0139, B:246:0x0143, B:247:0x0148, B:249:0x014c, B:250:0x0159, B:252:0x015d, B:254:0x0161, B:256:0x017e, B:257:0x018d, B:259:0x0191, B:260:0x019e, B:262:0x01a2, B:264:0x01a6, B:266:0x01c3, B:267:0x01d3, B:269:0x01d7, B:270:0x01e5, B:272:0x01e9, B:274:0x01ed, B:276:0x020a, B:277:0x021a, B:279:0x021e, B:280:0x022c, B:282:0x0230, B:284:0x0234, B:286:0x0251, B:287:0x0261, B:288:0x0267, B:289:0x026d), top: B:297:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0251 A[Catch: IllegalArgumentException -> 0x0274, TryCatch #0 {IllegalArgumentException -> 0x0274, blocks: (B:226:0x00f8, B:228:0x0102, B:229:0x0109, B:291:0x026f, B:233:0x0114, B:236:0x0122, B:238:0x0126, B:239:0x012c, B:240:0x0131, B:242:0x0135, B:244:0x0139, B:246:0x0143, B:247:0x0148, B:249:0x014c, B:250:0x0159, B:252:0x015d, B:254:0x0161, B:256:0x017e, B:257:0x018d, B:259:0x0191, B:260:0x019e, B:262:0x01a2, B:264:0x01a6, B:266:0x01c3, B:267:0x01d3, B:269:0x01d7, B:270:0x01e5, B:272:0x01e9, B:274:0x01ed, B:276:0x020a, B:277:0x021a, B:279:0x021e, B:280:0x022c, B:282:0x0230, B:284:0x0234, B:286:0x0251, B:287:0x0261, B:288:0x0267, B:289:0x026d), top: B:297:0x00f8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(Uri uri, Bundle bundle, C54050Qn6 c54050Qn6, Map map) {
        C10610Qo c10610QoA06;
        String str;
        Object objValueOf;
        boolean z;
        Object objA02;
        Object obj;
        String query;
        Iterator itA12 = AnonymousClass001.A12((Map) c54050Qn6.A0F.getValue());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            QH6 qh6 = (QH6) entryA13.getValue();
            List<String> queryParameters = uri.getQueryParameters(strA0j);
            if (c54050Qn6.A03 && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = C24750yX.A07(query);
            }
            Bundle bundleA0O = AbstractC50865Og0.A0O(0);
            List list = qh6.A01;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String strA0h = AnonymousClass001.A0h(it);
                C52863Puj c52863Puj = (C52863Puj) map.get(strA0h);
                AbstractC53932QjC abstractC53932QjC = c52863Puj != null ? c52863Puj.A00 : null;
                if ((abstractC53932QjC instanceof AbstractC51515Oua) && !c52863Puj.A02) {
                    AbstractC51515Oua abstractC51515Oua = (AbstractC51515Oua) abstractC53932QjC;
                    if (abstractC51515Oua instanceof C51508OuT) {
                        obj = C17700kr.A00;
                        abstractC51515Oua.A04(bundleA0O, obj, strA0h);
                    } else {
                        if (abstractC51515Oua instanceof C51507OuS) {
                            obj = new String[0];
                        } else if (!(abstractC51515Oua instanceof C51506OuR)) {
                            if (abstractC51515Oua instanceof C51505OuQ) {
                                obj = new long[0];
                            } else if (!(abstractC51515Oua instanceof C51504OuP)) {
                                if (abstractC51515Oua instanceof C51503OuO) {
                                    obj = new int[0];
                                } else if (!(abstractC51515Oua instanceof C51502OuN)) {
                                    if (abstractC51515Oua instanceof C51501OuM) {
                                        obj = new float[0];
                                    } else if (!(abstractC51515Oua instanceof C51500OuL)) {
                                        obj = new boolean[0];
                                    }
                                }
                            }
                        }
                        abstractC51515Oua.A04(bundleA0O, obj, strA0h);
                    }
                }
            }
            Iterator<String> it2 = queryParameters.iterator();
            while (it2.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(it2);
                String str2 = qh6.A00;
                if (str2 == null || (c10610QoA06 = AbstractC22352AkD.A0y(str2).A06(strA0h2)) == null) {
                    return false;
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    String str3 = (String) obj2;
                    C18610mX c18610mXA09 = c10610QoA06.A02.A09(i + 1);
                    if (c18610mXA09 == null || (str = c18610mXA09.A00) == null) {
                        str = "";
                    }
                    C52863Puj c52863Puj2 = (C52863Puj) map.get(str3);
                    try {
                        C24750yX.A0G(str3, 1);
                        if (bundleA0O.containsKey(str3)) {
                            if (bundleA0O.containsKey(str3)) {
                                if (c52863Puj2 != null) {
                                    AbstractC53932QjC abstractC53932QjC2 = c52863Puj2.A00;
                                    Object objA01 = abstractC53932QjC2.A01(bundleA0O, str3);
                                    if (!bundleA0O.containsKey(str3)) {
                                        throw AnonymousClass001.A0L("There is no previous value in this savedState.");
                                    }
                                    if (str != null) {
                                        if (abstractC53932QjC2 instanceof C51508OuT) {
                                            objA02 = AbstractC53932QjC.A00(str, (Collection) objA01);
                                        } else if (abstractC53932QjC2 instanceof C51507OuS) {
                                            Object[] objArr = (Object[]) objA01;
                                            if (objArr != null) {
                                                Object objA0T = C14O.A0T(objArr, new String[]{str});
                                                objA02 = objA0T;
                                                if (objA0T == null) {
                                                    objA02 = new String[]{str};
                                                }
                                            }
                                        } else if (abstractC53932QjC2 instanceof C51506OuR) {
                                            objA02 = AbstractC53932QjC.A00(AbstractC53932QjC.A0C.A02(str), (Collection) objA01);
                                        } else if (abstractC53932QjC2 instanceof C51505OuQ) {
                                            long[] jArr = (long[]) objA01;
                                            if (jArr != null) {
                                                long[] jArr2 = {AnonymousClass001.A07(AbstractC53932QjC.A0C.A02(str))};
                                                int length = jArr.length;
                                                Object objCopyOf = Arrays.copyOf(jArr, length + 1);
                                                System.arraycopy(jArr2, 0, objCopyOf, length, 1);
                                                C24750yX.A0F(objCopyOf);
                                                objA02 = objCopyOf;
                                                if (objCopyOf == null) {
                                                    objA02 = new long[]{AnonymousClass001.A07(AbstractC53932QjC.A0C.A02(str))};
                                                }
                                            }
                                        } else if (abstractC53932QjC2 instanceof C51504OuP) {
                                            objA02 = AbstractC53932QjC.A00(AbstractC53932QjC.A09.A02(str), (Collection) objA01);
                                        } else if (abstractC53932QjC2 instanceof C51503OuO) {
                                            int[] iArr = (int[]) objA01;
                                            if (iArr != null) {
                                                int[] iArr2 = {AnonymousClass001.A01(AbstractC53932QjC.A09.A02(str))};
                                                int length2 = iArr.length;
                                                Object objCopyOf2 = Arrays.copyOf(iArr, length2 + 1);
                                                System.arraycopy(iArr2, 0, objCopyOf2, length2, 1);
                                                C24750yX.A0F(objCopyOf2);
                                                objA02 = objCopyOf2;
                                                if (objCopyOf2 == null) {
                                                    objA02 = new int[]{AnonymousClass001.A01(AbstractC53932QjC.A09.A02(str))};
                                                }
                                            }
                                        } else if (abstractC53932QjC2 instanceof C51502OuN) {
                                            objA02 = AbstractC53932QjC.A00(AbstractC53932QjC.A06.A02(str), (Collection) objA01);
                                        } else if (abstractC53932QjC2 instanceof C51501OuM) {
                                            float[] fArr = (float[]) objA01;
                                            if (fArr != null) {
                                                float[] fArr2 = {C18N.A00(AbstractC53932QjC.A06.A02(str))};
                                                int length3 = fArr.length;
                                                Object objCopyOf3 = Arrays.copyOf(fArr, length3 + 1);
                                                System.arraycopy(fArr2, 0, objCopyOf3, length3, 1);
                                                C24750yX.A0F(objCopyOf3);
                                                objA02 = objCopyOf3;
                                                if (objCopyOf3 == null) {
                                                    objA02 = new float[]{C18N.A00(AbstractC53932QjC.A06.A02(str))};
                                                }
                                            }
                                        } else if (abstractC53932QjC2 instanceof C51500OuL) {
                                            objA02 = AbstractC53932QjC.A00(AbstractC53932QjC.A03.A02(str), (Collection) objA01);
                                        } else if (abstractC53932QjC2 instanceof C51499OuK) {
                                            boolean[] zArr = (boolean[]) objA01;
                                            if (zArr != null) {
                                                boolean[] zArr2 = {AnonymousClass001.A1U(AbstractC53932QjC.A03.A02(str))};
                                                int length4 = zArr.length;
                                                Object objCopyOf4 = Arrays.copyOf(zArr, length4 + 1);
                                                System.arraycopy(zArr2, 0, objCopyOf4, length4, 1);
                                                C24750yX.A0F(objCopyOf4);
                                                objA02 = objCopyOf4;
                                                if (objCopyOf4 == null) {
                                                    objA02 = new boolean[]{AnonymousClass001.A1U(AbstractC53932QjC.A03.A02(str))};
                                                }
                                            }
                                        } else {
                                            objA02 = abstractC53932QjC2.A02(str);
                                        }
                                        abstractC53932QjC2.A04(bundleA0O, objA02, str3);
                                    }
                                }
                                z = false;
                            } else {
                                z = true;
                            }
                            objValueOf = Boolean.valueOf(z);
                        } else {
                            A01(bundleA0O, c52863Puj2, str3, str);
                            objValueOf = C0Es.A00;
                        }
                    } catch (IllegalArgumentException unused) {
                        objValueOf = C0Es.A00;
                    }
                    arrayListA1R.add(objValueOf);
                    i = i2;
                }
            }
            bundle.putAll(bundleA0O);
        }
        return true;
    }

    public static final boolean A04(Bundle bundle, C54050Qn6 c54050Qn6, Map map, C10610Qo c10610Qo) {
        String strDecode;
        String str;
        List list = c54050Qn6.A07;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            String str2 = (String) obj;
            C18610mX c18610mXA09 = c10610Qo.A02.A09(i + 1);
            if (c18610mXA09 == null || (str = c18610mXA09.A00) == null) {
                strDecode = "";
            } else {
                strDecode = Uri.decode(str);
                C24750yX.A0C(strDecode);
            }
            try {
                A01(bundle, (C52863Puj) map.get(str2), str2, strDecode);
                arrayListA1R.add(C0Es.A00);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C54050Qn6)) {
            return false;
        }
        C54050Qn6 c54050Qn6 = (C54050Qn6) obj;
        return C24750yX.areEqual(this.A06, c54050Qn6.A06) && C24750yX.areEqual(this.A04, c54050Qn6.A04) && C24750yX.areEqual(this.A05, c54050Qn6.A05);
    }

    public int hashCode() {
        return (((C18P.A06(this.A06) * 31) + C18P.A06(this.A04)) * 31) + AbstractC50863Ofy.A0E(this.A05);
    }
}
