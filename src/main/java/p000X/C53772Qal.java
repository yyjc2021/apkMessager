package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qal, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53772Qal {
    public int A00;
    public int A01;
    public QNQ A02;
    public QNQ A03;
    public Object A04;
    public final C4MV A05;
    public final AbstractC54710RJq A06;
    public final C54706RJl A07;
    public final BitSet A08;
    public final Object[] A09;
    public final AbstractC78133k5 A0A;

    public C53772Qal(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC54710RJq abstractC54710RJq, C54706RJl c54706RJl, int i) {
        this.A0A = abstractC78133k5;
        this.A05 = c4mv;
        this.A00 = i;
        this.A07 = c54706RJl;
        this.A09 = new Object[i];
        if (i >= 32) {
            this.A08 = new BitSet();
        }
        if (abstractC54710RJq == null || abstractC54710RJq.A01() < 0) {
            return;
        }
        this.A06 = abstractC54710RJq;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(AnonymousClass581 anonymousClass581, C53772Qal c53772Qal) throws AbstractC51869P7k {
        boolean z;
        Object[] objArrA1a;
        String str;
        AbstractC54710RJq abstractC54710RJq = c53772Qal.A06;
        Object objAWl = null;
        if (abstractC54710RJq == null || anonymousClass581.A05() != abstractC54710RJq.A01() || c53772Qal.A02 == null) {
            Object objA0E = anonymousClass581.A0E();
            if (objA0E != null) {
                c53772Qal.A05.A0p(objA0E);
            } else {
                Boolean bool = anonymousClass581._metadata._required;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    z = true;
                    if (!zBooleanValue) {
                    }
                    C4MV c4mv = c53772Qal.A05;
                    if (!z) {
                        objArrA1a = AnonymousClass001.A1a(anonymousClass581._propName._simpleName, anonymousClass581.A05());
                        str = "Missing required creator property '%s' (index %d)";
                    } else if (c4mv.A0r(EnumC38931mE.A08)) {
                        objArrA1a = AnonymousClass001.A1a(anonymousClass581._propName._simpleName, anonymousClass581.A05());
                        str = "Missing creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES` enabled";
                    } else {
                        try {
                            objAWl = anonymousClass581._nullProvider.AWl(c4mv);
                            if (objAWl == null) {
                                return anonymousClass581.A06().AWl(c4mv);
                            }
                        } catch (AbstractC51869P7k e) {
                            AbstractC65042x3 abstractC65042x3Ayn = anonymousClass581.Ayn();
                            if (abstractC65042x3Ayn == null) {
                                throw e;
                            }
                            e.A08(abstractC65042x3Ayn.A0A(), anonymousClass581._propName._simpleName);
                            throw e;
                        }
                    }
                    c4mv.A0b(anonymousClass581, str, objArrA1a);
                }
                z = false;
                C4MV c4mv2 = c53772Qal.A05;
                if (!z) {
                }
                c4mv2.A0b(anonymousClass581, str, objArrA1a);
            }
            throw C0RU.createAndThrow();
        }
        return objAWl;
    }

    public void A01(AbstractC54710RJq abstractC54710RJq, Object obj, String str) {
        PJc pJc = new PJc(this.A03, obj);
        pJc.A00 = abstractC54710RJq;
        pJc.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = pJc;
    }

    public void A02(AnonymousClass581 anonymousClass581, Object obj) {
        PJb pJb = new PJb(this.A03, obj);
        pJb.A00 = anonymousClass581;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = pJb;
    }

    public boolean A03(AnonymousClass581 anonymousClass581, Object obj) {
        int iA05 = anonymousClass581.A05();
        this.A09[iA05] = obj;
        BitSet bitSet = this.A08;
        if (bitSet == null) {
            int i = this.A01;
            int i2 = (1 << iA05) | i;
            if (i != i2) {
                this.A01 = i2;
                int i3 = this.A00 - 1;
                this.A00 = i3;
                if (i3 <= 0 && (this.A07 == null || this.A04 != null)) {
                    return true;
                }
            }
        } else if (!bitSet.get(iA05)) {
            bitSet.set(iA05);
            this.A00--;
        }
        return false;
    }

    public boolean A04(String str) {
        C54706RJl c54706RJl = this.A07;
        if (c54706RJl == null || !str.equals(c54706RJl.propertyName._simpleName)) {
            return false;
        }
        this.A04 = c54706RJl._deserializer.A0P(this.A0A, this.A05);
        return true;
    }
}
