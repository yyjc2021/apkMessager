package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;

/* loaded from: classes10.dex */
public class PKJ extends PKP {
    public static final long serialVersionUID = 1;
    public final PeW _inclusion;
    public final String _msgForMissingId;
    public final boolean _strictTypeIdHandling;

    public PKJ(PeW peW, AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2, InterfaceC55923RsT interfaceC55923RsT, String str, boolean z, boolean z2) {
        Object[] objArr;
        String str2;
        super(abstractC38111ku, abstractC38111ku2, interfaceC55923RsT, str, z);
        InterfaceC56093Rvi interfaceC56093Rvi = this._property;
        if (interfaceC56093Rvi == null) {
            objArr = new Object[]{this._typePropertyName};
            str2 = "missing type id property '%s'";
        } else {
            objArr = new Object[]{this._typePropertyName, interfaceC56093Rvi.getName()};
            str2 = "missing type id property '%s' (for POJO property '%s')";
        }
        this._msgForMissingId = String.format(str2, objArr);
        this._inclusion = peW;
        this._strictTypeIdHandling = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0B(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C39121mv c39121mv, String str) throws PK8 {
        JsonDeserializer jsonDeserializerA0A = A0A(c4mv, str);
        if (!this._typeIdVisible) {
            if (c39121mv != null) {
            }
            if (abstractC78133k5.A2C() != EnumC39391nP.A02) {
                abstractC78133k5.A22();
            }
            return jsonDeserializerA0A.A0P(abstractC78133k5, c4mv);
        }
        if (c39121mv == null) {
            c39121mv = new C39121mv(abstractC78133k5);
        }
        c39121mv.A16(abstractC78133k5.A1p());
        c39121mv.A1A(str);
        abstractC78133k5.A1J();
        abstractC78133k5 = C4R1.A00(c39121mv.A1K(abstractC78133k5), abstractC78133k5);
        if (abstractC78133k5.A2C() != EnumC39391nP.A02) {
        }
        return jsonDeserializerA0A.A0P(abstractC78133k5, c4mv);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0C(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C39121mv c39121mv, String str) throws PK8 {
        if (AnonymousClass001.A1S(this._defaultImpl)) {
            JsonDeserializer jsonDeserializerA09 = A09(c4mv);
            if (jsonDeserializerA09 == null) {
                if (this._strictTypeIdHandling) {
                    AbstractC38111ku abstractC38111ku = this._baseType;
                    if (c4mv._config._problemHandlers != null) {
                        throw AnonymousClass001.A0R("handleMissingTypeId");
                    }
                    String strA0k = String.format("Could not resolve subtype of %s", abstractC38111ku);
                    AbstractC78133k5 abstractC78133k52 = c4mv.A00;
                    if (str != null) {
                        strA0k = AbstractC10760Rg.A0k(strA0k, ": ", str);
                    }
                    throw new PK8(abstractC78133k52, abstractC38111ku, strA0k, null);
                }
                AbstractC38111ku abstractC38111ku2 = this._baseType;
                if (abstractC38111ku2 != null) {
                    jsonDeserializerA09 = c4mv.A0F(this._property, abstractC38111ku2);
                }
            }
            if (c39121mv != null) {
                c39121mv.A0j();
                abstractC78133k5 = c39121mv.A1K(abstractC78133k5);
                abstractC78133k5.A22();
            }
            return jsonDeserializerA09.A0P(abstractC78133k5, c4mv);
        }
        Object objA00 = AbstractC83623uT.A00(abstractC78133k5, this._baseType);
        if (objA00 != null) {
            return objA00;
        }
        if (abstractC78133k5.A1W()) {
            return PKP.A02(abstractC78133k5, c4mv, this);
        }
        if (!abstractC78133k5.A1b(EnumC39391nP.A0C) || !c4mv.A0r(EnumC38931mE.A02) || !abstractC78133k5.A24().trim().isEmpty()) {
        }
        return null;
    }

    public PKJ(InterfaceC56093Rvi interfaceC56093Rvi, PKJ pkj) {
        Object[] objArr;
        String str;
        super(interfaceC56093Rvi, pkj);
        InterfaceC56093Rvi interfaceC56093Rvi2 = this._property;
        if (interfaceC56093Rvi2 == null) {
            objArr = new Object[]{this._typePropertyName};
            str = "missing type id property '%s'";
        } else {
            objArr = new Object[]{this._typePropertyName, interfaceC56093Rvi2.getName()};
            str = "missing type id property '%s' (for POJO property '%s')";
        }
        this._msgForMissingId = String.format(str, objArr);
        this._inclusion = pkj._inclusion;
        this._strictTypeIdHandling = pkj._strictTypeIdHandling;
    }
}
