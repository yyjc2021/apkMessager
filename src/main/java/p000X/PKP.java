package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.IOException;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class PKP extends PKK implements Serializable {
    public static final long serialVersionUID = 1;

    /* JADX WARN: Removed duplicated region for block: B:86:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv, PKP pkp) throws C4R4 {
        String strA24;
        JsonDeserializer jsonDeserializerA0A;
        Object objA1E;
        if (abstractC78133k5.A1Q() && (objA1E = abstractC78133k5.A1E()) != null) {
            return pkp.A0A(c4mv, objA1E instanceof String ? (String) objA1E : String.valueOf(objA1E)).A0P(abstractC78133k5, c4mv);
        }
        boolean zA1W = abstractC78133k5.A1W();
        if (zA1W) {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            EnumC39391nP enumC39391nP = EnumC39391nP.A0C;
            if (enumC39391nPA22 == enumC39391nP || (enumC39391nPA22 != null && enumC39391nPA22._isScalar)) {
                strA24 = abstractC78133k5.A24();
                abstractC78133k5.A22();
                jsonDeserializerA0A = pkp.A0A(c4mv, strA24);
                if (pkp._typeIdVisible) {
                    abstractC78133k5 = PKK.A01(abstractC78133k5, EnumC39391nP.A06, pkp, strA24);
                }
                if (!zA1W) {
                }
                Object objA0P = jsonDeserializerA0A.A0P(abstractC78133k5, c4mv);
                if (zA1W) {
                }
            } else {
                AbstractC38111ku abstractC38111ku = pkp._baseType;
                c4mv.A0Z(enumC39391nP, abstractC38111ku, "need String, Number of Boolean value that contains type id (for subtype of %s)", abstractC38111ku._class.getName());
            }
        } else if (pkp._defaultImpl != null) {
            RDG rdg = (RDG) pkp._idResolver;
            strA24 = rdg.BSs(rdg._baseType._class, null);
            if (strA24 == null) {
                InterfaceC55923RsT interfaceC55923RsT = pkp._idResolver;
                c4mv.A0D(AbstractC10760Rg.A0k("`idFromBaseType()` (of ", C38991mN.A07(interfaceC55923RsT), ") returned `null`"), interfaceC55923RsT.getClass());
            } else {
                jsonDeserializerA0A = pkp.A0A(c4mv, strA24);
                if (pkp._typeIdVisible && !(pkp instanceof PKH)) {
                    abstractC78133k5 = PKK.A01(abstractC78133k5, EnumC39391nP.A06, pkp, strA24);
                }
                if (!zA1W && abstractC78133k5.A2C() == EnumC39391nP.A01) {
                    return jsonDeserializerA0A.B2d(c4mv);
                }
                Object objA0P2 = jsonDeserializerA0A.A0P(abstractC78133k5, c4mv);
                if (zA1W) {
                    return objA0P2;
                }
                EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                EnumC39391nP enumC39391nP2 = EnumC39391nP.A01;
                if (enumC39391nPA222 == enumC39391nP2) {
                    return objA0P2;
                }
                c4mv.A0Z(enumC39391nP2, pkp._baseType, "expected closing `JsonToken.END_ARRAY` after type information and deserialized value", new Object[0]);
            }
        } else {
            AbstractC38111ku abstractC38111ku2 = pkp._baseType;
            c4mv.A0Z(EnumC39391nP.A05, abstractC38111ku2, AbstractC50864Ofz.A14(abstractC38111ku2._class, "need Array value to contain `As.WRAPPER_ARRAY` type information for class "), new Object[0]);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC83623uT
    public PeW A03() {
        return this instanceof PKJ ? ((PKJ) this)._inclusion : this instanceof PKH ? PeW.EXTERNAL_PROPERTY : PeW.WRAPPER_ARRAY;
    }

    @Override // p000X.AbstractC83623uT
    public AbstractC83623uT A04(InterfaceC56093Rvi interfaceC56093Rvi) {
        if (this instanceof PKH) {
            if (interfaceC56093Rvi != this._property) {
                return new PKH(interfaceC56093Rvi, this);
            }
        } else {
            if (this instanceof PKJ) {
                PKJ pkj = (PKJ) this;
                if (!(pkj instanceof PKI)) {
                    return interfaceC56093Rvi == pkj._property ? pkj : new PKJ(interfaceC56093Rvi, pkj);
                }
                PKI pki = (PKI) pkj;
                if (interfaceC56093Rvi == pki._property) {
                    return pki;
                }
                PKI pki2 = new PKI(interfaceC56093Rvi, pki);
                pki2.fieldBitIndex = pki.fieldBitIndex;
                pki2.subtypeFingerprints = pki.subtypeFingerprints;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return pki2;
            }
            if (interfaceC56093Rvi != this._property) {
                return new PKP(interfaceC56093Rvi, this);
            }
        }
        return this;
    }

    @Override // p000X.AbstractC83623uT
    public Object A05(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (!(this instanceof PKJ) || abstractC78133k5.A1b(EnumC39391nP.A05)) ? A02(abstractC78133k5, c4mv, this) : A07(abstractC78133k5, c4mv);
    }

    @Override // p000X.AbstractC83623uT
    public Object A06(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return A02(abstractC78133k5, c4mv, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0026, code lost:
    
        if (r0 != null) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.PKJ, X.PKK] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.PKJ] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.PKI, X.PKJ, X.PKK] */
    @Override // p000X.AbstractC83623uT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A07(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IOException {
        C39121mv c39121mv;
        String strA25;
        Object objA1E;
        if (!(this instanceof PKJ)) {
            return A02(abstractC78133k5, c4mv, this);
        }
        ?? r5 = (PKJ) this;
        if (!(r5 instanceof PKI)) {
            if (abstractC78133k5.A1Q() && (objA1E = abstractC78133k5.A1E()) != null) {
                return r5.A0A(c4mv, objA1E instanceof String ? (String) objA1E : String.valueOf(objA1E)).A0P(abstractC78133k5, c4mv);
            }
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            c39121mv = null;
            if (enumC39391nPA2C != EnumC39391nP.A06) {
                if (enumC39391nPA2C == EnumC39391nP.A03) {
                }
                return r5.A0C(abstractC78133k5, c4mv, c39121mv, r5._msgForMissingId);
            }
            enumC39391nPA2C = abstractC78133k5.A22();
            boolean zA09 = c4mv._config.A09(EnumC38841m5.A02);
            while (enumC39391nPA2C == EnumC39391nP.A03) {
                String strA1p = abstractC78133k5.A1p();
                abstractC78133k5.A22();
                String str = r5._typePropertyName;
                if ((!strA1p.equals(str) && (!zA09 || !strA1p.equalsIgnoreCase(str))) || (strA25 = abstractC78133k5.A25()) == null) {
                    if (c39121mv == null) {
                        c39121mv = new C39121mv(abstractC78133k5);
                    }
                    c39121mv.A16(strA1p);
                    c39121mv.A1N(abstractC78133k5);
                    enumC39391nPA2C = abstractC78133k5.A22();
                }
            }
            return r5.A0C(abstractC78133k5, c4mv, c39121mv, r5._msgForMissingId);
        }
        r5 = (PKI) r5;
        EnumC39391nP enumC39391nPA2C2 = abstractC78133k5.A2C();
        c39121mv = null;
        if (enumC39391nPA2C2 == EnumC39391nP.A06) {
            enumC39391nPA2C2 = abstractC78133k5.A22();
        } else if (enumC39391nPA2C2 != EnumC39391nP.A03) {
            return r5.A0C(abstractC78133k5, c4mv, null, "Unexpected input");
        }
        if (enumC39391nPA2C2 == EnumC39391nP.A02) {
            strA25 = AnonymousClass001.A0c(PKI.A00, r5.subtypeFingerprints);
        }
        LinkedList linkedList = new LinkedList(r5.subtypeFingerprints.keySet());
        C39121mv c39121mv2 = new C39121mv(abstractC78133k5);
        boolean zA092 = c4mv._config.A09(EnumC38841m5.A02);
        while (enumC39391nPA2C2 == EnumC39391nP.A03) {
            String strA1p2 = abstractC78133k5.A1p();
            if (zA092) {
                strA1p2 = strA1p2.toLowerCase();
            }
            c39121mv2.A1N(abstractC78133k5);
            Number numberA0m = C18N.A0m(strA1p2, r5.fieldBitIndex);
            if (numberA0m != null) {
                int iIntValue = numberA0m.intValue();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    if (!((BitSet) it.next()).get(iIntValue)) {
                        it.remove();
                    }
                }
                if (linkedList.size() == 1) {
                    return r5.A0B(abstractC78133k5, c4mv, c39121mv2, AnonymousClass001.A0c(linkedList.get(0), r5.subtypeFingerprints));
                }
            }
            enumC39391nPA2C2 = abstractC78133k5.A22();
        }
        return r5.A0C(abstractC78133k5, c4mv, c39121mv2, String.format("Cannot deduce unique subtype of %s (%d candidates match)", AnonymousClass001.A1a(C38991mN.A04(r5._baseType), linkedList.size())));
        return r5.A0B(abstractC78133k5, c4mv, c39121mv, strA25);
    }

    @Override // p000X.AbstractC83623uT
    public Object A08(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return A02(abstractC78133k5, c4mv, this);
    }
}
