package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;

/* loaded from: classes10.dex */
public final class PKQ extends PKK implements Serializable {
    public static final long serialVersionUID = 1;

    private Object A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        EnumC39391nP enumC39391nP;
        AbstractC38111ku abstractC38111ku;
        String strA0k;
        Object objA1E;
        if (abstractC78133k5.A1Q() && (objA1E = abstractC78133k5.A1E()) != null) {
            return A0A(c4mv, objA1E instanceof String ? (String) objA1E : String.valueOf(objA1E)).A0P(abstractC78133k5, c4mv);
        }
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        EnumC39391nP enumC39391nP2 = EnumC39391nP.A06;
        if (enumC39391nPA2C == enumC39391nP2) {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            enumC39391nP = EnumC39391nP.A03;
            if (enumC39391nPA22 != enumC39391nP) {
                abstractC38111ku = this._baseType;
                strA0k = AbstractC10760Rg.A0k("need JSON String that contains type id (for subtype of ", abstractC38111ku._class.getName(), ")");
            }
            c4mv.A0Z(enumC39391nP, abstractC38111ku, strA0k, new Object[0]);
            throw C0RU.createAndThrow();
        }
        if (enumC39391nPA2C != EnumC39391nP.A03) {
            AbstractC38111ku abstractC38111ku2 = this._baseType;
            c4mv.A0Z(enumC39391nP2, abstractC38111ku2, AbstractC50864Ofz.A14(abstractC38111ku2._class, "need JSON Object to contain As.WRAPPER_OBJECT type information for class "), new Object[0]);
            throw C0RU.createAndThrow();
        }
        String strA24 = abstractC78133k5.A24();
        JsonDeserializer jsonDeserializerA0A = A0A(c4mv, strA24);
        abstractC78133k5.A22();
        if (this._typeIdVisible) {
            abstractC78133k5 = PKK.A01(abstractC78133k5, enumC39391nP2, this, strA24);
        }
        Object objA0P = jsonDeserializerA0A.A0P(abstractC78133k5, c4mv);
        EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
        enumC39391nP = EnumC39391nP.A02;
        if (enumC39391nPA222 == enumC39391nP) {
            return objA0P;
        }
        abstractC38111ku = this._baseType;
        strA0k = "expected closing END_OBJECT after type information and deserialized value";
        c4mv.A0Z(enumC39391nP, abstractC38111ku, strA0k, new Object[0]);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC83623uT
    public PeW A03() {
        return PeW.WRAPPER_OBJECT;
    }

    @Override // p000X.AbstractC83623uT
    public AbstractC83623uT A04(InterfaceC56093Rvi interfaceC56093Rvi) {
        return interfaceC56093Rvi == this._property ? this : new PKQ(interfaceC56093Rvi, this);
    }

    @Override // p000X.AbstractC83623uT
    public Object A05(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return A02(abstractC78133k5, c4mv);
    }

    @Override // p000X.AbstractC83623uT
    public Object A06(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return A02(abstractC78133k5, c4mv);
    }

    @Override // p000X.AbstractC83623uT
    public Object A07(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return A02(abstractC78133k5, c4mv);
    }

    @Override // p000X.AbstractC83623uT
    public Object A08(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return A02(abstractC78133k5, c4mv);
    }
}
