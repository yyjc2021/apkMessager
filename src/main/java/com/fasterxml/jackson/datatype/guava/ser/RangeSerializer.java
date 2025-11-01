package com.fasterxml.jackson.datatype.guava.ser;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.google.common.collect.BoundType;
import com.google.common.collect.Cut;
import com.google.common.collect.Range;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C38101kt;
import p000X.C38791m0;
import p000X.C4MK;
import p000X.C4UL;
import p000X.C53833Qgy;
import p000X.C54712RJs;
import p000X.C79333mP;
import p000X.EnumC38811m2;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class RangeSerializer extends StdSerializer implements InterfaceC55745Rnp {
    public JsonSerializer _endpointSerializer;
    public C54712RJs _fieldNames;
    public AbstractC38111ku _rangeType;
    public EnumC38811m2 _shape;

    public static String A00(Range range) {
        BoundType boundType;
        BoundType boundType2;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Cut cut = range.lowerBound;
        if (cut != Cut.BelowAll.A00) {
            if (cut instanceof Cut.BelowValue) {
                boundType2 = BoundType.CLOSED;
            } else {
                if (cut instanceof Cut.BelowAll) {
                    throw AbstractC50863Ofy.A0g();
                }
                if (!(cut instanceof Cut.AboveValue)) {
                    throw AnonymousClass001.A0J("this statement should be unreachable");
                }
                boundType2 = BoundType.OPEN;
            }
            sbA0k.append(boundType2 == BoundType.CLOSED ? '[' : '(');
            sbA0k.append(cut.A01());
        } else {
            sbA0k.append("(-\u221e");
        }
        sbA0k.append("..");
        Cut cut2 = range.upperBound;
        if (cut2 != Cut.AboveAll.A00) {
            sbA0k.append(cut2.A01());
            Cut cut3 = range.upperBound;
            if (cut3 instanceof Cut.BelowValue) {
                boundType = BoundType.OPEN;
            } else {
                if (cut3 instanceof Cut.BelowAll) {
                    throw AnonymousClass001.A0J("this statement should be unreachable");
                }
                if (!(cut3 instanceof Cut.AboveValue)) {
                    throw AbstractC50863Ofy.A0g();
                }
                boundType = BoundType.CLOSED;
            }
            sbA0k.append(boundType == BoundType.CLOSED ? ']' : ')');
        } else {
            sbA0k.append("+\u221e)");
        }
        return sbA0k.toString();
    }

    private void A01(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Range range) {
        BoundType boundType;
        BoundType boundType2;
        Cut cut = range.lowerBound;
        if (cut != Cut.BelowAll.A00) {
            String str = this._fieldNames.lowerEndpoint;
            if (this._endpointSerializer != null) {
                c4mk.A16(str);
                this._endpointSerializer.A0D(c4mk, abstractC90784Lo, range.lowerBound.A01());
            } else {
                abstractC90784Lo.A0X(c4mk, cut.A01(), str);
            }
            String str2 = this._fieldNames.lowerBoundType;
            Cut cut2 = range.lowerBound;
            if (cut2 instanceof Cut.BelowValue) {
                boundType2 = BoundType.CLOSED;
            } else {
                if (cut2 instanceof Cut.BelowAll) {
                    throw AbstractC50863Ofy.A0g();
                }
                if (!(cut2 instanceof Cut.AboveValue)) {
                    throw AnonymousClass001.A0J("this statement should be unreachable");
                }
                boundType2 = BoundType.OPEN;
            }
            String strName = boundType2.name();
            c4mk.A16(str2);
            c4mk.A1A(strName);
        }
        Cut cut3 = range.upperBound;
        if (cut3 != Cut.AboveAll.A00) {
            String str3 = this._fieldNames.upperEndpoint;
            if (this._endpointSerializer != null) {
                c4mk.A16(str3);
                this._endpointSerializer.A0D(c4mk, abstractC90784Lo, range.upperBound.A01());
            } else {
                abstractC90784Lo.A0X(c4mk, cut3.A01(), str3);
            }
            String str4 = this._fieldNames.upperBoundType;
            Cut cut4 = range.upperBound;
            if (cut4 instanceof Cut.BelowValue) {
                boundType = BoundType.OPEN;
            } else {
                if (cut4 instanceof Cut.BelowAll) {
                    throw AnonymousClass001.A0J("this statement should be unreachable");
                }
                if (!(cut4 instanceof Cut.AboveValue)) {
                    throw AbstractC50863Ofy.A0g();
                }
                boundType = BoundType.CLOSED;
            }
            String strName2 = boundType.name();
            c4mk.A16(str4);
            c4mk.A1A(strName2);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        C4UL c4ulA06;
        Range range = (Range) obj;
        c4mk.A11(range);
        if (this._shape == EnumC38811m2.STRING) {
            c4ulA06 = abstractC111145Jc.A02(c4mk, abstractC111145Jc.A03(EnumC39391nP.A0C, A00(range)));
        } else {
            c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A06, abstractC111145Jc, range);
            A01(c4mk, abstractC90784Lo, range);
        }
        abstractC111145Jc.A02(c4mk, c4ulA06);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Range range = (Range) obj;
        if (this._shape == EnumC38811m2.STRING) {
            c4mk.A1A(A00(range));
            return;
        }
        c4mk.A13(range);
        A01(c4mk, abstractC90784Lo, range);
        c4mk.A0j();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        Range range = (Range) obj;
        return range.lowerBound.equals(range.upperBound);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) throws C79333mP {
        JsonSerializer jsonSerializerAJt;
        EnumC38811m2 enumC38811m2 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType)._shape;
        C38791m0 c38791m0 = abstractC90784Lo._config;
        C54712RJs c54712RJsA00 = C53833Qgy.A00(c38791m0._base._propertyNamingStrategy, c38791m0);
        JsonSerializer jsonSerializer = this._endpointSerializer;
        if (jsonSerializer == 0) {
            AbstractC38111ku abstractC38111kuA0G = this._rangeType.A0G(0);
            if (abstractC38111kuA0G == null) {
                abstractC38111kuA0G = C38101kt.A05;
            }
            jsonSerializerAJt = jsonSerializer;
            if (abstractC38111kuA0G._class != Object.class) {
                jsonSerializerAJt = abstractC90784Lo.A0I(interfaceC56093Rvi, abstractC38111kuA0G);
            }
        } else {
            boolean z = jsonSerializer instanceof InterfaceC55745Rnp;
            jsonSerializerAJt = jsonSerializer;
            if (z) {
                jsonSerializerAJt = ((InterfaceC55745Rnp) jsonSerializer).AJt(interfaceC56093Rvi, abstractC90784Lo);
            }
        }
        AbstractC38111ku abstractC38111ku = this._rangeType;
        RangeSerializer rangeSerializer = new RangeSerializer(abstractC38111ku);
        rangeSerializer._rangeType = abstractC38111ku;
        rangeSerializer._endpointSerializer = jsonSerializerAJt;
        rangeSerializer._fieldNames = c54712RJsA00;
        rangeSerializer._shape = enumC38811m2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rangeSerializer;
    }
}
