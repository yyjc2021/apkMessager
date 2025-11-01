package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Qiw */
/* loaded from: classes10.dex */
public final class C53921Qiw {
    public final AbstractC38111ku A00;
    public final C53484QJn[] A01;
    public final C39121mv[] A02;
    public final String[] A03;
    public final Map A04;

    public C53921Qiw(C53921Qiw c53921Qiw) {
        this.A00 = c53921Qiw.A00;
        C53484QJn[] c53484QJnArr = c53921Qiw.A01;
        this.A01 = c53484QJnArr;
        this.A04 = c53921Qiw.A04;
        int length = c53484QJnArr.length;
        this.A03 = new String[length];
        this.A02 = new C39121mv[length];
    }

    private final void A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj, String str, int i) throws Exception {
        if (str == null) {
            throw C4R4.A00(c4mv.A00, this.A00, "Internal error in external Type Id handling: `null` type id passed");
        }
        C105484xK c105484xKA1K = this.A02[i].A1K(abstractC78133k5);
        if (c105484xKA1K.A22() == EnumC39391nP.A09) {
            this.A01[i].A01.A0P(obj, null);
            return;
        }
        C39121mv c39121mv = new C39121mv(abstractC78133k5);
        c39121mv.A0l();
        c39121mv.A1A(str);
        c39121mv.A1N(c105484xKA1K);
        c39121mv.A0i();
        C105484xK c105484xKA1K2 = c39121mv.A1K(abstractC78133k5);
        c105484xKA1K2.A22();
        this.A01[i].A01.A0O(obj, c105484xKA1K2, c4mv);
    }

    public void A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj, String str) throws Exception {
        Object obj2 = this.A04.get(str);
        if (obj2 != null) {
            String strA24 = abstractC78133k5.A24();
            if (obj2 instanceof List) {
                Iterator itA10 = AbstractC22353AkE.A10(obj2);
                while (itA10.hasNext()) {
                    int iA08 = C18P.A08(itA10);
                    if (str.equals(this.A01[iA08].A03)) {
                        if (obj != null) {
                            C39121mv[] c39121mvArr = this.A02;
                            if (c39121mvArr[iA08] != null) {
                                A00(abstractC78133k5, c4mv, obj, strA24, iA08);
                                c39121mvArr[iA08] = null;
                            }
                        }
                        this.A03[iA08] = strA24;
                    }
                }
                return;
            }
            int iA01 = AnonymousClass001.A01(obj2);
            if (str.equals(this.A01[iA01].A03)) {
                if (obj != null) {
                    C39121mv[] c39121mvArr2 = this.A02;
                    if (c39121mvArr2[iA01] != null) {
                        A00(abstractC78133k5, c4mv, obj, strA24, iA01);
                        c39121mvArr2[iA01] = null;
                        return;
                    }
                }
                this.A03[iA01] = strA24;
            }
        }
    }

    public void A02(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        AbstractC38111ku abstractC38111ku;
        String str;
        Object[] objArr;
        String str2;
        C53484QJn[] c53484QJnArr = this.A01;
        int length = c53484QJnArr.length;
        for (int i = 0; i < length; i++) {
            String strBSs = this.A03[i];
            C53484QJn c53484QJn = c53484QJnArr[i];
            C39121mv c39121mv = this.A02[i];
            if (strBSs == null) {
                if (c39121mv != null) {
                    if (C105464xI.A04[((int) c39121mv.A05.A00) & 15]._isScalar) {
                        C105484xK c105484xKA1K = c39121mv.A1K(abstractC78133k5);
                        c105484xKA1K.A22();
                        AnonymousClass581 anonymousClass581 = c53484QJn.A01;
                        Object objA00 = AbstractC83623uT.A00(c105484xKA1K, anonymousClass581._type);
                        if (objA00 != null) {
                            anonymousClass581.A0P(obj, objA00);
                        }
                    }
                    PKK pkk = (PKK) c53484QJn.A02;
                    AbstractC38111ku abstractC38111ku2 = pkk._defaultImpl;
                    if (abstractC38111ku2 != null) {
                        C39001mO[] c39001mOArr = C38991mN.A01;
                        Class cls = abstractC38111ku2._class;
                        if (cls == null || (strBSs = pkk._idResolver.BSs(cls, null)) == null) {
                            abstractC38111ku = this.A00;
                            str = c53484QJn.A01._propName._simpleName;
                            objArr = new Object[]{c53484QJn.A03};
                            str2 = "Invalid default type id for property '%s': `null` returned by TypeIdResolver";
                        }
                    } else {
                        abstractC38111ku = this.A00;
                        str = c53484QJn.A01._propName._simpleName;
                        objArr = new Object[]{c53484QJn.A03};
                        str2 = "Missing external type id property '%s' (and no 'defaultImpl' specified)";
                    }
                    c4mv.A0c(abstractC38111ku, str, str2, objArr);
                    throw C0RU.createAndThrow();
                }
                continue;
            } else if (c39121mv == null) {
                AnonymousClass581 anonymousClass5812 = c53484QJn.A01;
                Boolean bool = anonymousClass5812._metadata._required;
                if ((bool == null || !bool.booleanValue()) && !c4mv.A0r(EnumC38931mE.A09)) {
                    return;
                }
                Class<?> cls2 = obj.getClass();
                String str3 = anonymousClass5812._propName._simpleName;
                C4R4 c4r4 = new C4R4(c4mv.A00, String.format(AbstractC93724aA.A00(795), str3, c53484QJn.A03));
                c4r4._targetType = cls2;
                if (str3 == null) {
                    throw c4r4;
                }
                c4r4.A08(cls2, str3);
                throw c4r4;
            }
            A00(abstractC78133k5, c4mv, obj, strBSs, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.1mv[]] */
    public boolean A03(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj, String str) throws Exception {
        String[] strArr;
        C39121mv[] c39121mvArr;
        String str2;
        Object obj2 = this.A04.get(str);
        if (obj2 == null) {
            return false;
        }
        if (obj2 instanceof List) {
            Iterator itA10 = AbstractC22353AkE.A10(obj2);
            Number number = (Number) itA10.next();
            C53484QJn[] c53484QJnArr = this.A01;
            int iIntValue = number.intValue();
            if (str.equals(c53484QJnArr[iIntValue].A03)) {
                String strA24 = abstractC78133k5.A24();
                abstractC78133k5.A2B();
                String[] strArr2 = this.A03;
                strArr2[iIntValue] = strA24;
                while (itA10.hasNext()) {
                    strArr2[C18P.A08(itA10)] = strA24;
                }
                return true;
            }
            C39121mv c39121mv = new C39121mv(abstractC78133k5);
            c39121mv.A1N(abstractC78133k5);
            C39121mv[] c39121mvArr2 = this.A02;
            c39121mvArr2[iIntValue] = c39121mv;
            while (itA10.hasNext()) {
                c39121mvArr2[C18P.A08(itA10)] = c39121mv;
            }
            return true;
        }
        int iA01 = AnonymousClass001.A01(obj2);
        if (str.equals(this.A01[iA01].A03)) {
            String[] strArr3 = this.A03;
            strArr3[iA01] = abstractC78133k5.A25();
            abstractC78133k5.A2B();
            if (obj == null) {
                return true;
            }
            ?? r1 = this.A02;
            str2 = r1[iA01];
            c39121mvArr = r1;
            strArr = strArr3;
        } else {
            C39121mv c39121mv2 = new C39121mv(abstractC78133k5);
            c39121mv2.A1N(abstractC78133k5);
            C39121mv[] c39121mvArr3 = this.A02;
            c39121mvArr3[iA01] = c39121mv2;
            if (obj == null) {
                return true;
            }
            String[] strArr4 = this.A03;
            str2 = strArr4[iA01];
            c39121mvArr = c39121mvArr3;
            strArr = strArr4;
        }
        if (str2 == null) {
            return true;
        }
        String str3 = strArr[iA01];
        strArr[iA01] = null;
        A00(abstractC78133k5, c4mv, obj, str3, iA01);
        c39121mvArr[iA01] = null;
        return true;
    }

    public C53921Qiw(AbstractC38111ku abstractC38111ku, Map map, C53484QJn[] c53484QJnArr) {
        this.A00 = abstractC38111ku;
        this.A01 = c53484QJnArr;
        this.A04 = map;
        this.A03 = null;
        this.A02 = null;
    }
}
