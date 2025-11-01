package com.fasterxml.jackson.datatype.guava.ser;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.google.common.collect.Range;
import java.util.List;
import p000X.AbstractC38111ku;
import p000X.AbstractC83793uo;
import p000X.AbstractC90784Lo;
import p000X.C38101kt;
import p000X.C38131kw;
import p000X.C4MK;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;

/* loaded from: classes10.dex */
public class RangeSetSerializer extends JsonSerializer implements InterfaceC55745Rnp {
    public AbstractC38111ku A00;

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        AbstractC83793uo abstractC83793uo = (AbstractC83793uo) obj;
        AbstractC38111ku abstractC38111ku = this.A00;
        (abstractC38111ku == null ? abstractC90784Lo.A0S(List.class) : abstractC90784Lo.A0P(abstractC38111ku)).A0D(c4mk, abstractC90784Lo, abstractC83793uo.A00());
    }

    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        if (interfaceC56093Rvi == null) {
            return this;
        }
        RangeSetSerializer rangeSetSerializer = new RangeSetSerializer();
        C38101kt c38101ktA09 = abstractC90784Lo.A09();
        rangeSetSerializer.A00 = c38101ktA09.A0B(C38101kt.A00(c38101ktA09.A08(null, C38131kw.A02(Range.class, new AbstractC38111ku[]{interfaceC56093Rvi.BLU().A0G(0)}), Range.class), c38101ktA09), List.class);
        return rangeSetSerializer;
    }
}
