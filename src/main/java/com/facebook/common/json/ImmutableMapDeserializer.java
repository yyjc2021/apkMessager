package com.facebook.common.json;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC38111ku;
import p000X.AbstractC39461ni;
import p000X.AbstractC78133k5;
import p000X.AbstractC91914Qt;
import p000X.C0RU;
import p000X.C18O;
import p000X.C37991kY;
import p000X.C4MV;
import p000X.C79333mP;
import p000X.C79393mV;
import p000X.EnumC39391nP;

/* loaded from: classes2.dex */
public class ImmutableMapDeserializer extends JsonDeserializer {
    public JsonDeserializer A00;
    public JsonDeserializer A01;
    public boolean A02 = false;
    public final AbstractC38111ku A03;
    public final Class A04;

    public ImmutableMapDeserializer(AbstractC38111ku abstractC38111ku) {
        AbstractC38111ku abstractC38111kuA0G = abstractC38111ku.A0G(0);
        Preconditions.checkNotNull(abstractC38111kuA0G);
        Class cls = abstractC38111kuA0G._class;
        this.A04 = cls;
        Preconditions.checkArgument(cls == String.class || Enum.class.isAssignableFrom(cls), "Map keys must be a String or an enum.");
        this.A03 = abstractC38111ku.A0G(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79393mV {
        EnumC39391nP enumC39391nPA19;
        AbstractC91914Qt abstractC91914QtA1k = abstractC78133k5.A1k();
        if (!abstractC78133k5.A1U() || (enumC39391nPA19 = abstractC78133k5.A19()) == EnumC39391nP.A09) {
            abstractC78133k5.A2B();
            return RegularImmutableMap.A03;
        }
        if (enumC39391nPA19 != EnumC39391nP.A06) {
            throw new C79393mV(abstractC78133k5.A1h(), "Failed to deserialize to a map - missing start_object token");
        }
        if (!this.A02) {
            Class cls = this.A04;
            if (cls != String.class) {
                Preconditions.checkNotNull(abstractC91914QtA1k);
                this.A00 = ((C37991kY) abstractC91914QtA1k).A0c(c4mv, cls);
            }
            this.A02 = true;
        }
        if (this.A01 == null) {
            if (abstractC91914QtA1k == null) {
                Preconditions.checkNotNull(abstractC91914QtA1k);
                throw C0RU.createAndThrow();
            }
            this.A01 = ((C37991kY) abstractC91914QtA1k).A0b(c4mv, this.A03);
        }
        ImmutableMap.Builder builderA0O = C18O.A0O();
        while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02) {
            if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                Object objA1q = abstractC78133k5.A1q();
                abstractC78133k5.A22();
                Object objA0P = this.A01.A0P(abstractC78133k5, c4mv);
                if (objA0P != null) {
                    if (this.A00 != null) {
                        Preconditions.checkNotNull(abstractC91914QtA1k);
                        AbstractC78133k5 abstractC78133k5A05 = abstractC91914QtA1k.A09().A05(AbstractC10760Rg.A0k("\"", objA1q, "\""));
                        abstractC78133k5A05.A22();
                        try {
                            objA1q = this.A00.A0P(abstractC78133k5A05, c4mv);
                        } catch (C79333mP unused) {
                        }
                    }
                    builderA0O.put(objA1q, objA0P);
                }
            }
        }
        return builderA0O.build();
    }
}
