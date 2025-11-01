package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.google.common.base.Preconditions;
import com.google.common.collect.Cut;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableRangeSet;
import com.google.common.collect.Range;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p000X.AbstractC29311Iu;
import p000X.AbstractC38111ku;
import p000X.AbstractC53412Zr;
import p000X.AbstractC78133k5;
import p000X.AbstractC83793uo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C38101kt;
import p000X.C38131kw;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C74073aW;
import p000X.C78113k1;
import p000X.C83823us;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class RangeSetDeserializer extends StdDeserializer implements InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public JsonDeserializer _deserializer;

    @NeverInline
    public RangeSetDeserializer() {
        super(AbstractC83793uo.class);
        this._deserializer = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C83823us A00(C4MV c4mv, AbstractC38111ku abstractC38111ku) {
        AbstractC38111ku abstractC38111ku2;
        Class cls = abstractC38111ku._class;
        C38101kt c38101ktA09 = c4mv.A09();
        if (!AbstractC83793uo.class.isAssignableFrom(cls)) {
            return null;
        }
        AbstractC38111ku abstractC38111kuA0K = abstractC38111ku.A0K(AbstractC83793uo.class);
        if (abstractC38111kuA0K != null) {
            AbstractC38111ku[] abstractC38111kuArr = abstractC38111kuA0K.A0P()._types;
            if (0 >= abstractC38111kuArr.length || (abstractC38111ku2 = abstractC38111kuArr[0]) == null) {
                abstractC38111ku2 = C38101kt.A05;
            }
        }
        if (abstractC38111ku2 != null) {
            return c38101ktA09.A0B(C38101kt.A00(c38101ktA09.A08(null, C38131kw.A02(Range.class, new AbstractC38111ku[]{abstractC38111ku2}), Range.class), c38101ktA09), List.class);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A01 */
    public AbstractC83793uo A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        Cut cut;
        Cut cut2;
        JsonDeserializer jsonDeserializer = this._deserializer;
        if (jsonDeserializer == null) {
            c4mv.A0D("Not contextualized to have value deserializer or value type of `RangeSet` was not available via type parameters", A0Y());
            throw C0RU.createAndThrow();
        }
        Collection collection = (Collection) jsonDeserializer.A0P(abstractC78133k5, c4mv);
        ImmutableRangeSet immutableRangeSet = ImmutableRangeSet.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : collection) {
            if (obj == null) {
                try {
                    throw AnonymousClass001.A0R("isEmpty");
                } catch (NullPointerException unused) {
                    c4mv.A0V(abstractC78133k5, EnumC39391nP.A09, this._valueType, "Guava `RangeSet` does not accept `null` values", C18N.A1Z());
                    throw C0RU.createAndThrow();
                }
            }
            Range range = (Range) obj;
            Preconditions.checkArgument(!range.lowerBound.equals(range.upperBound), "range must not be empty, but was %s", range);
            arrayListA0t.add(range);
        }
        ImmutableList.Builder builder = new ImmutableList.Builder(arrayListA0t.size());
        Range range2 = Range.A00;
        Collections.sort(arrayListA0t, Range.RangeLexOrdering.A00);
        C74073aW c74073aWA02 = AbstractC29311Iu.A02(arrayListA0t.iterator());
        while (c74073aWA02.hasNext()) {
            Range range3 = (Range) c74073aWA02.next();
            while (c74073aWA02.hasNext()) {
                Range range4 = (Range) c74073aWA02.A00();
                if (range3.lowerBound.A00(range4.upperBound) > 0 || range4.lowerBound.A00(range3.upperBound) > 0) {
                    break;
                }
                Range rangeA03 = range3.A03(range4);
                Preconditions.checkArgument(rangeA03.lowerBound.equals(rangeA03.upperBound), "Overlapping ranges not permitted but found %s overlapping %s", range3, range4);
                Range range5 = (Range) c74073aWA02.next();
                int iA00 = range3.lowerBound.A00(range5.lowerBound);
                int iA002 = range3.upperBound.A00(range5.upperBound);
                if (iA00 > 0) {
                    if (iA002 > 0) {
                        cut = range5.lowerBound;
                        cut2 = range3.upperBound;
                        range5 = new Range(cut, cut2);
                    }
                    range3 = range5;
                } else if (iA002 < 0) {
                    if (iA00 < 0) {
                        cut = range3.lowerBound;
                        cut2 = range5.upperBound;
                        range5 = new Range(cut, cut2);
                    }
                    range3 = range5;
                }
            }
            builder.add((Object) range3);
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.isEmpty()) {
            return ImmutableRangeSet.A02;
        }
        if (immutableListBuild.size() == 1 && AbstractC53412Zr.A06(immutableListBuild).equals(Range.A00)) {
            return ImmutableRangeSet.A01;
        }
        ImmutableRangeSet immutableRangeSet2 = new ImmutableRangeSet();
        immutableRangeSet2.A00 = immutableListBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return immutableRangeSet2;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Collection;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        C78113k1 c78113k1 = c4mv._currentType;
        C83823us c83823usA00 = A00(c4mv, c78113k1 == null ? null : (AbstractC38111ku) c78113k1.A01);
        if (c83823usA00 == null && (interfaceC56093Rvi == null || (c83823usA00 = A00(c4mv, interfaceC56093Rvi.BLU())) == null)) {
            return this;
        }
        JsonDeserializer jsonDeserializerA0F = c4mv.A0F(interfaceC56093Rvi, c83823usA00);
        RangeSetDeserializer rangeSetDeserializer = new RangeSetDeserializer(this);
        rangeSetDeserializer._deserializer = jsonDeserializerA0F;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rangeSetDeserializer;
    }
}
