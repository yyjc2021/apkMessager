package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.google.common.base.Preconditions;
import com.google.common.collect.BoundType;
import com.google.common.collect.Range;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.regex.Pattern;
import p000X.AbstractC38111ku;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC78133k5;
import p000X.AbstractC83613uS;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C38101kt;
import p000X.C38921mD;
import p000X.C38991mN;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C53833Qgy;
import p000X.C54712RJs;
import p000X.EnumC38811m2;
import p000X.EnumC38841m5;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class RangeDeserializer extends StdDeserializer implements InterfaceC882849j {
    public static final Pattern A00 = Pattern.compile("\\.\\.");
    public static final long serialVersionUID = 1;
    public BoundType _defaultBoundType;
    public JsonDeserializer _endpointDeserializer;
    public C54712RJs _fieldNames;
    public AbstractC83613uS _fromStringDeserializer;
    public AbstractC38111ku _rangeType;
    public EnumC38811m2 _shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public RangeDeserializer(AbstractC38111ku abstractC38111ku, BoundType boundType) {
        super(abstractC38111ku);
        C54712RJs c54712RJs = C53833Qgy.A00;
        EnumC38811m2 enumC38811m2 = EnumC38811m2.ANY;
        this._rangeType = abstractC38111ku;
        this._endpointDeserializer = null;
        this._fromStringDeserializer = null;
        this._defaultBoundType = boundType;
        this._fieldNames = c54712RJs;
        this._shape = enumC38811m2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0039, code lost:
    
        if (r3.equalsIgnoreCase("closed") != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private BoundType A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        A04(EnumC39391nP.A0C, abstractC78133k5.A2C(), c4mv);
        String strA24 = abstractC78133k5.A24();
        if (strA24 == null) {
            strA24 = "";
        }
        if (!strA24.equals("OPEN")) {
            if (!strA24.equals("CLOSED")) {
                if (c4mv._config.A09(EnumC38841m5.A01)) {
                    if (!strA24.equalsIgnoreCase("open")) {
                    }
                }
                c4mv.A0m(BoundType.class, strA24, "not a valid BoundType name (should be one of: %s)", Arrays.asList(BoundType.values()));
                throw C0RU.createAndThrow();
            }
            return BoundType.CLOSED;
        }
        return BoundType.OPEN;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A01 */
    public Range A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Class clsA0Y;
        Object[] objArr;
        String str;
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C == EnumC39391nP.A06) {
            enumC39391nPA2C = abstractC78133k5.A22();
        }
        BoundType boundTypeA00 = this._defaultBoundType;
        if (this._shape == EnumC38811m2.STRING) {
            A04(EnumC39391nP.A0C, enumC39391nPA2C, c4mv);
            String strA24 = abstractC78133k5.A24();
            if (strA24.isEmpty()) {
                return null;
            }
            boolean z = false;
            char cCharAt = strA24.charAt(0);
            int length = strA24.length() - 1;
            char cCharAt2 = strA24.charAt(length);
            if ((cCharAt == '[' || cCharAt == '(') && (cCharAt2 == ']' || cCharAt2 == ')')) {
                z = true;
            }
            if (z) {
                BoundType boundType = strA24.startsWith("[") ? BoundType.CLOSED : BoundType.OPEN;
                BoundType boundType2 = strA24.endsWith("]") ? BoundType.CLOSED : BoundType.OPEN;
                strA24 = strA24.substring(1, length);
                String[] strArrSplit = A00.split(strA24);
                if (strArrSplit.length == 2) {
                    String str2 = strArrSplit[0];
                    boolean zEquals = str2.equals("-\u221e");
                    String str3 = strArrSplit[1];
                    boolean zEquals2 = str3.equals("+\u221e");
                    return zEquals ? zEquals2 ? Range.A00 : Range.A02(boundType2, A03(c4mv, str3)) : zEquals2 ? Range.A01(boundType, A03(c4mv, str2)) : Range.A00(boundType, boundType2, A03(c4mv, str2), A03(c4mv, strArrSplit[1]));
                }
                clsA0Y = A0Y();
                str = "Invalid bracket-notation representation (possibly missing \"..\" delimiter in your Stringified Range)";
                objArr = new Object[0];
            } else {
                clsA0Y = A0Y();
                objArr = new Object[0];
                str = "Invalid Range: should start with '[' or '(', end with ')' or ']'";
            }
            c4mv.A0m(clsA0Y, strA24, str, objArr);
        } else {
            Comparable comparableA02 = null;
            Comparable comparableA022 = null;
            BoundType boundTypeA002 = boundTypeA00;
            while (enumC39391nPA2C != EnumC39391nP.A02) {
                A04(EnumC39391nP.A03, enumC39391nPA2C, c4mv);
                String strA1p = abstractC78133k5.A1p();
                try {
                    C54712RJs c54712RJs = this._fieldNames;
                    if (strA1p.equals(c54712RJs.lowerEndpoint)) {
                        abstractC78133k5.A22();
                        comparableA02 = A02(abstractC78133k5, c4mv);
                    } else if (strA1p.equals(c54712RJs.upperEndpoint)) {
                        abstractC78133k5.A22();
                        comparableA022 = A02(abstractC78133k5, c4mv);
                    } else if (strA1p.equals(c54712RJs.lowerBoundType)) {
                        abstractC78133k5.A22();
                        boundTypeA00 = A00(abstractC78133k5, c4mv);
                    } else if (strA1p.equals(c54712RJs.upperBoundType)) {
                        abstractC78133k5.A22();
                        boundTypeA002 = A00(abstractC78133k5, c4mv);
                    } else {
                        c4mv.A0X(abstractC78133k5, this, Range.class, strA1p);
                    }
                    enumC39391nPA2C = abstractC78133k5.A22();
                } catch (IllegalStateException e) {
                    c4mv.A0D(e.getMessage(), A0Y());
                }
            }
            try {
                if (comparableA02 == null) {
                    if (comparableA022 == null) {
                        return Range.A00;
                    }
                    Preconditions.checkState(boundTypeA002 != null, "'upperEndpoint' field found, but not 'upperBoundType'");
                    return Range.A02(boundTypeA002, comparableA022);
                }
                if (comparableA022 == null) {
                    Preconditions.checkState(boundTypeA00 != null, "'lowerEndpoint' field found, but not 'lowerBoundType'");
                    return Range.A01(boundTypeA00, comparableA02);
                }
                Class<?> cls = comparableA02.getClass();
                Class<?> cls2 = comparableA022.getClass();
                Preconditions.checkState(C18O.A1W(cls, cls2), "Endpoint types are not the same - 'lowerEndpoint' deserialized to [%s], and 'upperEndpoint' deserialized to [%s].", cls.getName(), cls2.getName());
                Preconditions.checkState(AnonymousClass001.A1S(boundTypeA00), "'lowerEndpoint' field found, but not 'lowerBoundType'");
                Preconditions.checkState(boundTypeA002 != null, "'upperEndpoint' field found, but not 'upperBoundType'");
                return Range.A00(boundTypeA00, boundTypeA002, comparableA02, comparableA022);
            } catch (IllegalStateException e2) {
                c4mv.A0C(A0f(c4mv), e2.getMessage());
            }
        }
        throw C0RU.createAndThrow();
    }

    private Comparable A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        Object objA0P = this._endpointDeserializer.A0P(abstractC78133k5, c4mv);
        if (objA0P instanceof Comparable) {
            return (Comparable) objA0P;
        }
        AbstractC50863Ofy.A1M(c4mv, this._rangeType, "Field '%s' deserialized to a %s, which does not implement `Comparable`", new Object[]{abstractC78133k5.A1p(), C38991mN.A07(objA0P)});
        throw C0RU.createAndThrow();
    }

    private Comparable A03(C4MV c4mv, String str) throws Throwable {
        Object objA00 = this._fromStringDeserializer.A00(c4mv, str);
        if (objA00 instanceof Comparable) {
            return (Comparable) objA00;
        }
        AbstractC50863Ofy.A1M(c4mv, this._rangeType, "Stringified endpoint '%s' deserialized to a %s, which does not implement `Comparable`", new Object[]{str, C38991mN.A07(objA00)});
        throw C0RU.createAndThrow();
    }

    private void A04(EnumC39391nP enumC39391nP, EnumC39391nP enumC39391nP2, C4MV c4mv) throws C4R4 {
        if (enumC39391nP2 != enumC39391nP) {
            c4mv.A0e(this, String.format("Problem deserializing %s: expecting %s, found %s", C38991mN.A04(this._rangeType), enumC39391nP, enumC39391nP2), new Object[0]);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A07(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.POJO;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    public AbstractC38111ku A0e() {
        return this._rangeType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        JsonDeserializer jsonDeserializerAJs;
        Class clsA0Y = A0Y();
        C38921mD c38921mD = c4mv._config;
        EnumC38811m2 enumC38811m2 = (interfaceC56093Rvi != null ? interfaceC56093Rvi.AUW(c38921mD, clsA0Y) : c38921mD.A00(clsA0Y))._shape;
        C38921mD c38921mD2 = c4mv._config;
        C54712RJs c54712RJsA00 = C53833Qgy.A00(c38921mD2._base._propertyNamingStrategy, c38921mD2);
        AbstractC38111ku abstractC38111kuA0G = this._rangeType.A0G(0);
        if (abstractC38111kuA0G == null) {
            abstractC38111kuA0G = C38101kt.A05;
        }
        JsonDeserializer jsonDeserializer = this._endpointDeserializer;
        if (jsonDeserializer == 0) {
            jsonDeserializerAJs = c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA0G);
        } else {
            boolean z = jsonDeserializer instanceof InterfaceC882849j;
            jsonDeserializerAJs = jsonDeserializer;
            if (z) {
                jsonDeserializerAJs = ((InterfaceC882849j) jsonDeserializer).AJs(interfaceC56093Rvi, c4mv);
            }
        }
        AbstractC83613uS abstractC83613uSA0L = this._fromStringDeserializer;
        if (enumC38811m2 == EnumC38811m2.STRING) {
            abstractC83613uSA0L = c4mv.A0L(abstractC38111kuA0G);
        }
        if (jsonDeserializerAJs == this._endpointDeserializer && c54712RJsA00 == this._fieldNames && enumC38811m2 == this._shape && abstractC83613uSA0L == this._fromStringDeserializer) {
            return this;
        }
        AbstractC38111ku abstractC38111ku = this._rangeType;
        BoundType boundType = this._defaultBoundType;
        RangeDeserializer rangeDeserializer = new RangeDeserializer(abstractC38111ku);
        rangeDeserializer._rangeType = abstractC38111ku;
        rangeDeserializer._endpointDeserializer = jsonDeserializerAJs;
        rangeDeserializer._fromStringDeserializer = abstractC83613uSA0L;
        rangeDeserializer._defaultBoundType = boundType;
        rangeDeserializer._fieldNames = c54712RJsA00;
        rangeDeserializer._shape = enumC38811m2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rangeDeserializer;
    }
}
