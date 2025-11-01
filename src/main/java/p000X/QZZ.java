package p000X;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QZZ {
    public final int A00;
    public final HashMap A01;
    public final AbstractC50874OgB A02;
    public final AnonymousClass581[] A03;

    public QZZ(C4MV c4mv, AbstractC50874OgB abstractC50874OgB, AnonymousClass581[] anonymousClass581Arr, boolean z, boolean z2) {
        HashMap mapA0w;
        this.A02 = abstractC50874OgB;
        if (z) {
            Locale locale = c4mv._config._base._locale;
            C50303OKy c50303OKy = new C50303OKy();
            c50303OKy._locale = locale;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mapA0w = c50303OKy;
        } else {
            mapA0w = AnonymousClass001.A0w();
        }
        this.A01 = mapA0w;
        int length = anonymousClass581Arr.length;
        this.A00 = length;
        this.A03 = new AnonymousClass581[length];
        if (z2) {
            C38921mD c38921mD = c4mv._config;
            for (AnonymousClass581 anonymousClass581 : anonymousClass581Arr) {
                if (!anonymousClass581.A0T()) {
                    List listA04 = anonymousClass581.A04(c38921mD);
                    if (!listA04.isEmpty()) {
                        Iterator it = listA04.iterator();
                        while (it.hasNext()) {
                            this.A01.put(((C38981mM) it.next())._simpleName, anonymousClass581);
                        }
                    }
                }
            }
        }
        for (int i = 0; i < length; i++) {
            AnonymousClass581 anonymousClass5812 = anonymousClass581Arr[i];
            this.A03[i] = anonymousClass5812;
            if (!anonymousClass5812.A0T()) {
                this.A01.put(anonymousClass5812._propName._simpleName, anonymousClass5812);
            }
        }
    }

    public static QZZ A00(C4MV c4mv, AbstractC50874OgB abstractC50874OgB, AnonymousClass581[] anonymousClass581Arr, boolean z) {
        int length = anonymousClass581Arr.length;
        AnonymousClass581[] anonymousClass581Arr2 = new AnonymousClass581[length];
        for (int i = 0; i < length; i++) {
            AnonymousClass581 anonymousClass581A07 = anonymousClass581Arr[i];
            if (!anonymousClass581A07.A0Q()) {
                anonymousClass581A07 = anonymousClass581A07.A07(c4mv.A0F(anonymousClass581A07, anonymousClass581A07._type));
            }
            anonymousClass581Arr2[i] = anonymousClass581A07;
        }
        return new QZZ(c4mv, abstractC50874OgB, anonymousClass581Arr2, z, false);
    }

    public C53772Qal A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C54706RJl c54706RJl) {
        return new C53772Qal(abstractC78133k5, c4mv, null, c54706RJl, this.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(C4MV c4mv, C53772Qal c53772Qal) throws Exception {
        Object objA0L;
        AbstractC50874OgB abstractC50874OgB = this.A02;
        AnonymousClass581[] anonymousClass581Arr = this.A03;
        if (c53772Qal.A00 > 0) {
            BitSet bitSet = c53772Qal.A08;
            if (bitSet != null) {
                Object[] objArr = c53772Qal.A09;
                int length = objArr.length;
                int i = 0;
                while (true) {
                    int iNextClearBit = bitSet.nextClearBit(i);
                    if (iNextClearBit >= length) {
                        break;
                    }
                    objArr[iNextClearBit] = C53772Qal.A00(anonymousClass581Arr[iNextClearBit], c53772Qal);
                    i = iNextClearBit + 1;
                }
            } else {
                int i2 = c53772Qal.A01;
                Object[] objArr2 = c53772Qal.A09;
                int length2 = objArr2.length;
                int i3 = 0;
                while (i3 < length2) {
                    if ((i2 & 1) == 0) {
                        objArr2[i3] = C53772Qal.A00(anonymousClass581Arr[i3], c53772Qal);
                    }
                    i3++;
                    i2 >>= 1;
                }
            }
        }
        AbstractC54710RJq abstractC54710RJq = c53772Qal.A06;
        if (abstractC54710RJq != null) {
            Object objA02 = abstractC54710RJq.A02();
            for (QNQ qnq = c53772Qal.A02; qnq != null; qnq = qnq.A00) {
                if (!(qnq instanceof PJd)) {
                    throw AbstractC44814L6t.A0s("Should not be called by this type ", AnonymousClass001.A0Y(qnq));
                }
                PJd pJd = (PJd) qnq;
                pJd.A00.A03(objA02, pJd.A01, ((QNQ) pJd).A01);
            }
            c53772Qal.A09[abstractC54710RJq.A01()] = objA02;
        }
        C4MV c4mv2 = c53772Qal.A05;
        if (!c4mv2.A0r(EnumC38931mE.A0A)) {
            objA0L = abstractC50874OgB.A0L(c4mv, c53772Qal.A09);
            if (objA0L != null) {
            }
            return objA0L;
        }
        for (int i4 = 0; i4 < anonymousClass581Arr.length; i4++) {
            if (c53772Qal.A09[i4] == null) {
                AnonymousClass581 anonymousClass581 = anonymousClass581Arr[i4];
                c4mv2.A0b(anonymousClass581, "Null value for creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES` enabled", AnonymousClass001.A1a(anonymousClass581._propName._simpleName, anonymousClass581.A05()));
                break;
            }
        }
        objA0L = abstractC50874OgB.A0L(c4mv, c53772Qal.A09);
        if (objA0L != null) {
            C54706RJl c54706RJl = c53772Qal.A07;
            if (c54706RJl != null) {
                Object obj = c53772Qal.A04;
                if (obj != null) {
                    c4mv.A0P(c54706RJl.generator, c54706RJl.resolver, obj).A01(objA0L);
                    AnonymousClass581 anonymousClass5812 = c54706RJl.idProperty;
                    if (anonymousClass5812 != null) {
                        objA0L = anonymousClass5812.A0I(objA0L, c53772Qal.A04);
                    }
                } else {
                    c4mv.A0g(c54706RJl, objA0L);
                }
            }
            for (QNQ qnq2 = c53772Qal.A03; qnq2 != null; qnq2 = qnq2.A00) {
                qnq2.A00(objA0L);
            }
        }
        return objA0L;
        throw C0RU.createAndThrow();
    }
}
