package com.facebook.inspiration.magicmontage.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class InspirationMagicMontageBeatStringAttributes {
    public final ImmutableList A00;

    public class Deserializer extends JsonDeserializer {
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        if (ECG.A03(abstractC78133k5, strA1q) == 110844025 && strA1q.equals("types")) {
                            immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                            C2N6.A07(immutableListM410of, "types");
                        } else {
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationMagicMontageBeatStringAttributes.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationMagicMontageBeatStringAttributes(immutableListM410of);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "types", ((InspirationMagicMontageBeatStringAttributes) obj).A00);
            c4mk.A0j();
        }
    }

    public InspirationMagicMontageBeatStringAttributes(ImmutableList immutableList) {
        C2N6.A07(immutableList, "types");
        this.A00 = immutableList;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof InspirationMagicMontageBeatStringAttributes) && C24750yX.areEqual(this.A00, ((InspirationMagicMontageBeatStringAttributes) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }
}
