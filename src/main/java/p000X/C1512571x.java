package p000X;

import android.text.Editable;
import android.text.Spannable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.71x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1512571x {
    public int A00;
    public Editable A01;
    public C82P A02;
    public Map A03;
    public int A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public final InterfaceC163987lO A08;
    public final InterfaceC22271Air A09;

    public C1512571x(InterfaceC163987lO interfaceC163987lO, InterfaceC22271Air interfaceC22271Air) {
        C24750yX.A0G(interfaceC22271Air, 1);
        this.A09 = interfaceC22271Air;
        this.A08 = interfaceC163987lO;
        this.A00 = -1;
        this.A04 = -1;
    }

    public static void A00(Spannable spannable, int i, int i2) {
        int i3;
        C02M.A05("MagicWordsUnclickableSpanHelper.addUnclickableSpan", -1799954189);
        try {
            int length = spannable.length();
            if (i > length) {
                i3 = -1761615540;
            } else {
                spannable.setSpan(new C99n(1), i, Math.min(length, i2 + i), 33);
                i3 = 1216636667;
            }
            C02M.A00(i3);
        } catch (Throwable th) {
            C02M.A00(1016905667);
            throw th;
        }
    }

    public static void A01(Spannable spannable, int i, int i2) {
        int i3;
        C02M.A05("MagicWordsUnclickableSpanHelper.clearUnclickableSpans", -1254870327);
        try {
            int iMin = Math.min(i2, spannable.length() - 1);
            if (iMin < i) {
                i3 = -1495109124;
            } else {
                C99n[] c99nArr = (C99n[]) spannable.getSpans(i, iMin, C99n.class);
                if (c99nArr == null) {
                    C24750yX.A0F(c99nArr);
                }
                for (C99n c99n : c99nArr) {
                    spannable.removeSpan(c99n);
                }
                i3 = 1845348343;
            }
            C02M.A00(i3);
        } catch (Throwable th) {
            C02M.A00(150286627);
            throw th;
        }
    }

    public static boolean A02() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315099542988231L);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038 A[Catch: all -> 0x0439, TryCatch #2 {all -> 0x0439, blocks: (B:3:0x0016, B:5:0x0029, B:8:0x0032, B:11:0x0038, B:13:0x0052, B:14:0x0066, B:16:0x006a, B:18:0x006e, B:20:0x0072, B:22:0x0078, B:24:0x0082, B:26:0x0086, B:41:0x00d2, B:43:0x00d7, B:45:0x00de, B:200:0x0435, B:201:0x0438, B:47:0x00e8, B:49:0x00f3, B:51:0x010c, B:52:0x011a, B:153:0x0338, B:155:0x0344, B:156:0x035c, B:158:0x0362, B:160:0x0374, B:162:0x0378, B:163:0x037c, B:164:0x0380, B:166:0x0386, B:168:0x0396, B:169:0x0398, B:171:0x03a8, B:173:0x03ae, B:176:0x03c8, B:178:0x03dd, B:174:0x03c1, B:180:0x03e5, B:182:0x03ec, B:53:0x0128, B:184:0x03f5), top: B:207:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0424 A[Catch: all -> 0x0431, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0431, blocks: (B:54:0x012f, B:56:0x013b, B:57:0x0140, B:59:0x014c, B:60:0x0151, B:62:0x015d, B:63:0x0162, B:97:0x022a, B:99:0x0233, B:147:0x0319, B:152:0x0334, B:196:0x042d, B:197:0x0430, B:193:0x0424), top: B:205:0x012f }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013b A[Catch: all -> 0x0431, TryCatch #0 {all -> 0x0431, blocks: (B:54:0x012f, B:56:0x013b, B:57:0x0140, B:59:0x014c, B:60:0x0151, B:62:0x015d, B:63:0x0162, B:97:0x022a, B:99:0x0233, B:147:0x0319, B:152:0x0334, B:196:0x042d, B:197:0x0430, B:193:0x0424), top: B:205:0x012f }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014c A[Catch: all -> 0x0431, TryCatch #0 {all -> 0x0431, blocks: (B:54:0x012f, B:56:0x013b, B:57:0x0140, B:59:0x014c, B:60:0x0151, B:62:0x015d, B:63:0x0162, B:97:0x022a, B:99:0x0233, B:147:0x0319, B:152:0x0334, B:196:0x042d, B:197:0x0430, B:193:0x0424), top: B:205:0x012f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015d A[Catch: all -> 0x0431, TryCatch #0 {all -> 0x0431, blocks: (B:54:0x012f, B:56:0x013b, B:57:0x0140, B:59:0x014c, B:60:0x0151, B:62:0x015d, B:63:0x0162, B:97:0x022a, B:99:0x0233, B:147:0x0319, B:152:0x0334, B:196:0x042d, B:197:0x0430, B:193:0x0424), top: B:205:0x012f }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0172 A[Catch: all -> 0x0429, TryCatch #1 {all -> 0x0429, blocks: (B:64:0x016a, B:66:0x0172, B:67:0x0189, B:69:0x01c6, B:71:0x01d5, B:73:0x01db, B:74:0x01dd, B:76:0x01e3, B:77:0x01e9, B:95:0x0220, B:78:0x01ee, B:79:0x01f2, B:81:0x01f8, B:83:0x0202, B:84:0x0206, B:90:0x0211, B:92:0x0215, B:94:0x0219), top: B:206:0x016a }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0189 A[Catch: all -> 0x0429, TryCatch #1 {all -> 0x0429, blocks: (B:64:0x016a, B:66:0x0172, B:67:0x0189, B:69:0x01c6, B:71:0x01d5, B:73:0x01db, B:74:0x01dd, B:76:0x01e3, B:77:0x01e9, B:95:0x0220, B:78:0x01ee, B:79:0x01f2, B:81:0x01f8, B:83:0x0202, B:84:0x0206, B:90:0x0211, B:92:0x0215, B:94:0x0219), top: B:206:0x016a }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0233 A[Catch: all -> 0x0431, TRY_LEAVE, TryCatch #0 {all -> 0x0431, blocks: (B:54:0x012f, B:56:0x013b, B:57:0x0140, B:59:0x014c, B:60:0x0151, B:62:0x015d, B:63:0x0162, B:97:0x022a, B:99:0x0233, B:147:0x0319, B:152:0x0334, B:196:0x042d, B:197:0x0430, B:193:0x0424), top: B:205:0x012f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(Editable editable, FbUserSession fbUserSession, ThreadKey threadKey, C140356hT c140356hT) {
        int i;
        Map map;
        int length;
        int i2;
        Set linkedHashSet;
        List<C09710Mg> arrayList;
        Set linkedHashSet2;
        int i3;
        int i4;
        boolean zA08;
        int i5;
        C83R c83r;
        C82P c82p;
        Object next;
        Object obj;
        int i6;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c140356hT, 3);
        C02M.A05("MagicWordsTrieTextWatcher.afterTextChanged", -1539924437);
        try {
            Editable editable2 = this.A01;
            this.A01 = editable;
            if (!C24750yX.areEqual(this.A06, this.A05)) {
                HashMap map2 = c140356hT.A02;
                Integer num = (Integer) map2.remove(threadKey);
                HashMap map3 = c140356hT.A01;
                Object objRemove = map3.remove(threadKey);
                if (AbstractC18130li.A0Q(editable)) {
                    c140356hT.A03.remove(threadKey);
                    c140356hT.A00.remove(threadKey);
                    c140356hT.A05.remove(threadKey);
                    i = 461335358;
                } else if (this.A05 == null || this.A02 == null || (map = this.A03) == null || map.isEmpty()) {
                    A01(editable, 0, editable.length() - 1);
                    c140356hT.A03.remove(threadKey);
                    c140356hT.A00.remove(threadKey);
                    c140356hT.A05.remove(threadKey);
                    i = -1882135882;
                } else if (C24750yX.areEqual(this.A06, this.A05) && this.A00 == -1) {
                    List<C066307b> list = (List) c140356hT.A00.get(threadKey);
                    C02M.A05("MagicWordsTrieTextWatcher.setSpans", 1742537500);
                    try {
                        A01(editable, 0, editable.length() - 1);
                        if (list == null || list.isEmpty()) {
                            i6 = -2063070036;
                        } else {
                            for (C066307b c066307b : list) {
                                int i7 = c066307b.A00;
                                A00(editable, i7, (A02() ? c066307b.A01 + 1 : c066307b.A01) - i7);
                            }
                            i6 = 658707536;
                        }
                        C02M.A00(i6);
                        if (num != null) {
                            map2.put(threadKey, num);
                        }
                        if (objRemove != null) {
                            map3.put(threadKey, objRemove);
                        }
                        i = 1934177610;
                    } catch (Throwable th) {
                        th = th;
                        i2 = -1937063928;
                        C02M.A00(i2);
                        throw th;
                    }
                } else {
                    int iMax = 0;
                    try {
                        try {
                            if (C24750yX.areEqual(this.A06, this.A05)) {
                                iMax = Math.max(this.A00 - 1, 0);
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315099542988231L)) {
                                    length = Math.min(this.A04 + 1, editable.length() - 1);
                                }
                                C066307b c066307b2 = new C066307b(iMax, length);
                                C02M.A05("MagicWordsTrieTextWatcher.findMagicWordsInTrie", -47515647);
                                HashMap map4 = c140356hT.A03;
                                linkedHashSet = (Set) map4.get(threadKey);
                                if (linkedHashSet == null) {
                                    linkedHashSet = new LinkedHashSet();
                                }
                                HashMap map5 = c140356hT.A00;
                                arrayList = (List) map5.get(threadKey);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                HashMap map6 = c140356hT.A05;
                                linkedHashSet2 = (Set) map6.get(threadKey);
                                if (linkedHashSet2 == null) {
                                    linkedHashSet2 = new LinkedHashSet();
                                }
                                C02M.A05("MagicWordsTrieTextWatcher.rewindSearchStateToIndex", 582264862);
                                i4 = c066307b2.A00;
                                int i8 = c066307b2.A01;
                                int iMin = i8;
                                if (i4 != 0) {
                                    linkedHashSet.clear();
                                    zA08 = !arrayList.isEmpty();
                                    arrayList.clear();
                                    linkedHashSet2.clear();
                                    A01(editable, 0, i8);
                                    i5 = 1060731789;
                                } else {
                                    AbstractC11850Vz.A07(linkedHashSet2, new C22397Akx(i4, 24), true);
                                    C0CN c0cn = new C0CN();
                                    c0cn.element = editable.length();
                                    C0CN c0cn2 = new C0CN();
                                    c0cn2.element = i4;
                                    C0BN c0bn = new C0BN();
                                    zA08 = AbstractC11850Vz.A08(arrayList, new C29735DxT(fbUserSession, this, c0bn, c0cn, c0cn2, c066307b2, i4));
                                    if (c0bn.element) {
                                        int iMax2 = (C18N.A1X(C1CO.A08(), 36315099542922694L) || A02()) ? Math.max(i4, c0cn.element) : c0cn.element;
                                        if (A02()) {
                                            iMin = Math.min(c0cn2.element, i8);
                                        }
                                        A01(editable, iMax2, iMin);
                                    }
                                    Iterator it = linkedHashSet.iterator();
                                    while (it.hasNext()) {
                                        C190868yj c190868yj = (C190868yj) it.next();
                                        int i9 = c190868yj.A02;
                                        if (i9 >= i4) {
                                            it.remove();
                                        } else {
                                            int i10 = c190868yj.A00;
                                            if (i10 > i4 && i4 >= i9 && i4 < i10) {
                                                while (i4 < i10) {
                                                    C83R c83r2 = c190868yj.A01;
                                                    if (c83r2 == null || (c83r = c83r2.A00) == null) {
                                                        break;
                                                    }
                                                    c190868yj.A01 = c83r;
                                                    i10--;
                                                    c190868yj.A00 = i10;
                                                }
                                            }
                                        }
                                    }
                                    i5 = 1356465412;
                                }
                                C02M.A00(i5);
                                c82p = this.A02;
                                if (c82p != null) {
                                    throw AnonymousClass001.A0O();
                                }
                                C02M.A05("MagicWordsTrieTextWatcher.scanTextFrom", -425350931);
                                try {
                                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                                    for (Object obj2 : linkedHashSet) {
                                        C190868yj c190868yj2 = (C190868yj) obj2;
                                        int i11 = c190868yj2.A02;
                                        if (i4 <= c190868yj2.A00 && i11 <= i4) {
                                            linkedHashSet3.add(obj2);
                                        }
                                    }
                                    int length2 = editable.length();
                                    boolean z = false;
                                    int i12 = i4;
                                    while (i12 < length2) {
                                        boolean zA02 = (i12 == 0 || i12 == i4) ? C152367At.A00.A02(editable, linkedHashSet2, i12) : linkedHashSet2.contains(Integer.valueOf(i12));
                                        boolean zA022 = C152367At.A00.A02(editable, linkedHashSet2, i12 + 1);
                                        Boolean boolValueOf = Boolean.valueOf(zA02);
                                        Boolean boolValueOf2 = Boolean.valueOf(zA022);
                                        boolean zBooleanValue = boolValueOf.booleanValue();
                                        boolean zBooleanValue2 = boolValueOf2.booleanValue();
                                        if (zBooleanValue) {
                                            C190868yj c190868yj3 = new C190868yj(i12, i12);
                                            linkedHashSet.add(c190868yj3);
                                            linkedHashSet3.add(c190868yj3);
                                        }
                                        Iterator it2 = linkedHashSet3.iterator();
                                        while (it2.hasNext()) {
                                            C190868yj c190868yj4 = (C190868yj) it2.next();
                                            if (c190868yj4.A00 >= i12) {
                                                char lowerCase = Character.toLowerCase(editable.charAt(i12));
                                                C83R c83r3 = c190868yj4.A01;
                                                if (c83r3 == null) {
                                                    c83r3 = c82p.A01;
                                                }
                                                C83R c83r4 = (C83R) c83r3.A02.get(Character.valueOf(lowerCase));
                                                if (c83r4 != null) {
                                                    c190868yj4.A01 = c83r4;
                                                    int i13 = i12 + 1;
                                                    c190868yj4.A00 = i13;
                                                    if (c83r4.A03 && zBooleanValue2) {
                                                        int i14 = c190868yj4.A02;
                                                        C066307b c066307bA09 = A02() ? AbstractC066207a.A09(i14, i13) : new C066307b(i14, i13);
                                                        arrayList.add(c066307bA09);
                                                        int i15 = c066307bA09.A01;
                                                        if ((i4 <= i15 && i15 <= i8) || (c066307bA09.A00 <= i8 && i8 <= i15)) {
                                                            A00(editable, i14, i13 - i14);
                                                        }
                                                        z = true;
                                                    }
                                                }
                                            }
                                            it2.remove();
                                        }
                                        i12++;
                                    }
                                    C02M.A00(-1966304164);
                                    map4.put(threadKey, linkedHashSet);
                                    map5.put(threadKey, arrayList);
                                    map6.put(threadKey, linkedHashSet2);
                                    if (!zA08) {
                                        boolean z2 = z;
                                        Boolean boolValueOf3 = Boolean.valueOf(z2);
                                        C02M.A00(1305333324);
                                        if (boolValueOf3.booleanValue()) {
                                            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                            Iterator it3 = new C066307b(0, editable.length() - 1).iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    if (!C05B.A00(editable.charAt(AnonymousClass001.A01(next)))) {
                                                        break;
                                                    }
                                                } else {
                                                    next = null;
                                                    break;
                                                }
                                            }
                                            Integer num2 = (Integer) next;
                                            int iIntValue = num2 != null ? num2.intValue() : editable.length();
                                            for (C09710Mg c09710Mg : arrayList) {
                                                int i16 = c09710Mg.A00;
                                                boolean zA023 = A02();
                                                int i17 = c09710Mg.A01;
                                                if (zA023) {
                                                    i17++;
                                                }
                                                String strA04 = C24750yX.A04(editable.subSequence(i16, i17).toString());
                                                Map map7 = this.A03;
                                                if (map7 != null && (obj = map7.get(strA04)) != null) {
                                                    Object objAxg = this.A08.Axg(i17 - i16, Math.max(i16 - iIntValue, 0), obj);
                                                    linkedHashSet4.add(strA04);
                                                    builderA0x.add(objAxg);
                                                }
                                            }
                                            int size = linkedHashSet4.size();
                                            map3.put(threadKey, this.A08.Axh(C1C4.A01(builderA0x)));
                                            if (size > 0) {
                                                AnonymousClass001.A1E(threadKey, map2, size);
                                            }
                                        } else {
                                            if (num != null) {
                                                map2.put(threadKey, num);
                                            }
                                            if (objRemove != null) {
                                                map3.put(threadKey, objRemove);
                                            }
                                        }
                                        i = 436343295;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    i3 = -1264841243;
                                    C02M.A00(i3);
                                    throw th;
                                }
                            }
                            i4 = c066307b2.A00;
                            int i82 = c066307b2.A01;
                            int iMin2 = i82;
                            if (i4 != 0) {
                            }
                            C02M.A00(i5);
                            c82p = this.A02;
                            if (c82p != null) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i3 = 172000821;
                        }
                        HashMap map42 = c140356hT.A03;
                        linkedHashSet = (Set) map42.get(threadKey);
                        if (linkedHashSet == null) {
                        }
                        HashMap map52 = c140356hT.A00;
                        arrayList = (List) map52.get(threadKey);
                        if (arrayList == null) {
                        }
                        HashMap map62 = c140356hT.A05;
                        linkedHashSet2 = (Set) map62.get(threadKey);
                        if (linkedHashSet2 == null) {
                        }
                        C02M.A05("MagicWordsTrieTextWatcher.rewindSearchStateToIndex", 582264862);
                    } catch (Throwable th4) {
                        th = th4;
                        i2 = -1153843632;
                        C02M.A00(i2);
                        throw th;
                    }
                    length = editable.length() - 1;
                    C066307b c066307b22 = new C066307b(iMax, length);
                    C02M.A05("MagicWordsTrieTextWatcher.findMagicWordsInTrie", -47515647);
                }
            } else if (this.A05 == null) {
                i = -1050778953;
            } else if (this.A00 == -1 && editable2 == editable) {
                i = 635209502;
            }
            C02M.A00(i);
        } catch (Throwable th5) {
            C02M.A00(-1553695461);
            throw th5;
        }
    }

    public final void A04(FbUserSession fbUserSession, CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        String str;
        int i5;
        C24750yX.A0G(fbUserSession, 0);
        C02M.A05("MagicWordsTrieTextWatcher.onTextChanged", 1610666727);
        try {
            if (this.A05 == null || (str = this.A07) == null || charSequence.equals(str)) {
                i4 = 229596746;
            } else {
                String str2 = this.A07;
                if (str2 == null) {
                    C24750yX.A0O("beforeText");
                    throw C0RU.createAndThrow();
                }
                int i6 = i;
                C02M.A05("MagicWordsTrieTextWatcher.findStartIndexOfEditedRange", -561831516);
                try {
                    if (i3 + i >= charSequence.length() || A02()) {
                        int length = charSequence.length();
                        int length2 = str2.length();
                        int iMin = Math.min(length, length2);
                        while (i6 < iMin && C0R4.A01(charSequence.charAt(i6), str2.charAt(i6), true)) {
                            i6++;
                        }
                        int i7 = i6 - 1;
                        if (i7 >= 0 && (AbstractC18130li.A0R(charSequence, i7) || AbstractC18130li.A0R(str2, i7))) {
                            i6 = i7;
                        }
                        if (charSequence.length() == length2) {
                            if (i6 == charSequence.length()) {
                                C02M.A00(-967100087);
                                i6 = -1;
                                this.A00 = i6;
                                this.A04 = Math.min(Math.max(i + (i3 - i2), i6), charSequence.length() - 1);
                                i4 = -1288967072;
                            }
                        }
                        i5 = 1556870120;
                    } else {
                        i5 = 722667842;
                    }
                    C02M.A00(i5);
                    this.A00 = i6;
                    this.A04 = Math.min(Math.max(i + (i3 - i2), i6), charSequence.length() - 1);
                    i4 = -1288967072;
                } catch (Throwable th) {
                    C02M.A00(72378356);
                    throw th;
                }
            }
            C02M.A00(i4);
        } catch (Throwable th2) {
            C02M.A00(-681806017);
            throw th2;
        }
    }

    public final void A05(ThreadKey threadKey, C140356hT c140356hT, CharSequence charSequence, Map map) {
        int i;
        C24750yX.A0G(c140356hT, 2);
        C02M.A05("MagicWordsTrieTextWatcher.beforeTextChanged", -1923396292);
        try {
            A06(threadKey, c140356hT, map);
            if (this.A05 == null) {
                i = 610776491;
            } else {
                this.A07 = charSequence.toString();
                i = 78540051;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-175781780);
            throw th;
        }
    }

    public final void A06(ThreadKey threadKey, C140356hT c140356hT, Map map) {
        int i;
        C02M.A05("MagicWordsTrieTextWatcher.updateMagicWordsData", 753372607);
        try {
            this.A06 = this.A05;
            this.A03 = map;
            if (map == null || map.isEmpty()) {
                this.A05 = null;
                this.A02 = null;
                this.A03 = null;
                i = -253435081;
            } else {
                C03R c03rA00 = c140356hT.A00(threadKey, map);
                Integer num = (Integer) c03rA00.first;
                C82P c82p = (C82P) c03rA00.second;
                this.A05 = num;
                this.A02 = c82p;
                i = -1882211465;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1723657284);
            throw th;
        }
    }
}
