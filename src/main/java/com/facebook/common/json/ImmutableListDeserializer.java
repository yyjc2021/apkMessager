package com.facebook.common.json;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Type;
import p000X.AbstractC38111ku;
import p000X.AbstractC39461ni;
import p000X.AbstractC78133k5;
import p000X.AbstractC91914Qt;
import p000X.C37991kY;
import p000X.C38101kt;
import p000X.C4MV;
import p000X.C79393mV;
import p000X.C91974Ri;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class ImmutableListDeserializer extends JsonDeserializer {
    public AbstractC38111ku A00;
    public JsonDeserializer A01;
    public Class A02 = null;

    @NeverInline
    public ImmutableListDeserializer(AbstractC38111ku abstractC38111ku) {
        AbstractC38111ku abstractC38111kuA0G = abstractC38111ku.A0G(0);
        this.A00 = abstractC38111kuA0G == null ? C38101kt.A05 : abstractC38111kuA0G;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79393mV {
        EnumC39391nP enumC39391nPA19;
        AbstractC91914Qt abstractC91914QtA1k = abstractC78133k5.A1k();
        if (!abstractC78133k5.A1U() || (enumC39391nPA19 = abstractC78133k5.A19()) == EnumC39391nP.A09) {
            abstractC78133k5.A2B();
            return ImmutableList.m410of();
        }
        if (enumC39391nPA19 != EnumC39391nP.A05) {
            throw new C79393mV(abstractC78133k5.A1h(), "Failed to deserialize to a list - missing start_array token");
        }
        if (this.A01 == null) {
            Preconditions.checkNotNull(abstractC91914QtA1k);
            C37991kY c37991kY = (C37991kY) abstractC91914QtA1k;
            Type type = this.A02;
            if (type == null) {
                type = this.A00;
            }
            this.A01 = c37991kY.A0d(c4mv, type);
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A01) {
            try {
                Object objA0P = this.A01.A0P(abstractC78133k5, c4mv);
                if (objA0P != null) {
                    builder.add(objA0P);
                }
            } catch (C91974Ri unused) {
            }
        }
        return builder.build();
    }
}
