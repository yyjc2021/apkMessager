package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;
import java.util.Map;
import p000X.AbstractC38111ku;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC51866P7h;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC76793hO;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass581;
import p000X.C0RU;
import p000X.C38101kt;
import p000X.C38421lP;
import p000X.C38981mM;
import p000X.C38991mN;
import p000X.C3LL;
import p000X.C4MV;
import p000X.C4XP;
import p000X.C4XQ;
import p000X.C51865P7g;
import p000X.C52866Pum;
import p000X.C54706RJl;
import p000X.C83703uc;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC55557RkQ;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.PDZ;
import p000X.RDD;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class AbstractDeserializer extends JsonDeserializer implements InterfaceC882849j, Serializable {
    public static final long serialVersionUID = 1;
    public transient Map A00;
    public boolean _acceptBoolean;
    public boolean _acceptDouble;
    public boolean _acceptInt;
    public boolean _acceptString;
    public Map _backRefProperties;
    public AbstractC38111ku _baseType;
    public C54706RJl _objectIdReader;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractDeserializer(C38421lP c38421lP) {
        boolean z;
        boolean z2;
        AbstractC38111ku abstractC38111ku = c38421lP.A05;
        this._baseType = abstractC38111ku;
        this._objectIdReader = null;
        this._backRefProperties = null;
        Class cls = abstractC38111ku._class;
        this._acceptString = cls.isAssignableFrom(String.class);
        if (cls != Boolean.TYPE) {
            z = cls.isAssignableFrom(Boolean.class);
        }
        this._acceptBoolean = z;
        if (cls != Integer.TYPE) {
            z2 = cls.isAssignableFrom(Integer.class);
        }
        this._acceptInt = z2;
        this._acceptDouble = cls == Double.TYPE || cls.isAssignableFrom(Double.class);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public C54706RJl A0O() {
        return this._objectIdReader;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        Class cls = this._baseType._class;
        if (c4mv._config._problemHandlers != null) {
            throw AnonymousClass001.A0R(AbstractC76793hO.A00(508));
        }
        c4mv.A0D(String.format(AbstractC76793hO.A00(272), C38991mN.A06(cls), "abstract types either need to be mapped to concrete types, have custom deserializer, or contain additional type information"), cls);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008d A[RETURN] */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) throws PDZ {
        Object objValueOf;
        EnumC39391nP enumC39391nPA2C;
        C54706RJl c54706RJl = this._objectIdReader;
        if (c54706RJl != null && (enumC39391nPA2C = abstractC78133k5.A2C()) != null) {
            if (enumC39391nPA2C._isScalar) {
                Object objA0P = c54706RJl._deserializer.A0P(abstractC78133k5, c4mv);
                C54706RJl c54706RJl2 = this._objectIdReader;
                C52866Pum c52866PumA0P = c4mv.A0P(c54706RJl2.generator, c54706RJl2.resolver, objA0P);
                InterfaceC55557RkQ interfaceC55557RkQ = c52866PumA0P.A01;
                C4XQ c4xq = c52866PumA0P.A00;
                Map map = ((RDD) interfaceC55557RkQ).A00;
                Object obj = map == null ? null : map.get(c4xq);
                c52866PumA0P.A02 = obj;
                if (obj != null) {
                    return obj;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Could not resolve Object Id [");
                sbA0k.append(objA0P);
                String strA0e = AnonymousClass001.A0e("] -- unresolved forward-reference?", sbA0k);
                C83703uc c83703ucA20 = abstractC78133k5.A20();
                PDZ pdz = new PDZ(strA0e, null);
                pdz._location = c83703ucA20;
                pdz.A00 = abstractC78133k5;
                pdz._roid = c52866PumA0P;
                throw pdz;
            }
            if (enumC39391nPA2C == EnumC39391nP.A06) {
                abstractC78133k5.A22();
            }
        }
        switch (abstractC78133k5.A14()) {
            case 6:
                if (this._acceptString) {
                    objValueOf = abstractC78133k5.A24();
                    if (objValueOf != null) {
                        return objValueOf;
                    }
                }
                return abstractC83623uT.A07(abstractC78133k5, c4mv);
            case 7:
                if (this._acceptInt) {
                    objValueOf = Integer.valueOf(abstractC78133k5.A1f());
                    if (objValueOf != null) {
                    }
                }
                return abstractC83623uT.A07(abstractC78133k5, c4mv);
            case 8:
                if (this._acceptDouble) {
                    objValueOf = Double.valueOf(abstractC78133k5.A1d());
                    if (objValueOf != null) {
                    }
                }
                return abstractC83623uT.A07(abstractC78133k5, c4mv);
            case 9:
                if (this._acceptBoolean) {
                    return Boolean.TRUE;
                }
                return abstractC83623uT.A07(abstractC78133k5, c4mv);
            case 10:
                if (this._acceptBoolean) {
                    return Boolean.FALSE;
                }
                return abstractC83623uT.A07(abstractC78133k5, c4mv);
            default:
                return abstractC83623uT.A07(abstractC78133k5, c4mv);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AnonymousClass581 A0T(String str) {
        Map map = this._backRefProperties;
        if (map == null) {
            return null;
        }
        return (AnonymousClass581) map.get(str);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.POJO;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Class A0Y() {
        return this._baseType._class;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        C54706RJl c54706RJl;
        AbstractC65042x3 abstractC65042x3Ayn;
        C3LL c3llA0M;
        AbstractC38111ku abstractC38111ku;
        AnonymousClass581 anonymousClass581;
        C4XP c4xpA06;
        AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
        if (interfaceC56093Rvi != null && abstractC72713VxA02 != null && (abstractC65042x3Ayn = interfaceC56093Rvi.Ayn()) != null && (c3llA0M = abstractC72713VxA02.A0M(abstractC65042x3Ayn)) != null) {
            InterfaceC55557RkQ interfaceC55557RkQA07 = c4mv.A07(c3llA0M);
            C3LL c3llA0N = abstractC72713VxA02.A0N(abstractC65042x3Ayn, c3llA0M);
            Class cls = c3llA0N.A01;
            if (cls == AbstractC51866P7h.class) {
                C38981mM c38981mM = c3llA0N.A00;
                Map map = this.A00;
                if (map == null || (anonymousClass581 = (AnonymousClass581) map.get(c38981mM._simpleName)) == null) {
                    AbstractC38111ku abstractC38111ku2 = this._baseType;
                    AbstractC50863Ofy.A1M(c4mv, abstractC38111ku2, "Invalid Object Id definition for %s: cannot find property with name %s", new Object[]{C38991mN.A06(abstractC38111ku2._class), c38981mM == null ? "[null]" : C38991mN.A09(c38981mM._simpleName)});
                    throw C0RU.createAndThrow();
                }
                abstractC38111ku = anonymousClass581._type;
                Class cls2 = c3llA0N.A03;
                C51865P7g c51865P7g = new C51865P7g();
                c51865P7g._scope = cls2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4xpA06 = c51865P7g;
            } else {
                interfaceC55557RkQA07 = c4mv.A07(c3llA0N);
                abstractC38111ku = C38101kt.A06(c4mv.A0E(cls), C4XP.class)[0];
                anonymousClass581 = null;
                c4xpA06 = c4mv.A06(c3llA0N);
            }
            JsonDeserializer jsonDeserializerA0J = c4mv.A0J(abstractC38111ku);
            C38981mM c38981mM2 = c3llA0N.A00;
            c54706RJl = new C54706RJl();
            c54706RJl._idType = abstractC38111ku;
            c54706RJl.propertyName = c38981mM2;
            c54706RJl.generator = c4xpA06;
            c54706RJl.resolver = interfaceC55557RkQA07;
            c54706RJl._deserializer = jsonDeserializerA0J;
            c54706RJl.idProperty = anonymousClass581;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            if (this.A00 == null) {
                return this;
            }
            c54706RJl = this._objectIdReader;
        }
        AbstractDeserializer abstractDeserializer = new AbstractDeserializer();
        abstractDeserializer._baseType = this._baseType;
        abstractDeserializer._backRefProperties = this._backRefProperties;
        abstractDeserializer._acceptString = this._acceptString;
        abstractDeserializer._acceptBoolean = this._acceptBoolean;
        abstractDeserializer._acceptInt = this._acceptInt;
        abstractDeserializer._acceptDouble = this._acceptDouble;
        abstractDeserializer._objectIdReader = c54706RJl;
        abstractDeserializer.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return abstractDeserializer;
    }
}
